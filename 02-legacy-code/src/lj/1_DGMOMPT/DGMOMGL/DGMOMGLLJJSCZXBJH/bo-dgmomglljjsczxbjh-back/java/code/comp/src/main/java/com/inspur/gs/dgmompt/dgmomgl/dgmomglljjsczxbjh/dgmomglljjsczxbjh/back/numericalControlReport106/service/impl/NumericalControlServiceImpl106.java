package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.sql.AssemblyReportSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity.NumericalControl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity.NumericalControlDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity.dto.NumericalControlDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.service.NumericalControlService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.sql.NumericalControlSql106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.vo.NumericalControlVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.HttpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;


/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Service
@Slf4j
public class NumericalControlServiceImpl106 implements NumericalControlService106 {
    JDBCUtils jdbcUtils = new JDBCUtils();
    @Override
    public JSONObject getNumericalControlData(NumericalControlDto dto) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数控剪切首页数据开始");
            List<NumericalControl> list = jdbcUtils.getForList(conn, NumericalControl.class, NumericalControlSql106.queryFirstPageData(NumericalControlSql106.getFirstPageDataSql, dto));
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询数控剪切首页数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数控剪切首页数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject getNumericalControlDetailData(NumericalControlDto dto) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数控剪切明细数据开始");
            List<NumericalControlDetail> list = jdbcUtils.getForList(conn, NumericalControlDetail.class, NumericalControlSql106.queryFirstPageData(NumericalControlSql106.getSecondPageDataSql, dto));

            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询数控剪切明细数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数控剪切明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject numericalControlReport(NumericalControlVo vo) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>数控剪切报工开始");
            for (NumericalControlDetail detail:vo.getData()) {
                BigDecimal compQty=jdbcUtils.getValue(conn, NumericalControlSql106.compQtySql, detail.getId());
                String status="1";
                if(vo.getBcQty().add(compQty).compareTo(vo.getYclPlNumber())==1)
                    throw new Exception("报工数量超出可下发计划量!");
                else if(vo.getBcQty().compareTo(vo.getYclPlNumber())==0)
                    status="2";

                // 更新106排料记录表
                Integer res=jdbcUtils.update(conn, NumericalControlSql106.updatePLJLSql,status, vo.getBcQty().add(compQty), detail.getId());
                if(res==0)
                    throw new Exception("更新106排料记录表失败");
                //更新派工单以及派工单明细
                Map<String, Map<String,BigDecimal>> returnDetailMap=updateDispatchAndDispatchDetailOrder(vo.getBcQty().multiply(detail.getBcQty()),conn, detail.getBId());

                //更新报工记录
                updateBG(vo.getUserIds(), conn, detail.getBId(), returnDetailMap);

                //更新在制品
                String zzpId = getZzpId(conn, detail.getBId());
                if (StringUtils.isNotEmpty(zzpId))
                    updateZZPData(conn, vo.getBcQty().multiply(detail.getBcQty()), zzpId);
                else
                    //新增在制品
                    insertZZP(vo.getBcQty().multiply(detail.getBcQty()), conn, detail.getJobNumber(),
                            detail.getPartsDrawingNumber(),
                            detail.getComponentDrawingNumber(),
                            detail.getBId(),
                            detail.getMaterial(),
                            detail.getSpecification());
            }
            JS.put("info", "数控剪切报工成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>数控剪切报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private String getZzpId(Connection conn, String bid) {
        return jdbcUtils.getValue(conn, AssemblyReportSql.selectZZPIdSql, bid);
    }

    //新增装配在制品
    private void insertZZP(BigDecimal reportQuantity,
                           Connection conn,
                           String momJobNumber,
                           String momPartDrawNo,
                           String momCompDrawNo,
                           String momBatchOrderId,
                           String material,
                           String specification) throws Exception {
        //获取车间
        String workShop = jdbcUtils.getValue(conn, UserData.getInstance().getPartWokShopIdSql(), momJobNumber, momPartDrawNo);
        Integer insertZZP = jdbcUtils.update(conn, AssemblyReportSql.insertZZP,
                UUID.randomUUID().toString(),
                UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString(),
                UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString(),
                momJobNumber,
                0,
                reportQuantity,
                "数控剪切",
                "1",
                material,
                momPartDrawNo,
                momCompDrawNo,
                specification,
                workShop,
                momBatchOrderId,
                ""
        );
        if (insertZZP == 0)
            throw new RuntimeException("新增在制品时发生了SQL异常!!!");
    }

    //更新在制品
    private void updateZZPData(Connection conn, BigDecimal reportQuantity, String id) throws Exception {
        Integer result = jdbcUtils.update(conn, AssemblyReportSql.updateZZPData, reportQuantity, UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString()
                , id);
        if (result == 0)
            throw new RuntimeException("更新备料在制品时发生了SQL异常!!!");
    }

    //报工记录
    private void updateBG(List<String> userIds, Connection conn, String momBatchOrderId,  Map<String, Map<String,BigDecimal>> returnDetailMap) throws Exception {
        for (Map.Entry<String,  Map<String,BigDecimal>> dispatchOrder : returnDetailMap.entrySet()) {
            for (Map.Entry<String,BigDecimal> detail: dispatchOrder.getValue().entrySet()) {
                //更新报工记录主表
                String mId = UUID.randomUUID().toString();
                Integer result = jdbcUtils.update(conn, NumericalControlSql106.updateBGMainSql,
                        mId,
                        dispatchOrder.getKey(),
                        detail.getKey(),
                        detail.getValue(),
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getNowTime().toString(),
                        "0",
                        UserData.getInstance().getNowTime().toString(),
                        momBatchOrderId);
                if (result == 0)
                    throw new RuntimeException("更新报工记录主表时发生了SQL异常!!!");
                for (String userId : userIds) {
                    //更新报工记录明细
                    Integer result2 = jdbcUtils.update(conn, AssemblyReportSql.updateBGDetailSql,
                            UUID.randomUUID().toString(),
                            mId,
                            detail.getValue(),
                            UserData.getInstance().getUserData(),
                            UserData.getInstance().getNowTime().toString(),
                            "0",
                            userId);
                    if (result2 == 0)
                        throw new RuntimeException("更新报工记录明细时发生了SQL异常!!!");
                }
            }

        }

    }

    //更新派工单以及派工单明细
    private  Map<String, Map<String,BigDecimal>> updateDispatchAndDispatchDetailOrder(BigDecimal reportQuantity, Connection conn, String bId) throws Exception {
        List<Process> dispatches = jdbcUtils.getForList(conn, Process.class, AssemblyReportSql.selectDispatchOrderSql+" And BATCHCOMPONENTORDERID=? and nvl(BASETOTALMANHOUR,0)>0 ", bId);
        Map<String, Map<String,BigDecimal>> returnMap = new HashMap<>();
        for (Process p: dispatches) {
            String status=getStatus(reportQuantity,p);
            if (StringUtils.isNotEmpty(status)) {
                Integer result = jdbcUtils.update(conn, AssemblyReportSql.updateDispatchOrderSql, reportQuantity,status, p.getId());
                if (result == 0)
                    throw new RuntimeException("更新派工单时发生了SQL异常!!!");
            }
            List<Process> details = jdbcUtils.getForList(conn, Process.class, AssemblyReportSql.selectDispatchDetailOrderSql, p.getId());
            BigDecimal total = reportQuantity;
            Map<String, BigDecimal> map = new HashMap<>();
            for (Process detail : details) {
                Integer result2 = 1;
                if (detail.getTeamPlanFinishQty().compareTo(total) == -1) {
                    result2 = jdbcUtils.update(conn, AssemblyReportSql.updateDispatchDetailOrderSql, detail.getTeamPlanFinishQty(),"2", detail.getId());
                    total = total.subtract(detail.getTeamPlanFinishQty());
                    map.put(detail.getId(), detail.getTeamPlanFinishQty());
                } else if (detail.getTeamPlanFinishQty().compareTo(total) == 0 || detail.getTeamPlanFinishQty().compareTo(total) == 1) {
                    result2 = jdbcUtils.update(conn, AssemblyReportSql.updateDispatchDetailOrderSql, total,
                            (detail.getTeamPlanFinishQty().compareTo(total) == 0?"2":"1"),
                            detail.getId());
                    map.put(detail.getId(), total);
                    total = new BigDecimal(0);
                }
                if (result2 == 0)
                    throw new RuntimeException("更新派工单明细的下发数量时发生了SQL异常!!!");

                if (total.compareTo(new BigDecimal(0)) == 0)
                    break;
            }
            returnMap.put(p.getId(), map);

            //更新派工单下序状态
            HttpUtil.updateNextOrderStatus(p.getId());
        }


        return returnMap;
    }

    //派工单状态
    private String getStatus(BigDecimal reportQuantity, Process dispatchOrder) {
        String status = "0";
        if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(reportQuantity).compareTo(dispatchOrder.getTeamPlanFinishQty()) == 1)
            throw new RuntimeException("报工完成数量不能大于计划数量");
        else if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(reportQuantity).compareTo(dispatchOrder.getTeamPlanFinishQty()) == -1)
            status = "1";
        else if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(reportQuantity).compareTo(dispatchOrder.getTeamPlanFinishQty()) == 0)
            status = "2";
        return status;
    }
}
