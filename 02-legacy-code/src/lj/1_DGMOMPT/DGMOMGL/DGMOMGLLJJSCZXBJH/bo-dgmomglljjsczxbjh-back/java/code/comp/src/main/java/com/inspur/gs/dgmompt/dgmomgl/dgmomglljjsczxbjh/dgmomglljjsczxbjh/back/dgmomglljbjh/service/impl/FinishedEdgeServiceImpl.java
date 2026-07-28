package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.FinishedEdge;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.FinishedEdgeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql.FinishedEdgeDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql.GasCuttingDataSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.SqlUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/18$
 * @see
 */
@Service
public class FinishedEdgeServiceImpl implements FinishedEdgeService {
    JDBCUtils jdbcutils = new JDBCUtils();
    @Override
    public JSONObject selectFinishedEdgeListData(FinishedEdge finishedEdge ) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取加工坡口首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //首页加工坡口数据------------------------------------------------------------------------------
            String dataSql= GasCuttingDataSql.pageDataSql(FinishedEdgeDataSql.conditionalQuerySqlNew(selectFinishedEdgeListDataSql,finishedEdge,"MOMJOBNUMBER","MOMPARTSDRAWINGNUMBER","MOMPARTSDRAWINGNAME"), finishedEdge.getPageSize(),finishedEdge.getCurrentPage());
            List<FinishedEdge> list=jdbcutils.getForList(conn,FinishedEdge.class,dataSql, Number.ZERO.getNumber(),Number.FOUR.getNumber());
            //数据总数-----------------------------------------------------------------------------------
            String countSql=GasCuttingDataSql.countDataSql(FinishedEdgeDataSql.conditionalQuerySqlNew(selectFinishedEdgeListDataSql,finishedEdge,"MOMJOBNUMBER","MOMPARTSDRAWINGNUMBER","MOMPARTSDRAWINGNAME"));
            BigDecimal totality=jdbcutils.getValue(conn,countSql ,Number.ZERO.getNumber(),Number.FOUR.getNumber());
            JS.put("data", list==null?new ArrayList<>():list);
            JS.put("totality",totality==null?0:totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    public JSONObject selectFinishedEdgeDetailListData(FinishedEdge finishedEdge) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取加工坡口明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //加工坡口明细数据------------------------------------------------------------------------------
            String dataSql=GasCuttingDataSql.pageDataSql(FinishedEdgeDataSql.conditionalQuerySqlNew(selectFinishedEdgeDetailListDataSql,finishedEdge), finishedEdge.getPageSize(),finishedEdge.getCurrentPage());
            List<FinishedEdge> list=jdbcutils.getForList(conn,FinishedEdge.class,dataSql, Number.ZERO.getNumber(),Number.FOUR.getNumber());
            for (int i=0;i<list.size();i++) {
                FinishedEdge headcountZDH=jdbcutils.getInstance(conn,FinishedEdge.class,new FinishedEdgeDataSql().getHeadCountZDHSql(),list.get(i).getBID());
                FinishedEdge headcountWG=jdbcutils.getInstance(conn,FinishedEdge.class,new FinishedEdgeDataSql().getHeadCountWGSql(),list.get(i).getBID());
                if(headcountZDH==null||headcountZDH.getHEADCOUNT()==null)
                    headcountZDH.setHEADCOUNT(new BigDecimal("0"));
                if(headcountWG==null||headcountWG.getHEADCOUNT()==null)
                    headcountWG.setHEADCOUNT(new BigDecimal("0"));
                list.get(i).setHEADCOUNT(headcountZDH.getHEADCOUNT().add(headcountWG.getHEADCOUNT()));
            }
            list=list.stream().map(object -> {
                FinishedEdge detail = new FinishedEdge();
                BeanUtils.copyProperties(object, detail);
                if(new BigDecimal("0").compareTo(detail.getMOMNUMBER())>=0){
                    detail.setMOMNUMBER(new BigDecimal(Number.ZERO.getNumber()));
                    detail.setCanstatus(Number.ZERO.getNumber());
                }else if(new BigDecimal("0").compareTo(detail.getMOMNUMBER())<0){
                    detail.setCanstatus(Number.FIRST.getNumber());
                }
                if(detail.getHEADCOUNT()==null)
                    detail.setHEADCOUNT(new BigDecimal("0"));
                return detail;}).sorted((o1, o2) -> o1.getCOMPONENTDRAWINGNUMBER().split("-")[1].compareTo(o2.getCOMPONENTDRAWINGNUMBER().split("-")[1])).collect(Collectors.toList());
            //数据总数-----------------------------------------------------------------------------------
            String countSql=GasCuttingDataSql.countDataSql(FinishedEdgeDataSql.conditionalQuerySqlNew(selectFinishedEdgeDetailListDataSql,finishedEdge));
            BigDecimal totality=jdbcutils.getValue(conn,countSql ,Number.ZERO.getNumber(),Number.FOUR.getNumber());
            JS.put("data", list==null?new ArrayList<>():list);
            JS.put("totality",totality==null?0:totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    @Override
    public JSONObject reportingFinishedEdgeData(FinishedEdge finishedEdge) {
        JSONObject JS = new JSONObject();
        JS.put("info","报工成功!");
        JS.put("status", 200);
        LogUtil.error("加工坡口报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            FinishedEdge edge=jdbcutils.getInstance(conn,FinishedEdge.class,selectHSQtySql,finishedEdge.getID());
            if(finishedEdge.getHEADCOUNT().compareTo(new BigDecimal("0"))==1&&edge.getMOMCOMPHEADCOUNT().add(finishedEdge.getQty()).compareTo(finishedEdge.getHEADCOUNT())>0)
                throw new RuntimeException("报工数量大于可报工量!");
            Integer result00=jdbcutils.update(conn,updateJHHSSql,finishedEdge.getQty(),finishedEdge.getID());
            if (result00==0)
                throw new RuntimeException("报工失败!");
            //查找分批id
            String bId = jdbcutils.getValue(conn,  selectBatIdSql, finishedEdge.getDID());
            //查找派工单明细id
            FinishedEdge detailId = jdbcutils.getInstance(conn, FinishedEdge.class, selectDisDetailSql, finishedEdge.getDID());
            //查找零件id
            FinishedEdge cId = jdbcutils.getInstance(conn, FinishedEdge.class, selectCompIdSql, finishedEdge.getDID());
            FinishedEdge edge1=jdbcutils.getInstance(conn,FinishedEdge.class,selectHSQtySql,finishedEdge.getID());
            if(finishedEdge.getHEADCOUNT().compareTo(new BigDecimal("0"))==1&&edge1.getMOMCOMPHEADCOUNT().compareTo(finishedEdge.getHEADCOUNT())>=0) {
                //修改班计划数量-----------------------------------------------------------------------------
                Integer result = jdbcutils.update(conn, updateJHSql, finishedEdge.getID());
                //调光明接口===================================================
//                List<String> users=new ArrayList<>();
//                users.add(new UserData().getUserIDData());
//                if(finishedEdge.getCollaborator()!=null&&finishedEdge.getCollaborator().length>0)
//                    for (int i = 0; i < finishedEdge.getCollaborator().length ; i++) {
//                        users.add(finishedEdge.getCollaborator()[i]);
//                    }
//                List<Object> list1 = PublicStatisticsMethods.getInstance().encapsulatingData(finishedEdge.getDID(), users);
//                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list1);
//                if (codeNum.equals("5000"))
//                    throw new RuntimeException("调用统计报工人员接口失败");

                //触发质检任务
                Map<String, String> paramMap = new HashMap<>();
                paramMap.put("userName", new UserData().getUserData());
                paramMap.put("userId", new UserData().getUserIDData());
                paramMap.put("dispathId", finishedEdge.getDID());
                paramMap.put("batNo", "");
                Integer res00 = jdbcutils.update(conn, SqlUtils.getSaveSql(TeamPlanServiceImpl.updateZJSql, paramMap));

                //修改派工单完成量
                Integer result1 = jdbcutils.update(conn, updateDisQtySql,  finishedEdge.getDID());
                //修改派工单状态
                Integer result2 = jdbcutils.update(conn, updateDisStatusSql, Number.TWO.getNumber(), finishedEdge.getDID());
                //jdbcutils.update(conn, updateDisStatusAllSql, Number.TWO.getNumber(), finishedEdge.getDID());
                //修改分批表完成量
                // Integer result3 = jdbcutils.update(conn, updateBatQtySql, bId.getID());
                //修改分批表状态
                // Integer result4 = jdbcutils.update(conn, updateBatStatusSql, Number.TWO.getNumber(), bId.getID());
                //jdbcutils.update(conn, updateBatStatusAllSql, Number.TWO.getNumber(), bId.getID());

                //修改零件订单表完成量
                //Integer result5 = jdbcutils.update(conn, updateCompQtySql, cId.getID());
                //修改零件订单表状态
                // Integer result6 = jdbcutils.update(conn, updateCompStatusSql, Number.TWO.getNumber(), cId.getID());
                //jdbcutils.update(conn, updateCompStatusAllSql, Number.TWO.getNumber(), cId.getID());

                //修改派工单明细完成量
                Integer result7 = jdbcutils.update(conn, updateDisDetailQtySql,  detailId.getID());
                //修改派工单明细状态
                Integer result8 = jdbcutils.update(conn, updateDisDetailStatusSql, Number.TWO.getNumber(), detailId.getID());
                //jdbcutils.update(conn, updateDisDetailStatusAllSql, Number.TWO.getNumber(), detailId.getID());
                //修改在制品库存量
                Integer result9 = jdbcutils.update(conn, updateXBKQtySql, new BigDecimal("1"), finishedEdge.getXID());
                BigDecimal count = jdbcutils.getValue(conn, selectXBKCountSql, finishedEdge.getMOMJOBNUMBER(), finishedEdge.getMOMPARTSDRAWINGNUMBER(), finishedEdge.getCOMPONENTDRAWINGNUMBER(), "加工坡口", finishedEdge.getNOS());
                Integer result10 = 0;
                if (new BigDecimal("1").compareTo(count) == 0) {
                    result10 = jdbcutils.update(conn, updateXBKQtyByQuerySql, new BigDecimal("1"), finishedEdge.getMOMJOBNUMBER(), finishedEdge.getMOMPARTSDRAWINGNUMBER(), finishedEdge.getCOMPONENTDRAWINGNUMBER(), "加工坡口", finishedEdge.getNOS());
                } else {
                    result10 = jdbcutils.update(conn, insertXBKSql, UUID.randomUUID().toString(),
                            finishedEdge.getNOS(),
                            bId,
                            finishedEdge.getMOMPARTSDRAWINGNUMBER(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            finishedEdge.getMOMJOBNUMBER(),
                            new BigDecimal("1"),
                            finishedEdge.getCOMPONENTDRAWINGNUMBER(),
                            "加工坡口",
                            finishedEdge.getMOMLENGTH()!=null?finishedEdge.getMOMLENGTH():new BigDecimal("0"),
                            finishedEdge.getMOMMATERIALFORM(),
                            new UserData().getNowTime().toString()
                    );
                }if(result==0||result1==0||result2==0||result7==0||result8==0||result9==0||result10==0)
                    throw new RuntimeException("报工失败！");
            }
            //报工记录
            String id=UUID.randomUUID().toString();
            Integer result11 = jdbcutils.update(conn, reportingForWorBGkMainSql,
                    id,
                    finishedEdge.getDID(),
                    detailId.getID(),
                    finishedEdge.getQty(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    new UserData().getNowTime().toString(),
                    cId.getID());

            if(finishedEdge.getCollaborator()!=null&&finishedEdge.getCollaborator().length>0)
                for (int i = 0; i < finishedEdge.getCollaborator().length + 1; i++) {
                    String userId=new UserData().getUserIDData();
                    FinishedEdge teamIds=jdbcutils.getInstance(conn,FinishedEdge.class,getBZIdSql,userId);
                    String teamId=teamIds==null?"":teamIds.getID();
                    if (i == finishedEdge.getCollaborator().length) {

                    } else {
                        userId = finishedEdge.getCollaborator()[i];
                        teamId=finishedEdge.getTeamIds()[i];
                    }

                    Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, finishedEdge.getQty(), new UserData().getUserData(),new UserData().getNowTime().toString(), "0", userId,teamId);
                    if(result11==0||result12==0)
                        throw new RuntimeException("报工失败！");
                }
            else{
                String userId=new UserData().getUserIDData();
                FinishedEdge teamIds=jdbcutils.getInstance(conn,FinishedEdge.class,getBZIdSql,userId);
                String teamId=teamIds==null?"":teamIds.getID();
                Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, finishedEdge.getQty(), new UserData().getUserData(),new UserData().getNowTime().toString(), "0", userId,teamId);
                if(result11==0||result12==0)
                    throw new RuntimeException("报工失败！");
            }
            LogUtil.error("加工坡口报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    public JSONObject completedFinishedEdgeData(FinishedEdge finishedEdge) {
        JSONObject JS = new JSONObject();
        JS.put("info","完工成功!");
        JS.put("status", 200);
        LogUtil.error("加工坡口完工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            Integer result00=jdbcutils.update(conn,updateJHHSSql,finishedEdge.getQty(),finishedEdge.getID());
            if (result00==0)
                throw new RuntimeException("报工失败!");
            //查找分批id
            String bId = jdbcutils.getValue(conn,  selectBatIdSql, finishedEdge.getDID());
            //查找派工单明细id
            FinishedEdge detailId = jdbcutils.getInstance(conn, FinishedEdge.class, selectDisDetailSql, finishedEdge.getDID());
            //查找零件id
            FinishedEdge cId = jdbcutils.getInstance(conn, FinishedEdge.class, selectCompIdSql, finishedEdge.getDID());
            FinishedEdge edge1=jdbcutils.getInstance(conn,FinishedEdge.class,selectHSQtySql,finishedEdge.getID());
            if(edge1.getMOMCOMPHEADCOUNT()==null)
                edge1.setMOMCOMPHEADCOUNT(new BigDecimal("0"));
            if(edge1.getMOMCOMPHEADCOUNT().compareTo(finishedEdge.getHEADCOUNT())>=0) {
                //修改班计划数量-----------------------------------------------------------------------------
                Integer result = jdbcutils.update(conn, updateJHSql, finishedEdge.getID());

                //修改派工单完成量
                Integer result1 = jdbcutils.update(conn, updateDisQtySql,  finishedEdge.getDID());
                //修改派工单状态
                Integer result2 = jdbcutils.update(conn, updateDisStatusSql, Number.TWO.getNumber(), finishedEdge.getDID());

                //修改派工单明细完成量
                Integer result7 = jdbcutils.update(conn, updateDisDetailQtySql,  detailId.getID());
                //修改派工单明细状态
                Integer result8 = jdbcutils.update(conn, updateDisDetailStatusSql, Number.TWO.getNumber(), detailId.getID());

                //修改在制品库存量
                Integer result9 = jdbcutils.update(conn, updateXBKQtySql, new BigDecimal("1"), finishedEdge.getXID());
                BigDecimal count = jdbcutils.getValue(conn, selectXBKCountSql, finishedEdge.getMOMJOBNUMBER(), finishedEdge.getMOMPARTSDRAWINGNUMBER(), finishedEdge.getCOMPONENTDRAWINGNUMBER(), "加工坡口", finishedEdge.getNOS());
                Integer result10 = 0;
                if (new BigDecimal("1").compareTo(count) == 0) {
                    result10 = jdbcutils.update(conn, updateXBKQtyByQuerySql, new BigDecimal("1"), finishedEdge.getMOMJOBNUMBER(), finishedEdge.getMOMPARTSDRAWINGNUMBER(), finishedEdge.getCOMPONENTDRAWINGNUMBER(), "加工坡口", finishedEdge.getNOS());
                } else {
                    result10 = jdbcutils.update(conn, insertXBKSql, UUID.randomUUID().toString(),
                            finishedEdge.getNOS(),
                            bId,
                            finishedEdge.getMOMPARTSDRAWINGNUMBER(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            finishedEdge.getMOMJOBNUMBER(),
                            new BigDecimal("1"),
                            finishedEdge.getCOMPONENTDRAWINGNUMBER(),
                            "加工坡口",
                            finishedEdge.getMOMLENGTH()!=null?finishedEdge.getMOMLENGTH():new BigDecimal("0"),
                            finishedEdge.getMOMMATERIALFORM(),
                            new UserData().getNowTime().toString()
                    );
                }if(result==0||result1==0||result2==0||result7==0||result8==0||result9==0||result10==0)
                    throw new RuntimeException("报工失败！");
            }
            //报工记录
            String id=UUID.randomUUID().toString();
            Integer result11 = jdbcutils.update(conn, reportingForWorBGkMainSql,
                    id,
                    finishedEdge.getDID(),
                    detailId.getID(),
                    finishedEdge.getQty(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    new UserData().getNowTime().toString(),
                    cId.getID());

            if(finishedEdge.getCollaborator()!=null&&finishedEdge.getCollaborator().length>0)
                for (int i = 0; i < finishedEdge.getCollaborator().length + 1; i++) {
                    String userId=new UserData().getUserIDData();
                    FinishedEdge teamIds=jdbcutils.getInstance(conn,FinishedEdge.class,getBZIdSql,userId);
                    String teamId=teamIds==null?"":teamIds.getID();
                    if (i == finishedEdge.getCollaborator().length) {

                    } else {
                        userId = finishedEdge.getCollaborator()[i];
                        teamId=finishedEdge.getTeamIds()[i];
                    }

                    Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, finishedEdge.getQty(), new UserData().getUserData(),new UserData().getNowTime().toString(), "0", userId,teamId);
                    if(result11==0||result12==0)
                        throw new RuntimeException("报工失败！");
                }
            else{
                String userId=new UserData().getUserIDData();
                FinishedEdge teamIds=jdbcutils.getInstance(conn,FinishedEdge.class,getBZIdSql,userId);
                String teamId=teamIds==null?"":teamIds.getID();
                Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, finishedEdge.getQty(), new UserData().getUserData(),new UserData().getNowTime().toString(), "0", userId,teamId);
                if(result11==0||result12==0)
                    throw new RuntimeException("报工失败！");
            }
            LogUtil.error("加工坡口完工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    public static final String getBZIdSql="SELECT DISTINCT " +
            " bz.id " +
            "FROM " +
            " DGMOMPTDGMOMGLHQYBZGL  bz " +
            " LEFT JOIN DGMOMPTABOUTUSERS rs on bz.id=rs.PARENTID " +
            "WHERE " +
            " bz.MOMDATASTATE = '0' " +
            " AND rs.MOMDATASTATE='0' " +
            " AND MOMEMPLOYEEID=?";
    public static final String selectFinishedEdgeListDataSql="SELECT " +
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
            " and jh.MOMTYPE = ?"+
            " and sc.HASDELETED='0' " +
            " and jh.MOMDATASTATE='0'";
    public static final String selectFinishedEdgeDetailListDataSql="SELECT DISTINCT" +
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
            " xbk.momlength," +
            "pl.momby1 MomMaterialQuality," +
            "pl.momby2 MomSpecifications," +
            " bat.id bid," +
            " bat.BATCHNO NOS, " +
            " nt.GYBZ," +
            " nvl(jh.MOMCOMPHEADCOUNT,0) MOMCOMPHEADCOUNT " +
            " FROM" +
            " DGMOMPTDGMOMGLLJJSCZXBJH jh" +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.ID = jh.MOMPARTORDERID" +
            " LEFT JOIN DGMOMPTDISPATCHORDER er ON er.id = jh.MOMDISPATCHLISTID" +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat on bat.id=er.BATCHCOMPONENTORDERID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON xbk.MOMJOBNUMBER = sc.MOMJOBNUMBER " +
            " AND xbk.MOMCOMPONENTDRAWINGNO = sc.MOMPARTSDRAWINGNUMBER " +
            " AND xbk.MOMPARTDRAWINGNUMBER = er.COMPONENTDRAWINGNUMBER   " +
            " AND xbk.MOMMATERIALFORM in ( SELECT MOMZZPFORM from DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMFACTORYID = 'ba78a506-8f9f-49d3-8632-e548746c7b56' and  MOMPROCESSTYPE =4 and MOMDATASTATE=0 )" +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.id = er.COMPONENTGID " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl on pl.MOMPRODUCTIONORDERID like '%'||sc.id||'%' and pl.MOMDATASTATE=0 " +
            " WHERE" +
            " jh.MOMDATASTATE = ? " +
            " AND jh.MOMTYPE = ? " +
            " and bat.BATCHNO=xbk.MomBatchNo " +
            " and er.HASDELETED=0 " +
            " and bat.HASDELETED=0 ";
    public static final String insertXBKSql="INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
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

    public static final String updateXBKQtyByQuerySql="update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+?  where id =(select id from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MOMPARTDRAWINGNUMBER=? and MOMRELATEDPROCESSES=? and MOMBATCHNO=?)";
    public static final String selectXBKCountSql="select count(*) from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MOMPARTDRAWINGNUMBER=? and MOMRELATEDPROCESSES=? and MOMBATCHNO=?";
    public static final String updateDisQtySql="update DGMOMPTDISPATCHORDER set FINISHEDNUM=qty where id=?  ";
    public static final String selectDisDetailSql="select id from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? ";
    public static final String updateDisDetailQtySql="update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=DISPATCHNUMBER where id=?  ";
    public static final String updateDisDetailStatusSql="update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS=? where id=?  ";
    public static final String updateDisDetailStatusAllSql="update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS=? where id=? and REPORTQTY=DISPATCHNUMBER ";
    public static final String updateDisStatusSql="update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS=? where id=?  ";
    public static final String updateDisStatusAllSql="update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS=? where id=? and FINISHEDNUM=qty ";
    public static final String updateXBKQtySql="update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-? where id=? and momnumber>0";
    public static final String selectBatIdSql="select BATCHCOMPONENTORDERID id from DGMOMPTDISPATCHORDER where id=?";
    public static final String updateBatQtySql="update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=qty where id= ? ";
    public static final String updateBatStatusSql="update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS=? where id=? ";
    public static final String updateBatStatusAllSql="update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS=? where id=? and FINISHQTY=qty";
    public static final String selectCompIdSql="select bat.COMPONENTORDERID id from DGMOMPTDISPATCHORDER dis,DGMOMPTCOMPONENTBATCHORDER bat where dis.id=? and dis.BATCHCOMPONENTORDERID=bat.id";
    public static final String updateCompQtySql="update DGMOMPTCOMPONENTORDER set FINISHQTY=qty where id=?";
    public static final String updateCompStatusSql="update DGMOMPTCOMPONENTORDER set ORDERSTATUS=? where id=? ";
    public static final String updateCompStatusAllSql="update DGMOMPTCOMPONENTORDER set ORDERSTATUS=? where id=? and FINISHQTY=qty";
    public static final String selectXBKSql="select * from  DGMOMPTDGMOMGLLJEJKGLXBK  where id=? ";
    public static final String updateJHSql="update DGMOMPTDGMOMGLLJJSCZXBJH set MOMCOMPLETEDQUANTITY=MOMPLANQUANTITY where id=? ";
    public static final String updateJHHSSql="update DGMOMPTDGMOMGLLJJSCZXBJH set MomCompHeadCount=nvl(MomCompHeadCount,0)+? where id=? ";
    public static final String selectHSQtySql="select MOMHEADCOUNT HEADCOUNT,nvl(MomCompHeadCount,0) MomCompHeadCount from DGMOMPTDGMOMGLLJJSCZXBJH  where id=? ";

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
}
