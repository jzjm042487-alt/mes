package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.TeamPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql.TeamPlanSqlData;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.vo.PlanningDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.vo.SavePlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.vo.TeamPlanDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


/**
 * @author LJ
 * @date 2023/10/8$
 * @see
 */
@Slf4j
@Service
public class TeamPlanServiceImpl implements TeamPlanService {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 获取水压部件信息
     *
     * @param jobNumber
     * @return
     */
    @Override
    public JSONObject getPartData(String jobNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder partSql = new StringBuilder("SELECT DISTINCT id,MOMPARTSDRAWINGNUMBER PARTSDRAWINGNUMBER FROM DGMOMPTDGMOMGLCLFSCGL where MOMJOBNUMBER='" + jobNumber + "'");
            List<JobAndPart> partList = jdbcutils.getForList(conn, JobAndPart.class, partSql.toString());
            partList = partList.stream().filter(part -> part.getPARTSDRAWINGNUMBER() != null).sorted(Comparator.comparing(JobAndPart::getPARTSDRAWINGNUMBER)).collect(Collectors.toList());
            JS.put("data", partList);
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

    /**
     * 获取水压工号信息
     *
     * @return
     */
    @Override
    public JSONObject getJobData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder partSql = new StringBuilder("SELECT DISTINCT MOMJOBNUMBER JOBNUMBER FROM DGMOMPTDGMOMGLCLFSCGL");
            List<JobAndPart> jobList = jdbcutils.getForList(conn, JobAndPart.class, partSql.toString());
            jobList = jobList.stream().filter(jobNumber -> jobNumber.getJOBNUMBER() != null).sorted(Comparator.comparing(JobAndPart::getJOBNUMBER)).collect(Collectors.toList());
            JS.put("data", jobList);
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

    /**
     * 获取数量
     *
     * @param id
     * @param status
     * @return
     */
    @Override
    public JSONObject getQuantityData(String id, String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    "  treatmentTotal, " +
                    "  treatmentPlanSum, " +
                    "  treatmentFinishSum, " +
                    "  pressureTotal, " +
                    "  pressurePlanSum, " +
                    "  pressureFinishSum, " +
                    "  oilDrumTotal, " +
                    "  oilDrumPlanSum, " +
                    "  oilDrumFinishSum " +
                    "FROM " +
                    " DGMOMPTDGMOMGLCLFSCGL gl " +
                    " where  " +
                    " gl.id='" + id + "'");
            PlanningData planningData = jdbcutils.getInstance(conn, PlanningData.class, sql.toString());
            PlanningDataVo vo = new PlanningDataVo();
            vo.setMOMPARTORDERID(id);
            vo.setMomtype(status);
            if (planningData != null) {
                if (planningData.getOILDRUMPLANSUM() == null) {
                    planningData.setOILDRUMPLANSUM(new BigDecimal("0"));
                }
                if (planningData.getTREATMENTTOTAL() == null) {
                    planningData.setTREATMENTTOTAL(new BigDecimal("0"));
                }
                if (planningData.getTREATMENTFINISHSUM() == null) {
                    planningData.setTREATMENTFINISHSUM(new BigDecimal("0"));
                }
                if (planningData.getPRESSUREPLANSUM() == null) {
                    planningData.setPRESSUREPLANSUM(new BigDecimal("0"));
                }
                if (planningData.getPRESSURETOTAL() == null) {
                    planningData.setPRESSURETOTAL(new BigDecimal("0"));
                }
                if (status.equals("1")) {
                    vo.setPENDINGPRODUCTION(planningData.getTREATMENTTOTAL().subtract(planningData.getPRESSUREPLANSUM()));//
                    vo.setSCHEDULABLEPRODUCTION(planningData.getTREATMENTFINISHSUM().subtract(planningData.getPRESSUREPLANSUM()));
                    vo.setSCHEDULEDPRODUCTION(planningData.getTREATMENTFINISHSUM().subtract(planningData.getPRESSUREPLANSUM()));
                    String sql1 = "select sum(MomNumber) from DGMOMPTDGMOMGLLJEJKGLXBK bk " +
                            "LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on " +
                            "gl.MOMJOBNUMBER=bk.MOMJOBNUMBER and gl.MOMPARTSDRAWINGNUMBER=bk.MOMPARTDRAWINGNUMBER " +
                            "where bk.MomRelatedProcesses='水压' and gl.id='" + id + "'";
                    BigDecimal count = jdbcutils.getValue(conn, sql1);
                    if (count == null) {
                        count = new BigDecimal("0");
                    }
                    vo.setMOMINVENTORYQUANTITY(count);

                } else if (status.equals("2")) {
                    vo.setPENDINGPRODUCTION(planningData.getPRESSURETOTAL().subtract(planningData.getOILDRUMPLANSUM()));//待排产量
                    vo.setSCHEDULABLEPRODUCTION(planningData.getTREATMENTFINISHSUM().subtract(planningData.getOILDRUMPLANSUM()));
                    //vo.setSCHEDULEDPRODUCTION(planningData.getTREATMENTFINISHSUM().subtract(planningData.getOILDRUMPLANSUM()));
                    String sql1 = "select sum(MomNumber) from DGMOMPTDGMOMGLLJEJKGLXBK bk " +
                            "LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on " +
                            "gl.MOMJOBNUMBER=bk.MOMJOBNUMBER and gl.MOMPARTSDRAWINGNUMBER=bk.MOMPARTDRAWINGNUMBER " +
                            "where bk.MomRelatedProcesses='油包管' and gl.id='" + id + "'";
                    BigDecimal count = jdbcutils.getValue(conn, sql1);
                    if (count == null) {
                        count = new BigDecimal("0");
                    }
                    vo.setMOMINVENTORYQUANTITY(count);
                }
            } else {
                throw new RuntimeException("获取数据失败!");
            }
            JS.put("data", vo);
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

    /**
     * 计划下发
     *
     * @param savePlanVo
     * @return
     */
    @Override
    public JSONObject savePlanData(SavePlanVo savePlanVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            for (PlanningDataVo planningDataVo : savePlanVo.getPlanningDataVos()) {
                String id = UUID.randomUUID().toString();
                java.util.Date d = new java.util.Date(); //系统时间
                System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
                long time = d.getTime();
                System.out.println(time); //1671011534602;这其实是以毫秒为单位的
                Timestamp timestamp = new Timestamp(time);
                if (planningDataVo.getSCHEDULABLEPRODUCTION().compareTo(new BigDecimal("0")) == 0) {
                    throw new RuntimeException("可用库存不足！");
                }
                StringBuilder insertSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJJSCZXBJH " +
                        "( id, " +
                        "MomPartOrderId, " +
                        "MomStartTime," +
                        " MomEndTime, " +
                        "MomInventoryQuantity, " +
                        "MomPlanQuantity, " +
                        "MomCompletedQuantity, " +
                        "MomUncompletedQuantity," +
                        "Momtype," +
                        "MOMCREATEEDIT_CREATEDBY," +
                        "MOMCREATEEDIT_CREATEDON," +
                        "momdatastate," +
                        "momteamid," +
                        "momteamname" +
                        " ) " +
                        "VALUES(?,?,TO_TIMESTAMP('" + planningDataVo.getMOMSTARTTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + planningDataVo.getMOMENDTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?) ");
                Integer result = jdbcutils.update(conn, insertSql.toString(),
                        id,
                        planningDataVo.getMOMPARTORDERID(),
                        planningDataVo.getMOMINVENTORYQUANTITY(),
                        planningDataVo.getSCHEDULEDPRODUCTION(),
                        0,
                        planningDataVo.getSCHEDULEDPRODUCTION(),
                        planningDataVo.getMomtype(),
                        new UserData().getUserData(),
                        "0",
                        planningDataVo.getMOMTEAMID(),
                        planningDataVo.getMOMTEAMNAME());
                StringBuilder updateSql = new StringBuilder("update DGMOMPTDGMOMGLCLFSCGL set");
                if (planningDataVo.getMomtype().equals("1")) {
                    updateSql.append("  pressurePlanSum=pressurePlanSum+" + planningDataVo.getSCHEDULEDPRODUCTION() + " where id='" + planningDataVo.getMOMPARTORDERID() + "'");
                }
                if (planningDataVo.getMomtype().equals("2")) {
                    updateSql.append("  oilDrumPlanSum=oilDrumPlanSum+" + planningDataVo.getSCHEDULEDPRODUCTION() + " where id='" + planningDataVo.getMOMPARTORDERID() + "'");
                }
                Integer result1 = jdbcutils.update(conn, updateSql.toString());
                if (result == 0 || result1 == 0) {
                    throw new RuntimeException("新增数据失败！");
                }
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

    @Override
    public JSONObject savePlanData103(SavePlanVo savePlanVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            for (PlanningDataVo planningDataVo : savePlanVo.getPlanningDataVos()) {
                if (planningDataVo.getSCHEDULABLEPRODUCTION().compareTo(new BigDecimal("0")) == 0) {
                    throw new RuntimeException("在制品库存不足！");
                }
                List<TeamPlanData> list = (List<TeamPlanData>) getTubePanelsProcessData(planningDataVo.getMOMCOMPID(), planningDataVo.getNos().replace("#","")).get("data");
                if(CollectionUtil.isEmpty( list))
                    throw new RuntimeException("未找到派工单!");
                for (int i = 0; i < list.size(); i++) {
                    String id = UUID.randomUUID().toString();
                    if (StringUtils.isEmpty(list.get(i).getID())) {
                        throw new RuntimeException("未找到派工单!");
                    }
                    StringBuilder insertSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJJSCZXBJH " +
                            "( id, " +
                            "MomPartOrderId, " +
                            "MomStartTime," +
                            " MomEndTime, " +
                            "MomInventoryQuantity, " +
                            "MomPlanQuantity, " +
                            "MomCompletedQuantity, " +
                            "MomUncompletedQuantity," +
                            "Momtype," +
                            "MOMCREATEEDIT_CREATEDBY," +
                            "MOMCREATEEDIT_CREATEDON," +
                            "momdatastate," +
                            "momteamid," +
                            "momteamname," +
                            "MomDispatchListId,MomCompBatchOrderId ) " +
                            "VALUES(?,?,TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + planningDataVo.getMOMENDTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?) ");
                    Integer result = jdbcutils.update(conn, insertSql.toString(),
                            id,
                            planningDataVo.getMOMPARTORDERID(),
                            planningDataVo.getMOMINVENTORYQUANTITY(),
                            planningDataVo.getSCHEDULABLEPRODUCTION(),
                            0,
                            planningDataVo.getSCHEDULABLEPRODUCTION(),
                            list.get(i).getMOMTYPE(),
                            new UserData().getUserData(),
                            "0",
                            planningDataVo.getMOMTEAMID(),
                            planningDataVo.getMOMTEAMNAME(),
                            list.get(i).getID(),
                            list.get(i).getMomCompBatchOrderId());
                    if (result == 0) {
                        throw new RuntimeException("新增数据失败！");
                    }
                    StringBuilder selectDisDetailSql = new StringBuilder("select count(*) from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=?");
                    BigDecimal count = jdbcutils.getValue(conn, selectDisDetailSql.toString(), list.get(i).getID());
                    if (count.compareTo(new BigDecimal("1")) == -1) {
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
                                "VALUES(?,?,?,?,?,?,TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),?) ");
                        Integer result1 = jdbcutils.update(conn, insertPGMXSql.toString(),
                                UUID.randomUUID().toString(),
                                planningDataVo.getSCHEDULABLEPRODUCTION(),
                                list.get(i).getID(),
                                "0",
                                planningDataVo.getMOMTEAMID(),
                                new UserData().getUserData(),
                                new UserData().getUserData(),
                                0);
                        StringBuilder updateBatStatusSql = new StringBuilder("update DGMOMPTDISPATCHORDER set PLANSTATUS ='2' where id=?");
                        Integer result2 = jdbcutils.update(conn, updateBatStatusSql.toString(), list.get(i).getID());
                        if (result1 == 0) {
                            throw new RuntimeException("下发失败!");
                        }
                        if(result2==0)
                            throw new RuntimeException("未找到派工单!!!");
                    }
                }
                StringBuilder updateBatStatusSql = new StringBuilder("update DGMOMPTCOMPONENTBATCHORDER set YBSYSTATUS ='1' where COMPONENTORDERID=? and BATCHNO=?");
                Integer result = jdbcutils.update(conn, updateBatStatusSql.toString(), planningDataVo.getMOMCOMPID(), planningDataVo.getNos());
                if (result == 0) {
                    throw new RuntimeException("下发失败!");
                }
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

    /**
     * 计划首页数据
     *
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject getPlanListData103(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据传输成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取部件订单数据
            String bqlStatement = "SELECT  DISTINCT " +
                    "   gl.id,   " +
                    "   gl.MOMJOBNUMBER,   " +
                    "   gl.MOMPARTSDRAWINGNUMBER,   " +
                    "   gl.MOMPARTSDRAWINGNAME,   " +
                    "   gl.MOMPROJECTNAME,   " +
//                    "   jh.MomStartTime,   " +
//                    "   jh.MomEndTime,   " +
//                    "   jh.MomInventoryQuantity,   " +
                    "   sum(nvl( bat.qty, 0 )) DISTRIBUTIONQTY, " +
//                    "   jh.MomCompletedQuantity,   " +
//                    "   jh.MomUnCompletedQuantity," +
                    "   ion.ISSUEDSTATUS," +
                    "   gl.momprojectplan PROJECTTIME," +
                    "   gl.MOMPLANYEAR," +
                    "   gl.MOMPLANMONTHLY," +
                    "   gl.BLANKINGIMPORT " +
                    " FROM   " +
                    "   DGMOMPTWORKSHOPSECTION ion" +
                    "   left join DGMOMPTDGMOMGLCLFSCGL gl on gl.id= ion.partorderplanid " +
                    " LEFT JOIN DGMOMPTCOMPONENTORDER er on er.PARTORDERPLANID=gl.id " +
                    " LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel " +
                    "    ON rel.COMPONENTORDERID = er.id  " +
                    " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id=rel.BATCHORDERID AND bat.HASDELETED='0' and bat.YBSYSTATUS=1 " +
                    " WHERE   " +
                    "   gl.HASDELETED = '0'  and ion.hasdeleted='0' and ( ion.ISSUEDSTATUS='1' or ion.ISSUEDSTATUS='2' ) AND ( er.LJLB NOT IN ( '次大屏', '小屏', '管段', '管圈', '弯管', '孔组件' ) OR er.LJLB IS NULL )";
            if (teamPlanData.getJOBNUMBER() != null && !teamPlanData.getJOBNUMBER().equals("")) {
                bqlStatement = bqlStatement + " and gl.MOMJOBNUMBER like '%" + teamPlanData.getJOBNUMBER() + "%'";
            }
//            if (teamPlanData.getMOMTYPE()!=null&&!teamPlanData.getMOMTYPE().equals("")){
//                bqlStatement=bqlStatement+" and jh.momtype = '"+teamPlanData.getMOMTYPE()+"'";
//            }
            if (teamPlanData.getPARTNO() != null && !teamPlanData.getPARTNO().equals("")) {

                bqlStatement = bqlStatement + " and gl.MOMPARTSDRAWINGNUMBER like '%" + teamPlanData.getPARTNO() + "%'";
            }

//            if (teamPlanData.getMOMSTARTTIME() != null && !teamPlanData.getMOMSTARTTIME().equals("")) {
//                bqlStatement = bqlStatement + " and jh.MomStartTime+0>= to_date('" + teamPlanData.getMOMSTARTTIME() + "','yyyy-MM-dd hh24:mi:ss')";
//            }
//            if (teamPlanData.getMOMENDTIME() != null && !teamPlanData.getMOMENDTIME().equals("")) {
//                bqlStatement = bqlStatement + " and jh.MomEndTime+0<= to_date('" + teamPlanData.getMOMENDTIME() + "','yyyy-MM-dd hh24:mi:ss')";
//            }
            //项目日期筛选
            if (StringUtils.isNotEmpty(teamPlanData.getMOMSTARTTIME())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANYEAR = '" + teamPlanData.getMOMSTARTTIME() + "'";
            }
            if (StringUtils.isNotEmpty(teamPlanData.getMOMENDTIME())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn(teamPlanData.getMOMENDTIME()) + ")";
            }
            //数据权限
            bqlStatement = bqlStatement + " AND gl.MOMWORKSHOPLD in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ") ";
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            String dataSql = "SELECT DISTINCT" +
                    "  dk.id,  " +
                    "  dk.MOMJOBNUMBER jobnumber,  " +
                    "  dk.MOMPARTSDRAWINGNUMBER partNo, " +
                    "  dk.MOMPARTSDRAWINGNAME partName, " +
                    "  dk.MOMPROJECTNAME projectName," +
//                    "  TO_char(dk.MomStartTime,'YYYY-MM-DD') MomStartTime,  " +
//                    "  TO_char(dk.MomEndTime,'YYYY-MM-DD') MomEndTime,  " +
//                    "  dk.MomInventoryQuantity,  " +
                    "  dk.DISTRIBUTIONQTY,  " +
//                    "  dk.MomCompletedQuantity,  " +
//                    "  dk.MomUnCompletedQuantity," +
                    "  dk.ISSUEDSTATUS," +
                    "  dk.PROJECTTIME," +
                    "  dk.BLANKINGIMPORT  " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql=dataSql+"GROUP BY   " +
                    "   gl.id,   " +
                    "   gl.MOMJOBNUMBER,   " +
                    "   gl.MOMPARTSDRAWINGNUMBER,   " +
                    "   gl.MOMPARTSDRAWINGNAME,   " +
                    "   gl.MOMPROJECTNAME,   " +
                    "   ion.ISSUEDSTATUS,   " +
                    "   gl.momprojectplan,   " +
                    "   gl.MOMPLANYEAR,   " +
                    "   gl.MOMPLANMONTHLY,   " +
                    "   gl.BLANKINGIMPORT";
            dataSql = dataSql + " ORDER BY" +
                    "   gl.MOMJOBNUMBER,gl.MOMPARTSDRAWINGNUMBER" +
                    "   asc  " +
                    ") d " +
//                    "WHERE" +
//                    " ROWNUM <=  " + teamPlanData.getPageSize() * teamPlanData.getCurrentPage() +
                    ") dk " ;
//                    " WHERE" +
//                    " dk.R >=" + (teamPlanData.getPageSize() * (teamPlanData.getCurrentPage() - 1) + 1);

            List<TeamPlanData> list = jdbcutils.getForList(conn, TeamPlanData.class, dataSql);//获取水压、油包班计划数据
            for (int i = 0; i < list.size(); i++) {
                //赋值开始时间
                TeamPlanData time1 = jdbcutils.getInstance(conn, TeamPlanData.class, new TeamPlanSqlData().getStartTimeSql(), list.get(i).getID());
                list.get(i).setMOMSTARTTIME(time1 == null ? null : time1.getMOMSTARTTIME());
                //赋值结束时间
                TeamPlanData time2 = jdbcutils.getInstance(conn, TeamPlanData.class, new TeamPlanSqlData().getEndTimeSql(), list.get(i).getID());
                list.get(i).setMOMENDTIME(time2 == null ? null : time2.getMOMENDTIME());
                //赋值计划量
                BigDecimal inventoryQuantity = jdbcutils.getValue(conn, new TeamPlanSqlData().getInventoryQuantitySql(), list.get(i).getID());
                list.get(i).setMOMINVENTORYQUANTITY(inventoryQuantity == null ? new BigDecimal("0") : inventoryQuantity);
                //赋值完成量
                BigDecimal compQuantity = jdbcutils.getValue(conn, new TeamPlanSqlData().getCompQtySql(), list.get(i).getID());
                list.get(i).setMOMCOMPLETEDQUANTITY(compQuantity == null ? new BigDecimal("0") : compQuantity);
                //赋值未完成量
                list.get(i).setMOMUNCOMPLETEDQUANTITY(list.get(i).getMOMINVENTORYQUANTITY().subtract(list.get(i).getMOMCOMPLETEDQUANTITY()));

                list.get(i).setUNDISTRIBUTIONQTY(list.get(i).getMOMINVENTORYQUANTITY().subtract(list.get(i).getDISTRIBUTIONQTY()));
                if(list.get(i).getDISTRIBUTIONQTY().compareTo(new BigDecimal("0")) == 0)
                    list.get(i).setIssued("0");
                else
                    list.get(i).setIssued(list.get(i).getUNDISTRIBUTIONQTY().compareTo(new BigDecimal("0"))==0?"1":"2");
            }

            list = list.stream().map(object -> {
                TeamPlanData detail = new TeamPlanData();
                BeanUtils.copyProperties(object, detail);
                if (detail.getStatus() == null)
                    detail.setStatus("0");
                return detail;
            }).sorted(Comparator.comparing(TeamPlanData::getJOBNUMBER).thenComparing(TeamPlanData::getPARTNO)).collect(Collectors.toList());
            BigDecimal countPage=new BigDecimal(list.size());
            if(StringUtils.isNotEmpty(teamPlanData.getIssued()))
            {
                list=list.stream().filter(object->object.getIssued().equals(teamPlanData.getIssued())).collect(Collectors.toList());
                countPage=new BigDecimal(list.size());
            }
            list = list.stream().skip((teamPlanData.getCurrentPage() - 1) * teamPlanData.getPageSize()).limit(teamPlanData.getPageSize()).collect(Collectors.toList());
//            BigDecimal countPage = jdbcutils.getValue(conn, sql);//排料数据总数
            JS.put("data", list);
            JS.put("countPage", countPage);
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

    /**
     * 首页数据
     *
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject getPlanListData(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据传输成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取部件订单数据
            String bqlStatement = "SELECT  " +
                    "  jh.id,  " +
                    "  gl.MOMJOBNUMBER,  " +
                    "  gl.MOMPARTSDRAWINGNUMBER,  " +
                    "  gl.MOMPARTSDRAWINGNAME," +
                    "  gl.MOMPROJECTNAME," +
                    "  jh.MomStartTime,  " +
                    "  jh.MomEndTime,  " +
                    "  jh.MomInventoryQuantity,  " +
                    "  jh.MomPlanQuantity,  " +
                    "  jh.MomCompletedQuantity,  " +
                    "  jh.MomUnCompletedQuantity  " +
                    "  FROM  " +
                    "  DGMOMPTDGMOMGLLJJSCZXBJH jh  " +
                    "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id=jh.MOMPARTORDERID  " +
                    "  WHERE  " +
                    "  jh.MOMDATASTATE='0'";

            if (teamPlanData.getJOBNUMBER() != null && !teamPlanData.getJOBNUMBER().equals("")) {
                bqlStatement = bqlStatement + " and gl.MOMJOBNUMBER like '%" + teamPlanData.getJOBNUMBER() + "%'";
            }
            if (teamPlanData.getMOMTYPE() != null && !teamPlanData.getMOMTYPE().equals("")) {
                bqlStatement = bqlStatement + " and jh.momtype = '" + teamPlanData.getMOMTYPE() + "'";
            }
            if (teamPlanData.getPARTNO() != null && !teamPlanData.getPARTNO().equals("")) {

                bqlStatement = bqlStatement + " and gl.MOMPARTSDRAWINGNUMBER like '%" + teamPlanData.getPARTNO() + "%'";
            }

            if (teamPlanData.getMOMSTARTTIME() != null && !teamPlanData.getMOMSTARTTIME().equals("")) {
                bqlStatement = bqlStatement + " and jh.MomStartTime+0>= to_date('" + teamPlanData.getMOMSTARTTIME() + "','yyyy-MM-dd hh24:mi:ss')";
            }
            if (teamPlanData.getMOMENDTIME() != null && !teamPlanData.getMOMENDTIME().equals("")) {
                bqlStatement = bqlStatement + " and jh.MomEndTime+0<= to_date('" + teamPlanData.getMOMENDTIME() + "','yyyy-MM-dd hh24:mi:ss')";
            }
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            String dataSql = "SELECT DISTINCT" +
                    "  dk.id,  " +
                    "  dk.MOMJOBNUMBER jobnumber,  " +
                    "  dk.MOMPARTSDRAWINGNUMBER partNo, " +
                    "  dk.MOMPARTSDRAWINGNAME partName, " +
                    "  dk.MOMPROJECTNAME projectName," +
                    "  TO_char(dk.MomStartTime,'YYYY-MM-DD') MomStartTime,  " +
                    "  TO_char(dk.MomEndTime,'YYYY-MM-DD') MomEndTime,  " +
                    "  dk.MomInventoryQuantity,  " +
                    "  dk.MomPlanQuantity,  " +
                    "  dk.MomCompletedQuantity,  " +
                    "  dk.MomUnCompletedQuantity  " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql = dataSql + " ORDER BY" +
                    " jh.MomStartTime DESC  " +
                    ") d " +
                    "WHERE" +
                    " ROWNUM <=  " + teamPlanData.getPageSize() * teamPlanData.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (teamPlanData.getPageSize() * (teamPlanData.getCurrentPage() - 1) + 1);
            List<TeamPlanData> list = jdbcutils.getForList(conn, TeamPlanData.class, dataSql);//获取水压、油包班计划数据
            list = list.stream().map(object -> {
                TeamPlanData detail = new TeamPlanData();
                BeanUtils.copyProperties(object, detail);
                if (detail.getStatus() == null)
                    detail.setStatus("0");
                return detail;
            }).sorted(Comparator.comparing(TeamPlanData::getJOBNUMBER).thenComparing(TeamPlanData::getPARTNO)).collect(Collectors.toList());
            BigDecimal countPage = jdbcutils.getValue(conn, sql);//排料数据总数
            JS.put("data", list);
            JS.put("countPage", countPage);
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

    /**
     * 获取油包工号信息
     *
     * @return
     */
    @Override
    public JSONObject getJobNumberData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取工号数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder partSql = new StringBuilder("SELECT DISTINCT MOMJOBNUMBER JOBNUMBER FROM DGMOMPTDGMOMGLLJJSCZXBJH jh" +
                    " left join  DGMOMPTDGMOMGLCLFSCGL gl on gl.id=jh.MomPartOrderId where jh.MomDataState='0'");
            List<JobAndPart> jobList = jdbcutils.getForList(conn, JobAndPart.class, partSql.toString());
            jobList = jobList.stream().filter(jobNumber -> jobNumber.getJOBNUMBER() != null).sorted(Comparator.comparing(JobAndPart::getJOBNUMBER)).collect(Collectors.toList());
            JS.put("data", jobList);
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

    /**
     * 获取油包部件信息
     *
     * @param jobNumber 工号
     * @return
     */
    @Override
    public JSONObject getPartNoData(String jobNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取部件图号数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder partSql = new StringBuilder("SELECT DISTINCT gl.MOMPARTSDRAWINGNUMBER PARTSDRAWINGNUMBER FROM DGMOMPTDGMOMGLLJJSCZXBJH jh " +
                    " left join   DGMOMPTDGMOMGLCLFSCGL gl on gl.id=jh.MomPartOrderId  where jh.MomDataState='0'");
            if (jobNumber != null && !jobNumber.equals("undefined")) {
                partSql.append(" and  gl.MOMJOBNUMBER='" + jobNumber + "'");
            }
            List<JobAndPart> partList = jdbcutils.getForList(conn, JobAndPart.class, partSql.toString());
            partList = partList.stream().filter(part -> part.getPARTSDRAWINGNUMBER() != null).sorted(Comparator.comparing(JobAndPart::getPARTSDRAWINGNUMBER)).collect(Collectors.toList());
            JS.put("data", partList);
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
    public JSONObject getLoginTeamData() {
        return null;
    }

    /**
     * 获取部件下所有有库存的管屏图号
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getTubePanelsDetailData(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取部件图号数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<TeamPlanData> teamPlanData = jdbcutils.getForList(conn, TeamPlanData.class, new TeamPlanSqlData().getTeamPlanDetailSql(), id);
            if (teamPlanData != null) {
                //库存数量赋默认值0
                teamPlanData = teamPlanData.stream().map(object -> {
                    TeamPlanData detail = new TeamPlanData();
                    BeanUtils.copyProperties(object, detail);
//                    if (StringUtils.isNotEmpty(detail.getGYBZ()) && StringUtils.isNotEmpty(detail.getMOMMATERIALFORM()) && detail.getGYBZ().equalsIgnoreCase("R") && detail.getMOMMATERIALFORM().equals("2"))
//                        detail.setMOMINVENTORYQUANTITY(new BigDecimal("0"));
                    if (detail.getMOMINVENTORYQUANTITY() == null)
                        detail.setMOMINVENTORYQUANTITY(new BigDecimal("0"));
                    if (detail.getYBSYSTATUS() == null || detail.getYBSYSTATUS().equals(""))
                        detail.setYBSYSTATUS("0");
                    return detail;
                }).collect(Collectors.toList());
            }
            JS.put("data", teamPlanData == null ? new TeamPlanData() : teamPlanData);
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

    /**
     * 管屏图号下的工序
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getTubePanelsProcessData(String id, String nos) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取工序数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<TeamPlanData> data = jdbcutils.getForList(conn, TeamPlanData.class, new TeamPlanSqlData().getTeamPlanProcessSql(), id, nos);
            TeamPlanData headcount = jdbcutils.getInstance(conn, TeamPlanData.class, new TeamPlanSqlData().getHeadCountSql(), id);
            if (data == null && data.size() == 0) {
                JS.put("data", new ArrayList<TeamPlanData>());
                return JS;
            }
//            if (data.stream().filter(t -> t.getPROCESSNAME().equals("气割")).count() == 0) {
//                TeamPlanData teamPlanData = new TeamPlanData();
//                teamPlanData.setPROCESSNAME("气割");
//                teamPlanData.setIsSync("0");
//                data.add(teamPlanData);
//            }
//            if (data.stream().filter(t -> t.getPROCESSNAME().equals("加工坡口")).count() == 0) {
//                TeamPlanData teamPlanData = new TeamPlanData();
//                teamPlanData.setPROCESSNAME("加工坡口");
//                teamPlanData.setIsSync("0");
//                data.add(teamPlanData);
//            }
//            if (data.stream().filter(t -> t.getPROCESSNAME().equals("水压试验")).count() == 0) {
//                TeamPlanData teamPlanData = new TeamPlanData();
//                teamPlanData.setPROCESSNAME("水压试验");
//                teamPlanData.setIsSync("0");
//                data.add(teamPlanData);
//            }
//            if (data.stream().filter(t -> t.getPROCESSNAME().equals("油包")).count() == 0) {
//                TeamPlanData teamPlanData = new TeamPlanData();
//                teamPlanData.setPROCESSNAME("油包");
//                teamPlanData.setIsSync("0");
//                data.add(teamPlanData);
//            }
//            if (data.stream().filter(t -> t.getPROCESSNAME().equals("发运")).count() == 0) {
//                TeamPlanData teamPlanData = new TeamPlanData();
//                teamPlanData.setPROCESSNAME("发运");
//                teamPlanData.setIsSync("0");
//                data.add(teamPlanData);
//            }
            data = data.stream().map(object -> {
                TeamPlanData detail = new TeamPlanData();
                BeanUtils.copyProperties(object, detail);
                if (detail.getID() != null) {
                    detail.setIsSync("1");
                }
                if (detail.getPROCESSNAME().equals("气割") || detail.getPROCESSNAME().equals("加工坡口")) {
                    if (headcount != null)
                        detail.setHEADCOUNT(headcount.getHEADCOUNT());
                }
                if (detail.getMOMHEADCOMPLETEDQUANTITY() == null || detail.getMOMHEADCOMPLETEDQUANTITY().equals("")) {
                    detail.setMOMHEADCOMPLETEDQUANTITY(new BigDecimal("0"));
                }
                if (detail.getPROCESSNAME().equals("水压试验")) detail.setMOMTYPE("1");
                if (detail.getPROCESSNAME().equals("油漆")) detail.setMOMTYPE("2");
                if (detail.getPROCESSNAME().equals("气割")) detail.setMOMTYPE("3");
                if (detail.getPROCESSNAME().equals("加工坡口")) detail.setMOMTYPE("4");
                if (detail.getPROCESSNAME().equals("发运")) detail.setMOMTYPE("5");
                return detail;
            }).collect(Collectors.toList());
            //排序
            data = data.stream().map(object -> {
                TeamPlanData detail = new TeamPlanData();
                BeanUtils.copyProperties(object, detail);
                if (detail.getHEADCOUNT() == null || detail.getHEADCOUNT().compareTo(new BigDecimal("0")) == 0)
                    detail.setHEADCOUNT(new BigDecimal("0"));
                if (detail.getPLANSTATUS() == null || detail.getPLANSTATUS().equals(""))
                    detail.setPLANSTATUS("0");
                return detail;
            }).collect(Collectors.toList());
            JS.put("data", data);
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

    /**
     * 获取app首页信息
     *
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject getTeamPlanListData(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //通过jdbc获取水压、油包执行数据
            String bqlStatement = "SELECT DISTINCT " +
                    "gl.MOMJOBNUMBER, " +
                    "gl.MOMPARTSDRAWINGNUMBER, " +
                    "sum(jh.MomPlanQuantity) MomPlanQuantity, " +
                    "sum(jh.MomCompletedQuantity) MomCompletedQuantity, " +
                    "jh.momtype" +
                    "  FROM  " +
                    "  DGMOMPTDGMOMGLLJJSCZXBJH jh  " +
                    "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id=jh.MOMPARTORDERID  " +
                    "  WHERE  " +
                    "  jh.MOMDATASTATE='0'" +
                    "  and gl.HASDELETED='0' ";
            if (teamPlanData.getJOBNUMBER() != null && !teamPlanData.getJOBNUMBER().equals("")) {
                bqlStatement = bqlStatement + " and gl.MOMJOBNUMBER like '%" + teamPlanData.getJOBNUMBER() + "%'";
            }
            if (teamPlanData.getMOMTYPE() != null && !teamPlanData.getMOMTYPE().equals("")) {
                bqlStatement = bqlStatement + " and jh.momtype = '" + teamPlanData.getMOMTYPE() + "'";
            }
            if (teamPlanData.getPARTNO() != null && !teamPlanData.getPARTNO().equals("")) {
                bqlStatement = bqlStatement + " and gl.MOMPARTSDRAWINGNUMBER = '" + teamPlanData.getPARTNO() + "'";
            }
            //项目日期筛选
            if (StringUtils.isNotEmpty(teamPlanData.getMOMSTARTTIME())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANYEAR = '" + teamPlanData.getMOMSTARTTIME() + "'";
            }
            if (StringUtils.isNotEmpty(teamPlanData.getMOMENDTIME())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn(teamPlanData.getMOMENDTIME()) + ")";
            }
            if (teamPlanData.getMOMTEAMNAME() != null && !teamPlanData.getMOMTEAMNAME().equals("")) {

                bqlStatement = bqlStatement + " and jh.MOMTEAMID = '" + teamPlanData.getMOMTEAMID() + "'";
            }

            bqlStatement = bqlStatement + " group by " +
                    "gl.MOMJOBNUMBER, gl.MOMPARTSDRAWINGNUMBER ,jh.momtype " +
                    " order by gl.MOMJOBNUMBER, gl.MOMPARTSDRAWINGNUMBER asc";
            bqlStatement = "select * from (" + bqlStatement + " ) where ";
            if (teamPlanData.getStatus() != null && !teamPlanData.getStatus().equals("")) {
                if (teamPlanData.getStatus().equals("0"))
                    bqlStatement = bqlStatement + "  MomPlanQuantity - MomCompletedQuantity >0 ";
                else
                    bqlStatement = bqlStatement + "  MomPlanQuantity = MomCompletedQuantity";
            }
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            String dataSql = "SELECT DISTINCT" +
//                    "  dk.id,  " +
                    "  dk.MOMJOBNUMBER jobnumber,  " +
                    "  dk.MOMPARTSDRAWINGNUMBER partNo, " +
//                    "  TO_char(dk.MomStartTime,'YYYY-MM-DD') MomStartTime,  " +
                    "  dk.MomPlanQuantity,  " +
                    "  dk.MomCompletedQuantity, " +
//                    "  dk.momTeamName," +
                    "  dk.momtype " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql = dataSql +
//                    " ORDER BY" +
//                    " jh.MomStartTime DESC  " +
                    " ) d " +
                    "WHERE" +
                    " ROWNUM <=  " + teamPlanData.getPageSize() * teamPlanData.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (teamPlanData.getPageSize() * (teamPlanData.getCurrentPage() - 1) + 1);
            List<TeamPlanData> list = jdbcutils.getForList(conn, TeamPlanData.class, dataSql);//获取水压、油包执行数据
            list=list.stream().sorted(Comparator.comparing(TeamPlanData::getJOBNUMBER).thenComparing(TeamPlanData::getPARTNO)).collect(Collectors.toList());
            BigDecimal totality = jdbcutils.getValue(conn, sql);//数据总数
            BigDecimal planTotal = list.stream().map(TeamPlanData::getMOMPLANQUANTITY).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal planNowTotal = list.stream().map(TeamPlanData::getMOMCOMPLETEDQUANTITY).reduce(BigDecimal.ZERO, BigDecimal::add);
            JS.put("data", list);
            JS.put("totality", totality);
            JS.put("planTotal", planTotal);
            JS.put("planNowTotal", planNowTotal);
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

    /**
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject getTeamPlanListData102(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //通过jdbc获取水压、油包执行数据
            String bqlStatement = new TeamPlanSqlData().getSYFirstSql(teamPlanData.getMOMTYPE(), teamPlanData.getJOBNUMBER(), teamPlanData.getPARTNO(), teamPlanData.getBATCHNO(), teamPlanData.getCOMPONENTNO(), teamPlanData.getType(), teamPlanData.getStatus());
            List<TeamPlanData> list = jdbcutils.getForList(conn, TeamPlanData.class, bqlStatement);//获取水压、油包执行数据
            if (list != null && list.size() > 0 &&"1".equals(teamPlanData.getType()))
                for (int i = 0; i < list.size(); i++) {
//                    BigDecimal qty = jdbcutils.getValue(conn, new TeamPlanSqlData().getTubeQty(),
//                            list.get(i).getJOBNUMBER(),
//                            list.get(i).getPARTNO(),
//                            list.get(i).getPROCESSNO());
//                    list.get(i).setTUBEQTY(qty);
                        list.get(i).setJOBNUMBER(teamPlanData.getJOBNUMBER());
                        list.get(i).setPARTNO(teamPlanData.getPARTNO());
                }
            if ("1".equals(teamPlanData.getType())) {
                String dispIds=list.stream().map(t->t.getDID()).collect(Collectors.joining(","));
                String sql=new TeamPlanSqlData().getQCTaskIdSql101()+" and  DISPATCHORDERID in("+StringUtils.conversionDataForIn(dispIds)+") and Rownum=1";
                String qcTaskId = jdbcutils.getValue(conn,sql);
                JS.put("formid", qcTaskId);
            }

            JS.put("data", list);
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

    /**
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject getTeamPlanListData101(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //通过jdbc获取水压、油包执行数据
            String bqlStatement = new TeamPlanSqlData().getSYFirstSql101(teamPlanData.getMOMTYPE(), teamPlanData.getJOBNUMBER(), teamPlanData.getPARTNO(), teamPlanData.getBATCHNO(), teamPlanData.getCOMPONENTNO(), teamPlanData.getType(), teamPlanData.getStatus());
            List<TeamPlanData> list = jdbcutils.getForList(conn, TeamPlanData.class, bqlStatement);//获取水压、油包执行数据
            if (list != null && list.size() > 0)
                for (int i = 0; i < list.size(); i++) {
                    BigDecimal qty = jdbcutils.getValue(conn, new TeamPlanSqlData().getTubeQty(),
                            list.get(i).getJOBNUMBER(),
                            list.get(i).getPARTNO(),
                            list.get(i).getPROCESSNO());
                    list.get(i).setTUBEQTY(qty);
                    if ("1".equals(teamPlanData.getType())) {
                        list.get(i).setJOBNUMBER(teamPlanData.getJOBNUMBER());
                        list.get(i).setPARTNO(teamPlanData.getPARTNO());
                    }
                }
            if ("1".equals(teamPlanData.getType())) {
                String dispIds=list.stream().map(t->t.getDID()).collect(Collectors.joining(","));
                String sql=new TeamPlanSqlData().getQCTaskIdSql101()+" and  DISPATCHORDERID in("+StringUtils.conversionDataForIn(dispIds)+") and Rownum=1";
                String qcTaskId = jdbcutils.getValue(conn,sql);
                JS.put("formid", qcTaskId);
            }
            JS.put("data", list);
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

    /**
     * 102水压，油漆报工明细接口
     *
     * @param jobNumber
     * @param partDrawNo
     * @param type
     * @param status
     * @return
     */
//    public JSONObject getTeamPlanListDetailData102(String jobNumber, String partDrawNo, String type, String status) {
//        JSONObject JS = new JSONObject();
//        JS.put("info", "获取列表数据成功!");
//        JS.put("status", 200);
//        Connection conn = null;
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//            //通过jdbc获取水压、油包执行数据
//            String bqlStatement = new TeamPlanSqlData().getSYFirstSql(type, jobNumber, partDrawNo, 1);
//            List<TeamPlanData> list = jdbcutils.getForList(conn, TeamPlanData.class, bqlStatement);//获取水压、油包执行数据
//            for (int i = 0; i < list.size(); i++) {
//                BigDecimal qty = jdbcutils.getValue(conn, new TeamPlanSqlData().getTubeQty(),
//                        list.get(i).getJOBNUMBER(),
//                        list.get(i).getPARTNO(),
//                        list.get(i).getPROCESSNO());
//                list.get(i).setTUBEQTY(qty);
//            }
//            JS.put("data", list);
//            conn.commit();//jdbc提交
//            return JS;
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            throw new RuntimeException("操作失败！未知原因");
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//        }
//    }

    /**
     * 扫描部件信息
     *
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject selectDataById(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder selectDataByIdSql = new StringBuilder("SELECT" +
                    "    jh.id jid," +
                    "    jh.MOMDISPATCHLISTID eid," +
                    "    jh.momCompBatchOrderId," +
                    "    er.PROJECTNAME," +
                    "    er.PARTSDRAWINGNAME," +
                    "    er.COMPONENTDRAWINGNAME," +
                    "    bk.MOMJOBNUMBER," +
                    "    bk.MomComponentDrawingNo," +
                    "    bk.MOMRELATEDPROCESSES," +
                    "    bk.MOMPARTDRAWINGNUMBER," +
                    "    bk.MOMBATCHNO NOS," +
                    "    bk.momlength," +
                    "    jh.MomPlanQuantity," +
                    "    nvl(jh.MomCompletedQuantity,0) MomCompletedQuantity " +
                    " FROM" +
                    "    DGMOMPTDGMOMGLLJEJKGLXBK bk" +
                    "  LEFT JOIN DGMOMPTDISPATCHORDER er on" +
                    "    bk.MOMJOBNUMBER = er.JOBNUMBER" +
                    "    AND bk.MomComponentDrawingNo = er.PARTSDRAWINGNUMBER" +
                    "    AND er.COMPONENTDRAWINGNUMBER = bk.MomPartDrawingNumber" +
                    "    AND er.HASDELETED = '0'" +
                    "    AND er.BATCHNO=bk.MOMBATCHNO" +
                    "  left join DGMOMPTDGMOMGLLJJSCZXBJH jh ON   jh.momdatastate = '0' " +
                    " WHERE" +
                    "   bk.id =? and bk.momnumber>0 AND bk.MOMBATCHPRODUCTIONORDERID = er.BATCHCOMPONENTORDERID  AND jh.MOMCOMPBATCHORDERID = er.BATCHCOMPONENTORDERID and jh.momtype=? AND bk.MOMMATERIALFORM in ( SELECT MOMZZPFORM from DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMFACTORYID = 'ba78a506-8f9f-49d3-8632-e548746c7b56' and  MOMPROCESSTYPE =? and MOMDATASTATE=0 ) ");
            XBKData xbkData = jdbcutils.getInstance(conn, XBKData.class, selectDataByIdSql.toString(), teamPlanData.getWorkInProgressId(), teamPlanData.getMOMTYPE(), teamPlanData.getMOMTYPE().equals("1") ? 2 : 3);
            if (xbkData != null) {
                if(xbkData.getMOMPLANQUANTITY()==null)
                    throw new RuntimeException("请检查计划是否下发！");
                if(xbkData.getMOMPLANQUANTITY().compareTo(xbkData.getMOMCOMPLETEDQUANTITY())==0)
                    throw new RuntimeException("扫描部件已报工，请勿重复扫描！");
                String sql=new TeamPlanSqlData().getQCTaskIdSql()+" and  DISPATCHORDERID ='"+xbkData.getEID()+"' and Rownum=1";
                String qcTaskId = jdbcutils.getValue(conn,sql);
                JS.put("formid", qcTaskId);
                JS.put("data", xbkData);
            } else {
                throw new RuntimeException("扫描部件不符合要求！");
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

    /**
     * 水压、油包报工
     * @param teamPlanData
     * @return
     */
    /**
     * 油包报工
     *
     * @param teamPlanData
     * @return
     */
    @Override
    public JSONObject reportingWork(TeamPlanData teamPlanData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
//            System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder updateBJHSql = new StringBuilder("update DGMOMPTDGMOMGLLJJSCZXBJH set MomCompletedQuantity=MomCompletedQuantity+1 where id=? and  MomCompletedQuantity<MOMPLANQUANTITY");
            Integer result = jdbcutils.update(conn, updateBJHSql.toString(), teamPlanData.getID());
            if (result == 0)
                throw new RuntimeException("报工失败,未找到下发记录!");
            String preprocess = "";
            String process = "";
            String status = "";
            String newXbkId = "";

            if (teamPlanData.getMOMTYPE().equals("1")) {//水压
                process = "水压";
                preprocess = "热处理";
                status = "4";
            } else if (teamPlanData.getMOMTYPE().equals("2")) {//油包
                process = "油包";
                preprocess = "水压";
                status = "5";
            }
            //查询零件订单分批id
            TeamPlanData compBatId = jdbcutils.getInstance(conn, TeamPlanData.class, selectCompBatIdSql, teamPlanData.getMomCompBatchOrderId());
            if (compBatId == null || StringUtils.isEmpty(compBatId.getID()))
                throw new RuntimeException("未找到零件分批订单!");

            //查询零件订单id
            TeamPlanData compId = jdbcutils.getInstance(conn, TeamPlanData.class, selectCompIdSql, teamPlanData.getMomCompBatchOrderId());
            if (compId == null || StringUtils.isEmpty(compId.getID()))
                throw new RuntimeException("未找到零件订单!");
            //更新零件订单数量
            Integer result5 = jdbcutils.update(conn, updateCompNumSql, compId.getID());
            //更新零件订单状态
            Integer result2 = jdbcutils.update(conn, updateCompSql, compId.getID());

            String selectQtySql = "select id,MOMNUMBER from DGMOMPTDGMOMGLLJEJKGLXBK where momjobnumber=? " +
                    "and MomComponentDrawingNo=? and " +
                    "MOMPARTDRAWINGNUMBER=? and " +
                    "MOMDATASTATE='0' and " +
                    "MOMBATCHNO=? and " +
                    "MOMRELATEDPROCESSES=?";
            XBKData xbkData = jdbcutils.getInstance(conn, XBKData.class, selectQtySql,
                    teamPlanData.getJOBNUMBER(),
                    teamPlanData.getPARTNO(),
                    teamPlanData.getCOMPONENTNO(),
                    teamPlanData.getNOS(),
                    process);
            //新增在制品库存
            if (xbkData == null) {
                newXbkId = UUID.randomUUID().toString();
                String insertSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
                        " ID, " +
                        " MOMCOMPONENTDRAWINGNO, " +
                        " MOMCREATEEDIT_CREATEDBY," +
                        " MOMCREATEEDIT_CREATEDON," +
                        " MOMCREATEEDIT_LASTCHANGEDBY," +
                        " MOMCREATEEDIT_LASTCHANGEDON," +
                        " MOMDATASTATE," +
                        " MOMJOBNUMBER," +
                        " MOMNUMBER," +
                        " MOMPARTDRAWINGNUMBER," +
                        " MOMRELATEDPROCESSES," +
                        " MOMBATCHNO," +
                        " MOMMATERIALTYPE," +
                        " MOMLENGTH," +
                        " VERSION," +
                        "WORKSHOPLD,mombatchproductionorderid, MOMMATERIALFORM)" +
                        " values(?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,'1',?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'ba78a506-8f9f-49d3-8632-e548746c7b56',?,?)";
                Integer result1 = jdbcutils.update(conn, insertSql, newXbkId, teamPlanData.getPARTNO(), new UserData().getUserData(), new UserData().getUserData(), teamPlanData.getJOBNUMBER(), 1, teamPlanData.getCOMPONENTNO(), process, teamPlanData.getNOS(), teamPlanData.getMOMLENGTH(), compBatId.getID(), status);
                if (result1 == 0) {
                    throw new RuntimeException("新增在制品数据失败！");
                }
            } else {
                newXbkId = xbkData.getID();
                String updateSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                        " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                        " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                        "MOMNUMBER=MOMNUMBER+1,mombatchproductionorderid=? " +
                        "where id=?";
                Integer result1 = jdbcutils.update(conn, updateSql, new UserData().getUserData(), compBatId.getID(), xbkData.getID());
                if (result1 == 0) {
                    throw new RuntimeException("修改在制品数据失败！");
                }
            }
            String updateSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                    " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                    " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                    "MOMNUMBER=MOMNUMBER-1" +
                    "where id=?";
            Integer result1 = jdbcutils.update(conn, updateSql, new UserData().getUserData(), teamPlanData.getWorkInProgressId());
            if (result1 == 0) {
                throw new RuntimeException("修改在制品数据失败！");
            }


            //更新零件订单分批状态
            // Integer result3=jdbcutils.update(conn,updateCompBatSql,compBatId.getID());
            if (teamPlanData.getMOMTYPE().equals("1")) {//水压
                String disId = jdbcutils.getValue(conn, selectDisIdSql, teamPlanData.getEid());
                if (StringUtils.isEmpty(disId)) {
                    disId = updateBJHDispId(teamPlanData, conn,"2");
                }
                TeamPlanData data = jdbcutils.getInstance(conn, TeamPlanData.class, selectDisDetailIdSql, disId);
                if (data == null)
                    throw new RuntimeException("未找到派工单明细!");
                //修改派工单以及派工单明细
                Integer res = jdbcutils.update(conn, updateDisYBSql, disId);
                Integer res1 = jdbcutils.update(conn, updateDisDetailSql, disId);

                //触发质检任务
//                    Map<String, String> paramMap = new HashMap<>();
//                    paramMap.put("userName", new UserData().getUserData());
//                    paramMap.put("userId", new UserData().getUserIDData());
//                    paramMap.put("dispathId", disId.getID());
//                    paramMap.put("batNo", teamPlanData.getNOS());
//                    Integer res00 = jdbcutils.update(conn, SqlUtils.getSaveSql(updateZJSql, paramMap));
//                if (res00 == 0)
//                    throw new RuntimeException("派工单id:" + disId.getDID() + "触发质检任务失败!");

                if (res == 0 || res1 == 0)
                    throw new RuntimeException("修改派工单或者明细失败!");
                //new GenerateQcTaskServiceImpl().generateNormalQcTask(disId.getID());
                updateBgData(conn, disId, data, teamPlanData.getMOMTEAMID(), compId.getID(), teamPlanData.getCollaborator(), teamPlanData.getReportProportion(), teamPlanData.getWorkInProgressId(), newXbkId);

            } else if (teamPlanData.getMOMTYPE().equals("2")) {//油包
                //查询派工单ids(除 已完成, 暂停)
                String disId = jdbcutils.getValue(conn, selectDisIdSql, teamPlanData.getEid());
                if (StringUtils.isEmpty(disId)) {
                    disId = updateBJHDispId(teamPlanData, conn,"1");
                }
//                String updateDisSql = "update DGMOMPTDISPATCHORDER set finishednum=qty-nvl(finishednum,0),PRODUCTIONSTATUS='12' where id in (" + getStringIds(disIds) + ")  and processname!='油包'";
//                String selectDisYBSql = "select id from DGMOMPTDISPATCHORDER where id in (" + getStringIds(disIds) + ") and processname like'%油包%'";
//                String updateDisYBSql = "update DGMOMPTDISPATCHORDER set finishednum=qty-nvl(finishednum,0),PRODUCTIONSTATUS='2' where id =?";
//                String updateDisDetailSql = "update DGMOMPTDISPATCHORDERDETAIL set reportqty=DISPATCHNUMBER-nvl(reportqty,0) where dispatchorderid in (" + getStringIds(disIds) + ")";

                //触发质检任务
                Map<String, String> paramMap = new HashMap<>();
                paramMap.put("userName", new UserData().getUserData());
                paramMap.put("userId", new UserData().getUserIDData());
                paramMap.put("dispathId", disId);
                paramMap.put("batNo", teamPlanData.getNOS());
                Integer res00 = jdbcutils.update(conn, SqlUtils.getSaveSql(updateZJSql, paramMap));

                //修改派工单以及派工单明细
//                jdbcutils.update(conn, updateDisSql);
//                TeamPlanData disYB = jdbcutils.getInstance(conn, TeamPlanData.class, updateDisYBSql,disIds.);
                TeamPlanData data = jdbcutils.getInstance(conn, TeamPlanData.class, selectDisDetailIdSql, disId);
                Integer res = jdbcutils.update(conn, updateDisYBSql, disId);
                Integer res1 = jdbcutils.update(conn, updateDisDetailSql, disId);
                // new GenerateQcTaskServiceImpl().generateNormalQcTask(disYB.getID());
                if (res == 0 || res1 == 0)
                    throw new RuntimeException("修改派工单或者明细失败!");
                updateBgData(conn, disId, data, teamPlanData.getMOMTEAMID(), compId.getID(), teamPlanData.getCollaborator(), new ArrayList<>(), teamPlanData.getWorkInProgressId(), "");
            }
            //List<TeamPlanData> orderStatus=jdbcutils.getForList(conn,TeamPlanData.class,selectCompStatusSql,teamPlanData.getPARTNO(),teamPlanData.getJOBNUMBER());
//            if(orderStatus.size()==1&&orderStatus.get(0).getORDERSTATUS().equals("2")){
//                Integer result4=jdbcutils.update(conn,updateSCGLSql,teamPlanData.getJOBNUMBER(),teamPlanData.getPARTNO());
//                if(result4==0){
//                    throw new RuntimeException("报工失败!");
//                }
//            }
            if (result1 == 0) {
                throw new RuntimeException("报工失败!");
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
    private String updateBJHDispId(TeamPlanData teamPlanData, Connection conn,String type) throws RuntimeException{
        String disId;
        String relDisId = jdbcutils.getValue(conn, queryDisIdSql, teamPlanData.getMomCompBatchOrderId(),type);
        if(StringUtils.isEmpty(relDisId))
            throw new RuntimeException("未找到派工单!");
        else {
            disId = relDisId;
            StringBuilder updateBJHDispIdSql = new StringBuilder("update DGMOMPTDGMOMGLLJJSCZXBJH set  MOMDISPATCHLISTID=? where id=? ");
            jdbcutils.update(conn, updateBJHDispIdSql.toString(),relDisId, teamPlanData.getID());
        }
        return disId;
    }
    /**
     * 102水压油包报工
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject reportingWork102(TeamPlanDataVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        LogUtil.error("102水压/油包报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            for (TeamPlanData teamPlanData : vo.getData()) {
                //修改派工单以及派工单明细
                Integer res = jdbcutils.update(conn, updateDisYBSql, teamPlanData.getDID());
//            Integer res1 = jdbcutils.update(conn, updateDisDetailSql, teamPlanData.getDID());
                if (res == 0) {
                    throw new RuntimeException("通过派工单id:" + teamPlanData.getDID() + "修改派工单或派工单明细失败!");
                }

                //判断派工单是否全部完工 则更新部件订单
                TeamPlanData planData = jdbcutils.getInstance(conn, TeamPlanData.class, selectDispDataSql, teamPlanData.getDID());
                BigDecimal count = jdbcutils.getValue(conn, selectDispCountSql, planData.getID(), planData.getPROCESSNO());
                if (count == null || new BigDecimal("0").compareTo(count) == 0)
                    jdbcutils.update(conn, updateSCGLStatutsSql, planData.getID());
                //触发质检任务
//                Map<String, String> paramMap = new HashMap<>();
//                paramMap.put("userName", new UserData().getUserData());
//                paramMap.put("userId", new UserData().getUserIDData());
//                paramMap.put("dispathId", teamPlanData.getDID());
//                paramMap.put("batNo", teamPlanData.getBATCHNO());
//                Integer res2 = jdbcutils.update(conn, SqlUtils.getSaveSql(updateZJSql, paramMap));
//                if (res2 == 0)
//                    throw new RuntimeException("派工单id:" + teamPlanData.getDID() + "触发质检任务失败!");
//            //修改分批数据以及状态
//            Integer res2 = jdbcutils.update(conn, updateCompBatSql, teamPlanData.getID());
//            jdbcutils.update(conn, updateCompBatStatusSql, teamPlanData.getID());
//            if (res2 == 0) {
//                throw new RuntimeException("通过分批id:" + teamPlanData.getID() + "修改分批订单数据失败!");
//            }
//            TeamPlanData data = jdbcutils.getInstance(conn, TeamPlanData.class, selectCompIdByBatId, teamPlanData.getID());
//            //修改零件订单数据以及状态
//            Integer res3 = jdbcutils.update(conn, updateCompNumSql, data.getID());
//            jdbcutils.update(conn, updateCompSql, data.getID());
//            if (res3 == 0) {
//                throw new RuntimeException("通过零件订单id:" + data.getID() + "修改零件订单数据失败!");
//            }
                teamPlanData.getCollaborator().add(new UserData().getUserData());

                //修改在制品数据
                Integer res4 = null;
                XBKData xbkData = jdbcutils.getInstance(conn, XBKData.class, selectXBKDataSql, teamPlanData.getXID());
                if (teamPlanData == null || teamPlanData.getXID() == null)
                    throw new RuntimeException("在制品不足!");

                res4 = jdbcutils.update(conn, updateXBKSql,
                        teamPlanData.getXID());

                Integer res5 = jdbcutils.update(conn, insertXBKSql,
                        UUID.randomUUID().toString(),
                        xbkData.getMOMCOMPONENTDRAWINGNO(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        xbkData.getMOMJOBNUMBER(),
                        1,
                        xbkData.getMOMPARTDRAWINGNUMBER(),
                        StringUtils.isNotEmpty(teamPlanData.getMOMTYPE()) && "2".equals(teamPlanData.getMOMTYPE()) ? "水压" : "油漆",
                        teamPlanData.getBATCHNO(),
                        "1",
                        xbkData.getMOMLENGTH(),
                        StringUtils.isNotEmpty(teamPlanData.getMOMTYPE()) && "2".equals(teamPlanData.getMOMTYPE()) ? "4" : "5",
                        xbkData.getMOMBATCHPRODUCTIONORDERID(),
                        new UserData().getNowTime().toString(),
                        xbkData.getMOMMATERIALQUALITY(),
                        xbkData.getMOMSPECIFICATIONS(),
                        xbkData.getWORKSHOPLD());
                if ((res4 != null && res4 == 0) || res5 == 0) {
                    throw new RuntimeException("通过线边库id:" + teamPlanData.getXID() + "修改线边库数据失败!");
                }
                //更新报工记录
                String bgId = UUID.randomUUID().toString();
                Integer res6 = jdbcutils.update(conn, updateBGMainSql,
                        bgId,
                        teamPlanData.getDID(),
                        "",
                        1,
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        new UserData().getNowTime().toString(),
                        "",
                        "",
                        "");
                if (res6 == 0) {
                    throw new RuntimeException("新增报工记录主表数据失败!");
                }
                for (String s : teamPlanData.getCollaborator()) {
                    Integer res7 = jdbcutils.update(conn, updateBGDetailSql,
                            UUID.randomUUID().toString(),
                            bgId,
                            1,
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            "0",
                            s,
                            teamPlanData.getMOMTEAMID());
                    if (res7 == 0) {
                        throw new RuntimeException("新增报工记录明细数据失败!");
                    }
                }
            }
            LogUtil.error("102水压/油包报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 101水压油包报工
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject reportingWork101(TeamPlanDataVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            for (TeamPlanData teamPlanData : vo.getData()) {
                //修改派工单以及派工单明细
                Integer res = jdbcutils.update(conn, updateDisYBSql, teamPlanData.getDID());
//            Integer res1 = jdbcutils.update(conn, updateDisDetailSql, teamPlanData.getDID());
                if (res == 0) {
                    throw new RuntimeException("通过派工单id:" + teamPlanData.getDID() + "修改派工单或派工单明细失败!");
                }

                //判断派工单是否全部完工 则更新部件订单
                TeamPlanData planData = jdbcutils.getInstance(conn, TeamPlanData.class, selectDispDataSql, teamPlanData.getDID());
                BigDecimal count = jdbcutils.getValue(conn, selectDispCountSql, planData.getID(), planData.getPROCESSNO());
                if (count == null || new BigDecimal("0").compareTo(count) == 0)
                    jdbcutils.update(conn, updateSCGLStatutsSql, planData.getID());
                //触发质检任务
//                Map<String, String> paramMap = new HashMap<>();
//                paramMap.put("userName", new UserData().getUserData());
//                paramMap.put("userId", new UserData().getUserIDData());
//                paramMap.put("dispathId", teamPlanData.getDID());
//                paramMap.put("batNo", teamPlanData.getBATCHNO());
//                Integer res2 = jdbcutils.update(conn, SqlUtils.getSaveSql(updateZJSql, paramMap));
//                if (res2 == 0)
//                    throw new RuntimeException("派工单id:" + teamPlanData.getDID() + "触发质检任务失败!");
//            //修改分批数据以及状态
//            Integer res2 = jdbcutils.update(conn, updateCompBatSql, teamPlanData.getID());
//            jdbcutils.update(conn, updateCompBatStatusSql, teamPlanData.getID());
//            if (res2 == 0) {
//                throw new RuntimeException("通过分批id:" + teamPlanData.getID() + "修改分批订单数据失败!");
//            }
//            TeamPlanData data = jdbcutils.getInstance(conn, TeamPlanData.class, selectCompIdByBatId, teamPlanData.getID());
//            //修改零件订单数据以及状态
//            Integer res3 = jdbcutils.update(conn, updateCompNumSql, data.getID());
//            jdbcutils.update(conn, updateCompSql, data.getID());
//            if (res3 == 0) {
//                throw new RuntimeException("通过零件订单id:" + data.getID() + "修改零件订单数据失败!");
//            }
                teamPlanData.getCollaborator().add(new UserData().getUserData());

                //修改在制品数据
                Integer res4 = null;
                XBKData xbkData = jdbcutils.getInstance(conn, XBKData.class, selectXBKDataSql, teamPlanData.getXID());
                if (teamPlanData == null || teamPlanData.getXID() == null)
                    throw new RuntimeException("在制品不足!");

                res4 = jdbcutils.update(conn, updateXBKSql,
                        teamPlanData.getXID());

                Integer res5 = jdbcutils.update(conn, insertXBKSql,
                        UUID.randomUUID().toString(),
                        xbkData.getMOMCOMPONENTDRAWINGNO(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        xbkData.getMOMJOBNUMBER(),
                        1,
                        xbkData.getMOMPARTDRAWINGNUMBER(),
                        StringUtils.isNotEmpty(teamPlanData.getMOMTYPE()) && "2".equals(teamPlanData.getMOMTYPE()) ? "水压" : "油漆",
                        teamPlanData.getBATCHNO(),
                        "1",
                        xbkData.getMOMLENGTH(),
                        StringUtils.isNotEmpty(teamPlanData.getMOMTYPE()) && "2".equals(teamPlanData.getMOMTYPE()) ? "4" : "5",
                        xbkData.getMOMBATCHPRODUCTIONORDERID(),
                        new UserData().getNowTime().toString(),
                        xbkData.getMOMMATERIALQUALITY(),
                        xbkData.getMOMSPECIFICATIONS(),
                        xbkData.getWORKSHOPLD());
                if ((res4 != null && res4 == 0) || res5 == 0) {
                    throw new RuntimeException("通过线边库id:" + teamPlanData.getXID() + "修改线边库数据失败!");
                }
                //更新报工记录
                String bgId = UUID.randomUUID().toString();
                Integer res6 = jdbcutils.update(conn, updateBGMainSql,
                        bgId,
                        teamPlanData.getDID(),
                        "",
                        1,
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        new UserData().getNowTime().toString(),
                        "",
                        "",
                        "");
                if (res6 == 0) {
                    throw new RuntimeException("新增报工记录主表数据失败!");
                }
                for (String s : teamPlanData.getCollaborator()) {
                    Integer res7 = jdbcutils.update(conn, updateBGDetailSql,
                            UUID.randomUUID().toString(),
                            bgId,
                            1,
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            "0",
                            s,
                            teamPlanData.getMOMTEAMID());
                    if (res7 == 0) {
                        throw new RuntimeException("新增报工记录明细数据失败!");
                    }
                }
            }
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 报工记录
     * @param momjobnumber
     * @param mompartdrawno
     * @return
     */
    @Override
    public JSONObject getBGJLData(String momjobnumber,String mompartdrawno) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报工记录数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ReportData> reportDataList=jdbcutils.getForList(conn,ReportData.class,selectBGJLSql,momjobnumber,mompartdrawno);
            JS.put("data", reportDataList);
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

    /**
     * 撤回
     * @param bgId
     * @return
     */
    @Override
    public JSONObject revoke(String bgId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "撤回数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            // 修改线边库数据
            Integer res = jdbcutils.update(conn, addXBKSqlByBGIdSql,bgId);
            Integer res1 = jdbcutils.update(conn, subXBKSqlByBGIdSql,bgId);
            if (res == 0 || res1 == 0) {
                throw new RuntimeException("修改线边库数据失败!");
            }
            //修改派工单以及派工单明细
            Integer res2 = jdbcutils.update(conn, updateDisYBByBGIdSql,bgId);
            Integer res3 = jdbcutils.update(conn, updateDisDetailByBGIdSql,bgId);

            if (res2 == 0 || res3 == 0) {
                throw new RuntimeException("修改派工单数据失败!");
            }

            //修改班计划
            Integer res4 = jdbcutils.update(conn, updateJHSqlByBGIdSql,bgId);
            if (res4 == 0) {
                throw new RuntimeException("修改班计划数据失败!");
            }

            //删除报工记录
            Integer res5 = jdbcutils.update(conn, deleteBGJLSql,bgId);
            Integer res6 = jdbcutils.update(conn, deleteBGJLDetailSql,bgId);
            if (res5 == 0 || res6 == 0) {
                throw new RuntimeException("撤回报工记录失败!");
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


    //报工更新
    private void updateBgData(Connection conn, String disId, TeamPlanData data, String teamId, String compId, List<String> collaborators,List<BigDecimal> reportProportion,String oldXbkId,String newXbkid) throws Exception {
        java.util.Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        String userId = "";
        String id = UUID.randomUUID().toString();
        //新增报工记录主表数据
        String reportingForWorkMainSql = updateBGMainSql;
        Integer result4 = jdbcutils.update(conn, reportingForWorkMainSql,
                id,
                disId,
                data.getID(),
                data.getMOMPLANQUANTITY().subtract(data.getMOMCOMPLETEDQUANTITY()),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                "0",
                new UserData().getNowTime().toString(),
                compId,
                oldXbkId,
                newXbkid
        );
        if (result4 == 0) {
            throw new RuntimeException("新增切法报工记录主表数据失败!");
        }

//        collaborators.add(new UserData().getUserIDData());
        for (int i = 0; i < collaborators.size(); i++) {
            String mxid = UUID.randomUUID().toString();
            //新增报工记录明细数据
            String reportingForWorkDetailSql = updateBGDetailSql;
            Integer result5=1;
            if(reportProportion!=null&&reportProportion.size()>0)
                result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, id, reportProportion.get(i).toString(), new UserData().getUserData(), new UserData().getNowTime().toString(), "0", collaborators.get(i), teamId);
            else
                result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, id,data.getMOMPLANQUANTITY().subtract(data.getMOMCOMPLETEDQUANTITY()) , new UserData().getUserData(), new UserData().getNowTime().toString(), "0", collaborators.get(i), teamId);
            if (result5 == 0) {
                throw new RuntimeException("新增切法报工记录明细表数据失败！");
            }
        }

    }


    /**
     * 获取零件图号以及在制品id
     *
     * @param jobNumber
     * @param patNo
     * @param status
     * @return
     */
    @Override
    public JSONObject getCompNoData(String jobNumber, String patNo, String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取部件图号数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<XBKData> xbkData = new ArrayList<>();

            //水压（1）油包（2）
            if (status.equals("1")) {
                xbkData = jdbcutils.getForList(conn, XBKData.class, compNoSql, jobNumber, patNo, 2);
            } else if (status.equals("2")) {
                xbkData = jdbcutils.getForList(conn, XBKData.class, compNoSql, jobNumber, patNo, 3);
            }
//            if (xbkData != null && xbkData.size() > 0) {
//                for (int i = 0; i < xbkData.size(); i++) {
//                    XBKData id = jdbcutils.getInstance(conn, XBKData.class, selectJId, jobNumber, patNo, xbkData.get(i).getNOS(), xbkData.get(i).getMOMPARTDRAWINGNUMBER(), status);
//                    xbkData.get(i).setJID(id.getID());
//                }
//            }
            JS.put("data", xbkData);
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


    /**
     * 计划撤回
     */
    @Override
    public JSONObject revokePlan(List<String> momPartOrderIds) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>开始撤回水压油包计划数据, 输入参数: {}", momPartOrderIds);
                if(CollectionUtil.isEmpty(momPartOrderIds))
                    throw new IllegalArgumentException("参数不正确,请检查参数!!!");
                for (String momPartOrderId: momPartOrderIds) {
                    //查询已报工的分批订单id
                    List<Map<String, Object>> completedBatchData = JDBCUtils.queryForList(conn, selectCompletedBatchDataSql, momPartOrderId);

                    //提取已报工的分批订单ID列表
                    List<String> completedBatchIds = completedBatchData.stream()
                            .map(item -> (String) item.get("momCompBatchOrderId"))
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());

                    log.info("部件订单ID: {}, 已报工的分批订单ID数量: {}, IDs: {}",
                            momPartOrderId, completedBatchIds.size(), completedBatchIds);

                    //更新派工单派发数量以及状态 - 排除已报工的分批订单
                    Integer updateDisRes;
                    if(CollectionUtil.isEmpty(completedBatchIds)){
                        updateDisRes = JDBCUtils.update(conn, updateDisOrderSql, momPartOrderId);
                    } else {
                        String excludeIdsStr = completedBatchIds.stream()
                                .map(id -> "'" + id + "'")
                                .collect(Collectors.joining(","));
                        String sql = updateDisOrderSqlWithExclude.replace("{excludeIds}", excludeIdsStr);
                        updateDisRes = JDBCUtils.update(conn, sql, momPartOrderId);
                    }
                    log.info("更新派工单主表结果: {}", updateDisRes);

                    //删除派工单明细数据 - 排除已报工的分批订单
                    if(CollectionUtil.isEmpty(completedBatchIds)){
                        JDBCUtils.update(conn, deleteDisOrderDetailSql, momPartOrderId);
                    } else {
                        String excludeIdsStr = completedBatchIds.stream()
                                .map(id -> "'" + id + "'")
                                .collect(Collectors.joining(","));
                        String sql = deleteDisOrderDetailSqlWithExclude.replace("{excludeIds}", excludeIdsStr);
                        JDBCUtils.update(conn, sql, momPartOrderId);
                    }

                    //撤回水压油包班计划表数据 - 排除已报工的分批订单
                    Integer res;
                    if(CollectionUtil.isEmpty(completedBatchIds)){
                        res = JDBCUtils.update(conn, deleteJHDataSql, momPartOrderId);
                    } else {
                        String excludeIdsStr = completedBatchIds.stream()
                                .map(id -> "'" + id + "'")
                                .collect(Collectors.joining(","));
                        String sql = deleteJHDataSqlWithExclude.replace("{excludeIds}", excludeIdsStr);
                        res = JDBCUtils.update(conn, sql, momPartOrderId);
                    }
                    log.info("更新班计划表结果: {}", res);

                    //更新零件订单的isshipped(发运状态)=0，根据分批订单中的零件订单id去更新-排除已报工的分批订单
                    Integer updateCompOrderRes;
                    if(CollectionUtil.isEmpty(completedBatchIds)){
                        String updateCompOrderSql = "UPDATE DGMOMPTCOMPONENTORDER SET ISSHIPPED = '0', SHIPPEDTIME = NULL WHERE ID IN (SELECT DISTINCT COMPONENTORDERID FROM DGMOMPTCOMPONENTBATCHORDER WHERE PARTORDERPLANID = ? AND YBSYSTATUS = '1')";
                        updateCompOrderRes = JDBCUtils.update(conn, updateCompOrderSql, momPartOrderId);
                    } else {
                        String excludeIdsStr = completedBatchIds.stream()
                                .map(id -> "'" + id + "'")
                                .collect(Collectors.joining(","));
                        String sql = "UPDATE DGMOMPTCOMPONENTORDER SET ISSHIPPED = '0', SHIPPEDTIME = NULL WHERE ID IN (SELECT DISTINCT COMPONENTORDERID FROM DGMOMPTCOMPONENTBATCHORDER WHERE PARTORDERPLANID = ? AND YBSYSTATUS = '1' AND ID NOT IN ({excludeIds}))".replace("{excludeIds}", excludeIdsStr);
                        updateCompOrderRes = JDBCUtils.update(conn, sql, momPartOrderId);
                    }
                    log.info("更新零件订单发运状态结果: {}", updateCompOrderRes);

                    //撤回水压油包计划分批表数据 - 排除已报工的分批订单
                    Integer res1;
                    if(CollectionUtil.isEmpty(completedBatchIds)){
                        res1 = JDBCUtils.update(conn, updateCompBatchDataSql, momPartOrderId);
                    } else {
                        String excludeIdsStr = completedBatchIds.stream()
                                .map(id -> "'" + id + "'")
                                .collect(Collectors.joining(","));
                        String sql = updateCompBatchDataSqlWithExclude.replace("{excludeIds}", excludeIdsStr);
                        res1 = JDBCUtils.update(conn, sql, momPartOrderId);
                    }
                    log.info("更新分批表数据结果: {}", res1);
                }
                JS.put("info", "撤回水压油包计划数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>撤回水压油包计划结束");
            }
            return JS;
        });
    }

    public static final String deleteDisOrderDetailSql = "UPDATE DGMOMPTDISPATCHORDERDETAIL  " +
            " SET HASDELETED = '1' " +
            "WHERE " +
            " DISPATCHORDERID IN ( SELECT MOMDISPATCHLISTID FROM DGMOMPTDGMOMGLLJJSCZXBJH WHERE MOMPARTORDERID =? and momdatastate='0' )";
    public static final String deleteJHDataSql = "update DGMOMPTDGMOMGLLJJSCZXBJH set momdatastate='1' where MOMPARTORDERID=? ";
    public static final String updateCompBatchDataSql = "UPDATE  DGMOMPTCOMPONENTBATCHORDER SET YBSYSTATUS='0' WHERE PARTORDERPLANID=? AND YBSYSTATUS='1' ";
    public static final String updateDisOrderSql = "UPDATE DGMOMPTDISPATCHORDER  " +
            "SET TEAMPLANFINISHQTY = 0," +
            "PLANSTATUS = '0' " +
            "WHERE " +
            " ID IN ( SELECT MOMDISPATCHLISTID FROM DGMOMPTDGMOMGLLJJSCZXBJH WHERE MOMPARTORDERID =? and momdatastate='0')";

    public static final String deleteBGJLSql="update DGMOMPTDGMOMGLSCZXBZBG set momdatastate=1 where id=?";
    public static final String deleteBGJLDetailSql="update DGMOMPTDGMOMHQYBZBGDMX set momdatastate=1 where parentid=?";
    public static final String updateDisYBByBGIdSql = "update DGMOMPTDISPATCHORDER set finishednum=nvl(finishednum,0)-1,PRODUCTIONSTATUS='0' where id=(select MOMDISPATCHORDER from DGMOMPTDGMOMGLSCZXBZBG where id=? ) ";
    public static final String updateDisDetailByBGIdSql = "update DGMOMPTDISPATCHORDERDETAIL set reportqty=nvl(reportqty,0)-1 where dispatchorderid =(select MOMDISPATCHORDER from DGMOMPTDGMOMGLSCZXBZBG where id=? ) ";
    public static final String updateJHSqlByBGIdSql="update DGMOMPTDGMOMGLLJJSCZXBJH set MomCompletedQuantity=MomCompletedQuantity-1 where momdispatchlistid=(select MOMDISPATCHORDER from DGMOMPTDGMOMGLSCZXBZBG where id=? )";
    public static final String addXBKSqlByBGIdSql="update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+1 where id=(select momby14 from DGMOMPTDGMOMGLSCZXBZBG where id=? )";
    public static final String subXBKSqlByBGIdSql="update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-1 where id=(select momby15 from DGMOMPTDGMOMGLSCZXBZBG where id=?) and momnumber>0";
    public static final String selectBGJLSql="SELECT " +
            " bg.id," +
            " er.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " TO_CHAR( bg.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd HH24:MI:SS' ) reportTime, " +
            " xbk.mombatchno mombatno," +
            " REGEXP_REPLACE( LISTAGG ( u.NAME_CHS, ',' ) WITHIN GROUP ( ORDER BY bg.MOMCREATEEDIT_CREATEDON ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) Reporter, " +
            "  REGEXP_REPLACE( LISTAGG ( to_char(mx.MOMCOMPLETEDQUANTNO,'fm9999990.00'), ';' ) WITHIN GROUP ( ORDER BY bg.MOMCREATEEDIT_CREATEDON ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) REPORTPROPORTION " +
            "FROM " +
            " DGMOMPTDGMOMGLSCZXBZBG bg " +
            " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX mx ON mx.PARENTID = bg.id  " +
            "  LEFT JOIN GSPUSER u ON u.id = mx.MOMEMPLOYEEID  " +
            "  LEFT JOIN DGMOMPTCOMPONENTORDER er on er.id=bg.MOMCOMPONENTORDERID" +
            "  LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk on bg.momby15=xbk.id " +
            "WHERE " +
            " bg.momby15 in( select id from DGMOMPTDGMOMGLLJEJKGLXBK where momjobnumber=? and MOMCOMPONENTDRAWINGNO=? and MOMMATERIALFORM=4) " +
            " AND bg.MOMDATASTATE =0 " +
            " AND er.HASDELETED=0" +
            " group by" +
            " bg.id,er.COMPONENTDRAWINGNUMBER,bg.MOMCREATEEDIT_CREATEDON,xbk.mombatchno " +
            " order by bg.MOMCREATEEDIT_CREATEDON DESC ";
    public static final String selectXBKDataSql = "select MOMCOMPONENTDRAWINGNO,MOMBATCHPRODUCTIONORDERID,MOMJOBNUMBER,MOMPARTDRAWINGNUMBER,MOMLENGTH,MOMMATERIALQUALITY,MOMSPECIFICATIONS,workshopld from DGMOMPTDGMOMGLLJEJKGLXBK where id=? and MomNumber>0";
    public static final String insertXBKSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            " ID, " +
            " MOMCOMPONENTDRAWINGNO, " +
            " MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            " MOMJOBNUMBER," +
            " MOMNUMBER," +
            " MOMPARTDRAWINGNUMBER," +
            " MOMRELATEDPROCESSES," +
            " MOMBATCHNO," +
            " MOMMATERIALTYPE," +
            " MOMLENGTH," +
            "MOMMATERIALFORM," +
            "MOMBATCHPRODUCTIONORDERID," +
            " VERSION," +
            "MOMMATERIALQUALITY," +
            "MOMSPECIFICATIONS," +
            "workshopld)" +
            " values(?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
    public static final String updateXBKSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-1 where id=? ";
    public static final String selectCompIdByBatId = "select COMPONENTORDERID id from DGMOMPTCOMPONENTBATCHORDER where id=?";
    public static final String updateBGMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMCOMPONENTORDERID," +
            "momby14," +
            "MOMBY15 " +
            ")  values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?) ";
    public static final String updateBGDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID," +
            "MOMTEAMGROUP) " +
            "values (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
    public static final String selectJId = "SELECT distinct " +
            " jh.id" +
            " FROM" +
            "    DGMOMPTDGMOMGLLJJSCZXBJH jh," +
            "    DGMOMPTDISPATCHORDER er" +
            " WHERE" +
            "        jh.MOMDISPATCHLISTID=er.id" +
            "  AND er.JOBNUMBER=?" +
            "  AND er.PARTSDRAWINGNUMBER=?" +
            "  AND er.BATCHNO=?" +
            "  AND er.COMPONENTDRAWINGNUMBER=?" +
            "  AND jh.MOMTYPE=? ";
    public static final String selectDisDetailIdSql = "select id,reportqty MOMCOMPLETEDQUANTITY,DISPATCHNUMBER MOMPLANQUANTITY from DGMOMPTDISPATCHORDERDETAIL where dispatchorderid=?";
    public static final String updateSCGLSql = "update DGMOMPTDGMOMGLCLFSCGL set MOMBY1='3' where MOMJOBNUMBER=? and MOMPARTSDRAWINGNUMBER=? and HASDELETED='0'";
    public static final String updateCompNumSql = "update DGMOMPTCOMPONENTORDER set FINISHQTY=nvl(FINISHQTY,0)+1 where id=? and qty>FINISHQTY";
    public static final String updateCompSql = "update DGMOMPTCOMPONENTORDER set ORDERSTATUS='2' where id=? and FINISHQTY=QTY";
    public static final String updateCompBatSql = "update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS='1' , FINISHQTY=nvl(FINISHQTY,0)+1 where id=? and qty>FINISHQTY";
    public static final String updateCompBatStatusSql = "update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS='2'  where id=? and qty=FINISHQTY";

    public static final String updateDisDetailSql = "update DGMOMPTDISPATCHORDERDETAIL set reportqty=DISPATCHNUMBER-nvl(reportqty,0) where dispatchorderid =? and DISPATCHNUMBER>reportqty";
    public static final String updateDisSql = "update DGMOMPTDISPATCHORDER set finishednum=qty-nvl(finishednum,0),PRODUCTIONSTATUS='12' where id =? ";
    public static final String updateDisYBSql = "update DGMOMPTDISPATCHORDER set finishednum=nvl(finishednum,0)+1,PRODUCTIONSTATUS='2' where id =? and qty>finishednum";
    public static final String selectDispDataSql = "SELECT PARTORDERPLANID ID, PROCESSNO FROM DGMOMPTDISPATCHORDER WHERE id = ?";
    public static final String selectDispCountSql = "SELECT count(*)  FROM DGMOMPTDISPATCHORDER WHERE PARTORDERPLANID=? and PROCESSNO=? and qty>finishednum";
    public static final String updateSCGLStatutsSql = "update DGMOMPTDGMOMGLCLFSCGL set momby1='2' where id=? ";
    public static final String selectDisIdsSql = "SELECT DISTINCT " +
            " er.id " +
            "FROM " +
            " DGMOMPTDISPATCHORDER er " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJSCZXBJH jh ON jh.MOMDISPATCHLISTID = er.id " +
            "   LEFT JOIN DGMOMPTDGMOMGLSYMZZPPZ PZ ON PZ.MOMFACTORYID = er.MOMWORKSHOPLD" +
            "   LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS ES ON ES.ID=PZ.MOMSTANDARDPROCESSID" +
            " WHERE " +
            " er.BATCHCOMPONENTORDERID = ?" +
            " and ER.PROCESSNO=ES.MOMPROCESSCODE" +
            " and pz.MOMPROCESSTYPE='1'";
    //水压派工单
    public static final String selectDisIdSql = "SELECT DISTINCT " +
            " er.id " +
            "FROM " +
            " DGMOMPTDISPATCHORDER er " +
            " WHERE " +
            " er.id = ? and er.hasdeleted='0' " ;
    public static final String queryDisIdSql = "select id from (SELECT DISTINCT " +
            " er.id,er.MOMCREATEEDIT_CREATEDON " +
            "FROM " +
            " DGMOMPTDISPATCHORDER er " +
            "   LEFT JOIN DGMOMPTDGMOMGLSYMZZPPZ PZ ON PZ.MOMFACTORYID = er.MOMWORKSHOPLD and pz.MOMDATASTATE='0' " +
            "   LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS ES ON ES.ID=PZ.MOMSTANDARDPROCESSID" +
            " WHERE " +
            " er.BATCHCOMPONENTORDERID = ?" +
            " and er.hasdeleted='0'" +
            " and ER.PROCESSNO=ES.MOMPROCESSCODE" +
            " and pz.MOMPROCESSTYPE= ? order by er.MOMCREATEEDIT_CREATEDON ) WHERE ROWNUM = 1 ";
    public static final String selectCompBatIdSql = "SELECT id  FROM DGMOMPTCOMPONENTBATCHORDER  WHERE id = ? " +
//            "and ORDERSTATUS!='2'" +
            " and YBSYSTATUS='1' ";
    public static final String selectCompIdSql = "SELECT id FROM DGMOMPTCOMPONENTORDER WHERE id=(SELECT COMPONENTORDERID  FROM DGMOMPTCOMPONENTBATCHORDER  WHERE id = ?) and qty>FINISHQTY " +
//            "AND LJLB IS NULL "
            " AND (LJLB not in('次大屏','小屏','管段','管圈','弯管','孔组件') or LJLB IS NULL) and hasdeleted=0 and ORDERSTATUS!='2'";
    public static final String selectCompStatusSql = "SELECT DISTINCT ORDERSTATUS FROM DGMOMPTCOMPONENTORDER WHERE COMPONENTDRAWINGNAME LIKE '%管屏%' AND PARTSDRAWINGNUMBER = ?  AND JOBNUMBER = ? AND LJLB IS NULL";
    public static final String compNoSql = "SELECT " +
            " id, " +
            " mompartdrawingnumber, " +
            " nos  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " id, " +
            " mompartdrawingnumber, " +
            " MOMBATCHNO nos, " +
            " row_number ( ) over ( partition BY MOMBATCHNO,mompartdrawingnumber ORDER BY MOMBATCHNO ) AS rnum  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            " WHERE " +
            " MOMJOBNUMBER = ?  " +
            " AND MomComponentDrawingNo = ?  " +
            " AND MOMNUMBER > 0  " +
            " AND momdatastate = 0  " +
            " AND MOMMATERIALFORM IN ( SELECT MOMZZPFORM FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMFACTORYID = 'ba78a506-8f9f-49d3-8632-e548746c7b56' AND MOMPROCESSTYPE = ? AND MOMDATASTATE = 0 )  " +
            " )  " +
            "WHERE " +
            " rnum = 1  " +
            "ORDER BY " +
            " to_number( " +
            " SUBSTR( " +
            "  mompartdrawingnumber, " +
            "  INSTR( mompartdrawingnumber, '-', 1, 1 ) + 1, " +
            "  INSTR( mompartdrawingnumber, '-', 1, 2 ) - INSTR( mompartdrawingnumber, '-', 1, 1 ) - 1  " +
            " )  " +
            " ), " +
            " TO_NUMBER( regexp_replace( nos, '#', '' ) ) ASC ";
    public static final String updateZJSql = "UPDATE DGMOMPTWELDQCTASK  " +
            "SET " +
            "declaranter = #{userName}, " +
            "declaranterId = #{userId}, " +
            "declarantTime = SYSDATE, " +
            "dispatchWorker = #{userName}, " +
            "dispatchWorkerId = #{userId}, " +
            "dispatchTime = SYSDATE, " +
            "TASKSTATUS = '2', " +
            "assemblyBatchNo=#{batNo} " +
            "WHERE " +
            " DISPATCHORDERID = #{dispathId}  " +
            " AND QCTASKTYPE IN ( 2, 3, 4, 6 )" +
            " AND TASKSTATUS ='11' ";

    public static final String selectCompletedBatchDataSql = "select" +
            "  momCompBatchOrderId mom_comp_batch_order_id " +
            " from  DGMOMPTDGMOMGLLJJSCZXBJH " +
            " where  " +
            "MOMPARTORDERID =? and momdatastate='0' and MomCompletedQuantity>0 ";


    public static final String deleteDisOrderDetailSqlWithExclude = "UPDATE DGMOMPTDISPATCHORDERDETAIL  " +
            " SET HASDELETED = '1' " +
            "WHERE " +
            " DISPATCHORDERID IN ( SELECT MOMDISPATCHLISTID FROM DGMOMPTDGMOMGLLJJSCZXBJH WHERE MOMPARTORDERID =? and momdatastate='0' AND MOMCOMPBATCHORDERID NOT IN ({excludeIds}) )";


    public static final String deleteJHDataSqlWithExclude = "update DGMOMPTDGMOMGLLJJSCZXBJH set momdatastate='1' where MOMPARTORDERID=? AND MOMCOMPBATCHORDERID NOT IN ({excludeIds}) ";

    public static final String updateCompBatchDataSqlWithExclude = "UPDATE  DGMOMPTCOMPONENTBATCHORDER SET YBSYSTATUS='0' WHERE PARTORDERPLANID=? AND YBSYSTATUS='1' AND ID NOT IN ({excludeIds}) ";


    public static final String updateDisOrderSqlWithExclude = "UPDATE DGMOMPTDISPATCHORDER  " +
            "SET TEAMPLANFINISHQTY = 0," +
            "PLANSTATUS = '0' " +
            "WHERE " +
            " ID IN ( SELECT MOMDISPATCHLISTID FROM DGMOMPTDGMOMGLLJJSCZXBJH WHERE MOMPARTORDERID =? and momdatastate='0' AND MOMCOMPBATCHORDERID NOT IN ({excludeIds}))";

}
