package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.GasCutting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.ReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.GasCuttingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql.GasCuttingDataSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.SqlUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/17$
 * @see
 */
@Service
public class GasCuttingServiceImpl implements GasCuttingService {
    JDBCUtils jdbcutils = new JDBCUtils();

    @Override
    public JSONObject selectGasCuttingListData(GasCutting gasCutting) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取气割首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //首页气割数据------------------------------------------------------------------------------
            String dataSql = GasCuttingDataSql.pageDataSql(GasCuttingDataSql.conditionalQuerySqlNew(selectGasCuttingListDataSql, gasCutting, "MOMJOBNUMBER", "MOMPARTSDRAWINGNUMBER", "MOMPARTSDRAWINGNAME"), gasCutting.getPageSize(), gasCutting.getCurrentPage());
            List<GasCutting> list = jdbcutils.getForList(conn, GasCutting.class, dataSql, Number.ZERO.getNumber(), Number.THREE.getNumber());
            //数据总数-----------------------------------------------------------------------------------
            String countSql = GasCuttingDataSql.countDataSql(GasCuttingDataSql.conditionalQuerySqlNew(selectGasCuttingListDataSql, gasCutting, "MOMJOBNUMBER", "MOMPARTSDRAWINGNUMBER", "MOMPARTSDRAWINGNAME"));
            BigDecimal totality = jdbcutils.getValue(conn, countSql, Number.ZERO.getNumber(), Number.THREE.getNumber());
            JS.put("data", list == null ? new ArrayList<>() : list);
            JS.put("totality", totality == null ? 0 : totality);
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
    public JSONObject selectGasCuttingDetailListData(GasCutting gasCutting) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取气割明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //气割明细数据------------------------------------------------------------------------------
            String dataSql = GasCuttingDataSql.pageDataSql(GasCuttingDataSql.conditionalQuerySqlNew(selectGasCuttingDetailListDataSql, gasCutting), gasCutting.getPageSize(), gasCutting.getCurrentPage());
            List<GasCutting> list = jdbcutils.getForList(conn, GasCutting.class, dataSql, Number.ZERO.getNumber(), Number.THREE.getNumber());
            for (int i = 0; i < list.size(); i++) {
                GasCutting headcountZDH = jdbcutils.getInstance(conn, GasCutting.class, new GasCuttingDataSql().getHeadCountZDHSql(), list.get(i).getBID());
                GasCutting headcountWG = jdbcutils.getInstance(conn, GasCutting.class, new GasCuttingDataSql().getHeadCountWGSql(), list.get(i).getBID());
                if (headcountZDH == null || headcountZDH.getHEADCOUNT() == null)
                    headcountZDH.setHEADCOUNT(new BigDecimal("0"));
                if (headcountWG == null || headcountWG.getHEADCOUNT() == null)
                    headcountWG.setHEADCOUNT(new BigDecimal("0"));
                list.get(i).setHEADCOUNT(headcountZDH.getHEADCOUNT().add(headcountWG.getHEADCOUNT()));
            }
            if (list != null && list.size() > 0)
                list = list.stream()
//                        .filter(t->t.getHEADCOUNT().compareTo(new BigDecimal("0"))==1)
                        .map(detail -> {
//                    if (StringUtils.isNotEmpty(detail.getGYBZ()) && StringUtils.isNotEmpty(detail.getMOMMATERIALFORM()) && detail.getGYBZ().equals("R") && detail.getMOMMATERIALFORM().equals("2")) {
//                        detail.setMOMNUMBER(new BigDecimal(Number.ZERO.getNumber()));
//                        detail.setCanstatus(Number.ZERO.getNumber());
//                    } else
                            if (new BigDecimal(Number.ZERO.getNumber()).compareTo(detail.getMOMNUMBER()) == -1) {
                                detail.setCanstatus(Number.FIRST.getNumber());
                            } else
                                detail.setCanstatus(Number.ZERO.getNumber());
                            if (detail.getHEADCOUNT() == null)
                                detail.setHEADCOUNT(new BigDecimal("0"));
                            return detail;
                        }).collect(Collectors.toList());
            //数据总数-----------------------------------------------------------------------------------
            String countSql = GasCuttingDataSql.countDataSql(GasCuttingDataSql.conditionalQuerySqlNew(selectGasCuttingDetailListDataSql, gasCutting));
            BigDecimal totality = jdbcutils.getValue(conn, countSql, Number.ZERO.getNumber(), Number.THREE.getNumber());
            JS.put("data", list == null ? new ArrayList<GasCutting>() : list);
            JS.put("totality", totality == null ? 0 : totality);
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
    public JSONObject reportingGasCuttingData(GasCutting gasCutting) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        LogUtil.error("气割报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            GasCutting cutting = jdbcutils.getInstance(conn, GasCutting.class, selectHSQtySql, gasCutting.getID());
            if (gasCutting.getHEADCOUNT().compareTo(new BigDecimal("0"))==1&&cutting.getMOMCOMPHEADCOUNT().add(gasCutting.getQty()).compareTo(gasCutting.getHEADCOUNT()) > 0)
                throw new RuntimeException("报工数量大于可报工量!");
            Integer result00 = jdbcutils.update(conn, updateJHHSSql, gasCutting.getQty(), gasCutting.getID());
            if (result00 == 0)
                throw new RuntimeException("报工失败!");

            //查找分批id
            String bId = jdbcutils.getValue(conn,  selectBatIdSql, gasCutting.getDID());

            //触发质检任务
            Map<String, String> paramMap = new HashMap<>();
            paramMap.put("userName", new UserData().getUserData());
            paramMap.put("userId", new UserData().getUserIDData());
            paramMap.put("dispathId", gasCutting.getDID());
            paramMap.put("batNo", "");
            Integer res00 = jdbcutils.update(conn, SqlUtils.getSaveSql(TeamPlanServiceImpl.updateZJSql, paramMap));

            //查找派工单明细id
            GasCutting detailId = jdbcutils.getInstance(conn, GasCutting.class, selectDisDetailSql, gasCutting.getDID());
            //查找零件id
            GasCutting cId = jdbcutils.getInstance(conn, GasCutting.class, selectCompIdSql, gasCutting.getDID());
            GasCutting cutting1 = jdbcutils.getInstance(conn, GasCutting.class, selectHSQtySql, gasCutting.getID());
            if (gasCutting.getHEADCOUNT().compareTo(new BigDecimal("0"))==1&&cutting1.getMOMCOMPHEADCOUNT().compareTo(gasCutting.getHEADCOUNT()) >= 0) {
                //修改班计划数量-----------------------------------------------------------------------------
                Integer result = jdbcutils.update(conn, updateJHSql, gasCutting.getID());
                //调光明接口===================================================
//                List<String> users=new ArrayList<>();
//                users.add(new UserData().getUserIDData());
//                if(gasCutting.getCollaborator()!=null&&gasCutting.getCollaborator().length>0)
//                    for (int i = 0; i < gasCutting.getCollaborator().length ; i++) {
//                        users.add(gasCutting.getCollaborator()[i]);
//                    }
//                List<Object> list1 = PublicStatisticsMethods.getInstance().encapsulatingData(gasCutting.getDID(), users);
//                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list1);
//                if (codeNum.equals("5000"))
//                    throw new RuntimeException("调用统计报工人员接口失败");
                //修改派工单完成量
                Integer result1 = jdbcutils.update(conn, updateDisQtySql, gasCutting.getDID());
                //修改派工单状态
                Integer result2 = jdbcutils.update(conn, updateDisStatusSql, Number.TWO.getNumber(), gasCutting.getDID());
                //jdbcutils.update(conn, updateDisStatusAllSql, Number.TWO.getNumber(), finishedEdge.getDID());
                //修改分批表完成量
                //Integer result3 = jdbcutils.update(conn, updateBatQtySql, bId.getID());
                //修改分批表状态
                //Integer result4 = jdbcutils.update(conn, updateBatStatusSql, Number.TWO.getNumber(), bId.getID());
                //jdbcutils.update(conn, updateBatStatusAllSql, Number.TWO.getNumber(), bId.getID());

                //修改零件订单表完成量
                //Integer result5 = jdbcutils.update(conn, updateCompQtySql, cId.getID());
                //修改零件订单表状态
                //Integer result6 = jdbcutils.update(conn, updateCompStatusSql, Number.TWO.getNumber(), cId.getID());
                //jdbcutils.update(conn, updateCompStatusAllSql, Number.TWO.getNumber(), cId.getID());

                //修改派工单明细完成量
                Integer result7 = jdbcutils.update(conn, updateDisDetailQtySql, detailId.getID());
                //修改派工单明细状态
                Integer result8 = jdbcutils.update(conn, updateDisDetailStatusSql, Number.TWO.getNumber(), detailId.getID());
                //jdbcutils.update(conn, updateDisDetailStatusAllSql, Number.TWO.getNumber(), detailId.getID());
                //修改在制品库存量
                Integer result9 = jdbcutils.update(conn, updateXBKQtySql, new BigDecimal("1"), gasCutting.getXID());
                BigDecimal count = jdbcutils.getValue(conn, selectXBKCountSql, gasCutting.getMOMJOBNUMBER(), gasCutting.getMOMPARTSDRAWINGNUMBER(), gasCutting.getCOMPONENTDRAWINGNUMBER(), "气割", gasCutting.getNOS());
                Integer result10 = 0;
                if (new BigDecimal("1").compareTo(count) == 0) {
                    result10 = jdbcutils.update(conn, updateXBKQtyByQuerySql, new BigDecimal("1"), gasCutting.getMOMJOBNUMBER(), gasCutting.getMOMPARTSDRAWINGNUMBER(), gasCutting.getCOMPONENTDRAWINGNUMBER(), "气割", gasCutting.getNOS());
                } else {
                    result10 = jdbcutils.update(conn, insertXBKSql, UUID.randomUUID().toString(),
                            gasCutting.getNOS(),
                            bId,
                            gasCutting.getMOMPARTSDRAWINGNUMBER(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            gasCutting.getMOMJOBNUMBER(),
                            new BigDecimal("1"),
                            gasCutting.getCOMPONENTDRAWINGNUMBER(),
                            "气割",
                            gasCutting.getMOMLENGTH()!=null?gasCutting.getMOMLENGTH():new BigDecimal("0"),
                            gasCutting.getMOMMATERIALFORM(),
                            new UserData().getNowTime().toString()
                    );
                }
                if (result == 0 || result1 == 0 || result2 == 0 || result7 == 0 || result8 == 0 || result9 == 0 || result10 == 0)
                    throw new RuntimeException("报工失败！");
            }
            //报工记录
            String id = UUID.randomUUID().toString();
            Integer result11 = jdbcutils.update(conn, reportingForWorBGkMainSql,
                    id,
                    gasCutting.getDID(),
                    detailId.getID(),
                    gasCutting.getQty(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    new UserData().getNowTime().toString(),
                    cId.getID());

            if (gasCutting.getCollaborator() != null && gasCutting.getCollaborator().length > 0)
                for (int i = 0; i < gasCutting.getCollaborator().length + 1; i++) {
                    String userId = new UserData().getUserIDData();

                    GasCutting teamIds = jdbcutils.getInstance(conn, GasCutting.class, getBZIdSql, userId);
                    String teamId = teamIds == null ? "" : teamIds.getID();
                    if (i == gasCutting.getCollaborator().length) {
                    } else {
                        userId = gasCutting.getCollaborator()[i];
                        teamId = gasCutting.getTeamIds()[i];
                    }
                    Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, gasCutting.getQty(), new UserData().getUserData(), new UserData().getNowTime().toString(), "0", userId, teamId);
                    if (result11 == 0 || result12 == 0)
                        throw new RuntimeException("报工失败！");
                }
            else {
                String userId = new UserData().getUserIDData();
                GasCutting teamIds = jdbcutils.getInstance(conn, GasCutting.class, getBZIdSql, userId);
                if (teamIds != null) {
                    String teamId = teamIds.getID();

                    Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, gasCutting.getQty(), new UserData().getUserData(), new UserData().getNowTime().toString(), "0", userId, teamId);
                    if (result11 == 0 || result12 == 0)
                        throw new RuntimeException("报工失败！");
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
            LogUtil.error("加工坡口报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject completedGasCuttingData(GasCutting gasCutting) {
        JSONObject JS = new JSONObject();
        JS.put("info", "完工成功!");
        JS.put("status", 200);
        Connection conn = null;
        LogUtil.error("气割完工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            Integer result00 = jdbcutils.update(conn, updateJHHSSql, gasCutting.getQty(), gasCutting.getID());
            if (result00 == 0)
                throw new RuntimeException("报工失败!");

            //查找分批id
            String bId = jdbcutils.getValue(conn,  selectBatIdSql, gasCutting.getDID());
            //查找派工单明细id
            GasCutting detailId = jdbcutils.getInstance(conn, GasCutting.class, selectDisDetailSql, gasCutting.getDID());
            //查找零件id
            GasCutting cId = jdbcutils.getInstance(conn, GasCutting.class, selectCompIdSql, gasCutting.getDID());
            GasCutting cutting1 = jdbcutils.getInstance(conn, GasCutting.class, selectHSQtySql, gasCutting.getID());
            if (cutting1.getMOMCOMPHEADCOUNT() == null)
                cutting1.setMOMCOMPHEADCOUNT(new BigDecimal("0"));
            if (cutting1.getMOMCOMPHEADCOUNT().compareTo(gasCutting.getHEADCOUNT()) >= 0) {
                //修改班计划数量-----------------------------------------------------------------------------
                Integer result = jdbcutils.update(conn, updateJHSql, gasCutting.getID());

                //修改派工单完成量
                Integer result1 = jdbcutils.update(conn, updateDisQtySql, gasCutting.getDID());
                //修改派工单状态
                Integer result2 = jdbcutils.update(conn, updateDisStatusSql, Number.TWO.getNumber(), gasCutting.getDID());


                //修改派工单明细完成量
                Integer result7 = jdbcutils.update(conn, updateDisDetailQtySql, detailId.getID());
                //修改派工单明细状态
                Integer result8 = jdbcutils.update(conn, updateDisDetailStatusSql, Number.TWO.getNumber(), detailId.getID());
                //jdbcutils.update(conn, updateDisDetailStatusAllSql, Number.TWO.getNumber(), detailId.getID());
                //修改在制品库存量
                Integer result9 = jdbcutils.update(conn, updateXBKQtySql, new BigDecimal("1"), gasCutting.getXID());
                BigDecimal count = jdbcutils.getValue(conn, selectXBKCountSql, gasCutting.getMOMJOBNUMBER(), gasCutting.getMOMPARTSDRAWINGNUMBER(), gasCutting.getCOMPONENTDRAWINGNUMBER(), "气割", gasCutting.getNOS());
                Integer result10 = 0;
                if (new BigDecimal("1").compareTo(count) == 0) {
                    result10 = jdbcutils.update(conn, updateXBKQtyByQuerySql, new BigDecimal("1"), gasCutting.getMOMJOBNUMBER(), gasCutting.getMOMPARTSDRAWINGNUMBER(), gasCutting.getCOMPONENTDRAWINGNUMBER(), "气割", gasCutting.getNOS());
                } else {
                    result10 = jdbcutils.update(conn, insertXBKSql, UUID.randomUUID().toString(),
                            gasCutting.getNOS(),
                            bId,
                            gasCutting.getMOMPARTSDRAWINGNUMBER(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            gasCutting.getMOMJOBNUMBER(),
                            new BigDecimal("1"),
                            gasCutting.getCOMPONENTDRAWINGNUMBER(),
                            "气割",
                            gasCutting.getMOMLENGTH()!=null?gasCutting.getMOMLENGTH():new BigDecimal("0"),
                            gasCutting.getMOMMATERIALFORM(),
                            new UserData().getNowTime().toString()
                    );
                }
                if (result == 0 || result1 == 0 || result2 == 0 || result7 == 0 || result8 == 0 || result9 == 0 || result10 == 0)
                    throw new RuntimeException("报工失败！");
            }
            //报工记录
            String id = UUID.randomUUID().toString();
            Integer result11 = jdbcutils.update(conn, reportingForWorBGkMainSql,
                    id,
                    gasCutting.getDID(),
                    detailId.getID(),
                    gasCutting.getQty(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    new UserData().getNowTime().toString(),
                    cId.getID());

            if (gasCutting.getCollaborator() != null && gasCutting.getCollaborator().length > 0)
                for (int i = 0; i < gasCutting.getCollaborator().length + 1; i++) {
                    String userId = new UserData().getUserIDData();

                    GasCutting teamIds = jdbcutils.getInstance(conn, GasCutting.class, getBZIdSql, userId);
                    String teamId = teamIds == null ? "" : teamIds.getID();
                    if (i == gasCutting.getCollaborator().length) {
                    } else {
                        userId = gasCutting.getCollaborator()[i];
                        teamId = gasCutting.getTeamIds()[i];
                    }
                    Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, gasCutting.getQty(), new UserData().getUserData(), new UserData().getNowTime().toString(), "0", userId, teamId);
                    if (result11 == 0 || result12 == 0)
                        throw new RuntimeException("报工失败！");
                }
            else {
                String userId = new UserData().getUserIDData();
                GasCutting teamIds = jdbcutils.getInstance(conn, GasCutting.class, getBZIdSql, userId);
                if (teamIds != null) {
                    String teamId = teamIds.getID();

                    Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, gasCutting.getQty(), new UserData().getUserData(), new UserData().getNowTime().toString(), "0", userId, teamId);
                    if (result11 == 0 || result12 == 0)
                        throw new RuntimeException("报工失败！");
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
            LogUtil.error("气割报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject getBGJLData(String disId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报工记录数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ReportData> reportDataList=jdbcutils.getForList(conn,ReportData.class,getBGJLDataSql,disId);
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
    public static final String getBGJLDataSql="SELECT " +
            " COMPONENTDRAWINGNUMBER, " +
            " bg.MOMCOMPLETEDQUANTNO, " +
            " REGEXP_REPLACE( LISTAGG ( u.NAME_CHS, ',' ) WITHIN GROUP ( ORDER BY bg.MOMCREATEEDIT_CREATEDON ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) Reporter, " +
            " TO_CHAR( bg.MOMCREATEEDIT_CREATEDON, 'yy-mm-dd HH24:MI:SS' ) reportTime " +
            "FROM " +
            " DGMOMPTDISPATCHORDER er " +
            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.MOMDISPATCHORDER = er.id  " +
            " AND bg.momdatastate = 0 " +
            " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX mx ON mx.parentid = bg.id " +
            " LEFT JOIN GSPUSER u ON u.id = mx.MOMEMPLOYEEID  " +
            " AND mx.momdatastate = 0  " +
            "WHERE " +
            " er.id = ?  " +
            "GROUP BY " +
            " JOBNUMBER, " +
            " PARTSDRAWINGNUMBER, " +
            " COMPONENTDRAWINGNUMBER, " +
            " bg.MOMCOMPLETEDQUANTNO, " +
            " bg.MOMCREATEEDIT_CREATEDON";
    public static final String getBZIdSql = "SELECT DISTINCT " +
            " bz.id " +
            "FROM " +
            " DGMOMPTDGMOMGLHQYBZGL  bz " +
            " LEFT JOIN DGMOMPTABOUTUSERS rs on bz.id=rs.PARENTID " +
            "WHERE " +
            " bz.MOMDATASTATE = '0' " +
            " AND rs.MOMDATASTATE='0' " +
            " AND MOMEMPLOYEEID=?";
    public static final String insertXBKSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            " ID," +
            " MOMBATCHNO, " +
            " MOMBATCHPRODUCTIONORDERID," +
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
            " MOMMATERIALTYPE," +
            " MOMLENGTH," +
            " MomMaterialForm," +
            " VERSION)" +
            " values(?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,'1',?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))";

    public static final String updateXBKQtyByQuerySql = "update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+?  where id =(select id from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MOMPARTDRAWINGNUMBER=? and MOMRELATEDPROCESSES=? and MOMBATCHNO=?)";
    public static final String selectXBKCountSql = "select count(*) from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MOMPARTDRAWINGNUMBER=? and MOMRELATEDPROCESSES=? and MOMBATCHNO=?";
    public static final String updateDisQtySql = "update DGMOMPTDISPATCHORDER set FINISHEDNUM=qty where id=?  ";
    public static final String selectDisDetailSql = "select id from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? ";
    public static final String updateDisDetailQtySql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=DISPATCHNUMBER where id=?  ";
    public static final String updateDisDetailStatusSql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS=? where id=?  ";
    public static final String updateDisDetailStatusAllSql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS=? where id=? and REPORTQTY=DISPATCHNUMBER ";
    public static final String updateDisStatusSql = "update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS=? where id=?  ";
    public static final String updateDisStatusAllSql = "update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS=? where id=? and FINISHEDNUM=qty ";
    public static final String updateXBKQtySql = "update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-? where id=? and momnumber>0";
    public static final String selectBatIdSql = "select BATCHCOMPONENTORDERID id from DGMOMPTDISPATCHORDER where id=?";
    public static final String updateBatQtySql = "update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=qty where id= ? ";
    public static final String updateBatStatusSql = "update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS=? where id=? ";
    public static final String updateBatStatusAllSql = "update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS=? where id=? and FINISHQTY=qty";
    public static final String selectCompIdSql = "select bat.COMPONENTORDERID id from DGMOMPTDISPATCHORDER dis,DGMOMPTCOMPONENTBATCHORDER bat where dis.id=? and dis.BATCHCOMPONENTORDERID=bat.id";
    public static final String updateCompQtySql = "update DGMOMPTCOMPONENTORDER set FINISHQTY=qty where id=?";
    public static final String updateCompStatusSql = "update DGMOMPTCOMPONENTORDER set ORDERSTATUS=? where id=? ";
    public static final String updateCompStatusAllSql = "update DGMOMPTCOMPONENTORDER set ORDERSTATUS=? where id=? and FINISHQTY=qty";
    public static final String selectXBKSql = "select * from  DGMOMPTDGMOMGLLJEJKGLXBK  where id=? ";
    public static final String updateJHSql = "update DGMOMPTDGMOMGLLJJSCZXBJH set MOMCOMPLETEDQUANTITY=MOMPLANQUANTITY where id=? ";
    public static final String updateJHHSSql = "update DGMOMPTDGMOMGLLJJSCZXBJH set MomCompHeadCount=nvl(MomCompHeadCount,0)+? where id=? ";
    public static final String selectHSQtySql = "select MOMHEADCOUNT HEADCOUNT,nvl(MomCompHeadCount,0) MomCompHeadCount from DGMOMPTDGMOMGLLJJSCZXBJH  where id=? ";

    public static final String reportingForWorBGkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMCOMPONENTORDERID" +
            ")  values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?) ";
    public static final String reportingForWorkBGDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID," +
            "MOMTEAMGROUP) " +
            "values (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
    public static final String selectGasCuttingListDataSql = "SELECT " +
            " MOMJOBNUMBER, " +
            " MOMPARTSDRAWINGNUMBER, " +
            " MOMPARTSDRAWINGNAME, " +
            " sum( MOMPLANQUANTITY ) MOMPLANQUANTITY, " +
            " SUM( MOMCOMPLETEDQUANTITY ) MOMCOMPLETEDQUANTITY  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBJH jh " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.ID = jh.MOMPARTORDERID  " +
            "WHERE " +
            " jh.MOMDATASTATE =?" +
            " and jh.MOMTYPE = ?" +
            " and sc.HASDELETED='0' " +
            " and jh.MOMDATASTATE='0'";
    public static final String selectGasCuttingDetailListDataSql =
            " SELECT DISTINCT " +
                    " jh.id," +
                    " xbk.id xid," +
                    " er.id did," +
                    " sc.MOMJOBNUMBER," +
                    " sc.MOMPARTSDRAWINGNUMBER," +
                    " sc.MOMPARTSDRAWINGNAME," +
                    " er.COMPONENTDRAWINGNUMBER," +
                    " jh.MOMPLANQUANTITY," +
                    " jh.MOMCOMPLETEDQUANTITY," +
                    " xbk.MOMNUMBER," +
                    " xbk.MOMMATERIALFORM," +
                    "pl.momby1 MomMaterialQuality," +
                    "pl.momby2 MomSpecifications," +
                    " xbk.momlength," +
                    " nt.GYBZ," +
                    " bat.id bid," +
                    " bat.BATCHNO NOS, " +
                    " nvl(jh.MOMCOMPHEADCOUNT,0) MOMCOMPHEADCOUNT " +
                    " FROM" +
                    " DGMOMPTDGMOMGLLJJSCZXBJH jh" +
                    " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.ID = jh.MOMPARTORDERID" +
                    " LEFT JOIN DGMOMPTDISPATCHORDER er ON er.id = jh.MOMDISPATCHLISTID" +
                    " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat on bat.id=er.BATCHCOMPONENTORDERID " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON xbk.MOMJOBNUMBER = sc.MOMJOBNUMBER " +
                    " AND xbk.MOMCOMPONENTDRAWINGNO = sc.MOMPARTSDRAWINGNUMBER " +
                    " AND xbk.MOMPARTDRAWINGNUMBER = er.COMPONENTDRAWINGNUMBER  " +
                    " AND xbk.MOMMATERIALFORM IN  ( SELECT MOMZZPFORM from DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMFACTORYID = 'ba78a506-8f9f-49d3-8632-e548746c7b56' and  MOMPROCESSTYPE =3 and MOMDATASTATE=0 )" +
                    " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.id = er.COMPONENTGID " +
                    " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl on pl.MOMPRODUCTIONORDERID like '%'||sc.id||'%' and pl.MOMDATASTATE=0 " +
                    " WHERE" +
                    " jh.MOMDATASTATE = ? " +
                    " AND jh.MOMTYPE = ? " +
                    " and bat.BATCHNO=xbk.MomBatchNo " +
                    " and er.HASDELETED=0 " +
                    " and bat.HASDELETED=0 ";
}
