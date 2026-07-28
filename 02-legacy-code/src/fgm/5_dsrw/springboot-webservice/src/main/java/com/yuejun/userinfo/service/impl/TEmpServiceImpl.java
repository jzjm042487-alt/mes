package com.yuejun.userinfo.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.orginfo.bean.TOrgVo;
import com.yuejun.userinfo.bean.TEmp;
import com.yuejun.userinfo.bean.TEmpVo;
import com.yuejun.userinfo.mapper.TEmpMapper;
import com.yuejun.userinfo.service.TEmpService;
import com.yuejun.userinfo.util.MdmApiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 人员信息 Service 实现（MDM 同步）
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class TEmpServiceImpl implements TEmpService {

    private static final Logger log = LoggerFactory.getLogger(TEmpServiceImpl.class);

    @Autowired
    private TEmpMapper tEmpMapper;

    @Autowired
    private MdmApiClient mdmApiClient;

    @Override
    public String syncUserInfo(Map<String, Object> params) {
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
        log.info("【人员同步】开始调用 MDM，pageNum={}, pageSize={}, bodyKeys={}", pageNum, pageSize, bodyParams.keySet());
        String response = mdmApiClient.callMdmApi(null, bodyParams, queryParams);
        log.debug("【人员同步】MDM 响应长度: {} 字符", response != null ? response.length() : 0);
        String checkResult = checkResponseResult(response);
        if (checkResult != null) {
            log.warn("【人员同步】MDM 返回校验失败: {}", checkResult);
            return checkResult;
        }
        List<TEmp> list = parseResponseData(response);
        log.info("【人员同步】解析到 {} 条人员数据", list != null ? list.size() : 0);
        if (list != null && !list.isEmpty()) {
            batchSaveOrUpdateEmp(list);
        }
        log.info("【人员同步】本页同步完成，pageNum={}", pageNum);
        return null;
    }

    /**
     * 获取人员信息
     */
    @Override
    public TEmpVo getTEmpInfo(String name, String cOrgId, Integer pageNum, Integer pageSize) {
        //构建分页对象
        Page<TEmp> page = new Page<>(pageNum,pageSize);
        //执行查询
        IPage<TEmp> resultPage = tEmpMapper.getTEmpInfo(page,name,cOrgId);
        //获取列表
        List<TEmp> records= resultPage.getRecords() ;
        //获取总数
        Long total =resultPage.getTotal();

        //封装返回对象
        TEmpVo tempVo = new TEmpVo();
        tempVo.setTotal(total);
        tempVo.setRows(records);
        return  tempVo;
    }

    /**
     * 校验 MDM 返回：成功为 result="S"、msg="ok"；失败时返回错误信息。
     * 兼容旧格式：code=200 视为成功。
     */
    private String checkResponseResult(String response) {
        if (response == null || response.isEmpty()) {
            log.warn("【人员同步】MDM 接口返回为空");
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
            log.warn("【人员同步】MDM 返回非成功，result={}, code={}, msg={}", result, code, msg);
            return msg != null ? msg : "MDM 返回失败";
        } catch (Exception e) {
            log.error("【人员同步】解析 MDM 返回失败: {}", e.getMessage(), e);
            return "解析 MDM 返回失败: " + e.getMessage();
        }
    }

    /**
     * 解析 MDM 返回数据。优先从 Parameters.Parameter 数组取（示例格式），兼容从 data 数组取。
     */
    private List<TEmp> parseResponseData(String response) {
        List<TEmp> list = new ArrayList<>();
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
                        list.add(convertToTEmp((JSONObject) item));
                    }
                }
                log.debug("【人员同步】从响应解析 {} 条记录", list.size());
            } else {
                log.debug("【人员同步】响应中未找到 Parameters.Parameter 或 data 列表");
            }
        } catch (Exception e) {
            log.error("【人员同步】解析 MDM 返回数据失败", e);
            throw new RuntimeException("解析 MDM 返回数据失败", e);
        }
        return list;
    }

    private TEmp convertToTEmp(JSONObject obj) {
        TEmp emp = new TEmp();
        emp.setCEmpId(getStringValue(obj, "cEmpId", "C_EMP_ID"));
        emp.setCEmpName(getStringValue(obj, "cEmpName", "C_EMP_NAME"));
        emp.setCOrgId(getStringValue(obj, "cOrgId", "C_ORG_ID"));
        emp.setCPersg(getStringValue(obj, "cPersg", "C_PERSG"));
        emp.setCEmpGroup(getStringValue(obj, "cEmpGroup", "C_EMP_GROUP"));
        emp.setCPersk(getStringValue(obj, "cPersk", "C_PERSK"));
        emp.setCEmpSubgroup(getStringValue(obj, "cEmpSubgroup", "C_EMP_SUBGROUP"));
        emp.setCEmpJobid(getStringValue(obj, "cEmpJobid", "C_EMP_JOBID"));
        emp.setCEmpJobfullname(getStringValue(obj, "cEmpJobfullname", "C_EMP_JOBFULLNAME"));
        emp.setCEmpCardtype(getStringValue(obj, "cEmpCardtype", "C_EMP_CARDTYPE"));
        emp.setCEmpCardeno(getStringValue(obj, "cEmpCardeno", "C_EMP_CARDENO"));
        emp.setCEmpCountry(getStringValue(obj, "cEmpCountry", "C_EMP_COUNTRY"));
        emp.setCEmpNation(getStringValue(obj, "cEmpNation", "C_EMP_NATION"));
        emp.setCEmpSex(getStringValue(obj, "cEmpSex", "C_EMP_SEX"));
        emp.setCEmpBirthday(parseDate(obj, "cEmpBirthday", "C_EMP_BIRTHDAY"));
        emp.setCEmpPoliticalstatus(getStringValue(obj, "cEmpPoliticalstatus", "C_EMP_POLITICALSTATUS"));
        emp.setCEmpWorkdate(parseDate(obj, "cEmpWorkdate", "C_EMP_WORKDATE"));
        emp.setCEmpCompanydate(parseDate(obj, "cEmpCompanydate", "C_EMP_COMPANYDATE"));
        emp.setCEmpMobilenumber(getStringValue(obj, "cEmpMobilenumber", "C_EMP_MOBILENUMBER"));
        emp.setCEmpOfficenumber(getStringValue(obj, "cEmpOfficenumber", "C_EMP_OFFICENUMBER"));
        emp.setCEmail(getStringValue(obj, "cEmail", "C_EMAIL"));
        emp.setCEmpDegree(getStringValue(obj, "cEmpDegree", "C_EMP_DEGREE"));
        emp.setCEmpEducation(getStringValue(obj, "cEmpEducation", "C_EMP_EDUCATION"));
        emp.setCEmpProskillslevel(getStringValue(obj, "cEmpProskillslevel", "C_EMP_PROSKILLSLEVEL"));
        emp.setCEmpPostseries(getStringValue(obj, "cEmpPostseries", "C_EMP_POSTSERIES"));
        emp.setCEmpPost(getStringValue(obj, "cEmpPost", "C_EMP_POST"));
        emp.setCPostseriesname(getStringValue(obj, "cPostseriesname", "C_POSTSERIESNAME"));
        emp.setCWerks(getStringValue(obj, "cWerks", "C_WERKS"));
        emp.setCWerkstxt(getStringValue(obj, "cWerkstxt", "C_WERKSTXT"));
        emp.setCreateuser(getStringValue(obj, "createuser", "CREATEUSER"));
        emp.setCreatetime(parseDate(obj, "createtime", "CREATETIME"));
        emp.setModifyuser(getStringValue(obj, "modifyuser", "MODIFYUSER"));
        emp.setModifydate(parseDate(obj, "modifydate", "MODIFYDATE"));
        return emp;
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


    public boolean saveOrUpdateEmp(TEmp emp) {
        if (emp == null) {
            return false;
        }
        TEmp exist = tEmpMapper.selectByEmpId(emp.getCEmpId());
        if (exist != null) {
            emp.setModifydate(new Date());
            boolean ok = tEmpMapper.updateById(emp) > 0;
            log.trace("【人员同步】更新人员 cEmpId={}, 结果={}", emp.getCEmpId(), ok);
            return ok;
        }
        emp.setCreatetime(new Date());
        boolean ok = tEmpMapper.insert(emp) > 0;
        log.trace("【人员同步】新增人员 cEmpId={}, 结果={}", emp.getCEmpId(), ok);
        return ok;
    }


    public boolean batchSaveOrUpdateEmp(List<TEmp> list) {
        if (list == null || list.isEmpty()) {
            log.debug("【人员同步】批量落库跳过，列表为空");
            return true;
        }
        log.info("【人员同步】开始批量落库，共 {} 条", list.size());
        int success = 0;
        for (TEmp emp : list) {
            if (saveOrUpdateEmp(emp)) {
                success++;
            }
        }
        log.info("【人员同步】批量落库完成，成功 {} 条", success);
        return true;
    }



//
//    @Override
//    public TEmp getByEmpId(String cEmpId) {
//        return tEmpMapper.selectByEmpId(cEmpId);
//    }
//
//    @Override
//    public List<TEmp> getByEmpName(String cEmpName) {
//        return tEmpMapper.selectByEmpName(cEmpName);
//    }
}
