package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.StandardSystem;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.StandardSystemDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.StandardSystemFile;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.dto.StandardSystemDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.service.StandardSystemService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.sql.StandardSystemServiceSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;


/**
 * 车间标准体系实现类
 *
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class StandardSystemServiceImpl implements StandardSystemService {
    /**
     * 查询数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject queryData(StandardSystemDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据开始, 输入参数: {}", dto);
            List<StandardSystem> list = JDBCUtils.getForList(conn, StandardSystem.class, PublicDataSql.pageDataSql(StandardSystemServiceSql.getDataSql(dto), dto.getPageSize(), dto.getCurrentPage()));
            if (list != null)
                list.forEach(item -> {
                    List<StandardSystemDetail> details = JDBCUtils.getForList(conn, StandardSystemDetail.class,
                            StandardSystemServiceSql.queryDetailDataSql, item.getId());
                    item.setDetails(details == null ? new ArrayList<>() : details);
                });
            BigDecimal totality = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(StandardSystemServiceSql.getDataSql(dto)));
            JS.put("total", totality == null ? BigDecimal.ZERO : totality);
            JS.put("data", list);
            JS.put("info", "查询数据成功!");
            return JS;
        });
    }

    /**
     * 添加主表数据
     *
     * @param standardSystem
     * @return
     */
    @Override
    public JSONObject addMainData(StandardSystem standardSystem) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>新增主表数据开始, 输入参数: {}", standardSystem);
                //是否已有该标准体系
                BigDecimal count = JDBCUtils.getValue(conn, StandardSystemServiceSql.existsData(standardSystem));
                if (count!=null&&count.compareTo(new BigDecimal("0"))==1)
                    throw new RuntimeException("已存在该标准体系以及分厂名称,请勿重复添加!");
                standardSystem.setId(UUID.randomUUID().toString());
                Integer res = JDBCUtils.update(conn, StandardSystemServiceSql.addDataSql,
                        standardSystem.getId(),
                        standardSystem.getBztx(),
                        standardSystem.getFcmc(),
                        UserData.getInstance().getUserData(),
                        new UserData().getNowTime().toString());
                if (res == 0)
                    throw new RuntimeException("新增主表数据发生了SQL异常!!!");
                JS.put("info", "新增主表数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>新增主表数据结束");
            }
            return JS;
        });
    }

    /**
     * 删除主表数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject deleteMainData(StandardSystemDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除数据开始, 输入参数: {}", dto);
                if (dto == null || dto.getIds() == null || StringUtils.isEmpty(dto.getIds()))
                    throw new IllegalArgumentException("删除数据失败,请选择要删除的数据");
                String[] ids = dto.getIds().split(",");
                for (int i = 0; i < ids.length; i++) {
                    Integer res = JDBCUtils.update(conn, StandardSystemServiceSql.deleteDataSql, ids[i]);
                    JDBCUtils.update(conn, StandardSystemServiceSql.deleteDetailDataSql, ids[i]);
                    JDBCUtils.update(conn, StandardSystemServiceSql.deleteFJSql, ids[i]);
                    if (res == 0)
                        throw new RuntimeException("删除第" + i + 1 + "行数据发生了SQL异常!!!");
                }
                JS.put("info", "删除数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除数据结束");
            }
            return JS;
        });
    }

    /**
     * 更新主表数据
     *
     * @param standardSystem
     * @return
     */
    @Override
    public JSONObject updateMainData(StandardSystem standardSystem) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>修改主表数据开始, 输入参数: {}", standardSystem);
                //是否已有该标准体系
                BigDecimal count = JDBCUtils.getValue(conn, StandardSystemServiceSql.existsData(standardSystem));
                if (count!=null&&count.compareTo(new BigDecimal("0"))==1)
                    throw new RuntimeException("已存在该标准体系以及分厂名称,请勿重复添加!");
                Integer res = JDBCUtils.update(conn, StandardSystemServiceSql.updateDataSql,
                        standardSystem.getBztx(),
                        standardSystem.getFcmc(),
                        standardSystem.getId());
                if (res == 0)
                    throw new RuntimeException("修改主表数据发生了SQL异常!!!");
                JS.put("info", "修改主表数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>修改主表数据结束");
            }
            return JS;
        });
    }

    /**
     * 获取明细数据
     *
     * @param standardSystem
     * @return
     */
    @Override
    public JSONObject getDetailData(StandardSystem standardSystem) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>修改数据开始, 输入参数: {}", standardSystem);
                JSONObject data = getTXResult(modifyMessage(standardSystem), HttpUtil.cgmomxtzyhq);
                Object dataArray = data.getJSONArray("data");
                List<Map<String, Object>> details = (List<Map<String, Object>>) dataArray;
                if (details != null && details.size() > 0) {
                    //删除明细表数据
                    JDBCUtils.update(conn, StandardSystemServiceSql.deleteDetailDataSql, standardSystem.getId());
                    //删除附件表数据
                    JDBCUtils.update(conn, StandardSystemServiceSql.deleteFJSql, standardSystem.getId());
                    for (Map<String, Object> detail : details) {
                        String id = UUID.randomUUID().toString();
                        Integer res = JDBCUtils.update(conn, StandardSystemServiceSql.addDetailDataSql,
                                id,
                                standardSystem.getBztx(),
                                detail.get("Gy"),
                                detail.get("Hgxm"),
                                detail.get("Hjff"),
                                standardSystem.getId(),
                                detail.get("Qzrq"),
                                detail.get("Sqrq"),
                                detail.get("Xmdh"),
                                detail.get("Ygbh"),
                                detail.get("Zsbh"),
                                detail.get("Zsyxq"),
                                UserData.getInstance().getUserData()
                        );
                        if (res == 0)
                            throw new RuntimeException("修改主表数据发生了SQL异常!!!");
                        List<Map<String, Object>> fjs = (List<Map<String, Object>>) detail.get("Zsfj");
                        if (fjs != null && fjs.size() > 0)
                            for (Map<String, Object> fj : fjs) {
                                Integer res2 = JDBCUtils.update(conn, StandardSystemServiceSql.addFJSql,
                                        standardSystem.getBztx(),
                                        fj.get("fileName"),
                                        fj.get("fileBase64"),
                                        id
                                );
                                if (res2 == 0)
                                    throw new RuntimeException("新增附件数据发生了SQL异常!!!");
                            }
                    }
                }
                JDBCUtils.update(conn, StandardSystemServiceSql.updateDataStatusSql, standardSystem.getId());
                JS.put("data", details);
                JS.put("info", "修改成功");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>修改数据结束, 输出参数: {}", JS);
            }
            return JS;
        });
    }

    /**
     * 证书列表
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getCertificateList(StandardSystemDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取证书数据开始, 输入参数: {}", dto);
                List<StandardSystemFile> data = JDBCUtils.getForList(conn, StandardSystemFile.class, StandardSystemServiceSql.getCertificateListSql, dto.getIds());
                JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
                JS.put("info", "修改主表数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>修改主表数据结束");
            }
            return JS;
        });
    }
    /**
     * 焊工施焊业绩
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getHgShYj(StandardSystemDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取焊工施焊业绩开始, 输入参数: {}", dto);
                Map<String, Object> data = getHgShYjData();
                getTXResult(data, HttpUtil.cgmomshyjdj);
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取焊工施焊业绩结束");
            }
            return JS;
        });
    }

    /**
     * 通过标准体系、分厂名称、项目代号获取明细数据
     * @param dto
     * @return
     */
    @Override
    public JSONObject getDetailDataByBztxAndFcmcAndXmdh(StandardSystemDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>通过标准体系、分厂名称、项目代号获取数据开始, 输入参数: {}", dto);
                List<StandardSystemDetail> details = JDBCUtils.getForList(conn, StandardSystemDetail.class,
                        StandardSystemServiceSql.getDetailDataSql(dto));
                JS.put("data", details);
                return JS;
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>通过标准体系、分厂名称、项目代号获取数据结束");
            }
        });
    }

    private Map<String, Object> getHgShYjData() {

        Map<String, Object> returnData = new HashMap<>();
        List<Map<String, Object>> data = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        map.put("Hgxm", "黄帅");
        map.put("Ygbh", "09028999");
        map.put("Gyh", "S74");
        map.put("Hjff", "SAW");
        map.put("Shrq", "2025-11-21");
        map.put("Sbmc", "管屏");
        map.put("Sbbh", "113251/199N215-1-0/1#");
        Map<String, Object> map1 = new HashMap<>();
        map1.put("Hgxm", "黄帅1");
        map1.put("Ygbh", "09028999");
        map1.put("Gyh", "S74");
        map1.put("Hjff", "SAW");
        map1.put("Shrq", "2025-11-21");
        map1.put("Sbmc", "管屏1");
        map1.put("Sbbh", "113252/199N215-2-0/2#");
        data.add(map);
        data.add(map1);
        returnData.put("HgshyjData", data);
        return returnData;
    }
    private Map<String, Object> modifyMessage(StandardSystem data) {
        Map<String, Object> map = new HashMap<>();
        map.put("Bztx", data.getBztx());
        map.put("Fcmc", data.getFcmc());
        return map;
    }

    public JSONObject getTXResult(Map<String, Object> param, String operationCode) throws RuntimeException {

        long timestamp = new Date().getTime() / 1000L;
        String url = HttpUtil.ESB_ZS + "/" + operationCode;
        log.error("url:" + url + "  param:" + JSONObject.toJSONString(param));
        String str = HttpRequest
                .put(url)
                .header("Content-Type", "application/json")
                .header("X-Timestamp", String.valueOf(timestamp))
//                .header("X-ECC-Current-Tenant", "921184")
//                .header("language", "zh-CHS")
//                .header("Authorization", "Bearer 2ab16170-ec59-1463-115e-5583d1828d80")
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", operationCode)
                .body(JSONObject.toJSONString(param))
                .execute().body();
        log.error("result:" + str);
        JSONObject data = JSON.parseObject(str);
        if (str.contains("error"))
            throw new RuntimeException("请求接口报错," + data.getString("error"));

        JSONObject returnValue = JSONObject.parseObject(data.getString("returnValue"));
        String code = returnValue.getString("code");
        if (!"200".equals(code)) {
            throw new RuntimeException("请求接口报错," + returnValue.getString("message"));
        } else
            return returnValue;
    }
}
