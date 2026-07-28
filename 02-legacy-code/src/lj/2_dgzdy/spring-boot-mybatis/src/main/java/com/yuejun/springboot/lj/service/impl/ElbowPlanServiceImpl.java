package com.yuejun.springboot.lj.service.impl;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.BaseRuntimeException;
import com.yuejun.springboot.fgmjk.util.IpConfig;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.AutomaticWeldSpelling;
import com.yuejun.springboot.lj.automaticWeldingSpelling.sql.AutomaticWeldingSpellingSql;
import com.yuejun.springboot.lj.entity.*;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbow;
import com.yuejun.springboot.lj.manualElbow.sql.ManualElbowSql;
import com.yuejun.springboot.lj.service.ElbowPlanService;
import com.yuejun.springboot.lj.turnOverOutboundTask.entity.MaterialsData;
import com.yuejun.springboot.lj.turnOverOutboundTask.vo.MaterialsVo;
import com.yuejun.springboot.lj.vo.ExtensionDataVo;
import com.yuejun.springboot.lj.vo.PlanningDataVo;
import com.yuejun.springboot.lj.vo.SaveElbowPlanVo;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;

import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * 弯管计划
 *
 * @author LJ
 * @date 2023/10/16$
 * @see
 */
@Slf4j
@Service
public class ElbowPlanServiceImpl implements ElbowPlanService {
    JDBCUtils jdbcutils = new JDBCUtils();

    @Override
    public JSONObject selectElbowPlanData(ElbowPlan elbowPlan) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询弯管计划首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取零件订单数据
            String bqlStatement = getJobAndPartSql;

            //工号
            if (StringUtils.isNotEmpty(elbowPlan.getMOMJOBNUMBER())) {
                bqlStatement = bqlStatement + " and er.JOBNUMBER like '%" + elbowPlan.getMOMJOBNUMBER() + "%'";
            }
            //状态
            if (StringUtils.isNotEmpty(elbowPlan.getSTATUS())) {
                if (elbowPlan.getSTATUS().equals("0")) {
                    bqlStatement = bqlStatement + " and (gl.elbowPlanStatus = '" + elbowPlan.getSTATUS() + "' or gl.elbowPlanStatus is null)";
                } else
                    bqlStatement = bqlStatement + " and gl.elbowPlanStatus = '" + elbowPlan.getSTATUS() + "'";
            }
            //部件图号
            if (StringUtils.isNotEmpty(elbowPlan.getPARTSDRAWINGNUMBER())) {
                bqlStatement = bqlStatement + " and er.PARTSDRAWINGNUMBER like '%" + elbowPlan.getPARTSDRAWINGNUMBER() + "%'";
            }
            //项目日期筛选
            if (StringUtils.isNotEmpty(elbowPlan.getStarttime())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANYEAR = '" + elbowPlan.getStarttime() + "'";
            }
            if (StringUtils.isNotEmpty(elbowPlan.getEndtime())) {
                bqlStatement = bqlStatement + " and gl.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn(elbowPlan.getEndtime()) + ")";
            }
            bqlStatement = bqlStatement + " order by er.JOBNUMBER,er.PARTSDRAWINGNUMBER DESC ";
//            bqlStatement=bqlStatement+" order by MOMPROJECTPLAN ";
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            BigDecimal totality = jdbcutils.getValue(conn, sql);//弯管计划首页数据总数
            String dataSql = "SELECT DISTINCT " +
                    "MOMJOBNUMBER," +
                    "PARTSDRAWINGNUMBER," +
                    "LEADTIME," +
                    "status, " +
                    "MOMPROJECTNAME," +
                    "MOMPROJECTPLAN," +
                    "PARTNAME " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql = dataSql +
                    ") d " +
                    " WHERE" +
                    " ROWNUM <=  " + elbowPlan.getPageSize() * elbowPlan.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (elbowPlan.getPageSize() * (elbowPlan.getCurrentPage() - 1) + 1);
            List<ElbowPlan> list = jdbcutils.getForList(conn, ElbowPlan.class, dataSql);//获取弯管计划首页数据

            StringBuilder totalAngleHeadSql = new StringBuilder("SELECT DISTINCT " +
                    "SUM( MomElbowHeadNumber ) " +
                    " FROM " +
                    " DGMOMPTCOMPONENTORDER er" +
                    " left join DGMOMPTDGMOMGLLXLLDWG wg on wg.id=er.ELBOWID " +
                    " WHERE " +
                    " HASDELETED = '0' " +
                    " AND  ljlb='弯管'" +
                    " and JOBNUMBER=? and PARTSDRAWINGNUMBER=? ");//获取弯头数量
            StringBuilder totalDispatchingQtySql = new StringBuilder("SELECT DISTINCT " +
                    " jh.MomDistributionQty DISPATCHINGQTY,jh.momby1 " +
                    " FROM " +
                    " DGMOMPTDGMOMGLLJJJHGLWGJH jh " +
                    " left join DGMOMPTCOMPONENTORDER er  on jh.MomComponentOrderId=er.id" +
                    " WHERE " +
                    " er.HASDELETED = '0' " +
                    " AND  er.ljlb='弯管'" +
                    " and er.JOBNUMBER=? and er.PARTSDRAWINGNUMBER=?");//派发数量
            StringBuilder totalElbowSql = new StringBuilder("SELECT DISTINCT " +
                    "SUM( QTY ) " +
                    "FROM " +
                    " DGMOMPTCOMPONENTORDER " +
                    " WHERE " +
                    "HASDELETED = '0' " +
                    "AND  ljlb='弯管'" +
                    " and JOBNUMBER=? and PARTSDRAWINGNUMBER=? ");//获取总弯管数量
            StringBuilder totalCompleteQtySql = new StringBuilder("SELECT " +
                    "sum(MOMCOMPLETEQTY) " +
                    "from ( " +
                    "SELECT DISTINCT " +
                    " jh.momby1,jh.MOMCOMPLETEQTY " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJJJHGLWGJH jh " +
                    " LEFT JOIN DGMOMPTCOMPONENTORDER er ON jh.MomComponentOrderId = er.id  " +
                    "WHERE " +
                    " jh.momdatastate = '0'  " +
                    " AND er.HASDELETED = '0'  " +
                    " AND er.ljlb = '弯管'  " +
                    " AND er.JOBNUMBER =?  " +
                    " AND er.PARTSDRAWINGNUMBER =? " +
                    " and MOMCOMPLETEQTY>0 " +
                    " )");//获取完成数量
            for (int i = 0; i < list.size(); i++) {

                BigDecimal totalElbowQty = jdbcutils.getValue(conn, totalElbowSql.toString(), list.get(i).getMOMJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());

                BigDecimal totalAngleHeadQty = jdbcutils.getValue(conn, totalAngleHeadSql.toString(), list.get(i).getMOMJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());

                List<ElbowPlan> list1 = jdbcutils.getForList(conn, ElbowPlan.class, totalDispatchingQtySql.toString(), list.get(i).getMOMJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());
                Map<String, BigDecimal> map = new HashMap<>();
                BigDecimal totalDispatchingQty = list1.stream().filter(t -> StringUtils.isNotEmpty(t.getMOMBY1())).filter(distinctByKey(t -> t.getMOMBY1())).map(ElbowPlan::getDISPATCHINGQTY).reduce(BigDecimal.ZERO, BigDecimal::add);
//                for (ElbowPlan e : list1) {
//                    if (!map.containsKey(e.getMOMBY1()))
//                        map.put(e.getMOMBY1(), e.getDISPATCHINGQTY());
//                }
//                for (BigDecimal b : map.values()) {
//                    if (b != null)
//                        totalDispatchingQty = totalDispatchingQty.add(b);
//                }

                BigDecimal totalCompleteQty = jdbcutils.getValue(conn, totalCompleteQtySql.toString(), list.get(i).getMOMJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());

//                StringBuilder startDateSql = new StringBuilder("SELECT" +
//                        " to_char(max( trunc( jh.MOMCOMPLETETIME ) ), 'yyyy-MM-dd' ) MOMCOMPLETETIME   " +
//                        "FROM " +
//                        " DGMOMPTCOMPONENTORDER er " +
//                        " LEFT JOIN DGMOMPTDGMOMGLLJJJHGLWGJH jh ON jh.MomComponentOrderId = er.id where er.JOBNUMBER=? and er.PARTSDRAWINGNUMBER=?");//获取开始时间
//                ElbowPlan startDates = jdbcutils.getInstance(conn, ElbowPlan.class, startDateSql.toString(),list.get(i).getMOMJOBNUMBER(), list.get(i).getPARTSDRAWINGNUMBER());
//                if (startDates != null && startDates.getStarttime() != null)
//                    list.get(i).setPLANSTARTTIME(startDates.getPLANSTARTTIME());
                list.get(i).setTOTALELBOWQTY(totalElbowQty);
                list.get(i).setTOTALANGLEHEADQTY(totalAngleHeadQty);
                list.get(i).setDISPATCHINGQTY(totalDispatchingQty);
                list.get(i).setCOMPLETEQTY(totalCompleteQty);
                if (list.get(i).getTOTALELBOWQTY() == null)
                    list.get(i).setCOMPLETEQTY(new BigDecimal("0"));
                if (list.get(i).getTOTALANGLEHEADQTY() == null)
                    list.get(i).setTOTALANGLEHEADQTY(new BigDecimal("0"));
                if (list.get(i).getDISPATCHINGQTY() == null)
                    list.get(i).setDISPATCHINGQTY(new BigDecimal("0"));
                if (list.get(i).getCOMPLETEQTY() == null)
                    list.get(i).setCOMPLETEQTY(new BigDecimal("0"));
                if (list.get(i).getSTATUS() == null)
                    list.get(i).setSTATUS("0");
            }
            list=list.stream().sorted(Comparator.comparing(ElbowPlan::getMOMJOBNUMBER).thenComparing(ElbowPlan::getPARTSDRAWINGNUMBER)).collect(Collectors.toList());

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
    public JSONObject selectElbowPlanDetailData(ElbowPlan elbowPlan) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder detailSql = new StringBuilder("SELECT DISTINCT " +
                    " er.id," +
                    " er.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER," +
                    " er.ELBOWDRAWINGNUMBER," +
                    " er.TUBELENGTH," +
                    " er.QTY ELBOWQTY," +
                    " wg.MomElbowHeadNumber ANGLEHEADQTY," +
                    " wg.MOMBENDINGRADIUS BENDINGRADIUS," +
                    " jh.MomDispatchingGroup DISPATCHINGGROUP," +
                    " bz.MOMTEAMNAME DispatchingGroupName," +
//                    " jh.MomDistributionQty ," +
//                    " jh.MOMCOMPLETEQTY ," +
                    " to_char(jh.MOMCOMPLETETIME,'yyyy-MM-dd') MOMCOMPLETETIME," +
                    " gl.momProjectPlan LEADTIME," +
                    " gl.id partid," +
                    " wg.id wid," +
                    " wg.MOMTUBENUMBER MOMHOLEASSEMBLYNO," +
                    " er.elbowPlanStatus status," +
                    " wg.MOMLEFTSTRAIGHTLENGTH," +
                    " wg.MOMRIGHTSTRAIGHTLENGTH," +
                    " wg.MOMUPPERSTRAIGHTLENGTH," +
                    " wg.MOMLOWERSTRAIGHTLENGTH," +
                    " concat(concat(wg.MOMMATERIAL,'/'),wg.MOMSPECIFICATION) specifications," +
                    " sum(jh.MOMCOMPLETEQTY) over (partition by er.id) COMPLETEQTY," +
                    " jh.MomDistributionQty DISPATCHINGQTY,jh.momby1 " +
//                    " il.id iid " +
                    " FROM" +
                    " DGMOMPTCOMPONENTORDER er " +
                    " left join DGMOMPTDGMOMGLCLFSCGL gl  on gl.id=er.PARTORDERPLANID" +
                    " left join DGMOMPTDGMOMGLLXLLDWG wg on wg.id=er.ELBOWID " +
                    " left join DGMOMPTDGMOMGLLJJJHGLWGJH jh on jh.MomComponentOrderId=er.id " +
//                    " left join DGMOMPTDISPATCHORDERDETAIL il on jh.MomDispatchingDetailOrderId=il.id " +
                    " left join DGMOMPTDGMOMGLHQYBZGL bz on bz.id=jh.MomDispatchingGroup " +
                    " WHERE" +
                    " er.HASDELETED='0'" +
                    " and gl.hasdeleted='0'" +
//                    " and wg.momdatastate='0'" +
//                    " and jh.momdatastate='0'" +
                    " AND er.COMPONENTTYPE='7'" +
                    " and er.JOBNUMBER=? and er.PARTSDRAWINGNUMBER=? ");
            if (StringUtils.isNotEmpty(elbowPlan.getSTATUS())) {
                if (elbowPlan.getSTATUS().equals("0"))
                    detailSql.append(" and (er.elbowPlanStatus='0' or er.elbowPlanStatus is null)");
                else
                    detailSql.append("and (er.elbowPlanStatus='" + elbowPlan.getSTATUS() + "')");
            }
            if (StringUtils.isNotEmpty(elbowPlan.getMOMHOLEASSEMBLYNO()))
                detailSql.append(" and wg.MOMTUBENUMBER='" + elbowPlan.getMOMHOLEASSEMBLYNO() + "' ");

            detailSql.append(" order by wg.MOMTUBENUMBER ASC ");

            List<ElbowPlanDetail> details = jdbcutils.getForList(conn, ElbowPlanDetail.class, detailSql.toString(), elbowPlan.getMOMJOBNUMBER(), elbowPlan.getPARTSDRAWINGNUMBER());
            if (details != null && details.size() > 0) {
                List<WgData> wgDataList = details.stream()
                        .filter(t -> StringUtils.isNotEmpty(t.getMOMBY1()))
                        .filter(distinctByKey(t -> t.getMOMBY1()))
                        .collect(Collectors.groupingBy(ElbowPlanDetail::getMOMBY1))
                        .entrySet()
                        .stream()
                        .map(entry -> {
                            String key = entry.getKey();
                            List<ElbowPlanDetail> value = entry.getValue();
                            BigDecimal sum = value.stream().filter(t -> t.getMOMBY1().equals(key)).map(ElbowPlanDetail::getDISPATCHINGQTY).reduce(BigDecimal.ZERO, BigDecimal::add);
                            return new WgData(sum, key);
                        })
                        .collect(Collectors.toList());
                details = details.stream()
                        .map(object -> {
                            ElbowPlanDetail detail = new ElbowPlanDetail();
                            BeanUtils.copyProperties(object, detail);
                            if (StringUtils.isNotEmpty(detail.getMOMBY1())) {
                                BigDecimal disPQty = wgDataList.stream().filter(t -> t.getMomby1().equals(detail.getMOMBY1())).collect(Collectors.toList()).get(0).getMOMCOMPLETEQTY();
                                detail.setISSUEDQTY(disPQty == null ? new BigDecimal("0") : disPQty);
                            } else if (detail.getISSUEDQTY() == null)
                                detail.setISSUEDQTY(new BigDecimal("0"));
                            return detail;
                        })
                        .collect(Collectors.toList());
                for (int i = 0; i < details.size(); i++) {

                    details.get(i).setSPECIFICATIONS(details.get(i).getSPECIFICATIONS().replace("Φ", "φ"));
//                StringBuilder selectWGSql = new StringBuilder("");
                    StringBuilder selectQtySql = new StringBuilder("select id,(MOMNUMBER-to_number(nvl(MOMWGQty,0))) momnumber  from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
                            "MOMDATASTATE='0' and " +
                            "MOMJOBNUMBER='" + elbowPlan.getMOMJOBNUMBER() + "' and " +
                            "MOMSPECIFICATIONS='" + details.get(i).getSPECIFICATIONS().split("/")[1] + "' " +
                            " AND MOMMATERIALQUALITY = '" + details.get(i).getSPECIFICATIONS().split("/")[0] + "' " +
                            " and MOMLENGTH='" + details.get(i).getTUBELENGTH() + "' and momdatastate='0' ");
//                if ((details.get(i).getMOMLEFTSTRAIGHTLENGTH() == null || details.get(i).getMOMRIGHTSTRAIGHTLENGTH() == null)) {
//                    if ((details.get(i).getMOMUPPERSTRAIGHTLENGTH() == null || details.get(i).getMOMLOWERSTRAIGHTLENGTH() == null))
//                        selectQtySql.append(" AND MOMRELATEDPROCESSES ='倒角' ");
//                }
//
//                if ((details.get(i).getMOMLEFTSTRAIGHTLENGTH() != null && details.get(i).getMOMRIGHTSTRAIGHTLENGTH() == null) || (details.get(i).getMOMUPPERSTRAIGHTLENGTH() != null && details.get(i).getMOMLOWERSTRAIGHTLENGTH() == null) || (details.get(i).getMOMUPPERSTRAIGHTLENGTH() == null && details.get(i).getMOMLOWERSTRAIGHTLENGTH() == null)) {
//                    selectQtySql.append(" AND MOMLEFTCHAMFER is not null ");
//                }
//                if ((details.get(i).getMOMRIGHTSTRAIGHTLENGTH() != null && details.get(i).getMOMLEFTSTRAIGHTLENGTH() == null) || (details.get(i).getMOMLOWERSTRAIGHTLENGTH() != null && details.get(i).getMOMUPPERSTRAIGHTLENGTH() == null) || (details.get(i).getMOMLOWERSTRAIGHTLENGTH() == null && details.get(i).getMOMUPPERSTRAIGHTLENGTH() == null)) {
//                    selectQtySql.append(" AND MOMRIGHTCHAMFER is not null ");
//                }
//                if ((details.get(i).getMOMRIGHTSTRAIGHTLENGTH() != null && details.get(i).getMOMLEFTSTRAIGHTLENGTH() != null) || (details.get(i).getMOMLOWERSTRAIGHTLENGTH() != null && details.get(i).getMOMUPPERSTRAIGHTLENGTH() != null)) {
                    selectQtySql.append(" and MOMRELATEDPROCESSES ='切管'");
//                }
                    ElbowPlan elbowPlan1 = jdbcutils.getInstance(conn, ElbowPlan.class, selectQtySql.toString());

                    if (elbowPlan1 != null && elbowPlan1.getID() != null && elbowPlan1.getMOMNUMBER() != null) {
                        details.get(i).setZID(elbowPlan1.getID());
                        if (elbowPlan1.getMOMNUMBER().compareTo(details.get(i).getELBOWQTY().subtract(details.get(i).getISSUEDQTY())) == 1) {
                            details.get(i).setUNSUEDQTY(details.get(i).getELBOWQTY().subtract(details.get(i).getISSUEDQTY()));
                        } else {
                            details.get(i).setUNSUEDQTY(elbowPlan1.getMOMNUMBER());
                        }
                    } else
                        details.get(i).setUNSUEDQTY(new BigDecimal("0"));
                    List<ElbowPlanDetail> forms = jdbcutils.getForList(conn, ElbowPlanDetail.class,
                            getJCForm, details.get(i).getJOBNUMBER(),
                            details.get(i).getPARTSDRAWINGNUMBER(),
                            details.get(i).getCOMPONENTDRAWINGNUMBER(),
                            details.get(i).getTUBELENGTH());
                    String form = forms.stream().map(ElbowPlanDetail::getMOMFORM).collect(Collectors.joining(","));
                    details.get(i).setMOMFORM(form);
                }
                details = details.stream()
                        .map(object -> {
                            ElbowPlanDetail detail = new ElbowPlanDetail();
                            BeanUtils.copyProperties(object, detail);
                            if (detail.getCOMPLETEQTY() == null)
                                detail.setCOMPLETEQTY(new BigDecimal("0"));
                            if (detail.getDISTRIBUTABLEQTY() == null)
                                detail.setDISTRIBUTABLEQTY(new BigDecimal("0"));
                            detail.setJOBNUMBER(elbowPlan.getMOMJOBNUMBER());
                            detail.setPARTSDRAWINGNUMBER(elbowPlan.getPARTSDRAWINGNUMBER());
                            if (detail.getSTATUS() == null)
                                detail.setSTATUS("0");
                            return detail;
                        })
                        .collect(Collectors.toList());
            }
//            Map<Object,List<ElbowPlanDetail>> data=details.stream().collect(Collectors.groupingBy(ElbowPlanDetail::getMOMHOLEASSEMBLYNO,Collectors.toList()));
            JS.put("data", details);
//            JS.put("totality", totality);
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
    public JSONObject queryHoleNos(ElbowPlan elbowPlan) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取孔组件下拉数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder detailSql = new StringBuilder("SELECT DISTINCT " +
                    " wg.MOMTUBENUMBER MOMHOLEASSEMBLYNO" +
                    " FROM" +
                    " DGMOMPTCOMPONENTORDER er" +
                    " left join DGMOMPTDGMOMGLLXLLDWG wg on wg.id=er.ELBOWID " +
                    " WHERE" +
                    " er.HASDELETED='0'" +
                    " AND er.COMPONENTTYPE='7'" +
                    " and er.JOBNUMBER=? and er.PARTSDRAWINGNUMBER=? order by wg.MOMTUBENUMBER ");

            List<ElbowPlanDetail> details = jdbcutils.getForList(conn, ElbowPlanDetail.class, detailSql.toString(), elbowPlan.getMOMJOBNUMBER(), elbowPlan.getPARTSDRAWINGNUMBER());
            JS.put("data", details);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取孔组件下拉数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryQty(SaveElbowPlanVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取立库数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            MaterialsVo materialsVo=new MaterialsVo();
            List<MaterialsData> kcData = new ArrayList<>();
            if (vo != null) {
                //去重工号、部件图号、材质规格、长度、接长
                Map<String, List<ElbowPlanDetail>> queryMap = vo.getElbowPlanDetails().stream().collect(Collectors.groupingBy(t ->
                        t.getJOBNUMBER() + "~" + t.getPARTSDRAWINGNUMBER() + "~" + t.getSPECIFICATIONS() + "~" + t.getTUBELENGTH() + "~" + (StringUtils.isNotEmpty(t.getMOMFORM()) ? t.getMOMFORM() : "-") + "~"));
                for (Map.Entry<String, List<ElbowPlanDetail>> query : queryMap.entrySet()) {
                    MaterialsData detail = new MaterialsData();
                    detail.setMOMJOBNUMBER(query.getKey().split("~")[0]);
                    detail.setMOMPARTDRAWNO(query.getKey().split("~")[1]);
                    detail.setMOMCONVERSIONSEQ1("弯管");
                    detail.setMOMFORM(query.getKey().split("~")[4].equals("-") ? "" : query.getKey().split("~")[5]);
                    detail.setMOMMATERIAL(query.getKey().split("~")[2].split("/")[0]);
                    detail.setMOMSPECIFICATIONS(query.getKey().split("~")[2].split("/")[1]);
                    detail.setMOMLENGTH(new BigDecimal(query.getKey().split("~")[3]));
                    detail.setIDS(query.getValue().stream().map(ElbowPlanDetail::getID).collect(Collectors.joining(",")));
                    //请求SYM接口参数
                    Map<String, Object> param = new HashMap<>();
                    param.put("part_no", query.getKey().split("~")[0]);
                    param.put("part_nopart_no", query.getKey().split("~")[1]);
                    param.put("material_quality", query.getKey().split("~")[2].split("/")[0]);
                    param.put("outside_diameter", new BigDecimal(query.getKey().split("~")[2].split("/")[1].split("×")[1]));
                    param.put("wall_thickness", new BigDecimal(query.getKey().split("~")[2].split("/")[1].split("×")[0].replace("φ", "")));
                    param.put("currentPage",1);
                    param.put("pageSize",1000);
                    if (!query.getKey().split("~")[4].equals("-"))
                        param.put("splicing", query.getKey().split("~")[4]);
                    param.put("material_length", query.getKey().split("~")[3]);
                    JSONObject data = sendToSYMKC(param);
                        data = JSONObject.parseObject((String) data.get("data"));
                        if ((Integer) data.get("code")==200&&data.get("data") != null) {
                            if(data.get("materialNumber")!=null)
                                detail.setMOMSTOCKQTY(new BigDecimal((Integer) data.get("materialNumber")));
                            else
                                detail.setMOMSTOCKQTY(new BigDecimal("0"));
                        } else
                            detail.setMOMSTOCKQTY(new BigDecimal("0"));
                        kcData.add(detail);
                    }

            }
            if (kcData != null)
                kcData = kcData.stream().sorted(Comparator.comparing(MaterialsData::getMOMLENGTH)).collect(Collectors.toList());
            materialsVo.setMOMCONVERSIONSEQ1("");
            materialsVo.setMaterialsData(kcData);
            JS.put("materialsVo", materialsVo);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取立库数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject saveElbowPlanDetailData(SaveElbowPlanVo saveVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        java.util.Date d = new java.util.Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602;这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            for (ElbowPlanDetail detail : saveVo.getElbowPlanDetails()) {
                String disOrderSql = "SELECT " +
                        " dis.id DISPATCHINGORDERID " +
                        " FROM " +
                        " DGMOMPTCOMPONENTORDER er " +
                        " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID=er.id " +
                        " left join DGMOMPTDISPATCHORDER dis on dis.BATCHCOMPONENTORDERID=bat.id" +
                        " WHERE" +
                        " er.id='" + detail.getID() + "'" +
                        " and dis.planstatus!='2'" +
                        " and bat.ljlb like '%弯管%'";
                List<ElbowPlanDetail> planDetails = jdbcutils.getForList(conn, ElbowPlanDetail.class, disOrderSql);
                String status = "0";
                String selectQtySql = "select sum(nvl(MOMDISTRIBUTIONQTY,0)) from DGMOMPTDGMOMGLLJJJHGLWGJH where MOMCOMPONENTORDERID=? ";
                BigDecimal isUsedQTY = jdbcutils.getValue(conn, selectQtySql, detail.getID());
                if (isUsedQTY == null) {
                    isUsedQTY = new BigDecimal("0");
                }
//                if (isUsedQTY.add(detail.getISSUEDQTY()).compareTo(detail.getELBOWQTY()) == -1)
//                    throw new RuntimeException("下发数量大于可下发数量!");
                //修改零件订单数据状态和派工数量
                if ((detail.getELBOWQTY().subtract(isUsedQTY)).compareTo(detail.getISSUEDQTY()) == 0)
                    status = "2";
//                else if ((detail.getELBOWQTY()).compareTo(detail.getISSUEDQTY())==1)
//                    throw new RuntimeException("下发数量大于可下发数量!");
                else if ((detail.getELBOWQTY().subtract(isUsedQTY)).compareTo(detail.getISSUEDQTY()) == 1)
                    status = "1";

                if (planDetails == null || planDetails.size() == 0) {
                    throw new RuntimeException("工号:" + detail.getJOBNUMBER() + ",部件图号:" + detail.getPARTSDRAWINGNUMBER() + ",弯管图号:" + detail.getELBOWDRAWINGNUMBER() + "未找到派工单数据!");
                }
                String zId = UUID.randomUUID().toString();
                for (ElbowPlanDetail planDetail : planDetails) {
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
                            "VERSION," +
                            "REPORTQTY ) " +
                            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?) ");
                    Integer result1 = jdbcutils.update(conn, insertPGMXSql.toString(),
                            id,
                            detail.getISSUEDQTY(),
                            planDetail.getDISPATCHINGORDERID(),
                            "0",
                            detail.getDISPATCHINGGROUP(),
                            new UserData().getUserData(),
                            0);
                    StringBuilder insertWGZXSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJJJHGLWGJH " +
                            "( id, " +
                            "MomComponentOrderId, " +
                            "MomDemandQty," +
                            "MomDistributionQty, " +
                            "MomDispatchingDetailOrderId, " +
                            "MomDispatchingGroup, " +
                            "MOMCOMPLETETIME, " +
                            "MomLeadTime," +
                            "MOMCREATEEDIT_CREATEDBY," +
                            "MOMCREATEEDIT_CREATEDON," +
                            " momdatastate," +
                            "momby1," +
                            "MOMCOMPLETEQTY," +
                            "MomPartOrderId) " +
                            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP('" + detail.getMOMCOMPLETETIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,0,?) ");
                    Integer result = jdbcutils.update(conn, insertWGZXSql.toString(),
                            UUID.randomUUID().toString(),
                            detail.getID(),
                            detail.getELBOWQTY(),
                            detail.getISSUEDQTY(),
                            id,
                            detail.getDISPATCHINGGROUP(),
                            detail.getLEADTIME(),
                            new UserData().getUserData(),
                            "0",
                            zId,
                            detail.getPARTID());
                    StringBuilder selectPGDMXSql = new StringBuilder("select count(*) from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=?");
                    BigDecimal count = jdbcutils.getValue(conn, selectPGDMXSql.toString(), planDetail.getDISPATCHINGORDERID());
                    Integer result2;
                    if (count.compareTo(new BigDecimal("0")) == 0) {
                        StringBuilder updateLJDDSql = new StringBuilder("update  DGMOMPTDISPATCHORDER " +
                                "set planstatus='" + status + "',BEGINDATE=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),ENDDATE=TO_TIMESTAMP('" + detail.getMOMCOMPLETETIME() + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + planDetail.getDISPATCHINGORDERID() + "'");
                        result2 = jdbcutils.update(conn, updateLJDDSql.toString());
                    } else {
                        StringBuilder updateLJDDSql = new StringBuilder("update  DGMOMPTDISPATCHORDER " +
                                "set planstatus='" + status + "',ENDDATE=TO_TIMESTAMP('" + detail.getMOMCOMPLETETIME() + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + planDetail.getDISPATCHINGORDERID() + "'");
                        result2 = jdbcutils.update(conn, updateLJDDSql.toString());
                    }
                    if (result == 0 || result1 == 0 || result2 == 0) {
                        throw new RuntimeException("工号:" + detail.getJOBNUMBER() + ",部件图号:" + detail.getPARTSDRAWINGNUMBER() + ",弯管图号:" + detail.getELBOWDRAWINGNUMBER() + "新增数据失败！");
                    }
                }


                StringBuilder updateLJDDSql = new StringBuilder("update  DGMOMPTCOMPONENTORDER " +
                        "set elbowPlanStatus='" + status + "' where id='" + detail.getID() + "'");
                Integer result2 = jdbcutils.update(conn, updateLJDDSql.toString());
                if (result2 == 0) {
                    throw new RuntimeException("工号:" + detail.getJOBNUMBER() + ",部件图号:" + detail.getPARTSDRAWINGNUMBER() + ",弯管图号:" + detail.getELBOWDRAWINGNUMBER() + "修改弯管零件订单数据失败！");
                }
                if (detail.getZID() != null) {
                    StringBuilder updateZZPSql = new StringBuilder("update DGMOMPTDGMOMGLLJEJKGLXBK set MOMWGQty=nvl(MOMWGQty,0)+? where id=?");
                    Integer result3 = jdbcutils.update(conn, updateZZPSql.toString(), detail.getISSUEDQTY(), detail.getZID());
                    if (result3 == 0) {
                        throw new RuntimeException("工号:" + detail.getJOBNUMBER() + ",部件图号:" + detail.getPARTSDRAWINGNUMBER() + ",弯管图号:" + detail.getELBOWDRAWINGNUMBER() + "更新在制品数据失败!");
                    }
                }

            }
            StringBuilder selectStatusSql = new StringBuilder("SELECT DISTINCT " +
                    " er.elbowPlanStatus status" +
                    " FROM" +
                    " DGMOMPTCOMPONENTORDER er" +
                    " WHERE" +
                    " er.HASDELETED='0'" +
                    " AND er.COMPONENTTYPE='7'" +
                    " and JOBNUMBER=? and PARTSDRAWINGNUMBER=? ");
            List<ElbowPlan> elbowPlans = jdbcutils.getForList(conn, ElbowPlan.class, selectStatusSql.toString(), saveVo.getElbowPlanDetails().get(0).getJOBNUMBER(), saveVo.getElbowPlanDetails().get(0).getPARTSDRAWINGNUMBER());
            elbowPlans = elbowPlans.stream().filter(distinctByKey(t -> t.getSTATUS())).collect(Collectors.toList());
            String status;
            if (elbowPlans.size() == 1 && elbowPlans.get(0).getSTATUS().equals("2")) {
                status = "2";
            } else if (elbowPlans.size() >= 2) {
                status = "1";
            } else
                status = "0";
            StringBuilder updateStatusSql = new StringBuilder("update  DGMOMPTDGMOMGLCLFSCGL " +
                    "set elbowPlanStatus='" + status + "' where id='" + saveVo.getElbowPlanDetails().get(0).getPARTID() + "'");
            Integer result3 = jdbcutils.update(conn, updateStatusSql.toString());
            if (result3 == 0) {
                throw new RuntimeException("修改部件订单数据失败！");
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
     * 请求SYM的库存查询接口
     *
     * @param query
     * @return
     * @throws RuntimeException
     */
    private com.alibaba.fastjson.JSONObject sendToSYMKC(Map<String, Object> query) throws RuntimeException {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
        long timestamp = new java.util.Date().getTime() / 1000L;
        String url = "http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList";
        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
                .header("X-ECC-Current-Tenant", "921184")
                .setConnectionTimeout(60000)
                .body(JSON.toJSONString(query), "application/json")
                .execute();
        JS.put("data", res.body());
        JS.put("status", res.getStatus());
        return JS;
    }

    public static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

    public static final String getJobAndPartSql = "SELECT DISTINCT " +
            "er.JOBNUMBER MOMJOBNUMBER," +
            "er.PARTSDRAWINGNUMBER," +
            "gl.momProjectPlan LEADTIME," +
            "gl.elbowPlanStatus  Status," +
            "gl.MOMPROJECTNAME," +
            "gl.MOMPROJECTPLAN," +
            "gl.MOMPARTSDRAWINGNAME PARTNAME " +
            " FROM" +
            " DGMOMPTDGMOMGLCLFSCGL gl " +
            " left join DGMOMPTCOMPONENTORDER er on gl.id=er.PARTORDERPLANID" +
            " WHERE" +
            " er.HASDELETED='0'" +
            " AND er.COMPONENTTYPE='7'" +
            " and er.ljlb='弯管'" +
            " and gl.HASDELETED='0'";
    public static final String getJCForm = "select LISTAGG(to_char(t.form), '+') WITHIN GROUP ( ORDER BY t.MOMSERIALNUMBER ) MOMFORM " +
            "from (select pf.id, " +
            "             case " +
            "                 when (mx.MOMISSTANDARDEND = '1' and REGEXP_LIKE(mx.MOMORIENTATION, '上|左')) " +
            "                     then concat(mx.MOMORIENTATION, mx.MOMLENGTH) " +
            "                 when (mx.MOMISSTANDARDEND = '1' and not REGEXP_LIKE(mx.MOMORIENTATION, '上|左')) " +
            "                     then concat(mx.MOMLENGTH, mx.MOMORIENTATION) " +
            "                 else to_char(mx.MOMLENGTH) " +
            "                 end as form, " +
            "             mx.MOMSERIALNUMBER " +
            "      from DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            "               LEFT JOIN " +
            "           DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on pf.id = mx.parentid and mx.MOMDATASTATE = '0' " +
            "      where " +
            "              MOMJOBNUMBER=? and MOMPARTDRAWINGNO=? and MOMCOMPONENTDRAWINGNO=? " +
            "        and MOMBLANKINGLENGTH=? " +
            "        and pf.MOMDATASTATE='0'" +
            "    ) t " +
            "group by t.id";
}
