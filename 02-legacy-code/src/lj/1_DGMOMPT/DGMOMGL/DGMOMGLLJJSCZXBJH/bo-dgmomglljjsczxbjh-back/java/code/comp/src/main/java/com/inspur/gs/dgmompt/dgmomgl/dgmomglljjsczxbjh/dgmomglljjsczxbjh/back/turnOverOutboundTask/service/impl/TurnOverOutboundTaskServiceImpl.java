package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity.MaterialsData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity.TransferAcrossTasks;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity.TurnOverTask;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity.TurnOverTaskDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.service.TurnOverOutboundTaskService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.sql.TurnOverTaskSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.vo.MaterialsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.vo.TurnOverTaskQueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@Slf4j
@Service
public class TurnOverOutboundTaskServiceImpl implements TurnOverOutboundTaskService {
    JDBCUtils jdbcUtils = new JDBCUtils();

    /**
     * 查询转跨出库数据
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject selectData(TurnOverTaskQueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询转跨出库数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询转跨出库数据开始");
            List<TurnOverTask> data = jdbcUtils.getForList(conn, TurnOverTask.class, PublicDataSql.pageDataSql(PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryMaimDataSql, vo) + " order by MOMCREATEEDIT_CREATEDON desc ", vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryMaimDataSql, vo)));
            if (data != null)
                for (int i = 0; i < data.size(); i++) {
                    List<TurnOverTaskDetail> list = jdbcUtils.getForList(conn, TurnOverTaskDetail.class, TurnOverTaskSql.queryDetailDataSql, data.get(i).getID());
                    data.get(i).setDetails(list);
                    data.get(i).setMOMTYPE("0".equals(data.get(i).getMOMTYPE()) ? "转跨" : "出库");
                }
            JS.put("data", data);
            JS.put("total", total);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询转跨出库数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 查询料单数据
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject selectMaterialsData(MaterialsVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询料单数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询料单数据开始");
            List<MaterialsData> data;
            BigDecimal total;
            //备料
            if ("0".equals(vo.getStatus())) {
                data = jdbcUtils.getForList(conn, MaterialsData.class, PublicDataSql.pageDataSql(PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryBLDataSql, vo), vo.getPageSize(), vo.getCurrentPage()));
                total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryBLDataSql, vo)));

            } else if ("1".equals(vo.getStatus())) {//弯管
                data = jdbcUtils.getForList(conn, MaterialsData.class, PublicDataSql.pageDataSql(PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryWGDataSql, vo), vo.getPageSize(), vo.getCurrentPage()));
                total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryWGDataSql, vo)));
            } else {
                vo.setMOMCONVERSIONSEQ1("");
                String sql = TurnOverTaskSql.queryJCDataSql + " and MOMCONVERQTY > MOMHASCONVERQTY ";
                sql = PublicQueryUtils.conditionalQuerySqlNew(sql, vo);
                sql = sql.replace("MOMMERGEDLENGTH='" + vo.getMomlength() + "' or ", "");
                data = jdbcUtils.getForList(conn, MaterialsData.class, PublicDataSql.pageDataSql(sql, vo.getPageSize(), vo.getCurrentPage()));
                total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(sql));
                if (ObjectUtil.isNotEmpty(data))
                    data = data.stream().map(obj -> {
                        obj.setMOMPROCESS("接长");
                        return obj;
                    }).collect(Collectors.toList());
            }
            if (data != null) {
                for (int i = 0; i < data.size(); i++) {
                    String form = "";
                    if ("1".equals(vo.getStatus()) || "0".equals(vo.getStatus())) {
                        List<MaterialsData> forms = jdbcUtils.getForList(conn, MaterialsData.class, TurnOverTaskSql.getJCForm,
                                data.get(i).getMOMJOBNUMBER(),
                                data.get(i).getMOMPARTDRAWNO(),
                                data.get(i).getMOMCOMPDRAWNO(),
                                data.get(i).getMOMLENGTH());
                        form = forms.stream().map(MaterialsData::getMOMFORM).collect(Collectors.joining(","));
                    } else if ("2".equals(vo.getStatus()))
                        form = jdbcUtils.getValue(conn, TurnOverTaskSql.getJCFormById, data.get(i).getID());
                    data.get(i).setMOMFORM(form);
                }
                if (ObjectUtil.isNotEmpty(data))
                    data = data.stream().map(obj -> {
                        MaterialsData detail = new MaterialsData();
                        BeanUtils.copyProperties(obj, detail);
                        detail.setMOMUNCONVERQTY(detail.getMOMCONVERQTY().subtract(detail.getMOMHASCONVERQTY()));
                        return detail;
                    }).sorted(Comparator.comparing(MaterialsData::getMOMJOBNUMBER).thenComparing(MaterialsData::getMOMCOMPDRAWNO).thenComparing(MaterialsData::getMOMLENGTH))
                            .collect(Collectors.toList());
            }
            JS.put("data", data);
            JS.put("total", total);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询料单数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 查询料单计划数以及完成数
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject queryMaterialsData(MaterialsVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询料单计划数以及完成数成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询料单计划数以及完成数开始");
            vo.setMomlength("");
            vo.setMOMCONVERSIONSEQ1("");
            //备料
            List<MaterialsData> dataB = jdbcUtils.getForList(conn, MaterialsData.class, PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryBLDataSql, vo));
            //弯管
            List<MaterialsData> dataW = jdbcUtils.getForList(conn, MaterialsData.class, PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryWGDataSql, vo));
            //接长
            List<MaterialsData> dataJ = jdbcUtils.getForList(conn, MaterialsData.class, PublicQueryUtils.conditionalQuerySqlNew(TurnOverTaskSql.queryJCDataSql, vo));

            Map<String, Object> map = new HashMap<>();
            if (ObjectUtil.isNotEmpty(dataB))
                map.put("dataB", dataB.stream().map(t -> t.getMOMHASCONVERQTY()).reduce(new BigDecimal("0"), BigDecimal::add) + "/" + dataB.stream().map(t -> t.getMOMCONVERQTY()).reduce(new BigDecimal("0"), BigDecimal::add));
            if (ObjectUtil.isNotEmpty(dataW))
                map.put("dataW", dataW.stream().map(t -> t.getMOMHASCONVERQTY()).reduce(new BigDecimal("0"), BigDecimal::add) + "/" + dataW.stream().map(t -> t.getMOMCONVERQTY()).reduce(new BigDecimal("0"), BigDecimal::add));
            if (ObjectUtil.isNotEmpty(dataJ))
                map.put("dataJ", dataJ.stream().map(t -> t.getMOMHASCONVERQTY()).reduce(new BigDecimal("0"), BigDecimal::add) + "/" + dataJ.stream().map(t -> t.getMOMCONVERQTY()).reduce(new BigDecimal("0"), BigDecimal::add));

            JS.put("data", map);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询料单计划数以及完成数结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 保存数据
     *
     * @param vo
     * @return
     */
    @Override
    public synchronized JSONObject saveData(MaterialsVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据开始");
            if (vo.getMaterialsData() == null)
                throw new RuntimeException("保存数据为空,请检查数据!");
            PreparedStatement ps = null;
            ps = conn.prepareStatement(TurnOverTaskSql.insertZBData);
            PreparedStatement ps1 = null;
            ps1 = conn.prepareStatement(TurnOverTaskSql.insertMXData);
            WorkShop workShop = jdbcUtils.getInstance(conn, WorkShop.class, new UserData().getPartWokShopIdSql(),
                    vo.getMaterialsData().get(0).getMOMJOBNUMBER(),
                    vo.getMaterialsData().get(0).getMOMPARTDRAWNO());
            Map<String, List<MaterialsData>> map = vo.getMaterialsData().stream()
                    .collect(Collectors.groupingBy(t -> t.getMOMJOBNUMBER() + "~" + t.getMOMPARTDRAWNO() + "~" + t.getMOMMATERIAL() + "~" + t.getMOMSPECIFICATIONS() + "~" + t.getMOMCONVERSIONSEQ1() + "~"));

            for (Map.Entry<String, List<MaterialsData>> entry : map.entrySet()) {
                String pId = UUID.randomUUID().toString();
                String[] key = entry.getKey().split("~");
                ps.setObject(1, pId);
                ps.setObject(2, new UserData().getUserData());
                ps.setObject(3, new UserData().getNowTime().toString());
                ps.setObject(4, new UserData().getUserData());
                ps.setObject(5, new UserData().getNowTime().toString());
                ps.setObject(6, key[0]);
                ps.setObject(7, key[2]);
                ps.setObject(8, key[1]);
                ps.setObject(9, key[4]);
                ps.setObject(10, key[3]);
                ps.setObject(11, "0");
                ps.setObject(12, new UserData().getNowTime().toString());
                ps.setObject(13, workShop != null ? workShop.getMOMWORKSHOPLD() : "");
                ps.setObject(14, null);
                ps.setObject(15, 1);
                ps.setObject(16, null);
                ps.setObject(17, null);
                ps.addBatch();
                for (MaterialsData detail : entry.getValue()) {
                    ps1.setObject(1, UUID.randomUUID().toString());
                    ps1.setObject(2, detail.getQTY());
                    ps1.setObject(3, detail.getMOMFORM());
                    ps1.setObject(4, detail.getMOMLEFTCHAMFER());
                    ps1.setObject(5, detail.getMOMLENGTH());
                    ps1.setObject(6, detail.getMOMRIGHTCHAMFER());
                    ps1.setObject(7, detail.getMOMSTOCKQTY());
                    ps1.setObject(8, pId);
                    ps1.setObject(9, null);
                    ps1.setObject(10, detail.getMOMSTATUS());
                    ps1.setObject(11, detail.getMaterialname());
                    ps1.setObject(12, detail.getQlc());
                    ps1.setObject(13, detail.getMdc());
                    ps1.addBatch();
                }
//                if (StringUtils.isNotEmpty(vo.getStatus()))
//                    for (MaterialsData detail : entry.getValue()) {
//                        Map<String, String> paramMap = new HashMap<>();
//                        paramMap.put("id", detail.getID());
//                        BigDecimal unCoverQty = jdbcUtils.getValue(conn, SqlUtils.getSaveSql(TurnOverTaskSql.getUnCoverQtySql, paramMap));
//                        if (unCoverQty.compareTo(detail.getQTY()) == -1)
//                            throw new RuntimeException("提交数据中有需求量大于待转数的数据!" );
//
////                        Integer res = jdbcUtils.update(conn, TurnOverTaskSql.updateBLDataSql, detail.getQTY(), detail.getID());
////                        Integer res1 = jdbcUtils.update(conn, TurnOverTaskSql.updateWGDataSql, detail.getQTY(), detail.getID());
////                        if (res == 0 && res1 == 0)
////                            throw new RuntimeException("更新落料单失败!" );
//                    }
            }
            ps.executeBatch();
            ps1.executeBatch();

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryJobNumberOrPartDrawNo(TurnOverTaskQueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            List<TurnOverTaskQueryVo> list = jdbcUtils.getForList(jdbcUtils.getConnection(), TurnOverTaskQueryVo.class, TurnOverTaskSql.queryJobNumberOrPartNo(vo));
            JS.put("data", list);
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryJk(MaterialsVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "下发集控成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            Map<String, Object> returnMaps = new HashMap<>();
            for (int i = 0; i < vo.getMaterialsData().size(); i++) {
                Map<String, Object> map = new HashMap<>();
                map.put("WorkCenterID", "LK01");
                map.put("TaskID", UUID.randomUUID().toString());
                map.put("SourceWarehouseID", vo.getMaterialsData().get(i).getQlc());
                map.put("DestWarehouseID", vo.getMaterialsData().get(i).getMdc());
//              map.put("RackID", "9bb68f95-d478-42ed-ba77-f053cb41242d");
                map.put("RackID", "");
                map.put("materialname", vo.getMaterialsData().get(i).getMaterialname());
                map.put("part_no", vo.getMaterialsData().get(i).getMOMJOBNUMBER());
                map.put("part_drawing_no", vo.getMaterialsData().get(i).getMOMPARTDRAWNO());
                map.put("component_no", "");
                map.put("material_quality", vo.getMaterialsData().get(i).getMOMMATERIAL());
                map.put("outside_diameter", vo.getMaterialsData().get(i).getMOMSPECIFICATIONS().split("×")[0].replace("φ", ""));
                map.put("wall_thickness", vo.getMaterialsData().get(i).getMOMSPECIFICATIONS().split("×")[1]);
                map.put("material_length", vo.getMaterialsData().get(i).getMOMLENGTH());
                map.put("material_reallength", vo.getMaterialsData().get(i).getMOMMERGEDLENGTH());
                map.put("material_number", vo.getMaterialsData().get(i).getQTY());
                map.put("broove_1", StringUtils.isEmpty(vo.getMaterialsData().get(i).getMOMLEFTCHAMFER()) ? 0 : 1);
                map.put("broove_2", StringUtils.isEmpty(vo.getMaterialsData().get(i).getMOMRIGHTCHAMFER()) ? 0 : 1);
                map.put("splicing", vo.getMaterialsData().get(i).getMOMFORM());
                map.put("priority", 2);
                map.put("pipe_property", vo.getMaterialsData().get(i).getPipeProperty());
//                JSONObject data=new JSONObject();
                JSONObject data = queryJk(map);
                Map<String, Object> maps = new HashMap<>();
                maps.put("status", data.getInteger("code") == 100 ? 0 : 1);
                maps.put("json", data);
                returnMaps.put(vo.getMaterialsData().get(i).getID(), maps);
                if (data.getInteger("code") == 100)
                    for (int j = 0; j < vo.getMaterialsData().get(i).getIdArr().size(); j++) {

                        Integer res = jdbcUtils.update(conn, TurnOverTaskSql.updateBLDataSql, vo.getMaterialsData().get(i).getQtys().get(j), new UserData().getUserData() + "" + new UserData().getNowTime() + " " + data, vo.getMaterialsData().get(i).getIdArr().get(j));

                        Integer res1 = jdbcUtils.update(conn, TurnOverTaskSql.updateWGDataSql, vo.getMaterialsData().get(i).getQtys().get(j), new UserData().getUserData() + "" + new UserData().getNowTime() + " " + data, vo.getMaterialsData().get(i).getIdArr().get(j));

                        Integer res2 = jdbcUtils.update(conn, TurnOverTaskSql.updateJCDataSql, vo.getMaterialsData().get(i).getQtys().get(j), new UserData().getUserData() + "" + new UserData().getNowTime() + " " + data, vo.getMaterialsData().get(i).getIdArr().get(j));
                        if (res == 0 && res1 == 0 && res2 == 0) {
                            if (res2 == 0)
                                throw new RuntimeException("更新拼法主表失败!");
                            throw new RuntimeException("更新落料单失败!");
                        }
                    }
            }
            JS.put("data", returnMaps);
            conn.commit();

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>下发集控结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private JSONObject queryJk(Map<String, Object> map) throws RuntimeException {
        long timestamp = new Date().getTime() / 1000L;
        String url = HttpUtil.ESB_ZS + "/" + HttpUtil.PostTranshippedOrder;

        Map<String, Object> maps = new HashMap<>();

        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.PostTranshippedOrder)
                .body(JSON.toJSONString(map), "application/json")
                .execute();
        if (res.getStatus() != HttpStatus.HTTP_OK)
            throw new RuntimeException("集控系统返回数据状态异常!");
        JSONObject data = JSON.parseObject(res.body());
        return data;
    }

    @Override
    public JSONObject queryZKData(String status, String taskId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询转跨任务数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询转跨任务数据开始");
            StringBuilder sql = new StringBuilder(TurnOverTaskSql.queryZKDataSql);
            if (StringUtils.isNotEmpty(taskId))
                sql.append("and taskid='" + taskId + "' ");
            if (StringUtils.isNotEmpty(status))
                sql.append("and stops='" + status + "' AND MOMSTATE='0' and jcid is null ");
            sql.append(" order by  MOMCREATEEDIT_CREATEDON DESC");
            List<TransferAcrossTasks> list = jdbcUtils.getForList(conn, TransferAcrossTasks.class, sql.toString());
//            if(list==null||list.size()==0)
//                throw new RuntimeException("未查询到转跨任务数据!");
//            Map<String,List<TransferAcrossTasks>> returnMap=new HashMap<>();
//            returnMap=list.stream().collect(Collectors.groupingBy(t->t.getStops()));
            JS.put("data", list == null || list.size() == 0 ? new ArrayList<>() : list);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询转跨任务数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject updateStatus(String id, String status) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            JS.put("info", "更改转跨任务数据状态成功!");
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>更改转跨任务数据状态开始");
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String date = format.format(new Date());
                Map<String, Object> map = new HashMap<>();
                map.put("TaskID", id);
                map.put("TaskStateChangedDT", date);
                String updateField = "";
                if ("0".equals(status)) {
                    map.put("State", 2);
                    updateField = "momarrivalstatus";
                } else {
                    map.put("State", 9);
                    updateField = "momstate";
                }
                String code = getJkResult(map);
                if ("100".equals(code))
                    jdbcUtils.update(conn, "update DGMOMPTDGMOMGLHQYCKZKRW set " + updateField + "=1,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + date + "','YYYY-MM-DD HH24:MI:SS.FF') where taskid=?", id);
            } catch (Exception e) {
                log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>更改转跨任务数据状态结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject updateTime(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "更新转跨任务打印时间成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = format.format(new Date());
            jdbcUtils.update(conn, "update DGMOMPTDGMOMGLHQYCKZKRW set printtime=TO_TIMESTAMP('" + date + "','YYYY-MM-DD HH24:MI:SS.FF') where id=?", id);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>更新转跨任务打印时间结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject printLog() {
        JSONObject JS = new JSONObject();
        JS.put("info", "转跨任务打印查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            List<TransferAcrossTasks> list = jdbcUtils.getForList(conn, TransferAcrossTasks.class, TurnOverTaskSql.queryPrintDataSql);
            JS.put("data", list);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>转跨任务打印查询结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryMomPhotoelectricSignal(String stauts) {
        JSONObject JS = new JSONObject();
        JS.put("info", "转跨任务打印查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            List<TransferAcrossTasks> list = jdbcUtils.getForList(conn, TransferAcrossTasks.class, TurnOverTaskSql.queryMomPhotoelectricSignalSql, stauts);
            JS.put("data", list);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>转跨任务打印查询结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 集控接口
     *
     * @param maps
     * @return
     */
    public String getJkResult(Map<String, Object> maps) throws RuntimeException {

        long timestamp = new Date().getTime() / 1000L;
        String url = HttpUtil.ESB_ZS + "/" + HttpUtil.PostTransferStateOrder;

        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.PostTransferStateOrder)
                .body(JSON.toJSONString(maps), "application/json")
                .execute();
        if (res.getStatus() != HttpStatus.HTTP_OK)
            throw new RuntimeException("集控系统返回数据状态异常!");
        JSONObject data = JSON.parseObject(res.body());
        String code = data.getString("code");
        if (!"100".equals(code)) {
            throw new RuntimeException("请求集控报错:" + data.get("mesg"));
        }
        return code;
    }

}
