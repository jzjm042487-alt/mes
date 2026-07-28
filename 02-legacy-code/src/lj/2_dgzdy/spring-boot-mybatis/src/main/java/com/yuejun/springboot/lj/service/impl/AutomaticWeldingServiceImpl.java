package com.yuejun.springboot.lj.service.impl;


import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.entity.*;
import com.yuejun.springboot.lj.service.AutomaticWeldingService;

import com.yuejun.springboot.lj.vo.AutoVo;

import com.yuejun.springboot.mapper.TeamSqlData;
import com.yuejun.springboot.mapper.UserData;

import jdk.nashorn.internal.scripts.JS;
import net.minidev.json.JSONObject;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;


import javax.lang.model.element.NestingKind;
import java.math.BigDecimal;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.*;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2023/9/11$
 * @see
 */
@Service
public class AutomaticWeldingServiceImpl implements AutomaticWeldingService {
    JDBCUtils jdbcutils = new JDBCUtils();

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    /**
     * 跑屏首页
     * @param welding
     * @return
     */
    @Override
    public JSONObject getAutomaticWeldingHomeFirstPageData(AutomaticWelding welding) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getAutomaticWeldingHomePageDataFirstSql;
            //工号、部件图号、零件图号、长度筛选
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {
                sql = sql + " and cr.momjobnumber like '%" + welding.getMOMJOBNUMBER() + "%'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.partsdrawingnumber like '%" + welding.getPARTSDRAWINGNUMBER() + "%'";
            }
//            if (welding.getCOMPONENTDRAWINGNUMBER()!=null&&!welding.getCOMPONENTDRAWINGNUMBER().equals("")){
//                sql=sql+" and cr.COMPONENTDRAWINGNUMBER like '%"+welding.getCOMPONENTDRAWINGNUMBER()+"%'";
//            }
//            if (welding.getLENGTH()!=null&&!welding.getLENGTH().equals("")){
//                sql=sql+" and cr.TUBELENGTH like'%"+welding.getLENGTH()+"%'";
//            }
            if ("0".equals(welding.getStatus()))
                sql = sql + " and cr.numberofpipes>cr.finishedNum ";
            else if ("1".equals(welding.getStatus()))
                sql = sql + " and cr.numberofpipes=cr.finishedNum ";
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);

            JS.put("data", list == null ? new ArrayList<>() : list);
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
     * 自动焊跑屏报工详情页
     *
     * @param welding
     * @return
     */
    @Override
    public JSONObject getAutomaticWeldingHomePageData(AutomaticWelding welding) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getAutomaticWeldingHomePageDataSql;
            //工号、部件图号、零件图号、长度筛选
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {
                sql = sql + " and cr.JOBNUMBER like '%" + welding.getMOMJOBNUMBER() + "%'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.PARTSDRAWINGNUMBER like '%" + welding.getPARTSDRAWINGNUMBER() + "%'";
            }
            if (welding.getCOMPONENTDRAWINGNUMBER() != null && !welding.getCOMPONENTDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.COMPONENTDRAWINGNUMBER like '%" + welding.getCOMPONENTDRAWINGNUMBER() + "%'";
            }
            if (welding.getLENGTH() != null && !welding.getLENGTH().equals("")) {
                sql = sql + " and cr.TUBELENGTH like'%" + welding.getLENGTH() + "%'";
            }
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);
            Map<String, List<AutomaticWelding>> rList;
            if (list != null) {
                //通过工号、部件图号、零件图号、规格、长度分组
                rList = list.stream().collect(Collectors.groupingBy(s -> s.getMOMJOBNUMBER() + '~' + s.getPARTSDRAWINGNUMBER() + '~' + s.getCOMPONENTDRAWINGNUMBER() + '~' + s.getSPECIFICATIONS() + '~' + s.getLENGTH() + '~'));
                List<AutomaticWelding> returnList = new ArrayList<>();

                for (Map.Entry<String, List<AutomaticWelding>> detail : rList.entrySet()) {
                    AutomaticWelding automaticWelding = new AutomaticWelding();
                    //工号赋值
                    automaticWelding.setMOMJOBNUMBER(detail.getKey().split("~")[0]);
                    //部件图号赋值
                    automaticWelding.setPARTSDRAWINGNUMBER(detail.getKey().split("~")[1]);
                    //零件图号赋值
                    automaticWelding.setCOMPONENTDRAWINGNUMBER(detail.getKey().split("~")[2]);
                    //材质赋值
                    automaticWelding.setSPECIFICATIONS(detail.getKey().split("~")[3]);
                    //长度赋值
                    automaticWelding.setMOMLENGTH(new BigDecimal(detail.getKey().split("~")[4]));
                    //管子数量
                    automaticWelding.setNUMBEROFPIPES(detail.getValue().stream().map(e -> e.getNUMBEROFPIPES()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
                    returnList.add(automaticWelding);
                }
                returnList = returnList.stream().map(object -> {
                    AutomaticWelding detail = new AutomaticWelding();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getSPECIFICATIONS().equals("/"))
                        detail.setSPECIFICATIONS(null);
                    return detail;
                }).collect(Collectors.toList());
                JS.put("data", returnList);
            } else {
                JS.put("data", new ArrayList<>());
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
     * 跑屏明细信息
     *
     * @param welding
     * @return
     */
    @Override
    public JSONObject getAutomaticWeldingWeldingTasks(AutomaticWelding welding) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getAutomaticWeldingWeldingTasksSql;
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql,
                    welding.getMOMJOBNUMBER(),
                    welding.getPARTSDRAWINGNUMBER(),
                    welding.getCOMPONENTDRAWINGNUMBER(),
                    welding.getMOMLENGTH()
            );

            List<AutomaticWelding> weldingList = list.stream().filter(distinctByKey(t -> t.getID())).collect(Collectors.toList());
            for (int j = 0; j < weldingList.size(); j++) {
                String s = "";
                for (int i = 0; i < list.size(); i++) {
                    if (weldingList.get(j).getID().equals(list.get(i).getID())) {
                        if (list.get(i).getMOMORIENTATION() != null) {
                            if (list.get(i).getMOMISSTANDARDEND().equals("1")) {
                                if (list.get(i).getMOMORIENTATION().contains("上") || list.get(i).getMOMORIENTATION().contains("左")) {
                                    s = s + list.get(i).getMOMORIENTATION() + " " + list.get(i).getMOMLENGTH() + "+";
                                } else
                                    s = s + list.get(i).getMOMLENGTH() + " " + list.get(i).getMOMORIENTATION() + "+";
                            } else
                                s = s + list.get(i).getMOMLENGTH() + "+";
                        } else
                            s = s + list.get(i).getMOMLENGTH() + "+";
                    }
                }
                s = s.substring(0, s.length() - 1);
                String[] str = s.split("/+");
                weldingList.get(j).setEXTENSIONTYPE(s);//接长形式
                weldingList.get(j).setMOMLENGTH(welding.getMOMLENGTH());//长度
                weldingList.get(j).setNUMBEROFPIPES(welding.getNUMBEROFPIPES());//管子数量
                String slSql = getSLJLBDataSql;
                slSql += " and momisused='1' ";
                List<AutomaticWelding> slData = jdbcutils.getForList(conn, AutomaticWelding.class, slSql, welding.getMOMJOBNUMBER(), welding.getPARTSDRAWINGNUMBER(), welding.getCOMPONENTDRAWINGNUMBER());
                AutoVo autoVo = new AutoVo();
                List<AutomaticWelding> automaticWeldings = new ArrayList<>();
                automaticWeldings.add(weldingList.get(j));
                autoVo.setAutomaticWeldings(automaticWeldings);
                List<AutomaticWelding> weldings = getSLJLData(autoVo, slData);
                if (weldings != null)
                    weldingList.get(j).setEXTENSIONNUMBER(new BigDecimal(weldings.size()));
            }
            AutomaticWelding automaticWelding = jdbcutils.getInstance(conn, AutomaticWelding.class, zZPSql,
                    welding.getMOMJOBNUMBER(),
                    welding.getPARTSDRAWINGNUMBER(),
                    welding.getCOMPONENTDRAWINGNUMBER(),
                    welding.getMOMLENGTH());
            if (automaticWelding != null) {
                if (automaticWelding.getMOMCONVERSIONSEQ() != null && automaticWelding.getMOMCONVERSIONSEQNUMBER() != null) {
                    weldingList = weldingList.stream().map(object -> {//出产日期赋值
                        AutomaticWelding detail = new AutomaticWelding();
                        BeanUtils.copyProperties(object, detail);
                        detail.setMOMROOTNUMBER(detail.getMOMROOTNUMBER().subtract(automaticWelding.getMOMCONVERSIONSEQNUMBER()));
                        return detail;
                    }).collect(Collectors.toList());
                } else if (automaticWelding.getMOMCONVERSIONSEQ() != null && automaticWelding.getMOMCONVERSIONSEQNUMBER() == null) {
                    weldingList = weldingList.stream().map(object -> {//出产日期赋值
                        AutomaticWelding detail = new AutomaticWelding();
                        BeanUtils.copyProperties(object, detail);
                        detail.setMOMROOTNUMBER(new BigDecimal("0"));
                        return detail;
                    }).collect(Collectors.toList());
                }
                weldingList = weldingList.stream().map(object -> {//是否上料
                    AutomaticWelding detail = new AutomaticWelding();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getEXTENSIONNUMBER() != null && detail.getEXTENSIONNUMBER().compareTo(new BigDecimal("0")) == 1) {
                        detail.setIsfeeding("1");
                    }
                    return detail;
                }).collect(Collectors.toList());
            }
            JS.put("data", weldingList);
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
    public JSONObject getAutomaticWeldingFeedingList(AutomaticWelding welding) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getAutomaticWeldingHomePageDataSql;
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {
                sql = sql + " and cr.JOBNUMBER like '%" + welding.getMOMJOBNUMBER() + "%'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.PARTSDRAWINGNUMBER like '%" + welding.getPARTSDRAWINGNUMBER() + "%'";
            }
            if (welding.getCOMPONENTDRAWINGNUMBER() != null && !welding.getCOMPONENTDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.COMPONENTDRAWINGNUMBER like '%" + welding.getCOMPONENTDRAWINGNUMBER() + "%'";
            }
            if (welding.getMOMLENGTH() != null && !welding.getMOMLENGTH().equals("")) {
                sql = sql + " and cr.TUBELENGTH like'%" + welding.getMOMLENGTH() + "%'";
            }
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);
            for (int i = 0; i < list.size(); i++) {
                List<AutomaticWelding> listBatId = jdbcutils.getForList(conn, AutomaticWelding.class, getBatchId, list.get(i).getID());
                listBatId = listBatId.stream().filter(t -> t != null).collect(Collectors.toList());
                list.get(i).setBID(listBatId.get(0).getBID());
            }
            Map<String, List<AutomaticWelding>> rList;
            if (list != null) {
                rList = list.stream().collect(Collectors.groupingBy(s -> s.getMOMJOBNUMBER() + '~' + s.getPARTSDRAWINGNUMBER() + '~' + s.getCOMPONENTDRAWINGNUMBER() + '~' + s.getNUMBEROFPIPES() + '~' + s.getLENGTH() + '~' + s.getSPECIFICATIONS() + '~'));
                List<AutomaticWelding> retrunList = new ArrayList<>();
                for (Map.Entry<String, List<AutomaticWelding>> detail : rList.entrySet()) {
                    AutomaticWelding automaticWelding = new AutomaticWelding();
                    automaticWelding.setMOMJOBNUMBER(detail.getKey().split("~")[0]);
                    automaticWelding.setPARTSDRAWINGNUMBER(detail.getKey().split("~")[1]);
                    automaticWelding.setCOMPONENTDRAWINGNUMBER(detail.getKey().split("~")[2]);
                    automaticWelding.setMOMROOTNUMBER(new BigDecimal(detail.getKey().split("~")[3]));
                    automaticWelding.setMOMLENGTH(new BigDecimal(detail.getKey().split("~")[4]));
                    automaticWelding.setNUMBEROFPIPES(detail.getValue().stream().map(e -> e.getNUMBEROFPIPES()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
                    automaticWelding.setScreensnumber(new BigDecimal(detail.getValue().size()));
                    automaticWelding.setSPECIFICATIONS(detail.getKey().split("~")[5]);
                    automaticWelding.setFINISHQTY(detail.getValue().stream().map(e -> e.getFINISHEDNUM()).reduce(new BigDecimal(0), (a, b) -> a.add(b)));
                    retrunList.add(automaticWelding);
                }
                for (int i = 0; i < retrunList.size(); i++) {

                    StringBuilder sqlZDHSql = new StringBuilder("SELECT " +
                            " MOMSKETCHNO MOMDIAGRAM " +
                            "FROM " +
                            " DGMOMPTDGMOMGLLXLLDZDH   " +
                            "WHERE  ");
                    sqlZDHSql.append("MOMJOBNUMBER=?");
                    sqlZDHSql.append("and MOMPARTDRAWINGNO=?");
                    sqlZDHSql.append("and MOMCOMPONENTDRAWINGNO=?");
                    sqlZDHSql.append("and MOMREQUIREDLENGTH=?");
                    Diagram diagram = jdbcutils.getInstance(conn, Diagram.class, sqlZDHSql.toString(), retrunList.get(i).getMOMJOBNUMBER(), retrunList.get(i).getPARTSDRAWINGNUMBER(), retrunList.get(i).getCOMPONENTDRAWINGNUMBER(), retrunList.get(i).getMOMLENGTH());
                    StringBuilder sql1 = new StringBuilder("SELECT " +
                            " id, " +
                            " MOMCREATEEDIT, " +
                            " MOMDIAGRAM, " +
                            " MOMFLATSTEELORIENTATION, " +
                            " MOMFLATSTEELPOS1, " +
                            " MOMFLATSTEELPOS2, " +
                            " MOMGASCUTTING, " +
                            " MOMPIPELENGTH, " +
                            " MOMPITCH, " +
                            " MOMSLOPE, " +
                            " MOMWELDPOS, " +
                            " MOMWELDPOS, " +
                            " MOMWELDPOS2, " +
                            " MOMFLATSTEELPOST1, " +
                            " MOMFLATSTEELPOST2, " +
                            " MOMDRAWTYPE, " +
                            " MOMISENDVAL, " +
                            " MOMISENTERINGGINSENG, " +
                            " MOMSELDRAW  " +
                            "FROM " +
                            " DGMOMPTDGMOMGLHQYHJJTWH  " +
                            "WHERE " +
                            " MOMDIAGRAM ='" + diagram.getMOMDIAGRAM() + "'  " +
                            " AND MOMDATASTATE != '1'");
                    Diagram diagram1 = jdbcutils.getInstance(conn, Diagram.class, sql1.toString());//简图
                    retrunList.get(i).setDiagram(diagram1);
                    if (diagram1 != null && diagram1.getMOMSLOPE() == null) {
                        diagram.setMOMSLOPE(new BigDecimal("0"));
                        retrunList.get(i).setMOMSLOPE(diagram1.getMOMSLOPE());
                    }
                }
                retrunList = retrunList.stream().map(object -> {
                    AutomaticWelding detail = new AutomaticWelding();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getSPECIFICATIONS().equals("/"))
                        detail.setSPECIFICATIONS(null);
                    return detail;
                }).map(object -> {
                    AutomaticWelding detail = new AutomaticWelding();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getMOMNUMBER() == null)
                        detail.setMOMNUMBER(new BigDecimal("1"));
                    return detail;
                }).collect(Collectors.toList());
                JS.put("data", retrunList);
                conn.commit();
            }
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
     * 跑屏报工
     *
     * @param welding
     * @return
     */
    @Override
    public JSONObject reportingAutomaticWeldingForWork(AutomaticWelding welding) {//跑屏报工
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getAutomaticWeldingHomePageDataSql1;
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {
                sql = sql + " and cr.JOBNUMBER ='" + welding.getMOMJOBNUMBER() + "'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.PARTSDRAWINGNUMBER=  '" + welding.getPARTSDRAWINGNUMBER() + "'";
            }
            if (welding.getCOMPONENTDRAWINGNUMBER() != null && !welding.getCOMPONENTDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.COMPONENTDRAWINGNUMBER = '" + welding.getCOMPONENTDRAWINGNUMBER() + "'";
            }
            if (welding.getMOMLENGTH() != null && !welding.getMOMLENGTH().equals("")) {
                sql = sql + " and cr.TUBELENGTH like'%" + welding.getMOMLENGTH() + "%'";
            }
            if (welding.getMOMROOTNUMBER() != null && !welding.getMOMROOTNUMBER().equals("")) {
                sql = sql + " and cr.TUBENUM like'%" + welding.getMOMROOTNUMBER() + "%'";
            }
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);
            BigDecimal count = welding.getMOMNUMBER();
            for (int i = 0; i < list.size(); i++) {
                if (count.compareTo(new BigDecimal("0")) > 0) {
                    //修改零件订单报工数量和状态
                    Integer result0 = jdbcutils.update(conn, updateLJSql, 1, "2", new UserData().getUserData(), timestamp.toString(), list.get(i).getID());
                    count = count.subtract(new BigDecimal("1"));
                    if (result0 == 0) {
                        throw new RuntimeException("报工失败!");
                    }
                } else {
                    break;
                }
            }
            //修改零件订单分批报工数以及状态
            Integer result01 = jdbcutils.update(conn, updateBLJSql, welding.getMOMNUMBER(), new UserData().getUserData(), timestamp.toString(), list.get(0).getBID());
            jdbcutils.update(conn, updateBLJStatusSql, new UserData().getUserData(), timestamp.toString(), list.get(0).getBID());

            //修改派工单数据以及状态
            StringBuilder selectDisSql = new StringBuilder("select er.id pid,il.id ilid,finishedNum from DGMOMPTDISPATCHORDER er left join DGMOMPTDISPATCHORDERDETAIL il on er.id=il.DISPATCHORDERID where er.BATCHCOMPONENTORDERID=? and er.qty>FINISHEDNUM");
            List<AutomaticWelding> weldings = jdbcutils.getForList(conn, AutomaticWelding.class, selectDisSql.toString(), list.get(0).getBID());
            //调光明接口===================================================
//            List<String> list2=new ArrayList<>();
//            list2.add(new UserData().getUserIDData());
//            for (AutomaticWelding detail: weldings) {
//                List<Object> list1 = PublicStatisticsMethods.getInstance().encapsulatingData(detail.getPID(), list2);
//                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list1);
//                if (codeNum.equals("5000"))
//                    throw new RuntimeException("调用统计报工人员接口失败");
//            }
            for (AutomaticWelding detail : weldings) {
                String updatePaiGongJLsql = "update DGMOMPTDISPATCHORDER set finishedNum=finishedNum+?,PLANSTATUS='1' where id='" + detail.getPID() + "'";
                Integer result03 = jdbcutils.update(conn, updatePaiGongJLsql, welding.getMOMNUMBER());
                String updatePGStatusSql = "update DGMOMPTDISPATCHORDER set PLANSTATUS='2' where id=? and qty=FINISHEDNUM";
                jdbcutils.update(conn, updatePGStatusSql, detail.getPID());
                String updatePaiGongMXJLsql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+?,REPORTSTATUS='1' where id='" + detail.getILID() + "'";
                Integer result04 = jdbcutils.update(conn, updatePaiGongMXJLsql, welding.getMOMNUMBER());
                String updatePGMXStatusSql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS='2' where id=? and DISPATCHNUMBER=REPORTQTY";
                jdbcutils.update(conn, updatePGMXStatusSql, detail.getILID());
//                if (result03==0||result04==0) {
//                    throw new RuntimeException("报工失败!");
//                }
                //添加报工记录以及明细
                updateBgData(conn, welding, detail.getPID(), detail.getILID(), welding.getMOMNUMBER(), list.get(0).getID(), "");
                if (result01 == 0) {
                    throw new RuntimeException("报工失败!");
                }
            }
            //修改在制品数据
            List<AutomaticWelding> ids = jdbcutils.getForList(conn, AutomaticWelding.class, selectXPNumberSql,
                    welding.getMOMJOBNUMBER(),
                    welding.getPARTSDRAWINGNUMBER(),
                    welding.getCOMPONENTDRAWINGNUMBER(),
                    welding.getMOMLENGTH(),
                    welding.getMOMROOTNUMBER()
            );
            String spe = null;//规格
            String mat = null;//材质
            if (welding.getSPECIFICATIONS() != null) {
                spe = welding.getSPECIFICATIONS().split("/")[0];
                mat = welding.getSPECIFICATIONS().split("/")[1];
            }
            if (ids.size() == 1) {
                String updateNumberSql1 = "update  DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+? where id='" + ids.get(0).getID() + "' ";
                Integer result2 = jdbcutils.update(conn, updateNumberSql1, welding.getMOMNUMBER());
                if (result2 == 0) {
                    throw new RuntimeException("报工失败!");
                }
            } else {
                String uuid = UUID.randomUUID().toString();
                Integer result1 = jdbcutils.update(conn, insertZaiZhiPinSql,
                        uuid,
                        welding.getPARTSDRAWINGNUMBER(),
                        "0",
                        welding.getMOMJOBNUMBER(),
                        welding.getMOMLENGTH(),
                        mat,
                        "1",
                        welding.getMOMNUMBER(),
                        welding.getCOMPONENTDRAWINGNUMBER(),
                        "自动焊",
                        welding.getSPELLING(),
                        spe,
                        "103",
                        new UserData().getUserData(),
                        welding.getSERIALNUMBER(),
                        "小屏",
                        welding.getMOMROOTNUMBER()
                );

            }
            if (welding.getEXTENSIONIDS() != null && welding.getEXTENSIONIDS().length > 0) {
                String updateSLJLByIdsSql = "update DGMOMPTDGMOMGLLJJSLJLB set MomIsUsed='1' where id in(" + getStringIds(welding.getEXTENSIONIDS()) + ")";
                Integer result = jdbcutils.update(conn, updateSLJLByIdsSql);
                String updateXBKSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-1,mommaterialstate='2' where id in (select MomXBKId from DGMOMPTDGMOMGLLJJSLJLB where id in(" + getStringIds(welding.getEXTENSIONIDS()) + "))";
                Integer result1 = jdbcutils.update(conn, updateXBKSql);
                if (result == 0 || result1 == 0) {
                    throw new RuntimeException("报工失败!");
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
     * 派工单报工更新
     *
     * @param conn
     * @param welding
     * @param pid
     * @param ilid
     * @param applicationsnumber
     * @param componentOrderId
     * @param splling
     * @throws Exception
     */
    private void updateBgData(Connection conn, AutomaticWelding welding, String pid, String ilid, BigDecimal applicationsnumber, String componentOrderId, String splling) throws Exception {
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        String userId = "";
        String id = UUID.randomUUID().toString();
        //新增报工记录主表数据
        String reportingForWorkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
                "id," +
                "MOMDISPATCHORDER," +
                "MOMDISPATCHORDERDETAIL," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "MOMDATASTATE," +
                "MOMENDTIME," +
                "MOMCOMPONENTORDERID," +
                "momby6" +
                ")  values (?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?) ";
        Integer result4 = jdbcutils.update(conn, reportingForWorkMainSql,
                id,
                pid,
                ilid,
                applicationsnumber,
                new UserData().getUserData(),
                "0",
                componentOrderId,
                splling);
        if (result4 == 0) {
            throw new RuntimeException("新增切法报工记录主表数据失败!");
        }

        for (int i = 0; i < welding.getCollaborator().length + 1; i++) {

            if (i == welding.getCollaborator().length) {
                userId = new UserData().getUserIDData();
            } else
                userId = welding.getCollaborator()[i];
            String mxid = UUID.randomUUID().toString();
            //新增报工记录明细数据
            String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
                    "PARENTID," +
                    "MOMCOMPLETEDQUANTNO," +
                    "MOMCREATEEDIT_CREATEDBY," +
                    "MOMCREATEEDIT_CREATEDON," +
                    "MOMDATASTATE," +
                    "MOMEMPLOYEEID) " +
                    "values (?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
            Integer result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, id, applicationsnumber, new UserData().getUserData(), "0", userId);
            if (result5 == 0) {
                throw new RuntimeException("新增切法报工记录明细表数据失败！");
            }
        }

//        else {
//            //更新报工记录主表数据
//            String reportingForWorkMainSql = "update   DGMOMPTDGMOMGLSCZXBZBG set " +
//                    "MOMCOMPLETEDQUANTNO=MOMCOMPLETEDQUANTNO+?," +
//                    "MOMCREATEEDIT_LASTCHANGEDBY=?," +
//                    "MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
//                    "MOMENDTIME=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')" +
//                    " where id=? ";
//            Integer result4 = jdbcutils.update(conn, reportingForWorkMainSql,
//                    applicationsnumber,
//                    "lj",
//                    cuttingTask.getBid());
//            if (result4 == 0) {
//                throw new RuntimeException("新增切法报工记录主表数据失败!");
//            }
//            String mxid = UUID.randomUUID().toString();
//            //新增报工记录明细数据
//            String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
//                    "PARENTID," +
//                    "MOMCOMPLETEDQUANTNO," +
//                    "MOMCREATEEDIT_CREATEDBY," +
//                    "MOMCREATEEDIT_CREATEDON," +
//                    "MOMDATASTATE) " +
//                    "values (?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?)";
//            Integer result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, cuttingTask.getBid(), applicationsnumber, "lj", "0");
//            if (result5 == 0) {
//                throw new RuntimeException("新增切法报工记录明细表数据失败！");
//            }
//        }
    }

    /**
     * 次大屏首页
     *
     * @param welding
     * @return
     */
    @Override
    public JSONObject getSubLargeScreenPageData(AutomaticWelding welding) {//次大屏首页数据
        JSONObject JS = new JSONObject();
        JS.put("info", "获取首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getSubLargeScreenPageDataSql3;//查询次大屏明细数据
            String sql2 = getSubLargeScreenPageDataSql1;//查询自动焊详情表数据
            //筛选工号 部件图号 零件图号
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {
                sql = sql + " and il.JOBNUMBER like '%" + welding.getMOMJOBNUMBER() + "%'";
                sql2 = sql2 + "and il.JOBNUMBER like '%" + welding.getMOMJOBNUMBER() + "%'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and il.PARTSDRAWINGNUMBER like '%" + welding.getPARTSDRAWINGNUMBER() + "%'";
                sql2 = sql2 + " and il.PARTSDRAWINGNUMBER like '%" + welding.getPARTSDRAWINGNUMBER() + "%'";
            }
            if (welding.getCOMPONENTDRAWINGNUMBER() != null && !welding.getCOMPONENTDRAWINGNUMBER().equals("")) {
                sql = sql + " and il.COMPONENTDRAWINGNUMBER like '%" + welding.getCOMPONENTDRAWINGNUMBER() + "%'";
                sql2 = sql2 + " and il.COMPONENTDRAWINGNUMBER like '%" + welding.getCOMPONENTDRAWINGNUMBER() + "%'";
            }
            if (welding.getLENGTH() != null && !welding.getLENGTH().equals("")) {
                sql = sql + " and il.length like '%" + welding.getLENGTH() + "%'";
                sql2 = sql2 + " and il.length like '%" + welding.getLENGTH() + "%' ";
            }
            if (welding.getID() != null && !welding.getID().equals("")) {
                sql = sql + " and er.id = '" + welding.getID() + "'";

            }
            sql = sql + " order by  SCREENSERIALNUMBER ASC ";
            //sql2=sql2+" order by  length(er.MOMSCREENSPLICINGFORM) DESC,length(er.momby1) DESC ";
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);
            List<AutomaticWelding> list2 = jdbcutils.getForList(conn, AutomaticWelding.class, sql2);
            if (list2 != null && list2.size() > 0)
                list.addAll(list2);
            //List<AutomaticWelding> list1=list.stream().sorted(Comparator.comparing(AutomaticWelding::getID)).collect(Collectors.toList());//排序

            Map<String, List<AutomaticWelding>> map = list.stream().collect(Collectors.groupingBy(s -> s.getMOMJOBNUMBER() + '~' + s.getPARTSDRAWINGNUMBER() + '~' + s.getCOMPONENTDRAWINGNUMBER() + '~' + s.getLENGTH() + '~' + s.getID() + '~' + s.getSPECIFICATIONS() + '~'));
            List<AutomaticWelding> weldings = new ArrayList<>();

            for (Map.Entry<String, List<AutomaticWelding>> m : map.entrySet()) {
                List<AutomaticWelding> weldingList = m.getValue().stream().map(object -> {
                    AutomaticWelding detail = new AutomaticWelding();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getSERIALNUMBERS() != null)
                        if (detail.getSERIALNUMBERS().length() == 1)
                            detail.setSERIALNUMBER(new BigDecimal(detail.getSERIALNUMBERS()));
                        else if (detail.getSERIALNUMBERS().contains(","))
                            detail.setSERIALNUMBER(new BigDecimal(detail.getSERIALNUMBERS().split(",")[1]));
                        else
                            detail.setSERIALNUMBER(new BigDecimal(detail.getSERIALNUMBERS()));

                    return detail;
                }).collect(Collectors.toList());
                //list=list.stream().sorted(Comparator.comparing(AutomaticWelding::getSERIALNUMBER)).collect(Collectors.toList());//排序
                AutomaticWelding automaticWelding = new AutomaticWelding();
                automaticWelding.setID(m.getKey().split("~")[4]);
                automaticWelding.setMOMJOBNUMBER(m.getKey().split("~")[0]);
                automaticWelding.setPARTSDRAWINGNUMBER(m.getKey().split("~")[1]);
                automaticWelding.setCOMPONENTDRAWINGNUMBER(m.getKey().split("~")[2]);
                automaticWelding.setLENGTH(new BigDecimal(m.getKey().split("~")[3]));
                automaticWelding.setSPECIFICATIONS(m.getKey().split("~")[5]);

//                automaticWelding.setSPELLING(m.getValue().stream().map(p->p.getSMALLSCREENTYPE()).collect(Collectors.joining(",")));
                StringBuilder spelling = new StringBuilder();
                StringBuilder no = new StringBuilder();
                weldingList = weldingList.stream().filter(t -> t.getSERIALNUMBER() != null).collect(Collectors.toList());
                weldingList = weldingList.stream().sorted(Comparator.comparing(AutomaticWelding::getSERIALNUMBER)).collect(Collectors.toList());
                for (int i = 0; i < weldingList.size(); i++) {
                    if (i < weldingList.size() - 1) {
                        spelling.append(weldingList.get(i).getSMALLSCREENTYPE() + ",");
                        no.append(weldingList.get(i).getSERIALNUMBERS() + ",");
                    } else {
                        spelling.append(weldingList.get(i).getSMALLSCREENTYPE());
                        no.append(weldingList.get(i).getSERIALNUMBERS());
                    }
                }
                automaticWelding.setSPELLING(spelling.toString());
                automaticWelding.setQTY(m.getValue().get(0).getQTY());
                automaticWelding.setSERIALNUMBERS(no.toString());
                weldings.add(automaticWelding);
            }

            weldings = weldings.stream().map(object -> {
                AutomaticWelding detail = new AutomaticWelding();
                BeanUtils.copyProperties(object, detail);
//                if (detail.getSPELLING()!=null&&!detail.getSPELLING().equals(""))
//                detail.setSPELLING(detail.getSPELLING().substring(0,detail.getSPELLING().length()-1));
                return detail;
            }).map(object -> {
                AutomaticWelding detail = new AutomaticWelding();
                BeanUtils.copyProperties(object, detail);
                if (detail.getSPECIFICATIONS().equals("/"))
                    detail.setSPECIFICATIONS(null);
                return detail;
            }).collect(Collectors.toList());
            JS.put("data", weldings);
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
     * 次大屏明细
     *
     * @param welding
     * @return
     */
    @Override
    public JSONObject getSubLargeScreenTaskDetailsData(AutomaticWelding welding) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getSubLargeScreenPageDataSql3;
            String sql2 = getSubLargeScreenPageDataSql1;

            sql = sql + " and er.id=? ";
            sql = sql + " order by  SCREENSERIALNUMBER ASC ";
            sql2 = sql2 + " and er.id=? ";
            //sql2=sql2+" order by  SCREENSERIALNUMBER ASC ";
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql, welding.getID());//次大屏拼法表数据
            List<AutomaticWelding> list2 = jdbcutils.getForList(conn, AutomaticWelding.class, sql2, welding.getID());//自动焊详情数据
//            List<AutomaticWelding> hasList=list.stream().filter(t->t.getPRODUCTIONSTATUS().equals("1")).collect(Collectors.toList());
            if (list2 != null && list2.size() > 0)
                list.addAll(list2);

            List<AutomaticWelding> weldings = list.stream().map(object -> {
                AutomaticWelding detail = new AutomaticWelding();
                BeanUtils.copyProperties(object, detail);
                if (detail.getSERIALNUMBERS().contains(","))
                    detail.setSERIALNUMBER(new BigDecimal(detail.getSERIALNUMBERS().split(",")[1]));
                else
                    detail.setSERIALNUMBER(new BigDecimal(detail.getSERIALNUMBERS()));
                return detail;
            }).collect(Collectors.toList());
            weldings = weldings.stream().sorted(Comparator.comparing(AutomaticWelding::getSERIALNUMBER)).collect(Collectors.toList());//排序
//            if(welding.getLID()!=null&&!welding.getLID().equals("")){
//                sql2=sql2+" and er.id in ("+welding.getLID()+") ";
//                list2=list2.stream().map(object -> {
//                    AutomaticWelding detail = new AutomaticWelding();
//                    BeanUtils.copyProperties(object, detail);
//                    detail.setNo(Integer.parseInt(detail.getSERIALNUMBERS().substring(0,1)));
//                    return detail;
//                }).collect(Collectors.toList());
//                if(list2.size()>0){
//                    for (AutomaticWelding automaticWelding:list2) {
//                        list.add(automaticWelding);
//                    }
//                }
//            }
//
//            List<AutomaticWelding> weldings=new ArrayList<>();
//            String[] spelling=welding.getSPELLING().split(",");
//            for (int i=0;i<spelling.length;i++){
//                AutomaticWelding automaticWelding=new AutomaticWelding();
//                automaticWelding.setQTY(welding.getQTY());
//                automaticWelding.setMOMJOBNUMBER(welding.getMOMJOBNUMBER());
//                automaticWelding.setPARTSDRAWINGNUMBER(welding.getPARTSDRAWINGNUMBER());
//                automaticWelding.setCOMPONENTDRAWINGNUMBER(welding.getCOMPONENTDRAWINGNUMBER());
//                automaticWelding.setLENGTH(welding.getLENGTH());
//                automaticWelding.setSPECIFICATIONS(welding.getSPECIFICATIONS());
//                automaticWelding.setSMALLSCREENTYPE(spelling[i]);
//
//                automaticWelding.setID(welding.getID());
//
//                automaticWelding.setSPELLING(welding.getSPELLING());
//                for (AutomaticWelding automaticWelding1:list2){
//                    if(automaticWelding.getSMALLSCREENTYPE().equals(automaticWelding1.getSMALLSCREENTYPE())){
//                        automaticWelding.setLID(automaticWelding1.getLID());
//                        break;
//                    }else {
//
//                    }
//                }
//               weldings.add(automaticWelding);
//            }
            weldings = weldings.stream().map(object -> {
                AutomaticWelding detail = new AutomaticWelding();
                BeanUtils.copyProperties(object, detail);
                if (detail.getSPECIFICATIONS().equals("/"))
                    detail.setSPECIFICATIONS(null);
                return detail;
            }).collect(Collectors.toList());
            JS.put("data", weldings);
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

    public static String replaceLast(String input, String oldString, String newString) {
        // 使用正则表达式找到最后一个匹配位置
        int lastIndex = input.lastIndexOf(oldString);

        if (lastIndex == -1) {
            // 如果找不到匹配位置，直接返回原始字符串
            return input;
        }

        // 获取最后一个匹配位置之前的字符串和之后的字符串
        String beforeLast = input.substring(0, lastIndex);
        String afterLast = input.substring(lastIndex + oldString.length());

        // 拼接最终的结果
        return beforeLast + newString + afterLast;
    }

    /**
     * 次大屏报工
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject reportingSubLargeScreenForWork(AutoVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取拼接形式
            JSONObject jsonObject = getSubLargeScreenPageData(vo.getAutomaticWeldings().get(0));
            List<AutomaticWelding> data = (List<AutomaticWelding>) jsonObject.get("data");
            List<AutomaticWelding> automaticWeldings = data.stream().filter(t -> (t.getLENGTH().compareTo(vo.getAutomaticWeldings().get(0).getLENGTH()) == 0)).collect(Collectors.toList());
            String s = "";//拼屏形式
            String serialnumber = "";//序列号字符串
            List<String> str = new ArrayList<>();
            List<String> serialnumberList = new ArrayList<>();

            for (int i = 0; i < vo.getAutomaticWeldings().size(); i++) {
                if (i == 0) {
                    s += vo.getAutomaticWeldings().get(i).getSMALLSCREENTYPE();
                    serialnumber += vo.getAutomaticWeldings().get(i).getSERIALNUMBERS();
                    if (vo.getAutomaticWeldings().size() == 1) {
                        str.add(s);
                        serialnumberList.add(serialnumber);
                    }
                } else
//                    if (vo.getAutomaticWeldings().get(i).getSERIALNUMBER().subtract(vo.getAutomaticWeldings().get(i-1).getSERIALNUMBER()).compareTo(new BigDecimal("1"))==0) {
                {
                    s += "," + vo.getAutomaticWeldings().get(i).getSMALLSCREENTYPE();
                    serialnumber += "," + vo.getAutomaticWeldings().get(i).getSERIALNUMBERS();
                    if (i == vo.getAutomaticWeldings().size() - 1) {
                        str.add(s);
                        serialnumberList.add(serialnumber);
                    }
                }
//                else {
//                    serialnumber=vo.getAutomaticWeldings().get(i).getSERIALNUMBERS();
//                    serialnumberList.add(serialnumber);
//                    s = vo.getAutomaticWeldings().get(i).getSMALLSCREENTYPE();
//                    str.add(s);
//
//                }
            }
            for (int n = 0; n < str.size(); n++) {
                Boolean b = automaticWeldings.get(0).getSPELLING().contains(str.get(n));
                String type = "";
                if (b) {
                    type = str.get(n).replace(",", "+");
                }
                if (b) {
                    String idsNew = "";
                    String ids = "";
                    String zdhIdStr = "";
                    for (int j = 0; j < vo.getAutomaticWeldings().size(); j++) {
                        if (serialnumberList.get(n).contains(vo.getAutomaticWeldings().get(j).getSERIALNUMBERS())) {
                            if (vo.getAutomaticWeldings().get(j).getSERIALNUMBERS().length() == 1)
                                ids += "'" + vo.getAutomaticWeldings().get(j).getLID() + "',";
                            else {
                                String lidStr = "";
                                String[] lids = vo.getAutomaticWeldings().get(j).getLID().split(",");
                                for (int y = 0; y < lids.length; y++) {
                                    lidStr += "'" + lids[y] + "',";

//                                         if(y==0){
//                                            zdhIdStr.append("'"+lids[y]+",");
//                                        }
//                                        else if (y>0&&y< lids.length-1) {
//                                            zdhIdStr.append(lids[y]+",");
//                                         }
//                                        else {
//                                            zdhIdStr.append(lids[y]+"',");
//                                        }
                                }
                                ids += lidStr;
                                zdhIdStr += "'" + vo.getAutomaticWeldings().get(j).getLID() + "',";
                            }
                        }
                    }
                    ids = replaceLast(ids, ",", "");
                    zdhIdStr = replaceLast(zdhIdStr, ",", "");
                    idsNew = ids;
//                    if (i < vo.getAutomaticWeldings().size() - 1) {
//                        ids += "'" + vo.getAutomaticWeldings().get(i).getLID() + "',";
//                    } else
//                        ids += "'" + vo.getAutomaticWeldings().get(i).getLID() + "'";
                    List<AutomaticWelding> zdhIds;
                    if (zdhIdStr != null && !zdhIdStr.equals("")) {
                        String selectZDHXQSql = "select id from DGMOMPTDGMOMGLLJJZDHZYXQ where MOMBIGSCREENWELDDETAILID in (" + zdhIdStr + ")";
                        zdhIds = jdbcutils.getForList(conn, AutomaticWelding.class, selectZDHXQSql);
                    } else
                        zdhIds = new ArrayList<>();
                    Integer result4 = 1;
                    if (zdhIds.size() == 0) {
                        //更新自动焊详情表
                        String insert = insertZDHXQSql;
                        result4 = jdbcutils.update(conn, insert,
                                UUID.randomUUID().toString(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                "0",
                                "0",
                                new UserData().getNowTime().toString(),
                                ids.replace("'", "").replace("'", ""),
                                vo.getAutomaticWeldings().get(0).getDID(),
                                serialnumberList.get(n),
                                type);
                    } else if (zdhIds.size() == 1) {
                        String updateSql = "update DGMOMPTDGMOMGLLJJZDHZYXQ set MOMBIGSCREENWELDDETAILID=?,MOMNOS=?,MOMSPLLINGS=? where id=?";
                        result4 = jdbcutils.update(conn, updateSql, ids.replace("'", "").replace("'", ""), serialnumberList.get(n), type, zdhIds.get(0).getID());
                    } else {
                        for (int zid = 0; zid < zdhIds.size(); zid++) {
                            String updateSql = "update DGMOMPTDGMOMGLLJJZDHZYXQ set momdatastate='1' where id=?";
                            Integer result = jdbcutils.update(conn, updateSql, zdhIds.get(zid).getID());
                            if (result == 0) {
                                throw new RuntimeException("报工失败!");
                            }
                        }

                        String insert = insertZDHXQSql;
                        result4 = jdbcutils.update(conn, insert,
                                UUID.randomUUID().toString(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                "0",
                                "0",
                                new UserData().getNowTime().toString(),
                                ids.replace("'", "").replace("'", ""),
                                vo.getAutomaticWeldings().get(0).getDID(),
                                serialnumber.replace("+", ","),
                                s.replace(",", "+"));
                    }
                    String updateSql = "update DGMOMPTBSWELDDETAIL set PRODUCTIONSTATUS='1'    where id in ( " + idsNew + ")";
                    Integer result1 = jdbcutils.update(conn, updateSql);

                    String numberSql = selectNumberSql;
                    AutomaticWelding welding = jdbcutils.getInstance(conn, AutomaticWelding.class, numberSql,
                            vo.getAutomaticWeldings().get(0).getMOMJOBNUMBER(),
                            vo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER(),
                            vo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER(),
                            vo.getAutomaticWeldings().get(0).getLENGTH(),
                            str.get(n).replace(",", "+")
                    );
                    String spe = null;//规格
                    String mat = null;//材质
                    if (vo.getAutomaticWeldings().get(0).getSPECIFICATIONS() != null) {
                        spe = vo.getAutomaticWeldings().get(0).getSPECIFICATIONS().split("/")[0];
                        mat = vo.getAutomaticWeldings().get(0).getSPECIFICATIONS().split("/")[1];
                    }
                    Integer result2 = 1;
                    if (welding != null) {
                        String updateNumberSql1 = "update  DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+" + vo.getAutomaticWeldings().get(0).getQTY() +
                                " where id='" + welding.getID() + "' ";
                        result2 = jdbcutils.update(conn, updateNumberSql1);
                    } else {
                        String uuid = UUID.randomUUID().toString();
                        result2 = jdbcutils.update(conn, insertZaiZhiPinSql,
                                uuid,
                                vo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER(),
                                "0",
                                vo.getAutomaticWeldings().get(0).getMOMJOBNUMBER(),
                                vo.getAutomaticWeldings().get(0).getLENGTH(),
                                mat,
                                "1",
                                vo.getAutomaticWeldings().get(0).getQTY(),
                                vo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER(),
                                "自动焊",
                                type,
                                spe,
                                "103",
                                new UserData().getUserData(),
                                serialnumberList.get(n),
                                "次大屏",
                                ""
                        );
                    }
                    if (result4 == 0 || result1 == 0 || result2 == 0) {
                        throw new RuntimeException("报工失败!");
                    }
                }
            }
            for (int i = 0; i < vo.getAutomaticWeldings().size(); i++) {
                if (vo.getAutomaticWeldings().get(i).getSERIALNUMBERS().length() > 1) {
                    String numberSql = selectNumberSql;
                    AutomaticWelding welding = jdbcutils.getInstance(conn, AutomaticWelding.class, numberSql,
                            vo.getAutomaticWeldings().get(i).getMOMJOBNUMBER(),
                            vo.getAutomaticWeldings().get(i).getPARTSDRAWINGNUMBER(),
                            vo.getAutomaticWeldings().get(i).getCOMPONENTDRAWINGNUMBER(),
                            vo.getAutomaticWeldings().get(i).getLENGTH(),
                            vo.getAutomaticWeldings().get(i).getSMALLSCREENTYPE()
                    );
                    if (welding != null) {
                        String updateNumberSql1 = "update  DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-" + vo.getAutomaticWeldings().get(0).getQTY() +
                                " where id='" + welding.getID() + "' ";
                        Integer result2 = jdbcutils.update(conn, updateNumberSql1);
                        if (result2 == 0) {
                            throw new RuntimeException("报工失败!");
                        }
                    }
                } else {
                    String numberSql = selectNumberSql1;
                    AutomaticWelding welding = jdbcutils.getInstance(conn, AutomaticWelding.class, numberSql,
                            vo.getAutomaticWeldings().get(i).getMOMJOBNUMBER(),
                            vo.getAutomaticWeldings().get(i).getPARTSDRAWINGNUMBER(),
                            vo.getAutomaticWeldings().get(i).getCOMPONENTDRAWINGNUMBER(),
                            vo.getAutomaticWeldings().get(i).getLENGTH(),
                            vo.getAutomaticWeldings().get(i).getSMALLSCREENTYPE()
                    );

                }
            }
            StringBuilder LJFPSql = new StringBuilder("select id from DGMOMPTCOMPONENTBATCHORDER where COMPONENTORDERID=? and ljlb='次大屏'");
            AutomaticWelding automaticWelding = jdbcutils.getInstance(conn, AutomaticWelding.class, LJFPSql.toString(), automaticWeldings.get(0).getID());
            StringBuilder selectDisSql = new StringBuilder("select er.id pid,il.id ilid,finishedNum from DGMOMPTDISPATCHORDERDETAIL il  left join DGMOMPTDISPATCHORDER er  on er.id=il.DISPATCHORDERID where er.BATCHCOMPONENTORDERID=? and er.qty>FINISHEDNUM");
            List<AutomaticWelding> weldings = jdbcutils.getForList(conn, AutomaticWelding.class, selectDisSql.toString(), automaticWelding.getID());
            if (automaticWeldings.get(0).getSPELLING().equals(s)) {
                //修改零件订单报工数量和状态
                Integer result0 = jdbcutils.update(conn, updateLJSql, automaticWeldings.get(0).getQTY(), "2", new UserData().getUserData(), timestamp.toString(), automaticWeldings.get(0).getID());
//质检
                //new GenerateQcTaskServiceImpl().generateNormalQcTask(automaticWeldings.get(0).getID());
                //修改零件订单分批报工数以及状态
                Integer result01 = jdbcutils.update(conn, updateBLJSql, automaticWeldings.get(0).getQTY(), new UserData().getUserData(), timestamp.toString(), automaticWelding.getID());
                jdbcutils.update(conn, updateBLJStatusSql, new UserData().getUserData(), timestamp.toString(), automaticWelding.getID());
                //调光明接口===================================================
//                List<String> list2=new ArrayList<>();
//                list2.add(new UserData().getUserIDData());
//                for (AutomaticWelding detail: weldings) {
//                    List<Object> list1 = PublicStatisticsMethods.getInstance().encapsulatingData(detail.getPID(), list2);
//                    String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list1);
//                    if (codeNum.equals("5000"))
//                        throw new RuntimeException("调用统计报工人员接口失败");
//                }
                //修改派工单数据以及状态
                for (AutomaticWelding detail : weldings) {
                    String updatePaiGongJLsql = "update DGMOMPTDISPATCHORDER set finishedNum=finishedNum+1,PLANSTATUS='2' where id='" + detail.getPID() + "'";
                    Integer result03 = jdbcutils.update(conn, updatePaiGongJLsql);
                    String updatePaiGongMXJLsql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+1,REPORTSTATUS='2' where id='" + detail.getILID() + "'";
                    Integer result04 = jdbcutils.update(conn, updatePaiGongMXJLsql);
                    if (result03 == 0 || result04 == 0) {
                        throw new RuntimeException("报工失败!");
                    }
                }
                if (result0 == 0 || result01 == 0) {
                    throw new RuntimeException("报工失败!");
                }
            }
            //添加报工记录以及明细
            updateBgData(conn, vo.getAutomaticWeldings().get(0), weldings.get(0).getPID(), weldings.get(0).getILID(), new BigDecimal("1"), automaticWeldings.get(0).getID(), s.replace(",", "+"));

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
     * 查看在制品
     *
     * @param welding
     * @return
     */
    @Override
    public JSONObject ViewWorkInProgress(AutomaticWelding welding) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = ViewWorkInProgressSql;
            //筛选工号 部件图号 零件图号
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {
                sql = sql + " and er.momJOBNUMBER = '" + welding.getMOMJOBNUMBER() + "'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and er.MomPartDrawingNumber = '" + welding.getCOMPONENTDRAWINGNUMBER() + "'";
            }
            if (welding.getCOMPONENTDRAWINGNUMBER() != null && !welding.getCOMPONENTDRAWINGNUMBER().equals("")) {
                sql = sql + " and er.MomComponentDrawingNo = '" + welding.getPARTSDRAWINGNUMBER() + "'";
            }
            if (welding.getLENGTH() != null && !welding.getLENGTH().equals("")) {
                sql = sql + " and er.momlength = '" + welding.getLENGTH() + "'";
            }
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);
            String sql2 = getSubLargeScreenPageDataSql2;
            //筛选工号 部件图号 零件图号
            if (welding.getMOMJOBNUMBER() != null && !welding.getMOMJOBNUMBER().equals("")) {

                sql2 = sql2 + " and er.MOMJOBNUMBER = '" + welding.getMOMJOBNUMBER() + "'";
            }
            if (welding.getPARTSDRAWINGNUMBER() != null && !welding.getPARTSDRAWINGNUMBER().equals("")) {

                sql2 = sql2 + " and er.MOMCOMPONENTDRAWINGNO = '" + welding.getPARTSDRAWINGNUMBER() + "'";
            }
            if (welding.getCOMPONENTDRAWINGNUMBER() != null && !welding.getCOMPONENTDRAWINGNUMBER().equals("")) {

                sql2 = sql2 + " and er.MOMPARTDRAWINGNUMBER = '" + welding.getCOMPONENTDRAWINGNUMBER() + "'";
            }
            if (welding.getLENGTH() != null && !welding.getLENGTH().equals("")) {

                sql2 = sql2 + " and er.MOMLENGTH = '" + welding.getLENGTH() + "'";
            }
            List<AutomaticWelding> list2 = jdbcutils.getForList(conn, AutomaticWelding.class, sql2);//在制品表数据
            list2 = list2.stream().map(object -> {//计划量赋值
                AutomaticWelding detail = new AutomaticWelding();
                BeanUtils.copyProperties(object, detail);
                detail.setMOMNUMBER(detail.getQTY());
                return detail;
            }).collect(Collectors.toList());
            if (list2.size() > 0) {
                for (AutomaticWelding automaticWelding : list2) {

                    list.add(automaticWelding);
                }
            }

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

    /**
     * 关联用户
     *
     * @param currentPage
     * @param pageSize
     * @return
     */
    @Override
    public JSONObject getUsers(Integer currentPage, Integer pageSize) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<TeamData> list = jdbcutils.getForList(conn, TeamData.class, new TeamSqlData().getUsersSql(pageSize, currentPage));
            JS.put("data", list);//人员列表
            BigDecimal totality = jdbcutils.getValue(conn, new TeamSqlData().getUsersTotalitySql());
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

    /**
     * 报工记录信息
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getBGJLData(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = "select DISTINCT momby6 spelling from DGMOMPTDGMOMGLSCZXBZBG where MOMCOMPONENTORDERID=?";
            List<BGJLData> list = jdbcutils.getForList(conn, BGJLData.class, mainSql, id);
            for (int i = 0; i < list.size(); i++) {
                String detailSql = "SELECT DISTINCT  " +
                        "  us.NAME_CHS USERNAME,  " +
                        "  bz.MOMTEAMNAME TEAMNAME,  " +
                        "  to_char(bg.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') endtime  " +
                        "FROM  " +
                        "    " +
                        "  DGMOMPTDGMOMHQYBZBGDMX mx  " +
                        "  LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg on  bg.id = mx.parentid   " +
                        "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.id=mx.MOMTEAMGROUP  " +
                        "  LEFT JOIN gspuser  us on us.id=mx.MOMEMPLOYEEID   " +
                        "  WHERE  " +
                        "  bg.MOMCOMPONENTORDERID =?" +
                        "  and bg.momby6=? ";
                List<BGJLDetailData> detailList = jdbcutils.getForList(conn, BGJLDetailData.class, detailSql, id, list.get(i).getSPELLING());
                list.get(i).setBgjlDetailData(detailList);
            }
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

    /**
     * 上料接口
     *
     * @param autoVo
     * @return
     */
    @Override
    public JSONObject getFeeding(AutoVo autoVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getAutomaticWeldingHomePageDataSql2;
            //工号、部件图号、零件图号、长度、数量筛选
            if (autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER() != null && !autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER().equals("")) {
                sql = sql + " and cr.JOBNUMBER ='" + autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER() + "'";
            }
            if (autoVo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER() != null && !autoVo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.PARTSDRAWINGNUMBER=  '" + autoVo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER() + "'";
            }
            if (autoVo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER() != null && !autoVo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER().equals("")) {
                sql = sql + " and cr.COMPONENTDRAWINGNUMBER = '" + autoVo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER() + "'";
            }
            if (autoVo.getAutomaticWeldings().get(0).getMOMLENGTH() != null && !autoVo.getAutomaticWeldings().get(0).getMOMLENGTH().equals("")) {
                sql = sql + " and cr.TUBELENGTH like'%" + autoVo.getAutomaticWeldings().get(0).getMOMLENGTH() + "%'";
            }
            if (autoVo.getAutomaticWeldings().get(0).getMOMROOTNUMBER() != null && !autoVo.getAutomaticWeldings().get(0).getMOMROOTNUMBER().equals("")) {
                sql = sql + " and cr.TUBENUM like'%" + autoVo.getAutomaticWeldings().get(0).getMOMROOTNUMBER() + "%'";
            }
            List<AutomaticWelding> list = jdbcutils.getForList(conn, AutomaticWelding.class, sql);
            List<AutomaticWelding> dataList = new ArrayList<>();
            List<AutomaticWelding> returnDataList = new ArrayList<>();
            if (autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER() != null
                    && autoVo.getAutomaticWeldings().get(0).getCODE() != null
                    && !autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER().equals("")
                    && !autoVo.getAutomaticWeldings().get(0).getCODE().equals("")) {
                String getWSYKCSql = getFeedingDataSql;
                getWSYKCSql += " and (MomMaterialState='0' or MomMaterialState is null)";
                List<AutomaticWelding> data = jdbcutils.getForList(conn, AutomaticWelding.class, getWSYKCSql, autoVo.getAutomaticWeldings().get(0).getCODE(), autoVo.getAutomaticWeldings().get(0).getCODE());
                //符合的头码数据
                List<AutomaticWelding> topData = data.stream()
                        .filter(t -> t.getMOMTUBECOILTOPCODE().equals(autoVo.getAutomaticWeldings().get(0).getCODE())//头码
                                && t.getMOMJOBNUMBER().equals(autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER())//工号
                                && t.getPARTSDRAWINGNUMBER().equals(autoVo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER())//部件图号
                                && t.getCOMPONENTDRAWINGNUMBER().equals(autoVo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER())//零件图号
                                && t.getMOMLENGTH().equals(autoVo.getAutomaticWeldings().get(0).getMOMLENGTH())//长度
                        ).collect(Collectors.toList());
                dataList = getSLJLData(autoVo, topData);
                if (dataList.size() == 0) {
                    //符合的尾码数据
                    List<AutomaticWelding> tailData = data.stream()
                            .filter(t -> t.getMOMTUBECOILTAILCODE().equals(autoVo.getAutomaticWeldings().get(0).getCODE())//尾码
                                    && t.getMOMJOBNUMBER().equals(autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER())//工号
                                    && t.getPARTSDRAWINGNUMBER().equals(autoVo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER())//部件图号
                                    && t.getCOMPONENTDRAWINGNUMBER().equals(autoVo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER())//零件图号
                                    && t.getMOMLENGTH().equals(autoVo.getAutomaticWeldings().get(0).getMOMLENGTH())//长度
                            ).collect(Collectors.toList());
                    dataList = getSLJLData(autoVo, tailData);
                }
                if (dataList.size() > 0) {
                    for (AutomaticWelding au : dataList) {
                        Integer result = jdbcutils.update(conn, insertSLJLBSql,
                                UUID.randomUUID().toString(),
                                au.getMOMJOBNUMBER(),
                                au.getPARTSDRAWINGNUMBER(),
                                au.getCOMPONENTDRAWINGNUMBER(),
                                au.getID(),
                                "0",
                                "0",
                                list.get(0).getBID());
                        Integer result1 = jdbcutils.update(conn, updateXBKSql, au.getID());
                        if (result == 0 || result1 == 0) {
                            throw new RuntimeException("查找数据失败!");
                        }
                    }
                }
            } else if (autoVo.getAutomaticWeldings().get(0).getCODE() != null && !autoVo.getAutomaticWeldings().get(0).getCODE().equals("")) {
                returnDataList = jdbcutils.getForList(conn, AutomaticWelding.class, getFeedingDataSql, autoVo.getAutomaticWeldings().get(0).getCODE(), autoVo.getAutomaticWeldings().get(0).getCODE());
            }
            if (autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER() != null && !autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER().equals("")) {
                returnDataList = jdbcutils.getForList(conn, AutomaticWelding.class, getSLJLBDataSql,
                        autoVo.getAutomaticWeldings().get(0).getMOMJOBNUMBER(),
                        autoVo.getAutomaticWeldings().get(0).getPARTSDRAWINGNUMBER(),
                        autoVo.getAutomaticWeldings().get(0).getCOMPONENTDRAWINGNUMBER());
            }
            JS.put("data", returnDataList == null ? new ArrayList<>() : returnDataList);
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
     * 逻辑删除上料信息
     *
     * @param ids
     * @return
     */
    @Override
    public JSONObject deleteSLJL(String[] ids) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String updateSLJLByIdsSql = "update DGMOMPTDGMOMGLLJJSLJLB set momdatastate='1' where id in(" + getStringIds(ids) + ")";
            jdbcutils.update(conn, updateSLJLByIdsSql);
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

    private String getStringIds(String[] t) {
        String idsStr = "";
        for (int i = 0; i < t.length; i++) {
            if (i < t.length - 1) {
                idsStr += "'" + t[i] + "',";
            } else {
                idsStr += "'" + t[i] + "'";
            }
        }
        return idsStr;
    }

    private static List<AutomaticWelding> getSLJLData(AutoVo autoVo, List<AutomaticWelding> data) {
        List<AutomaticWelding> dataList = new ArrayList<>();
        //接长形式判断
        for (AutomaticWelding auto : data) {
            String[] str = auto.getEXTENSIONTYPE().split("\\+");
            String type = "";
            for (int j = 0; j < str.length; j++) {
                if ((str[j].startsWith("U") || str[j].startsWith("V")) && !str[j].endsWith("°")) {
                    str[j] = str[j].split("°")[str[j].split("°").length - 1];
                } else if (!str[j].startsWith("U") && str[j].endsWith("°") && str[j].contains("U")) {
                    str[j] = str[j].split("U")[0];
                } else if (!str[j].startsWith("V") && str[j].endsWith("°") && str[j].contains("V")) {
                    str[j] = str[j].split("V")[0];
                } else if ((str[j].startsWith("U") || str[j].startsWith("V")) && str[j].endsWith("°")) {
                    str[j] = str[j].split("°")[1];
                }
                if (j < str.length - 1) {
                    type += str[j] + "+";
                } else
                    type += str[j];
            }
            for (int i = 0; i < autoVo.getAutomaticWeldings().size(); i++) {
                if (autoVo.getAutomaticWeldings().get(i).getEXTENSIONTYPE() != null && autoVo.getAutomaticWeldings().get(i).getEXTENSIONTYPE().contains(type)) {
                    dataList.add(auto);
                }
            }
        }
        return dataList;
    }

    public static final String getSLJLBDataSql = "SELECT " +
            " lb.id, " +
            " bk.MOMJOBNUMBER MOMJOBNUMBER, " +
            " bk.MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER, " +
            " bk.MOMPARTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " bk.MOMLENGTH MOMLENGTH, " +
            " bk.MOMEXTENSIONFORM EXTENSIONTYPE, " +
            " bk.MOMNUMBER extensionnumber," +
            " lb.momisused  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK bk, " +
            " DGMOMPTDGMOMGLLJJSLJLB lb  " +
            "WHERE " +
            " bk.MOMDATASTATE = '0'  " +
            " AND lb.MOMDATASTATE = '0'  " +
            " AND lb.MomXBKId = bk.id " +
            " and lb.momjobnumber=? " +
            " and lb.mompartsdrawingNo=? " +
            " and lb.momcompdrawingno=? ";
    public static final String insertSLJLBSql = "insert  into DGMOMPTDGMOMGLLJJSLJLB(id,momjobnumber,mompartsdrawingno,momcompdrawingno,momxbkid,momisused,momdatastate,MomCompBatOrderId) values(?,?,?,?,?,?,?,?)";
    public static final String updateXBKSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set mommaterialstate='1' where id=?";
    public static final String getFeedingDataSql = "SELECT " +
            " id," +
            " MOMJOBNUMBER MOMJOBNUMBER, " +
            " MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER, " +
            " MOMPARTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " MOMLENGTH MOMLENGTH, " +
            " MOMEXTENSIONFORM EXTENSIONTYPE, " +
            " MOMNUMBER extensionnumber, " +
            " MOMTUBECOILTOPCODE, " +
            " MOMTUBECOILTAILCODE  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            " MOMDATASTATE = '0' " +
            " and MOMEXTENSIONFORM is not null " +
            " AND ( MOMTUBECOILTOPCODE = ? OR MOMTUBECOILTAILCODE = ? ) ";
    public static final String getBatchId = "  SELECT DISTINCT   " +
            "    br.id bid   " +
            "FROM   " +
            "DGMOMPTCOMPONENTORDER cr   " +
            "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER br  ON br.COMPONENTORDERIDS LIKE '%' || cr.id || '%'   " +
            "   and cr.id=?";
    public static final String getParentIdS = "SELECT er.id FROM DGMOMPTCOMPONENTORDER er, DGMOMPTDGMOMGLFGMZDHEWB wb WHERE wb.MOMCOMPONENTORDERID = er.id AND wb.MOMDATASTATE = '0'";
    public static final String getAutomaticWeldingHomePageDataSql = "SELECT DISTINCT   " +
            "   cr.id,   " +
            "   cr.JOBNUMBER momjobnumber,   " +
            "   cr.FINISHQTY finishedNum,   " +
            "   CONCAT( CONCAT( dh.MOMSPECIFICATION, '/' ), dh.MOMMATERIAL ) AS specifications,   " +
            "   cr.PARTSDRAWINGNUMBER partsdrawingnumber,   " +
            "   cr.COMPONENTDRAWINGNUMBER componentdrawingnumber,   " +
            "   cr.TUBENUM numberofpipes,   " +
            "   cr.TUBELENGTH length," +
            "   dh.MOMSECTIONDISTANCE MOMLEFTSECTIONDISTANCE," +
            "   dh.MOMRIGHTSECTIONDISTANCE    " +
            "FROM   " +
            "   DGMOMPTCOMPONENTORDER cr   " +
            "   LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh ON cr.partorderplanid = dh.MOMPARTORDERPLANID    " +
            "   AND cr.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO    " +
            "   AND cr.TUBELENGTH = dh.MOMREQUIREDLENGTH    " +
            "WHERE   " +
            "   cr.ljlb = '小屏'    " +
            "   AND cr.COMPONENTORDERPID IN (   " +
            "   SELECT   " +
            "      id    " +
            "   FROM   " +
            "      DGMOMPTCOMPONENTORDER    " +
            "   WHERE   " +
            "   COMPONENTORDERPID IN ( SELECT er.id FROM DGMOMPTCOMPONENTORDER er, DGMOMPTDGMOMGLFGMZDHEWB wb WHERE wb.MOMCOMPONENTORDERID = er.id AND wb.MOMDATASTATE = '0' )    " +
            "   ) ";
    public static final String getAutomaticWeldingHomePageDataFirstSql = "SELECT " +
            " *  " +
            "FROM " +
            " ( " +
            " SELECT DISTINCT " +
            " cr.JOBNUMBER momjobnumber, " +
            " sum( cr.FINISHQTY ) finishedNum, " +
            " cr.PARTSDRAWINGNUMBER partsdrawingnumber, " +
            " sum( cr.TUBENUM ) numberofpipes  " +
            " FROM " +
            " DGMOMPTCOMPONENTORDER cr " +
            " LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh ON cr.partorderplanid = dh.MOMPARTORDERPLANID  " +
            " AND cr.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO  " +
            " AND cr.TUBELENGTH = dh.MOMREQUIREDLENGTH  " +
            " WHERE " +
            " cr.ljlb = '小屏'  " +
            " AND cr.COMPONENTORDERPID IN ( " +
            " SELECT " +
            " id  " +
            " FROM " +
            " DGMOMPTCOMPONENTORDER  " +
            " WHERE " +
            " COMPONENTORDERPID IN ( SELECT er.id FROM DGMOMPTCOMPONENTORDER er, DGMOMPTDGMOMGLFGMZDHEWB wb WHERE wb.MOMCOMPONENTORDERID = er.id AND wb.MOMDATASTATE = '0' )  " +
            " )  " +
            " GROUP BY " +
            " cr.JOBNUMBER, " +
            " cr.PARTSDRAWINGNUMBER  " +
            " ) cr where 1=1 ";
    public static final String getAutomaticWeldingHomePageDataSql1 = "SELECT " +
            " cr.id," +
            " br.id bid " +
            " FROM " +
            "  DGMOMPTCOMPONENTORDER cr  " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER br ON br.COMPONENTORDERIDS like '%'||cr.id||'%' " +
            " WHERE " +
            " cr.ljlb = '小屏'" +
            " and cr.ORDERSTATUS!='2' ";
    public static final String getAutomaticWeldingHomePageDataSql2 = "SELECT DISTINCT " +
            " br.id bid " +
            " FROM " +
            "  DGMOMPTCOMPONENTORDER cr  " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER br ON br.COMPONENTORDERIDS like '%'||cr.id||'%' " +
            " WHERE " +
            " cr.ljlb = '小屏'";
    public static final String getAutomaticWeldingWeldingTasksSql = "SELECT DISTINCT" +
            " fb.id," +
            "mx.MOMLENGTH ," +
            "mx.MOMISSTANDARDEND, " +
            "mx.MOMORIENTATION ," +
            "fb.MOMROOTNUMBER" +
            " FROM " +
            "DGMOMPTDGMOMGLLXWLGLLJPFB fb " +
            "LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = fb.id " +
            " WHERE" +
            " MOMJOBNUMBER = ? " +
            " AND MOMPARTDRAWINGNO = ? " +
            " AND MOMCOMPONENTDRAWINGNO = ? " +
            " AND fb.MOMDATASTATE='0' " +
            " and fb.MOMBLANKINGLENGTH=?" +
            " order by instr('上,左,右,下',mx.MOMORIENTATION)";
    public static final String zZPSql = "SELECT DISTINCT " +
            "MOMCONVERSIONSEQ1 MOMCONVERSIONSEQ, " +
            "MOMCONVERSIONSEQNUMBER1 MOMCONVERSIONSEQNUMBER " +
            "FROM " +
            " DGMOMPTDGMOMGLLXLLDBL " +
            "WHERE " +
            " MOMJOBNUMBER = ?  " +
            " AND MOMPARTDRAWINGNO = ?  " +
            " AND MOMCOMPONENTDRAWINGNO = ?  " +
            " AND MOMDATASTATE = '0'  " +
            " AND MOMBLANKINGLENGTH=?";
    public static final String batNoSql = "SELECT " +
            " br.BATCHNO batchnumber  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER cr " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER br ON cr.id = br.COMPONENTORDERID  " +
            "WHERE " +
            " cr.COMPONENTDRAWINGNAME LIKE '%管屏'" +
            " and cr.JOBNUMBER=? " +
            " and cr.PARTSDRAWINGNUMBER=?" +
            " and cr.COMPONENTDRAWINGNUMBER=?";
    public static final String getAutomaticWeldingFeedingListSql = "SELECT  " +
            "il.smallScreenWeldId id,il.JOBNUMBER MOMJOBNUMBER,il.PARTSDRAWINGNUMBER,il.COMPONENTDRAWINGNUMBER,il.length," +
            "CONCAT( concat( CONCAT( CONCAT( nt.MOMDIAMETER, 'x' ), nt.MOMWALLTHICKNESS ), '/' ), nt.MOMMATERIAL ) AS specifications " +
            " FROM" +
            " DGMOMPTSSWELDDETAIL il " +
            " LEFT JOIN DGMOMPTBIGSCREENWELD ld ON ld.id = il.smallScreenWeldId " +
            " left join DGMOMPTCOMPONENTORDER er on er.id=ld.COMPONENTORDERID" +
            " left join DGMOMPTDGFGMBZCOMPONENT nt on nt.id=er.materialid" +
            " WHERE" +
            " il.PIPETYPE = '1'";
    public static final String selectNumberSql = "select id,momnumber from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? " +
            "and MOMCOMPONENTDRAWINGNO=? " +
            "and MOMPARTDRAWINGNUMBER=? " +
            "and MOMLENGTH=?" +
            "and MOMSCREENSPLICINGFORM=?";
    public static final String selectNumberSql1 = "select id,momnumber from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? " +
            "and MOMCOMPONENTDRAWINGNO=? " +
            "and MOMPARTDRAWINGNUMBER=? " +
            "and MOMLENGTH=?" +
            "and MomRunningScreenfFormat=?";
    public static final String insertZDHXQSql = "INSERT INTO DGMOMPTDGMOMGLLJJZDHZYXQ (ID, " +
            "MOMCREATEEDIT_CREATEDBY, " +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            "MOMLSABANDON," +
            " VERSION," +
            "MOMBIGSCREENWELDDETAILID," +
            " MOMBIGSCREENWELDID," +
            "MOMNOS, " +
            "MOMSPLLINGS) " +
            "VALUES (?,  ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?,  ?, ?)";
    public static final String selectXPNumberSql = "select id,momnumber from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? " +
            "and MOMCOMPONENTDRAWINGNO=? " +
            "and MOMPARTDRAWINGNUMBER=? " +
            "and MOMLENGTH=?" +
            "and MomRunningScreenfFormat=to_char(?)";
    public static final String updateNumberSql = "update  DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+? where id=? ";
    public static final String updatePaiGongJLSql = "update DGMOMPTDISPATCHORDER set finishedNum=finishedNum+? where id=?";
    public static final String insertBaoGongJlSql = "";
    public static final String insertZaiZhiPinSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (" +
            " ID," +
            "MOMCOMPONENTDRAWINGNO," +
            "MOMDATASTATE," +
            "MOMJOBNUMBER," +
            "MOMLENGTH," +
            "MOMMATERIALQUALITY," +
            "MOMMATERIALTYPE," +
            "MOMNUMBER," +
            "MOMPARTDRAWINGNUMBER," +
            "MOMRELATEDPROCESSES," +
            "MOMSCREENSPLICINGFORM," +
            "MOMSPECIFICATIONS," +
            "MOMWAREHOUSE," +
            "MOMREPORTINGWORKERS," +
            "momby1," +
            "MomPartName," +
            "MomRunningScreenfFormat" +
            " )" +
            "VALUES " +
            " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    public static final String getSubLargeScreenPageDataSql1 = "SELECT DISTINCT " +
            " er.id, " +
            " xq.MOMBIGSCREENWELDDETAILID lid," +
            " xq.MOMBIGSCREENWELDID did, " +
            " il.JOBNUMBER MOMJOBNUMBER, " +
            " il.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER, " +
            " il.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " il.QTY QTY, " +
            " il.LENGTH, " +
            " xq.MOMNOS SERIALNUMBERS, " +
            " xq.MOMSPLLINGS SMALLSCREENTYPE, " +
            " er.FINISHQTY, " +
            " il.PRODUCTIONSTATUS, " +
            " CONCAT( CONCAT( dh.MOMSPECIFICATION, '/' ), dh.MOMMATERIAL ) AS specifications  " +
            "FROM " +
            "DGMOMPTDGMOMGLLJJZDHZYXQ  xq   " +
            " LEFT JOIN DGMOMPTBSWELDDETAIL il on xq.MOMBIGSCREENWELDDETAILID LIKE '%'||il.id||'%' " +
            " LEFT JOIN DGMOMPTBIGSCREENWELD ld ON ld.id = il.BIGSCREENWELDID " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = ld.COMPONENTORDERID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh ON er.partorderplanid = dh.MOMPARTORDERPLANID  " +
            " AND er.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO  " +
            " AND il.LENGTH = dh.MOMREQUIREDLENGTH  " +
            "WHERE " +
            " il.SCREENTYPE = '1'  " +
            " AND er.id IS NOT NULL  " +
            " AND er.COMPONENTORDERPID IN ( SELECT er.id FROM DGMOMPTCOMPONENTORDER er, DGMOMPTDGMOMGLFGMZDHEWB wb WHERE wb.MOMCOMPONENTORDERID = er.id AND wb.MOMDATASTATE = '0' )  " +
            " AND er.orderstatus != '2'  " +
            " AND er.ljlb = '次大屏' " +
            " AND il.PRODUCTIONSTATUS='1'" +
            " and xq.momdatastate='0'";
    public static final String getSubLargeScreenPageDataSql3 = "SELECT DISTINCT " +
            " er.id, " +
            " il.id lid," +
            " ld.id did, " +
            " il.JOBNUMBER MOMJOBNUMBER, " +
            " il.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER, " +
            " il.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " il.QTY QTY, " +
            " il.LENGTH, " +
            " to_char(il.SCREENSERIALNUMBER) SERIALNUMBERS, " +
            " il.SMALLSCREENTYPE, " +
            " er.FINISHQTY, " +
            " il.PRODUCTIONSTATUS, " +
            " CONCAT( CONCAT(dh.MOMSPECIFICATION , '/' ), dh.MOMMATERIAL ) AS specifications,  " +
            " dh.MOMSECTIONDISTANCE MOMLEFTSECTIONDISTANCE," +
            " dh.MOMRIGHTSECTIONDISTANCE    " +
            "FROM " +
            " DGMOMPTBSWELDDETAIL il " +
            " LEFT JOIN DGMOMPTBIGSCREENWELD ld ON ld.id = il.BIGSCREENWELDID " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = ld.COMPONENTORDERID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXLLDZDH dh ON er.partorderplanid = dh.MOMPARTORDERPLANID  " +
            " AND er.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO  " +
            " AND il.LENGTH = dh.MOMREQUIREDLENGTH  " +
            "WHERE " +
            " il.SCREENTYPE = '1'  " +
            " AND er.id IS NOT NULL  " +
            " AND er.COMPONENTORDERPID IN ( SELECT er.id FROM DGMOMPTCOMPONENTORDER er, DGMOMPTDGMOMGLFGMZDHEWB wb WHERE wb.MOMCOMPONENTORDERID = er.id AND wb.MOMDATASTATE = '0' )  " +
            " AND er.orderstatus != '2'  " +
            " AND er.ljlb = '次大屏' " +
            " And il.PRODUCTIONSTATUS='0'";
    public static final String getSubLargeScreenPageDataSql2 = "SELECT" +
            " er.id lid," +
            "er.MOMJOBNUMBER MOMJOBNUMBER," +
            "er.MOMPARTDRAWINGNUMBER COMPONENTDRAWINGNUMBER," +
            "er.MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER ," +
            "er.MOMSCREENSPLICINGFORM SMALLSCREENTYPE," +
            "er.momlength LENGTH," +
            "er.momby1 SERIALNUMBERS," +
            "er.momnumber QTY," +
            "CONCAT( concat( er.MomSpecifications, '/' ), er.MomMaterialQuality ) AS specifications" +
            " FROM" +
            " DGMOMPTDGMOMGLLJEJKGLXBK er" +
            " WHERE" +
            " er.MOMSCREENSPLICINGFORM is not NULL" +
            " and er.mompartname='次大屏' ";

    public static final String ViewWorkInProgressSql = "SELECT " +
            " er.id," +
            " er.MOMJOBNUMBER," +
            " er.MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER," +
            " er.MOMPARTDRAWINGNUMBER COMPONENTDRAWINGNUMBER," +
            " er.MOMLENGTH LENGTH," +
            " er.MOMNUMBER," +
            " er.MomRunningScreenfFormat smallscreentype" +
            " FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK er " +
            "WHERE " +
            " er.MomPartName = '小屏'";
    public static final String updateLJSql = "update DGMOMPTCOMPONENTORDER set FINISHQTY=FINISHQTY+?,ORDERSTATUS=? , MOMCREATEEDIT_LASTCHANGEDBY=? , MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=?";
    public static final String updateBLJSql = "update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=FINISHQTY+? , ORDERSTATUS='1' , MOMCREATEEDIT_LASTCHANGEDBY=? , MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=?";
    public static final String updateBLJStatusSql = "update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS='2' , MOMCREATEEDIT_LASTCHANGEDBY=? , MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? and FINISHQTY=QTY ";

}
