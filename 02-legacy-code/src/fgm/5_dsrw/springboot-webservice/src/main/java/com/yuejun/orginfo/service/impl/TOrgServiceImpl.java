package com.yuejun.orginfo.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.orginfo.bean.TOrgVo;
import com.yuejun.orginfo.mapper.TOrgMapper;
import com.yuejun.orginfo.service.TOrgService;
import com.yuejun.userinfo.util.MdmApiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 组织机构 Service 实现（MDM 同步）
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class TOrgServiceImpl implements TOrgService {

    private static final Logger log = LoggerFactory.getLogger(TOrgServiceImpl.class);
    private static final String LEGAL_ORG_TYPE = "9edf25d1-b991-4dde-90b9-30145422d24d";
    private static final String DEPT_ORG_TYPE = "33c21504-3384-42a7-8fc3-c1b5e9e982d0";

    @Autowired
    private TOrgMapper tOrgMapper;

    @Autowired
    private MdmApiClient mdmApiClient;

    @Override
    public String syncOrgInfo(Map<String, Object> params) {
        Map<String, Object> queryParams = new HashMap<>();
        Object pageNum = params != null && params.containsKey("pageNum") ? params.get("pageNum") : 1;
        Object pageSize = params != null && params.containsKey("pageSize") ? params.get("pageSize") : 500;
        queryParams.put("pageNum", pageNum);
        queryParams.put("pageSize", pageSize);
        Map<String, Object> bodyParams = new HashMap<>();
        if (params != null) {
            for (Map.Entry<String, Object> e : params.entrySet()) {
                if (!"pageNum".equals(e.getKey()) && !"pageSize".equals(e.getKey())) {
                    bodyParams.put(e.getKey(), e.getValue());
                }
            }
        }
        log.info("【组织机构同步】开始调用 MDM，pageNum={}, pageSize={}, bodyKeys={}", pageNum, pageSize, bodyParams.keySet());
        String response = mdmApiClient.callMdmApiForOrg(null, bodyParams, queryParams);
        log.debug("【组织机构同步】MDM 响应长度: {} 字符", response != null ? response.length() : 0);
        String checkResult = checkResponseResult(response);
        if (checkResult != null) {
            log.warn("【组织机构同步】MDM 返回校验失败: {}", checkResult);
            return checkResult;
        }
        List<TOrg> list = parseResponseData(response);
        log.info("【组织机构同步】解析到 {} 条组织数据", list != null ? list.size() : 0);
        if (list != null && !list.isEmpty()) {
            batchSaveOrUpdateOrg(list);
        }
        log.info("【组织机构同步】本页同步完成，pageNum={}", pageNum);
        return null;
    }

    @Override
    public Map<String, Integer> syncOrgTypeToBfOrganization() {
        List<Map<String, Object>> orgList = loadOrgListWithFallback();
        Map<String, Integer> result = new HashMap<>();
        int skipCount = 0;
        int adminAffected = 0;
        int masterAffected = 0;

        for (Map<String, Object> org : orgList) {
            String orgId = getIgnoreCase(org, "C_ORG_ID");
            if (orgId == null || orgId.trim().isEmpty()) {
                skipCount++;
                continue;
            }
            String cateCode = getIgnoreCase(org, "C_ORG_CATECODE", "C_ORG_CATECDE");
            String orgType = mapOrgType(cateCode);
            adminAffected += tOrgMapper.updateBfAdminOrganizationOrgType(orgId, orgType);
            masterAffected += tOrgMapper.updateBfMasterOrganizationOrgType(orgId, orgType);
        }

        result.put("total", orgList.size());
        result.put("skip", skipCount);
        result.put("adminAffected", adminAffected);
        result.put("masterAffected", masterAffected);
        return result;
    }

    
    
    /**
     * 获取组织结构信息用于前端展示
     * @param name
     * @param pageNum
     * @param pageSize
     * @return
     */
    @Override
    public TOrgVo getOrgInfo(String name, String cOrgId, Integer pageNum, Integer pageSize) {
       //构建分页对象
        Page<TOrg> page = new Page<>(pageNum,pageSize);
        //执行查询
        IPage<TOrg> resultPage = tOrgMapper.getOrgInfo(page,name,cOrgId);
        //获取列表
        List<TOrg> records= resultPage.getRecords() ;
        //获取总数
        Long total =resultPage.getTotal();

        //封装返回对象
        TOrgVo tOrgVo = new TOrgVo();
        tOrgVo.setTotal(total);
        tOrgVo.setRows(records);
        return tOrgVo;
    }
    
    
    @Override
    public Map<String, Integer> syncOrgIsDetailToBfOrganization() {
        // 1) 分别读取两张组织表的 ID + TREEINFO_PATH（后续仅按这两个字段进行逻辑判断）
        List<Map<String, Object>> adminRows = tOrgMapper.selectBfAdminOrganizationIdAndTreePath();
        List<Map<String, Object>> masterRows = tOrgMapper.selectBfMasterOrganizationIdAndTreePath();

        // 2) 在 Java 中计算是否有下级，并逐条更新到对应表中
        Map<String, Integer> result = new HashMap<>();
        int adminAffected = syncIsDetailForAdminTable(adminRows);
        int masterAffected = syncIsDetailForMasterTable(masterRows);

        // 3) 返回影响行数，便于定时任务日志统计
        result.put("adminAffected", adminAffected);
        result.put("masterAffected", masterAffected);
        return result;
    }

    private int syncIsDetailForAdminTable(List<Map<String, Object>> rows) {
        // key=组织ID，value=是否有下级标识（0:有下级，1:无下级）
        Map<String, String> orgIdToIsDetail = buildOrgIsDetailMap(rows);
        int affected = 0;
        for (Map.Entry<String, String> entry : orgIdToIsDetail.entrySet()) {
            // 同时回写 TREEINFO_ISDETAIL、PNTHRINFO_ISDETAIL
            affected += tOrgMapper.updateBfAdminOrganizationIsDetail(entry.getKey(), entry.getValue());
        }
        return affected;
    }

    private int syncIsDetailForMasterTable(List<Map<String, Object>> rows) {
        // key=组织ID，value=是否有下级标识（0:有下级，1:无下级）
        Map<String, String> orgIdToIsDetail = buildOrgIsDetailMap(rows);
        int affected = 0;
        for (Map.Entry<String, String> entry : orgIdToIsDetail.entrySet()) {
            // 同时回写 TREEINFO_ISDETAIL、PNTHRINFO_ISDETAIL
            affected += tOrgMapper.updateBfMasterOrganizationIsDetail(entry.getKey(), entry.getValue());
        }
        return affected;
    }

    /**
     * 基于 TREEINFO_PATH 计算是否有下级：
     * 规则说明：
     * 1) TREEINFO_PATH 每 4 位表示一级层级，例如：0001 0023 0030。
     * 2) 先遍历所有节点，提取每个节点的“父路径”，并放入 parentPathSet。
     *    例如路径 000100230030 的父路径为：0001、00010023。
     * 3) 再次遍历节点：若当前节点的完整路径存在于 parentPathSet，说明它被其他节点当作父级使用，
     *    即“有下级”，标记为 0；否则标记为 1。
     *
     * 最终返回：orgId -> isDetail(0/1)
     */
    private Map<String, String> buildOrgIsDetailMap(List<Map<String, Object>> rows) {
        Map<String, String> orgIdToIsDetail = new HashMap<>();
        if (rows == null || rows.isEmpty()) {
            return orgIdToIsDetail;
        }

        // 存放“至少有一个下级”的路径集合
        Set<String> parentPathSet = new HashSet<>();
        for (Map<String, Object> row : rows) {
            String treePath = normalizeTreePath(getIgnoreCase(row, "TREEINFO_PATH"));
            if (treePath == null) {
                continue;
            }
            // 注意：循环到 length-4，避免把自己完整路径加入父路径集合
            for (int i = 4; i <= treePath.length() - 4; i += 4) {
                parentPathSet.add(treePath.substring(0, i));
            }
        }

        for (Map<String, Object> row : rows) {
            String orgId = getIgnoreCase(row, "ID");
            if (orgId == null || orgId.trim().isEmpty()) {
                continue;
            }
            String treePath = normalizeTreePath(getIgnoreCase(row, "TREEINFO_PATH"));
            // 在父路径集合中 => 有下级(0)，否则无下级(1)
            String isDetail = (treePath != null && parentPathSet.contains(treePath)) ? "0" : "1";
            orgIdToIsDetail.put(orgId, isDetail);
        }
        return orgIdToIsDetail;
    }

    /**
     * TREEINFO_PATH 预处理：
     * - 去除首尾空格；
     * - 空值/空串返回 null；
     * - 长度不足 4（不满足一级编码长度）视为无效路径，返回 null。
     */
    private String normalizeTreePath(String treePath) {
        if (treePath == null) {
            return null;
        }
        String path = treePath.trim();
        if (path.isEmpty()) {
            return null;
        }
        if (path.length() < 4) {
            return null;
        }
        return path;
    }

    private String checkResponseResult(String response) {
        if (response == null || response.isEmpty()) {
            log.warn("【组织机构同步】MDM 接口返回为空");
            return "MDM 接口返回为空";
        }
        try {
            JSONObject json = JSONObject.parseObject(response);
            String result = json.getString("result");
            if (result != null && "S".equalsIgnoreCase(result)) {
                return null;
            }
            Integer code = json.getInteger("code");
            if (code != null && code == 200) {
                return null;
            }
            String msg = json.getString("msg");
            if (msg == null) {
                msg = json.getString("message");
            }
            log.warn("【组织机构同步】MDM 返回非成功，result={}, code={}, msg={}", result, code, msg);
            return msg != null ? msg : "MDM 返回失败";
        } catch (Exception e) {
            log.error("【组织机构同步】解析 MDM 返回失败: {}", e.getMessage(), e);
            return "解析 MDM 返回失败: " + e.getMessage();
        }
    }

    private List<TOrg> parseResponseData(String response) {
        List<TOrg> list = new ArrayList<>();
        try {
            JSONObject json = JSONObject.parseObject(response);
            List<?> dataList = null;
            JSONObject parameters = json.getJSONObject("Parameters");
            if (parameters != null && parameters.containsKey("Parameter")) {
                Object param = parameters.get("Parameter");
                if (param instanceof List) {
                    dataList = (List<?>) param;
                }
            }
            if (dataList == null) {
                Object data = json.get("data");
                if (data instanceof List) {
                    dataList = (List<?>) data;
                }
            }
            if (dataList != null) {
                for (Object item : dataList) {
                    if (item instanceof JSONObject) {
                        list.add(convertToTOrg((JSONObject) item));
                    }
                }
                log.debug("【组织机构同步】从响应解析 {} 条记录", list.size());
            } else {
                log.debug("【组织机构同步】响应中未找到 Parameters.Parameter 或 data 列表");
            }
        } catch (Exception e) {
            log.error("【组织机构同步】解析 MDM 返回数据失败", e);
            throw new RuntimeException("解析 MDM 返回数据失败", e);
        }
        return list;
    }

    private TOrg convertToTOrg(JSONObject obj) {
        TOrg org = new TOrg();
        org.setCOrgId(getStringValue(obj, "cOrgId", "C_ORG_ID"));
        org.setCOrgSequence(getIntValue(obj, "cOrgSequence", "C_ORG_SEQUENCE"));
        org.setVersion(getIntValue(obj, "version", "VERSION"));
        org.setStatus(getIntValue(obj, "status", "STATUS"));
        org.setCOrgSimplecname(getStringValue(obj, "cOrgSimplecname", "C_ORG_SIMPLECNAME"));
        org.setCOrgFullcname(getStringValue(obj, "cOrgFullcname", "C_ORG_FULLCNAME"));
        org.setCOrgLevel(getStringValue(obj, "cOrgLevel", "C_ORG_LEVEL"));
        org.setCOrgParentid(getStringValue(obj, "cOrgParentid", "C_ORG_PARENTID"));
        org.setCOrgCatecode(getStringValue(obj, "cOrgCatecode", "C_ORG_CATECODE"));
        org.setCMainFzr(getStringValue(obj, "cMainFzr", "C_MAIN_FZR"));
        org.setCOtherFzr(getStringValue(obj, "cOtherFzr", "C_OTHER_FZR"));
        org.setCOrgDcGl(getStringValue(obj, "cOrgDcGl", "C_ORG_DC_GL"));
        org.setCOrgStartdate(parseDate(obj, "cOrgStartdate", "C_ORG_STARTDATE"));
        org.setCOrgEnddate(parseDate(obj, "cOrgEnddate", "C_ORG_ENDDATE"));
        org.setCOrgJgpz(getStringValue(obj, "cOrgJgpz", "C_ORG_JGPZ"));
        org.setCOrgFictitious(getStringValue(obj, "cOrgFictitious", "C_ORG_FICTITIOUS"));
        org.setCOrgJointorg(getStringValue(obj, "cOrgJointorg", "C_ORG_JOINTORG"));
        org.setCreateuser(getStringValue(obj, "createuser", "CREATEUSER"));
        org.setCreatetime(parseDate(obj, "createtime", "CREATE_TIME", "CREATETIME"));
        org.setModifyuser(getStringValue(obj, "modifyuser", "MODIFYUSER"));
        org.setModifydate(parseDate(obj, "modifydate", "MODIFYDATE"));
        return org;
    }

    private String getStringValue(JSONObject obj, String... keys) {
        for (String key : keys) {
            if (obj.containsKey(key)) {
                Object v = obj.get(key);
                return v == null ? null : v.toString();
            }
        }
        return null;
    }

    private Integer getIntValue(JSONObject obj, String... keys) {
        for (String key : keys) {
            if (obj.containsKey(key)) {
                Object v = obj.get(key);
                if (v == null) continue;
                if (v instanceof Number) {
                    return ((Number) v).intValue();
                }
                try {
                    return Integer.parseInt(v.toString());
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return null;
    }

    private Date parseDate(JSONObject obj, String... keys) {
        for (String key : keys) {
            if (!obj.containsKey(key)) continue;
            Object v = obj.get(key);
            if (v == null) continue;
            if (v instanceof Number) {
                return new Date(((Number) v).longValue());
            }
            String s = v.toString().trim();
            if (s.isEmpty()) continue;
            try {
                long millis = Long.parseLong(s);
                return new Date(millis);
            } catch (NumberFormatException ignored) {
            }
            try {
                String normalized = s.replace("Z", "").replace("T", " ");
                if (normalized.length() >= 19) {
                    return java.sql.Timestamp.valueOf(normalized.substring(0, 19));
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    public boolean saveOrUpdateOrg(TOrg org) {
        if (org == null) {
            return false;
        }
        TOrg exist = tOrgMapper.selectByOrgId(org.getCOrgId());
        if (exist != null) {
            org.setModifydate(new Date());
            boolean ok = tOrgMapper.updateById(org) > 0;
            log.trace("【组织机构同步】更新组织 cOrgId={}, 结果={}", org.getCOrgId(), ok);
            return ok;
        }
        if (org.getCreatetime() == null) {
            org.setCreatetime(new Date());
        }
        boolean ok = tOrgMapper.insert(org) > 0;
        log.trace("【组织机构同步】新增组织 cOrgId={}, 结果={}", org.getCOrgId(), ok);
        return ok;
    }

    public boolean batchSaveOrUpdateOrg(List<TOrg> list) {
        if (list == null || list.isEmpty()) {
            log.debug("【组织机构同步】批量落库跳过，列表为空");
            return true;
        }
        log.info("【组织机构同步】开始批量落库，共 {} 条", list.size());
        int success = 0;
        for (TOrg org : list) {
            if (saveOrUpdateOrg(org)) {
                success++;
            }
        }
        log.info("【组织机构同步】批量落库完成，成功 {} 条", success);
        return true;
    }

    private List<Map<String, Object>> loadOrgListWithFallback() {
        try {
            return tOrgMapper.selectOrgIdAndCateCode();
        } catch (Exception ex) {
            log.warn("【组织类型同步】按字段 C_ORG_CATECODE 查询失败，尝试 C_ORG_CATECDE，原因: {}", ex.getMessage());
            return tOrgMapper.selectMaps(
                    new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<TOrg>()
                            .select("C_ORG_ID", "C_ORG_CATECDE")
            );
        }
    }

    private String mapOrgType(String cateCode) {
        if ("企业法人".equals(cateCode)) {
            return LEGAL_ORG_TYPE;
        }
        return DEPT_ORG_TYPE;
    }

    private String getIgnoreCase(Map<String, Object> row, String... keys) {
        if (row == null || keys == null) {
            return null;
        }
        for (String key : keys) {
            Object direct = row.get(key);
            if (direct != null) {
                return String.valueOf(direct);
            }
            for (Map.Entry<String, Object> entry : row.entrySet()) {
                if (entry.getKey() != null && entry.getKey().equalsIgnoreCase(key)) {
                    Object value = entry.getValue();
                    return value == null ? null : String.valueOf(value);
                }
            }
        }
        return null;
    }
}
