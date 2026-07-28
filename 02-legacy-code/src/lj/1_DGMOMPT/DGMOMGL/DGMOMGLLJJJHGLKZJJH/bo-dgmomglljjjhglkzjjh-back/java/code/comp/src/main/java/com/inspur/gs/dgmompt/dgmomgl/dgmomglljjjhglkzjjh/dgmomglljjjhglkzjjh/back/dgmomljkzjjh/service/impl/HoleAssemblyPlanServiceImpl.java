package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.entity.HoleAssembly;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.entity.HoleAssemblyDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.service.HoleAssemblyPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.vo.SaveHoleAssemblyVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.vo.UserData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import jdk.nashorn.internal.scripts.JS;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2023/10/23$
 * @see
 */
public class HoleAssemblyPlanServiceImpl implements HoleAssemblyPlanService {
    JDBCUtils jdbcutils = new JDBCUtils();

    @Override
    public JSONObject selectHoleAssemblyPlanData(HoleAssembly holeAssembly) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据传输成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取零件订单数据
            String bqlStatement = getJobAndPartSql;

            //工号
            if (StringUtils.isNotEmpty(holeAssembly.getJOBNUMBER())) {
                bqlStatement = bqlStatement + " and er.JOBNUMBER like '%" + holeAssembly.getJOBNUMBER() + "%'";
            }
            //状态
            if (StringUtils.isNotEmpty(holeAssembly.getSTATUS())) {
                if (holeAssembly.getSTATUS().equals("0")) {
                    bqlStatement = bqlStatement + " and (gl.holeAssemblyStatus = '0' or gl.holeAssemblyStatus is null) ";
                } else
                    bqlStatement = bqlStatement + " and gl.holeAssemblyStatus = '" + holeAssembly.getSTATUS() + "'";
            }
            //部件图号
            if (StringUtils.isNotEmpty(holeAssembly.getPARTSDRAWINGNUMBER())) {
                bqlStatement = bqlStatement + " and er.PARTSDRAWINGNUMBER like '%" + holeAssembly.getPARTSDRAWINGNUMBER() + "%'";
            }
            //管屏图号
            if (StringUtils.isNotEmpty(holeAssembly.getCOMPONENTDRAWINGNUMBER())) {
                bqlStatement = bqlStatement + " and er.COMPONENTDRAWINGNUMBER like '%" + holeAssembly.getCOMPONENTDRAWINGNUMBER() + "%'";
            }
            //项目日期筛选
            if (StringUtils.isNotEmpty(holeAssembly.getStarttime())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANYEAR = '" + holeAssembly.getStarttime() + "'";
            }
            if (StringUtils.isNotEmpty(holeAssembly.getEndtime())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn(holeAssembly.getEndtime()) + ")";
            }
            bqlStatement = bqlStatement + " order by er.JOBNUMBER,er.PARTSDRAWINGNUMBER DESC ";
//            bqlStatement=bqlStatement+" order by MOMPLANYEAR DESC,MOMPLANMONTHLY DESC ";
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            BigDecimal totality = jdbcutils.getValue(conn, sql);//孔组件计划首页数据总数
            //分页
            String dataSql = "SELECT DISTINCT " +
                    "JOBNUMBER," +
                    "PARTSDRAWINGNUMBER," +
//                    "LEADTIME," +
                    "MOMPROJECTNAME," +
                    "MOMPROJECTPLAN," +
                    "PARTNAME, " +
                    "status  " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql = dataSql +
                    ") d " +
                    " WHERE" +
                    " ROWNUM <=  " + holeAssembly.getPageSize() * holeAssembly.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (holeAssembly.getPageSize() * (holeAssembly.getCurrentPage() - 1) + 1);
            List<HoleAssembly> list = jdbcutils.getForList(conn, HoleAssembly.class, dataSql);//获取孔组件计划首页主表数据
            if (list == null) {

            }
            for (int i = 0; i < list.size(); i++) {
                StringBuilder totalHoleAssemblySql = new StringBuilder("SELECT " +
                        " COUNT( * )  " +
                        "FROM " +
                        " ( SELECT COUNT( 1 ) FROM DGMOMPTDGMOMGLLXLLDKZJ WHERE MOMJOBNUMBER = ? AND MOMPARTDRAWINGNO = ? GROUP BY MOMHOLEASSEMBLYNO ) ");//获取孔总数
                BigDecimal totalHoleAssemblyQty = jdbcutils.getValue(conn, totalHoleAssemblySql.toString(), list.get(i).getJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());
                list.get(i).setHOLESTOTALQTY(totalHoleAssemblyQty);

                StringBuilder selectKPFSSql = new StringBuilder("select sum(qty) from DGMOMPTCOMPONENTORDER er" +
                        " WHERE " +
                        " er.JOBNUMBER=?" +
                        " and er.PARTSDRAWINGNUMBER=? " +
                        " and er.HASDELETED='0'" +
                        " and er.ljlb='孔组件'" +
                        " and er.DELIVERYSTATUS='1'");
                BigDecimal count = jdbcutils.getValue(conn, selectKPFSSql.toString(), list.get(i).getJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());
                list.get(i).setDISPATCHINGQTY(count);

                StringBuilder totalCompleteQtySql = new StringBuilder("select sum(FINISHQTY) from DGMOMPTCOMPONENTORDER er" +
                        " WHERE " +
                        " er.JOBNUMBER=?" +
                        " and er.PARTSDRAWINGNUMBER=? " +
                        " and er.HASDELETED='0'" +
                        " and er.ljlb='孔组件'" +
                        " and er.DELIVERYSTATUS='1'");//获取完成数量
                BigDecimal totalCompleteQty = jdbcutils.getValue(conn, totalCompleteQtySql.toString(), list.get(i).getJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());

                list.get(i).setCOMPLETEQTY(totalCompleteQty);
//                StringBuilder endDateSql = new StringBuilder("SELECT " +
//                        "to_char(jh.MomCompleteTime,'yyyy-MM-dd') PLANCOMPLETETIME " +
//                        "FROM " +
//                        "DGMOMPTCOMPONENTORDER er " +
//                        "LEFT JOIN DGMOMPTDGMOMGLLJKZJJH jh ON jh.MomComponentOrderId = er.id  " +
//                        "WHERE " +
//                        "TRUNC( jh.MomCompleteTime ) = ( " +
//                        "SELECT " +
//                        "max( trunc( jh.MomCompleteTime ) )  " +
//                        "FROM " +
//                        "( DGMOMPTCOMPONENTORDER er LEFT JOIN DGMOMPTDGMOMGLLJKZJJH jh ON jh.MomComponentOrderId = er.id )  " +
//                        ")");//获取计划结束时间
//                StringBuilder actualDateSql = new StringBuilder("SELECT " +
//                        "to_char(il.PLANENDDATE,'yyyy-MM-dd') REALITYCOMPLETIONTIME " +
//                        "FROM " +
//                        "DGMOMPTCOMPONENTORDER er " +
//                        "LEFT JOIN DGMOMPTDGMOMGLLJKZJJH jh ON jh.MomComponentOrderId = er.id  " +
//                        "LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il ON jh.MOMDISPATCHINGDETAILORDERID = il.id  " +
//                        "WHERE " +
//                        "TRUNC( il.PLANENDDATE ) = ( " +
//                        "SELECT " +
//                        "max( trunc( il.PLANENDDATE ) )  " +
//                        "FROM " +
//                        "( DGMOMPTCOMPONENTORDER er LEFT JOIN DGMOMPTDGMOMGLLJKZJJH jh ON jh.MomComponentOrderId = er.id LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il ON jh.MOMDISPATCHINGDETAILORDERID = il.id  )  " +
//                        ")");//获取实际完成时间
//                HoleAssembly holeAssembly1 = jdbcutils.getInstance(conn, HoleAssembly.class, endDateSql.toString());
//                HoleAssembly holeAssembly2 = jdbcutils.getInstance(conn, HoleAssembly.class, actualDateSql.toString());
                //赋默认值
//                if (holeAssembly1 != null && holeAssembly1.getPLANCOMPLETETIME() != null)
//                    list.get(i).setEndtime(holeAssembly1.getPLANCOMPLETETIME());
//                if (holeAssembly2 != null && holeAssembly2.getPLANCOMPLETETIME() != null)
//                    list.get(i).setREALITYCOMPLETIONTIME(holeAssembly1.getREALITYCOMPLETIONTIME());
                if (list.get(i).getSTATUS() == null)
                    list.get(i).setSTATUS("0");
                if (list.get(i).getDISPATCHINGQTY() == null)
                    list.get(i).setDISPATCHINGQTY(new BigDecimal("0"));
                if (list.get(i).getCOMPLETEQTY() == null)
                    list.get(i).setCOMPLETEQTY(new BigDecimal("0"));
            }
            list=list.stream().sorted(Comparator.comparing(HoleAssembly::getJOBNUMBER).thenComparing(HoleAssembly::getPARTSDRAWINGNUMBER)).collect(Collectors.toList());

            JS.put("data", list);
            JS.put("totality", totality);
            conn.commit();//jdbc提交
            return JS;
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            throw new RuntimeException("操作失败！未知原因");
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
    }

    @Override
    public JSONObject selectHoleAssemblyDetailData(HoleAssembly holeAssembly) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder detailSql = new StringBuilder("SELECT DISTINCT" +
                    " er.id, " +
                    " er.JOBNUMBER, " +
                    " er.PARTSDRAWINGNUMBER, " +
                    " er.COMPONENTDRAWINGNUMBER, " +
                    " zj.MOMHOLEASSEMBLYNO, " +
                    " jh.MomDistributionQty, " +
                    " er.qty," +
                    " il.REPORTQTY," +
                    " er.DELIVERYSTATUS, " +
                    " jh.MomDispatchingGroup, " +
                    " jh.MomPlanStartTime, " +
                    " jh.MomCompleteTime, " +
                    " er.PARTORDERPLANID " +
                    "FROM " +
                    " DGMOMPTCOMPONENTORDER er " +
                    " LEFT JOIN DGMOMPTDGMOMGLLXLLDKZJ zj ON zj.MOMJOBNUMBER = er.JOBNUMBER  " +
                    " AND zj.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER  " +
                    " AND zj.MOMTUBEPANELDRAWINGNO = er.COMPONENTDRAWINGNUMBER  " +
                    " AND zj.MOMHOLEASSEMBLYNO=er.HOLEASSEMBLY" +
                    " and zj.MOMDATASTATE='0' " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJKZJJH jh on jh.MomComponentOrderId=er.id and jh.MOMDATASTATE='0' " +
                    " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il on il.id=jh.MomDispatchingDetailOrderId AND il.HASDELETED='0' " +
                    "WHERE " +
                    " er.JOBNUMBER=?" +
                    " and er.PARTSDRAWINGNUMBER=? " +
                    " and er.HASDELETED='0'" +
                    " and er.ljlb='孔组件'" +
                    " order by MOMHOLEASSEMBLYNO ");
            String sql = "select count(*)  from (" + detailSql + ")";//总数
            BigDecimal totality = jdbcutils.getValue(conn, sql, holeAssembly.getJOBNUMBER(), holeAssembly.getPARTSDRAWINGNUMBER());//孔组件计划首页数据总数
            String dataSql = "SELECT DISTINCT " +
                    " dk.id, " +
                    " dk.JOBNUMBER, " +
                    " dk.PARTSDRAWINGNUMBER, " +
                    " dk.COMPONENTDRAWINGNUMBER, " +
                    " dk.MOMHOLEASSEMBLYNO, " +
                    " dk.MomDistributionQty DISPATCHINGQTY, " +
                    " dk.REPORTQTY COMPLETEQTY," +
                    " dk.qty, " +
                    " dk.DELIVERYSTATUS status," +
                    " dk.MomDispatchingGroup, " +
                    " to_char(dk.MomPlanStartTime,'YYYY-MM-DD') MomPlanStartTime, " +
                    " to_char(dk.MomCompleteTime,'YYYY-MM-DD') MomCompleteTime, " +
                    " dk.PARTORDERPLANID partid " +
                    " FROM ( select d.*,ROWNUM r from (" + detailSql;
            //分页
            dataSql = dataSql +
                    ") d " +
                    " WHERE" +
                    " ROWNUM <=  " + holeAssembly.getPageSize() * holeAssembly.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (holeAssembly.getPageSize() * (holeAssembly.getCurrentPage() - 1) + 1) + " order by to_number(regexp_replace( dk.MOMHOLEASSEMBLYNO, '[^0-9]' )) ASC ";
            List<HoleAssemblyDetail> details = jdbcutils.getForList(conn, HoleAssemblyDetail.class, dataSql, holeAssembly.getJOBNUMBER(), holeAssembly.getPARTSDRAWINGNUMBER());
            if (details != null) {
                for (int i = 0; i < details.size(); i++) {
                    HoleAssemblyDetail bgData = jdbcutils.getInstance(conn, HoleAssemblyDetail.class, getBGDataSql, details.get(i).getID());
                    if (bgData != null) {
                        details.get(i).setMOMDISPATCHINGGROUPNAME(StringUtils.isNotEmpty(bgData.getMOMDISPATCHINGGROUPNAME()) ? bgData.getMOMDISPATCHINGGROUPNAME() : "");
                        details.get(i).setREPORTINGTIME(StringUtils.isNotEmpty(bgData.getREPORTINGTIME()) ? bgData.getREPORTINGTIME() : "");
                        details.get(i).setREPORTINGWORKERS(StringUtils.isNotEmpty(bgData.getREPORTINGWORKERS()) ? bgData.getREPORTINGWORKERS() : "");
                    }
                    List<HoleAssemblyDetail> wgData = jdbcutils.getForList(conn, HoleAssemblyDetail.class, getWGDataSql,
                            details.get(i).getJOBNUMBER(),
                            details.get(i).getPARTSDRAWINGNUMBER(),
                            details.get(i).getCOMPONENTDRAWINGNUMBER(),
                            details.get(i).getMOMHOLEASSEMBLYNO());

                    //计算焊缝米数
                    for (int j = 0; j < wgData.size(); j++) {
                        String strNo = wgData.get(j).getCOMPONENTDRAWINGNUMBER().split("-")[wgData.get(j).getCOMPONENTDRAWINGNUMBER().split("-").length - 1]
                                .replaceAll("[^0-9]", "");
                        wgData.get(j).setSerNo(Integer.parseInt(strNo));
                    }
                    List<HoleAssemblyDetail> wgDataNew = wgData.stream().sorted(Comparator.comparing(HoleAssemblyDetail::getSerNo)).collect(Collectors.toList());
                    BigDecimal head = new BigDecimal("0");
                    BigDecimal tail = new BigDecimal("0");
                    for (int j = 0; j < wgDataNew.size(); j++) {
                        BigDecimal add = wgDataNew.get(j).getMOMSTRAIGHTLENGTH1()
                                .add(wgDataNew.get(j).getMOMSTRAIGHTLENGTH2())
                                .add(wgDataNew.get(j).getMOMSTRAIGHTLENGTH3())
                                .add(wgDataNew.get(j).getMOMSTRAIGHTLENGTH4());
                        if (j == 0 || j == wgDataNew.size() - 1) {
                            head = head.add(add);
                        } else
                            tail = tail.add(add);
                    }
                    head = head.multiply(new BigDecimal("2"));
                    tail = tail.multiply(new BigDecimal("4"));
                    details.get(i).setWeldSeamMeter(head.add(tail));
                    details.get(i).setReinforceMeter((head.add(tail)).divide(new BigDecimal("2"), 2, RoundingMode.HALF_UP));
                }
            }
            details = details.stream()
                    .map(object -> {//完成数量赋值
                        HoleAssemblyDetail detail = new HoleAssemblyDetail();
                        BeanUtils.copyProperties(object, detail);
                        if (detail.getCOMPLETEQTY() == null)
                            detail.setCOMPLETEQTY(new BigDecimal("0"));
                        return detail;
                    }).map(object -> {//派发数量赋值
                        HoleAssemblyDetail detail = new HoleAssemblyDetail();
                        BeanUtils.copyProperties(object, detail);
                        if (detail.getDISPATCHINGQTY() == null)
                            detail.setDISPATCHINGQTY(new BigDecimal("0"));
                        return detail;
                    }).map(object -> {//状态赋值
                        HoleAssemblyDetail detail = new HoleAssemblyDetail();
                        BeanUtils.copyProperties(object, detail);
//                        if(detail.getQTY().compareTo(detail.getDISPATCHINGQTY())==0)
//                            detail.setStatus("1");
//                        else if(detail.getDISPATCHINGQTY().compareTo(new BigDecimal("0"))==0)
//                            detail.setStatus("0");
                        return detail;
                    }).map(object -> {//出产日期赋值
                        HoleAssemblyDetail detail = new HoleAssemblyDetail();
                        BeanUtils.copyProperties(object, detail);
                        detail.setLEADTIME(holeAssembly.getLEADTIME());
                        return detail;
                    })
                    .collect(Collectors.toList());
            JS.put("data", details);
            JS.put("totality", totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject QueryHoleAssemblyDetailData(HoleAssemblyDetail detail) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder detailSql = new StringBuilder("SELECT  " +
                    "  zj.MOMCOMPONENTDRAWINGNO COMPONENTDRAWINGNUMBER,  " +
                    "  zj.MOMBENDDRAWINGNO,  " +
                    "  zj.MOMREQUIREDNUMBER ,  " +
                    "  zj.MOMREQUIREDLENGTH,  " +
                    "  wg.MOMBENDINGRADIUS BENDINGRADIUS,  " +
                    "  wg.MOMELBOWHEADNUMBER ANGLEHEADQTY  " +
                    "FROM  " +
                    "  DGMOMPTDGMOMGLLXLLDKZJ zj  " +
                    "  LEFT JOIN DGMOMPTDGMOMGLLXLLDWG wg ON wg.MOMBENDDRAWINGNO = zj.MOMBENDDRAWINGNO   " +
                    "  AND zj.MOMCOMPONENTDRAWINGNO = wg.MOMCOMPONENTDRAWINGNO  " +
                    "  and wg.MOMJOBNUMBER=zj.MOMJOBNUMBER" +
                    "  and wg.MOMHOLEASSEMBLYNO=zj.MOMHOLEASSEMBLYNO " +
                    "  AND wg.MOMDATASTATE='0'  " +
                    "WHERE  " +
                    "  zj.MOMDATASTATE = '0'   " +
                    "  and zj.MOMJOBNUMBER=?" +
                    "  AND zj.MOMPARTDRAWINGNO = ?" +
                    "  and zj.MOMTUBEPANELDRAWINGNO= ?" +
                    "  and zj.MOMHOLEASSEMBLYNO=?"
            );
            List<HoleAssemblyDetail> list = jdbcutils.getForList(conn, HoleAssemblyDetail.class, detailSql.toString(),
                    detail.getJOBNUMBER(),
                    detail.getPARTSDRAWINGNUMBER(),
                    detail.getCOMPONENTDRAWINGNUMBER(),
                    detail.getMOMHOLEASSEMBLYNO());

            JS.put("data", list);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject saveHoleAssemblyPlanData(SaveHoleAssemblyVo saveVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            for (HoleAssemblyDetail detail : saveVo.getHoleAssemblyDetails()) {
                String disOrderSql = "SELECT " +
                        " dis.id DISPATCHINGORDERID " +
                        " FROM " +
                        " DGMOMPTCOMPONENTORDER er " +
                        " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID=er.id " +
                        " left join DGMOMPTDISPATCHORDER dis on dis.BATCHCOMPONENTORDERID=bat.id" +
                        " WHERE" +
                        " er.id='" + detail.getID() + "'" +
                        " and dis.planstatus!='2'";
                List<HoleAssemblyDetail> planDetails = jdbcutils.getForList(conn, HoleAssemblyDetail.class, disOrderSql);
                if (planDetails == null || planDetails.size() == 0) {
                    throw new RuntimeException("未找到派工单数据!");
                }
                String status = "0";
                //修改派工单数据状态
                StringBuilder updatePGDDSql = new StringBuilder("update  DGMOMPTDISPATCHORDER " +
                        "set planstatus='2' where id='" + planDetails.get(0).getDISPATCHINGORDERID() + "'");
                Integer result3 = jdbcutils.update(conn, updatePGDDSql.toString());
                //修改零件订单数据状态
                if (detail.getQTY().compareTo(detail.getDISPATCHINGQTY()) == 0)
                    status = "1";
                StringBuilder updateLJDDSql = new StringBuilder("update  DGMOMPTCOMPONENTORDER " +
                        "set DELIVERYSTATUS='" + status + "' where id='" + detail.getID() + "'");
                Integer result2 = jdbcutils.update(conn, updateLJDDSql.toString());
                if (result2 == 0 || result3 == 0) {
                    throw new RuntimeException("修改零件订单状态数据失败！");
                }
                for (HoleAssemblyDetail planDetail : planDetails) {
                    String id = UUID.randomUUID().toString();
                    //新增派工单明细
                    StringBuilder insertPGMXSql = new StringBuilder("INSERT INTO DGMOMPTDISPATCHORDERDETAIL " +
                            "( id, " +
                            "DISPATCHNUMBER, " +
                            "DISPATCHORDERID," +
                            "HASDELETED, " +
                            "TEAMID, " +
                            "MOMCREATEEDIT_CREATEDBY," +
                            "MOMCREATEEDIT_CREATEDON," +
                            "MOMCREATEEDIT_LASTCHANGEDBY," +
                            "MOMCREATEEDIT_LASTCHANGEDON," +
                            "VERSION," +
                            "REPORTQTY ) " +
                            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?) ");
                    Integer result1 = jdbcutils.update(conn, insertPGMXSql.toString(),
                            id,
                            detail.getDISPATCHINGQTY(),
                            planDetail.getDISPATCHINGORDERID(),
                            "0",
                            detail.getDISPATCHINGQTY(),
                            new UserData().getUserData(),
                            new UserData().getUserData(),
                            0);
                    //新增孔组件执行表数据
                    StringBuilder insertWGZXSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJKZJJH " +
                            "( id, " +
                            "MomComponentOrderId, " +
                            "MomDemandQty," +
                            "MomHoleAssemblyNo," +
                            "MomDistributionQty, " +
                            "MomCompleteQty," +
                            "MomDispatchingDetailOrderId, " +
                            "MomDispatchingGroup," +
                            "MomPlanStartTime, " +
                            "MomCompleteTime," +
                            "MomLeadTime," +
                            "MOMCREATEEDIT_CREATEDBY," +
                            "MOMCREATEEDIT_CREATEDON," +
                            "MOMCREATEEDIT_LASTCHANGEDBY," +
                            "MOMCREATEEDIT_LASTCHANGEDON," +
                            " momdatastate," +
                            "MomdSeamMeters," +
                            "MOMREINFORCEMETERS) " +
                            "VALUES(?,?,?,?,?,?,?,?,TO_TIMESTAMP('" + detail.getMOMPLANSTARTTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + detail.getMOMCOMPLETETIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?) ");
                    Integer result = jdbcutils.update(conn, insertWGZXSql.toString(),
                            UUID.randomUUID().toString(),
                            detail.getID(),
                            detail.getINVENTORYQTY(),
                            detail.getMOMHOLEASSEMBLYNO(),
                            detail.getDISPATCHINGQTY(),
                            detail.getCOMPLETEQTY(),
                            id,
                            detail.getMOMDISPATCHINGGROUP(),
                            detail.getLEADTIME(),
                            new UserData().getUserData(),
                            new UserData().getUserData(),
                            "0",
                            detail.getWeldSeamMeter(),
                            detail.getReinforceMeter());
                    if (result == 0 || result1 == 0) {
                        throw new RuntimeException("新增孔组件数据失败");
                    }
                }

            }
            StringBuilder selectStatusSql = new StringBuilder("SELECT DISTINCT " +
                    " er.DELIVERYSTATUS status" +
                    " FROM" +
                    " DGMOMPTCOMPONENTORDER er" +
                    " WHERE" +
                    " er.HASDELETED='0'" +
                    "  AND er.COMPONENTTYPE='3'" +
                    " and JOBNUMBER=? and PARTSDRAWINGNUMBER=? ");
            List<HoleAssembly> holeAssemblies = jdbcutils.getForList(conn, HoleAssembly.class, selectStatusSql.toString(), saveVo.getHoleAssemblyDetails().get(0).getJOBNUMBER(), saveVo.getHoleAssemblyDetails().get(0).getPARTSDRAWINGNUMBER());
            holeAssemblies = holeAssemblies.stream().filter(distinctByKey(t -> t.getSTATUS())).collect(Collectors.toList());
            String status;
            if (holeAssemblies.size() == 1 && holeAssemblies.get(0).getSTATUS().equals("1")) {
                status = "2";
            } else if (holeAssemblies.size() >= 2) {
                status = "1";
            } else
                status = "0";
            StringBuilder updateStatusSql = new StringBuilder("update  DGMOMPTDGMOMGLCLFSCGL " +
                    "set holeAssemblyStatus='" + status + "',MOMCREATEEDIT_LASTCHANGEDBY='" + new UserData().getUserData() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + saveVo.getHoleAssemblyDetails().get(0).getPARTID() + "'");
            Integer result3 = jdbcutils.update(conn, updateStatusSql.toString());
            if (result3 == 0) {
                throw new RuntimeException("新增数据失败！");
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    public static final String getJobAndPartSql = "SELECT DISTINCT " +
            "er.JOBNUMBER ," +
            "er.PARTSDRAWINGNUMBER," +
            "gl.holeAssemblyStatus  Status," +
            "gl.MOMPROJECTNAME," +
            "gl.MOMPROJECTPLAN," +
            "gl.MOMPARTSDRAWINGNAME PARTNAME " +
            " FROM" +
            " DGMOMPTDGMOMGLCLFSCGL gl" +
            " left join DGMOMPTCOMPONENTORDER er on gl.id=er.PARTORDERPLANID" +
            " WHERE" +
            " er.HASDELETED='0'" +
            " AND er.COMPONENTTYPE='3'" +
            " and er.ljlb='孔组件'" +
            " and gl.HASDELETED='0'";
    public static final String getBGDataSql = " SELECT " +
            " * from ( " +
            " SELECT  " +
            "  bz.MOMTEAMNAME MomDispatchingGroupName, " +
            "  bg.MOMCREATEEDIT_CREATEDBY REPORTINGWORKERS, " +
            "  to_char(bg.MOMENDTIME,'YYYY-MM-DD HH24:MI:SS' ) REPORTINGTIME  " +
            " FROM  DGMOMPTDGMOMGLLJKZJJH jh" +
            "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.id = jh.MomDispatchingGroup " +
            "  LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.MOMDISPATCHORDERDETAIL = jh.MOMDISPATCHINGDETAILORDERID  " +
            " WHERE " +
            "  jh.MomComponentOrderId=? " +
            "  and jh.momdatastate='0'" +
            "  and bz.momdatastate='0'" +
            "  and bg.momdatastate='0'" +
            "  ORDER BY " +
            "   bg.MOMENDTIME " +
            "   ) WHERE ROWNUM=1";
    private static final String getWGDataSql = "select " +
            "wg.MOMCOMPONENTDRAWINGNO COMPONENTDRAWINGNUMBER," +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH1,0)) MOMSTRAIGHTLENGTH1,  " +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH2,0)) MOMSTRAIGHTLENGTH2,  " +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH3,0)) MOMSTRAIGHTLENGTH3,  " +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH4,0)) MOMSTRAIGHTLENGTH4  " +
            " from DGMOMPTDGMOMGLLXLLDWG wg " +
            "where wg.MOMJOBNUMBER = ?" +
            "and wg.MOMPARTDRAWINGNO = ?" +
            "and wg.MOMTUBEPANELDRAWINGNO = ?" +
            "and nvl(wg.MOMHOLEASSEMBLYNO,wg.MOMTUBENUMBER) = ?" +
            "and wg.MOMDATASTATE = '0'";
}
