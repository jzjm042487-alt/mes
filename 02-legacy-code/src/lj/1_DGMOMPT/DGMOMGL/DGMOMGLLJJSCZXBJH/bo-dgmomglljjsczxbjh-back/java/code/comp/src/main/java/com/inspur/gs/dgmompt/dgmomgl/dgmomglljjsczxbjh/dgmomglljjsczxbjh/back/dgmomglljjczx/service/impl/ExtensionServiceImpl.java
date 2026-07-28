package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.Component;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.JobAndPart;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.Date;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.service.ExtensionService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.sql.TurnOverTaskSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.*;

import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2023/10/8$
 * @see
 */
@Slf4j
@Service
public class ExtensionServiceImpl implements ExtensionService {
    JDBCUtils jdbcutils = new JDBCUtils();

    @Override
    public JSONObject getProductionLineData103() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder factorySql = new StringBuilder("SELECT ID,MOMFACTORYSHORTNAME LABEL FROM DGMOMPTGCJMSYMGCGL WHERE ID IN(" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ")");
            List<Factory> factoryList = jdbcutils.getForList(conn, Factory.class, factorySql.toString());//车间

            StringBuilder workCenterSql = new StringBuilder("select id,momWorkCenterName label,momAssociatedFactory parent from DGMOMPTGCJMHQYGZZXGL");
            List<WorkCenter> workCenterList = jdbcutils.getForList(conn, WorkCenter.class, workCenterSql.toString());//工作中心

            StringBuilder productionLineSql = new StringBuilder("select id,MomLineName label,MomWorkCenterName parent from DGMOMPTDGYJYLINEMANAGEMENT");
            List<ProductionLine> productionLineList = jdbcutils.getForList(conn, ProductionLine.class, productionLineSql.toString());//产线
            for (int i = 0; i < workCenterList.size(); i++) {
                List<ProductionLine> productionLines = new ArrayList<>();
                for (int j = 0; j < productionLineList.size(); j++) {
                    if (productionLineList.get(j).getPARENT().equals(workCenterList.get(i).getID())) {
                        productionLines.add(productionLineList.get(j));
                    }
                }
                workCenterList.get(i).setCHILDREN(productionLines);
            }
            for (int i = 0; i < factoryList.size(); i++) {
                List<WorkCenter> workCenters = new ArrayList<>();
                for (int j = 0; j < workCenterList.size(); j++) {
                    if (workCenterList.get(j).getPARENT() != null && workCenterList.get(j).getPARENT().equals(factoryList.get(i).getID())) {
                        workCenters.add(workCenterList.get(j));
                    }
                }
                factoryList.get(i).setCHILDREN(workCenters);
            }
            factoryList = factoryList.stream().filter(Factory -> Factory.getLABEL() != null).collect(Collectors.toList());

            JS.put("data", factoryList);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getProductionLineData102() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder factorySql = new StringBuilder("select id,momFactoryShortName label from DGMOMPTGCJMSYMGCGL where MOMFACTORYNAME_CHS='102蛇形管分厂'");
            Factory factory = jdbcutils.getInstance(conn, Factory.class, factorySql.toString());//车间

            StringBuilder workCenterSql = new StringBuilder("select id,momWorkCenterName label,momAssociatedFactory parent from DGMOMPTGCJMHQYGZZXGL where momAssociatedFactory=? and momdatastate='0'");
            List<WorkCenter> workCenterList = jdbcutils.getForList(conn, WorkCenter.class, workCenterSql.toString(), factory.getID());//工作中心

            StringBuilder productionLineSql = new StringBuilder("SELECT    " +
                    "  tz.id,    " +
                    "  CONCAT( CONCAT(MomLineName,'/'), MOMEQUIPMENTNAME) label,    " +
                    "  MomWorkCenterName parent     " +
                    " FROM    " +
                    "  DGMOMPTDGYJYLINEMANAGEMENT nt,    " +
                    "  DGMOMPTDGMOMGLSYMXTSJSBTZ tz    " +
                    "  WHERE    " +
                    "  tz.MOMPRODUCTIONINE=nt.id" +
                    "  and nt.MOMLINENAME LIKE '102%焊%'");
            List<ProductionLine> productionLineList = jdbcutils.getForList(conn, ProductionLine.class, productionLineSql.toString());//产线
            for (int i = 0; i < workCenterList.size(); i++) {
                List<ProductionLine> productionLines = new ArrayList<>();
                for (int j = 0; j < productionLineList.size(); j++) {
                    if (productionLineList.get(j).getPARENT().equals(workCenterList.get(i).getID())) {
                        productionLines.add(productionLineList.get(j));
                    }
                }
                workCenterList.get(i).setCHILDREN(productionLines);
            }
//            for (int i = 0; i < factoryList.size(); i++) {
//                List<WorkCenter> workCenters = new ArrayList<>();
//                for (int j = 0; j < workCenterList.size(); j++) {
//                    if (workCenterList.get(j).getPARENT() != null && workCenterList.get(j).getPARENT().equals(factoryList.get(i).getID())) {
//                        workCenters.add(workCenterList.get(j));
//                    }
//                }
//                factoryList.get(i).setCHILDREN(workCenters);
//            }
            workCenterList = workCenterList.stream().filter(Factory -> Factory.getLABEL() != null).collect(Collectors.toList());

            JS.put("data", productionLineList);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getPartSelectionData103(String date) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder jobAndPartSql = new StringBuilder("SELECT DISTINCT GL.ID," +
                    " CONCAT( CONCAT( gl.MOMJOBNUMBER, ' ' ), gl.MOMPARTSDRAWINGNUMBER ) LABEL,gl.MOMJOBNUMBER JOBNUMBER,gl.MOMPARTSDRAWINGNUMBER PARTSDRAWINGNUMBER   " +
                    "FROM " +
                    " DGMOMPTDGMOMGLCLFSCGL GL " +
                    " inner JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON GL.ID = pf.MOMPARTORDERPLANID " +
                    "WHERE " +
                    " GL.MOMPLANYEAR = '" + date.split("-")[0] + "' " +
                    " and GL.MOMPLANMONTHLY = '" + date.split("-")[1] + "' " +
                    " AND  GL.PRODUCTIONWORKSHOP IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ")");
            List<JobAndPart> jobAndParts = jdbcutils.getForList(conn, JobAndPart.class, jobAndPartSql.toString());//工号-部件号
            for (JobAndPart jobAndPart : jobAndParts) {
                StringBuilder compSql = new StringBuilder("SELECT DISTINCT " +
                        " COMPONENTORDERPID ID, " +
                        " COMPONENTDRAWINGNUMBER LABEL  " +
                        "FROM " +
                        " DGMOMPTCOMPONENTORDER   " +
                        "WHERE " +
                        " COMPONENTDRAWINGNUMBER IS NOT NULL AND " +
                        " LJLB = '管圈'  " +
                        " and PARTORDERPLANID='" + jobAndPart.getID() + "'" +
//                        " AND COMPONENTORDERPID IN ( SELECT DISTINCT ID FROM DGMOMPTCOMPONENTORDER  WHERE " +
//                        "JOBNUMBER = '" + jobAndPart.getLABEL().split(" ")[0] + "'" +
//                        " AND PARTSDRAWINGNUMBER = '" + jobAndPart.getLABEL().split(" ")[1] + "' " +
//                        "  )" +
                        " ORDER BY COMPONENTDRAWINGNUMBER ASC ");
                List<Component> comps = jdbcutils.getForList(conn, Component.class, compSql.toString());//零件图号
                jobAndPart.setCHILDREN(comps);
            }
            jobAndParts = jobAndParts.stream().filter(t -> t.getCHILDREN().size() > 0).collect(Collectors.toList());
            JS.put("data", jobAndParts);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取列表数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getPartSelectionData102() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder yearSql = new StringBuilder("SELECT DISTINCT substr( MOMPROJECTPLAN, 0, instr( MOMPROJECTPLAN, '-', 1, 1 ) - 1 ) label " +
                    "FROM DGMOMPTCOMPONENTORDER er LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on gl.id=er.PARTORDERPLANID   GROUP BY MOMPROJECTPLAN order by label ASC");
            List<Date> dates = jdbcutils.getForList(conn, Date.class, yearSql.toString());//年
            dates = dates.stream().filter(Date -> Date.getLABEL() != null).collect(Collectors.toList());
            for (int j = 0; j < dates.size(); j++) {
                StringBuilder monthSql = new StringBuilder("SELECT DISTINCT SUBSTR(MOMPROJECTPLAN,6,2)  label" +
                        " FROM  DGMOMPTDGMOMGLCLFSCGL  " +
                        "where MOMPROJECTPLAN like '" + dates.get(j).getLABEL() + "%' " +
                        "GROUP BY MOMPROJECTPLAN order by label ASC");
                List<Month> months = jdbcutils.getForList(conn, Month.class, monthSql.toString());//月
                months = months.stream().filter(Month -> Month.getLABEL() != null).collect(Collectors.toList());

                for (int i = 0; i < months.size(); i++) {
                    StringBuilder jobAndPartSql = new StringBuilder("SELECT DISTINCT gl.id," +
                            " concat( concat( JOBNUMBER, ' ' ), PARTSDRAWINGNUMBER ) label,JOBNUMBER,PARTSDRAWINGNUMBER   " +
                            "FROM " +
                            " DGMOMPTCOMPONENTORDER er " +
                            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id = er.PARTORDERPLANID " +
                            "LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON   gc.MOMDATASTATE='0'  " +
                            "WHERE " +
                            " gl.MOMPROJECTPLAN LIKE '" + dates.get(j).getLABEL() + "-" + months.get(i).getLABEL() + "%' " +
                            " AND gc.id = gl.PRODUCTIONWORKSHOP" +
                            " AND gc.MOMFACTORYNAME_CHS LIKE '%102%' ");
                    List<JobAndPart> jobAndParts = jdbcutils.getForList(conn, JobAndPart.class, jobAndPartSql.toString());//工号-部件号
                    jobAndParts = jobAndParts.stream().filter(jobAndPart -> jobAndPart.getLABEL() != null).collect(Collectors.toList());
                    months.get(i).setJobAndParts(jobAndParts);
                }
                months = months.stream().filter(Month -> Month.getJobAndParts() != null && Month.getJobAndParts().size() > 0).collect(Collectors.toList());
                dates.get(j).setCHILDREN(months);
            }

//            for (JobAndPart jobAndPart : jobAndParts) {
//                StringBuilder compSql = new StringBuilder("SELECT DISTINCT " +
//                        " COMPONENTORDERPID id, " +
//                        " COMPONENTDRAWINGNUMBER label  " +
//                        "FROM " +
//                        " DGMOMPTCOMPONENTORDER   " +
//                        "WHERE " +
//                        " COMPONENTDRAWINGNUMBER is not null" +
//                        " AND ljlb='管屏' and " +
//                        "  COMPONENTORDERPID IN ( SELECT DISTINCT id FROM DGMOMPTCOMPONENTORDER  WHERE " +
//                        "JOBNUMBER = '" + jobAndPart.getLABEL().split(" ")[0] + "'" +
//                        " AND PARTSDRAWINGNUMBER = '" + jobAndPart.getLABEL().split(" ")[1] + "' " +
//                        "  )" +
//                        " order by COMPONENTDRAWINGNUMBER ASC ");
//                List<Component> comps = jdbcutils.getForList(conn, Component.class, compSql.toString());//零件图号
//                jobAndPart.setCHILDREN(comps);
//            }
//            jobAndParts=jobAndParts.stream().filter(t->t.getCHILDREN().size()>0).collect(Collectors.toList());
            JS.put("data", dates);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getYearMonthData103() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder yearSql = new StringBuilder("SELECT DISTINCT SUBSTR( MOMPROJECTPLAN, 0, INSTR( MOMPROJECTPLAN, '-', 1, 1 ) - 1 ) LABEL " +
                    "FROM DGMOMPTCOMPONENTORDER ER INNER JOIN DGMOMPTDGMOMGLCLFSCGL GL ON GL.ID=ER.PARTORDERPLANID  " +
                    " AND  GL.PRODUCTIONWORKSHOP IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ")" +
                    " AND GL.HASDELETED='0' " +
                    "GROUP BY MOMPROJECTPLAN ORDER BY LABEL ASC");
            List<Date> dates = jdbcutils.getForList(conn, Date.class, yearSql.toString());//年
            dates = dates.stream().filter(Date -> Date.getLABEL() != null).collect(Collectors.toList());
            for (Date date : dates) {
                StringBuilder monthSql = new StringBuilder("SELECT DISTINCT SUBSTR(MOMPROJECTPLAN,6,2)  LABEL" +
                        " FROM  DGMOMPTDGMOMGLCLFSCGL  " +
                        "WHERE MOMPROJECTPLAN LIKE '" + date.getLABEL() + "%'" +
                        " AND  PRODUCTIONWORKSHOP IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ")" +
                        " AND HASDELETED='0' " +
                        " GROUP BY MOMPROJECTPLAN ORDER BY LABEL ASC");
                List<Month> months = jdbcutils.getForList(conn, Month.class, monthSql.toString());//月
                months = months.stream().filter(Month -> Month.getLABEL() != null).collect(Collectors.toList());
                date.setCHILDREN(months);
            }
            JS.put("data", dates);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getYearMonthData102() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder yearSql = new StringBuilder("SELECT DISTINCT substr( MOMPROJECTPLAN, 0, instr( MOMPROJECTPLAN, '-', 1, 1 ) - 1 ) label " +
                    "FROM DGMOMPTCOMPONENTORDER er LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on gl.id=er.PARTORDERPLANID  GROUP BY MOMPROJECTPLAN order by label ASC");
            List<Date> dates = jdbcutils.getForList(conn, Date.class, yearSql.toString());//年
            dates = dates.stream().filter(Date -> Date.getLABEL() != null).collect(Collectors.toList());
            for (Date date : dates) {
                StringBuilder monthSql = new StringBuilder("SELECT DISTINCT SUBSTR(MOMPROJECTPLAN,6,2)  label" +
                        " FROM  DGMOMPTDGMOMGLCLFSCGL  " +
                        "where MOMPROJECTPLAN like '" + date.getLABEL() + "%'" +
                        "GROUP BY MOMPROJECTPLAN order by label ASC");
                List<Month> months = jdbcutils.getForList(conn, Month.class, monthSql.toString());//月
                months = months.stream().filter(Month -> Month.getLABEL() != null).collect(Collectors.toList());
                date.setCHILDREN(months);
            }
            JS.put("data", dates);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 103查询零件选择
     *
     * @param type
     * @param id
     * @return
     */
    @Override
    public JSONObject getComponentSelectionData103(String type, String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        System.out.println(System.currentTimeMillis());
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder compDataSql;
            if (type.equals("0")) {
                compDataSql = new StringBuilder("SELECT DISTINCT " +
                        " FB.ID, " +
                        " FB.MOMCOMPONENTDRAWINGNO TUBECOILNUMBER, " +
                        " FB.MOMNONUMBER TUBECOILNO, " +
                        " FB.MOMROOTNUMBER REQUIREMENT, " +
                        " NVL(FB.MOMMACHINEWELDINGOUTPUT,0) SCHEDULEDPRODUCTION, " +
                        " MOMROOTNUMBER QUANTITY, " +
                        " FB.MOMBLANKINGID, " +
                        " ER.ID MOMPRODUCTIONORDERID, " +
                        " FB.MOMBLANKINGLENGTH MOMLENGTH," +
                        " FB.MomMaterial," +
                        " FB.MomSpecification  " +
                        "FROM " +
                        " DGMOMPTDGMOMGLLXWLGLLJPFB FB, " +
                        " DGMOMPTCOMPONENTORDER ER " +
                        "WHERE " +
                        " FB.ID = ER.PFID " +
                        " AND ER.LJLB = '管圈'  " +
                        " AND ER.PARTORDERPLANID = '" + id + "'   " +
                        " AND ER.HASDELETED = '0'  " +
                        " AND FB.MOMDATASTATE = '0' " +
                        "ORDER BY " +
                        " FB.MOMCOMPONENTDRAWINGNO ASC"
                );
            } else {
                compDataSql = new StringBuilder("SELECT DISTINCT  " +
                        "  FB.ID,  " +
                        "  FB.MOMCOMPONENTDRAWINGNO TUBECOILNUMBER,  " +
                        "  FB.MOMNONUMBER TUBECOILNO,  " +
                        "  FB.MOMROOTNUMBER REQUIREMENT,  " +
                        "  NVL(FB.MOMMACHINEWELDINGOUTPUT,0) SCHEDULEDPRODUCTION,  " +
                        "  MOMROOTNUMBER QUANTITY,  " +
                        "  FB.MOMBLANKINGID,  " +
                        "  ER.ID MOMPRODUCTIONORDERID,   " +
                        "  FB.MOMBLANKINGLENGTH MOMLENGTH,  " +
                        "  FB.MomMaterial," +
                        "  FB.MomSpecification  " +
                        "FROM  " +
                        "  DGMOMPTDGMOMGLLXWLGLLJPFB FB  " +
                        "  , DGMOMPTCOMPONENTORDER ER    " +

                        "WHERE  " +
                        " FB.ID = ER.PFID " +
                        "  AND ER.LJLB = '管圈'   " +
                        "  AND ER.id = '" + id + "'   " +
                        "  AND ER.HASDELETED='0'" +
                        "  AND FB.MOMDATASTATE='0' " +
                        "ORDER BY  " +
                        "  FB.MOMCOMPONENTDRAWINGNO ASC"
                );
            }
            List<ComponentData> compData = jdbcutils.getForList(conn, ComponentData.class, compDataSql.toString());
            StringBuilder spellingSql = new StringBuilder("SELECT " +
                    " CONCAT( CONCAT( MOMLEFTCHAMFER, MOMLENGTH ), MOMRIGHTCHAMFER ) SPELLING," +
                    " MOMLENGTH  " +
                    " FROM " +
                    "  DGMOMPTDGMOMGLLXWLGLLJPFB FB " +
                    "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX MX ON FB.ID = MX.PARENTID  " +
                    " WHERE " +
                    "  FB.ID = ?  " +
                    " AND FB.MOMDATASTATE='0'" +
                    " ORDER BY MX.MOMSERIALNUMBER ASC");
            StringBuilder YZGSql = new StringBuilder("SELECT " +
                    " COUNT( * )  " +
                    "FROM " +
                    " ( " +
                    " SELECT " +
                    "  CONCAT( MX.MOMMATERIAL, MX.MOMSPECIFICATION )  " +
                    " FROM " +
                    "  DGMOMPTDGMOMGLLXWLGLLJPFBMX MX " +
                    "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = MX.PARENTID  " +
                    " WHERE " +
                    "  FB.MOMDATASTATE = '0'  " +
                    "  AND MX.MOMDATASTATE = '0'  " +
                    "  AND FB.ID = ?  " +
                    " GROUP BY " +
                    " CONCAT( MX.MOMMATERIAL, MX.MOMSPECIFICATION )  " +
                    " )");
            for (int j = 0; j < compData.size(); j++) {
                List<Spelling> spellingData = jdbcutils.getForList(conn, Spelling.class, spellingSql.toString(), compData.get(j).getID());

                BigDecimal count = jdbcutils.getValue(conn, YZGSql.toString(), compData.get(j).getID());
                if (new BigDecimal("1").compareTo(count) == 0) {
                    compData.get(j).setMOMATYPEOFSTEEL("0");
                } else {
                    compData.get(j).setMOMATYPEOFSTEEL("1");
                }
                String spellings = "";
                BigDecimal dischargeLength = new BigDecimal("0");
                for (int i = 0; i < spellingData.size(); i++) {
                    dischargeLength = dischargeLength.add(spellingData.get(i).getMOMLENGTH());
                    if (i == spellingData.size() - 1 || spellingData.size() == 1) {
                        spellings = spellings + spellingData.get(i).getSPELLING();
                    } else
                        spellings = spellings + spellingData.get(i).getSPELLING() + "+";
                }
                compData.get(j).setSPELLING(spellings);
                compData.get(j).setSPELLINGPREVIEW(spellings);
                compData.get(j).setMOMDISCHARGELENGTH(dischargeLength);
            }
            compData = compData.stream().map(object -> {
                ComponentData componentData = new ComponentData();
                BeanUtils.copyProperties(object, componentData);
                componentData.setSCHEDULEPRODUCTION(componentData.getREQUIREMENT().subtract(componentData.getSCHEDULEDPRODUCTION()));
                return componentData;
            }).map(object -> {
                ComponentData componentData = new ComponentData();
                BeanUtils.copyProperties(object, componentData);
                componentData.setSPELLINGID(componentData.getID());
                return componentData;
            }).collect(Collectors.toList());
            compData = compData.stream().filter(t -> (t.getSCHEDULEPRODUCTION().compareTo(new BigDecimal("0")) == 1)).collect(Collectors.toList());
            for (int i = 0; i < compData.size(); i++) {
                for (String str : compData.get(i).getSPELLING().split("\\+")) {
                    BigDecimal sum = jdbcutils.getValue(conn, getQtySql, compData.get(i).getMOMPRODUCTIONORDERID(), str);
                    if (sum != null && compData.get(i).getREQUIREMENT().compareTo(sum) == 0) {
                        compData.get(i).setIsKitting("1");
                    } else {
                        compData.get(i).setIsKitting("0");
                    }
                }
            }
            JS.put("data", compData);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 102查询零件选择
     *
     * @param type
     * @param id
     * @return
     */
    @Override
    public JSONObject getComponentSelectionData102(String type, String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder compDataSql;
            if (type.equals("0")) {
                compDataSql = new StringBuilder("SELECT " +
                        " pfzb.id, " +
                        " pfzb.MomComponentDrawingNo TUBECOILNUMBER, " +
                        " pfzb.MomNONumber TUBECOILNO, " +
                        " pfzb.MomRootNumber REQUIREMENT, " +
                        " nvl(pfzb.MomMachineWeldingOutput,0) SCHEDULEDPRODUCTION, " +
                        " pfzb.MomRootNumber QUANTITY, " +
                        " pfzb.MOMBLANKINGID, " +
                        " mco.ID MOMPRODUCTIONORDERID " +
                        "FROM " +
                        " DGMOMPTDGMOMGLLXWLGLLJPFB pfzb " +
                        " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pljl ON pfzb.MOMPLJLBID = pljl.id " +
                        " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL mmp ON pljl.MOMPRODUCTIONORDERID = mmp.id " +
                        " LEFT JOIN DGMOMPTCOMPONENTORDER mco ON mmp.MOMJOBNUMBER = mco.JOBNUMBER " +
                        " AND mco.PARTSDRAWINGNUMBER = mmp.MOMPARTSDRAWINGNUMBER  " +
                        " AND pfzb.MOMCOMPONENTDRAWINGNO = mco.COMPONENTDRAWINGNUMBER  " +
                        " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON mco.id = mcob.COMPONENTORDERID  " +
                        "WHERE " +
                        " mmp.id=? " +
                        " AND mco.LJLB = '管圈' " +
                        " AND mco.BOMID IS NULL " +
                        "ORDER BY  " +
                        "    " +
                        "   SUBSTR( pfzb.MomComponentDrawingNo,0,instr( pfzb.MomComponentDrawingNo, '-', 1, 1 )),  " +
                        "   to_number(SUBSTR( SUBSTR(pfzb.MomComponentDrawingNo, instr( pfzb.MomComponentDrawingNo, '-', 1, 1 )+1),0,instr(  SUBSTR(pfzb.MomComponentDrawingNo, instr( pfzb. MomComponentDrawingNo, '-', 1, 1 )+1), '-', 1, 1 )-1)),  " +
                        "   to_number(SUBSTR( pfzb.MomComponentDrawingNo,instr( pfzb.MomComponentDrawingNo, '-', 1, 2 )+1))   ASC"
                );
            } else {
                compDataSql = new StringBuilder("SELECT DISTINCT  " +
                        "  fb.id,  " +
                        "  fb.MomComponentDrawingNo TUBECOILNUMBER,  " +
                        "  fb.MomNONumber TUBECOILNO,  " +
                        "  fb.MomRootNumber REQUIREMENT,  " +
                        "  nav(fb.MomMachineWeldingOutput,0) SCHEDULEDPRODUCTION,  " +
                        "  MomRootNumber QUANTITY,  " +
                        "  fb.MOMBLANKINGID,  " +
                        "  er.id MOMPRODUCTIONORDERID   " +
                        "FROM  " +
                        "  DGMOMPTDGMOMGLLXWLGLLJPFB fb  " +
                        "  , DGMOMPTCOMPONENTORDER er    " +
                        "  , DGMOMPTCOMPONENTBATCHORDER bat   " +
                        "WHERE  " +
                        "   fb.MOMJOBNUMBER = er.JOBNUMBER   " +
                        "  AND fb.MOMPARTDRAWINGNO = er.PARTSDRAWINGNUMBER   " +
                        "  AND fb.MOMCOMPONENTDRAWINGNO = er.COMPONENTDRAWINGNUMBER   " +
                        "  AND er.ljlb = '管圈'   " +
                        "  AND er.qty=fb.MOMROOTNUMBER  " +
                        "  AND er.COMPONENTORDERPID = '" + id + "'   " +
                        "  AND  bat.COMPONENTORDERID=er.id AND bat.LENGTHNUM=fb.MOMBLANKINGLENGTH  " +
                        "  and er.hasdeleted='0'" +
                        "  and bat.hasdeleted='0'" +
                        "  and fb.momdatastate='0' " +
                        "ORDER BY  " +
                        "    " +
                        "   SUBSTR( pfzb.MomComponentDrawingNo,0,instr( pfzb.MomComponentDrawingNo, '-', 1, 1 )),  " +
                        "   to_number(SUBSTR( SUBSTR(pfzb.MomComponentDrawingNo, instr( pfzb.MomComponentDrawingNo, '-', 1, 1 )+1),0,instr(  SUBSTR(pfzb.MomComponentDrawingNo, instr( pfzb. MomComponentDrawingNo, '-', 1, 1 )+1), '-', 1, 1 )-1)),  " +
                        "   to_number(SUBSTR( pfzb.MomComponentDrawingNo,instr( pfzb.MomComponentDrawingNo, '-', 1, 2 )+1))   ASC"
                );
            }
            List<ComponentData> compData = jdbcutils.getForList(conn, ComponentData.class, compDataSql.toString(), id);
            for (int j = 0; j < compData.size(); j++) {
                StringBuilder spellingSql = new StringBuilder("SELECT  DISTINCT " +
                        " CONCAT(CONCAT(MomLeftChamfer,MomLength),MomRightChamfer) spelling,MOMSERIALNUMBER " +
                        "FROM " +
                        " DGMOMPTDGMOMGLLXWLGLLJPFB fb " +
                        " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON fb.id = mx.parentid " +
                        "WHERE " +
                        " fb.id = '" + compData.get(j).getID() + "'" +
                        " order by mx.MOMSERIALNUMBER ASC ");

                List<Spelling> spellingData = jdbcutils.getForList(conn, Spelling.class, spellingSql.toString());
                String spellings = "";
                for (int i = 0; i < spellingData.size(); i++) {
                    if (i == spellingData.size() - 1 || spellingData.size() == 1) {
                        spellings = spellings + spellingData.get(i).getSPELLING();
                    } else
                        spellings = spellings + spellingData.get(i).getSPELLING() + "+";
                }
                compData.get(j).setSPELLING(spellings);
                compData.get(j).setSPELLINGPREVIEW(spellings);
            }
            compData = compData.stream().map(object -> {
                ComponentData componentData = new ComponentData();
                BeanUtils.copyProperties(object, componentData);
                componentData.setSCHEDULEPRODUCTION(componentData.getREQUIREMENT().subtract(componentData.getSCHEDULEDPRODUCTION()));
                return componentData;
            }).map(object -> {
                ComponentData componentData = new ComponentData();
                BeanUtils.copyProperties(object, componentData);
                componentData.setSPELLINGID(componentData.getID());
                return componentData;
            })
                    .collect(Collectors.toList());
            compData = compData.stream().filter(t -> (t.getSPELLING().contains("+"))).collect(Collectors.toList());
            JS.put("data", compData);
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
     * 保存102接长计划
     *
     * @param saveVo
     * @return
     */
//    @Override
    public JSONObject saveSelectionData102(Connection conn, SaveVo saveVo) throws Exception {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        List<String> ids = new ArrayList<>();
        for (ExtensionData extensionData : saveVo.getExtensionDatas()) {

            java.util.Date d = new java.util.Date();
//                System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
//                System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
//                if (extensionData.getMOMSCHEDULEPRODUCTION().compareTo(new BigDecimal("0")) == -1) {
//                    throw new RuntimeException("本次排产量不得大于待排产量!");
//                }

            //更新零件订单数据
            StringBuilder updateLjSql = new StringBuilder("UPDATE DGMOMPTCOMPONENTORDER  " +
                    "SET DELIVERYSTATUS = '1', " +
                    "MOMCREATEEDIT_LASTCHANGEDBY = '" + new UserData().getUserData() + "', " +
                    "MOMCREATEEDIT_LASTCHANGEDON =TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  , " +
                    "PLANENDDATE=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
                    "WHERE " +
                    " id =?");
            Integer result3 = jdbcutils.update(conn, updateLjSql.toString(), timestamp.toString(), extensionData.getMOMPLANENDTIME(), extensionData.getMOMPRODUCTIONORDERID());

            StringBuilder selectFPSql = new StringBuilder("select bat.id from DGMOMPTCOMPONENTORDER er,DGMOMPTCOMPONENTBATCHORDER bat where bat.COMPONENTORDERID= er.id and er.id=?");
            ExtensionData data = jdbcutils.getInstance(conn, ExtensionData.class, selectFPSql.toString(), extensionData.getMOMPRODUCTIONORDERID());
            if (data != null && data.getID() != null) {
                //更新派工单以及派工单明细数据
                StringBuilder selectPGSql = new StringBuilder("SELECT " +
                        " er.id, " +
                        " er.qty, " +
                        " er.TEAMPLANFINISHQTY  " +
                        "FROM " +
                        " DGMOMPTDISPATCHORDER er " +
//                        " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il on il.DISPATCHORDERID=er.id AND il.HASDELETED='0' " +
                        "WHERE " +
                        " BATCHCOMPONENTORDERID =?  " +
                        " AND ( PROCESSNO = 'M214011110' OR PROCESSNO = 'S20231101001' ) "
//                        " GROUP BY " +
//                        " er.id, " +
//                        " er.qty"
                );
                List<ExtensionData> list = jdbcutils.getForList(conn, ExtensionData.class, selectPGSql.toString(), data.getID());
                String planId = UUID.randomUUID().toString();
                Integer qty = extensionData.getMOMPLANQUANTITY();
                if (extensionData.getMOMISFULLTURN().equals("0")) {
                    qty = 0;
                }
                if (list == null || list.size() == 0) {
                    throw new RuntimeException("未找到派工单!");
                }

                for (ExtensionData e : list) {
                    if (e.getQTY().subtract(e.getTEAMPLANFINISHQTY()).compareTo(new BigDecimal("0")) == 0 && extensionData.getMOMISFULLTURN().equals("1")) {
                        throw new RuntimeException("派工单数量等于已派发班计划数量!!");
                    }
                    Integer result = 0;
                    if (e.getQTY().subtract(e.getTEAMPLANFINISHQTY()).compareTo(new BigDecimal(extensionData.getMOMPLANQUANTITY())) == 1) {
                        if (extensionData.getMOMISFULLTURN().equals("1")) {
                            result = jdbcutils.update(conn, updateDisSql, extensionData.getMOMPLANQUANTITY(), "1", e.getID());
                            if (result == 0)
                                throw new RuntimeException("更新派工单数据失败！");
                        }
                    } else {
                        if (extensionData.getMOMISFULLTURN().equals("1")) {
                            result = jdbcutils.update(conn, updateDisSql, extensionData.getMOMPLANQUANTITY(), "2", e.getID());
                            if (result == 0)
                                throw new RuntimeException("更新派工单数据失败！");
                        }
                    }

                    //新增派工单明细
                    String id = UUID.randomUUID().toString();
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
                            "REPORTQTY," +
                            "JHNO ) " +
                            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?) ");
                    Integer result1 = jdbcutils.update(conn, insertPGMXSql.toString(),
                            id,
                            qty,
                            e.getID(),
                            "0",
                            extensionData.getMOMCLASSESID(),
                            new UserData().getUserData(),
                            new UserData().getUserData(),
                            0,
                            extensionData.getYJTH());
                    if (extensionData.getMOMPLANSTARTTIME() == null || extensionData.getMOMPLANSTARTTIME().equals("")) {
                        extensionData.setMOMPLANSTARTTIME(new UserData().getNowTime().toString());
                    }
                    StringBuilder insertSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJSCZXJCBJH ( " +
                            " id, " +
                            " MomStatus, " +
                            " MomBlankingListId, " +
                            " MomProjectId, " +
                            " MomPartId, " +
                            " MomSpellingId, " +
                            " MomCompulsoryCheckSpelling, " +
                            " MomPlanQuantity," +
                            " MomCompleteQuantity, " +
                            " MomProductionLinesId, " +
                            " MomPlanStartTime, " +
                            " MomPlanEndTime, " +
                            " MomUnitId, " +
                            " MomIsFullTurn, " +
                            " MOMCREATEEDIT_CREATEDBY, " +
                            " MOMCREATEEDIT_CREATEDON, " +
                            "  MomDataState," +
                            " MomSpellingDetail," +
                            "MOMDISPATCHLISTDETAILID," +
                            "MomDispatchingDetailOrderId," +
                            "MomProductionOrderId," +
                            "MomPlanId," +
                            "MOMBATCHPRODUCTIONORDERID," +
                            "MOMLENGTH," +
                            "MOMATYPEOFSTEEL," +
                            "MOMFLAWDETECTIONVERIFICATION," +
                            "MOMDISCHARGELENGTH," +
                            "MOMCLASSESID," +
                            "momnos," +
                            "WORKSHOPLD," +
                            "MomMachineWeldType," +
                            "MomWeldType," +
                            "MOMONEWELDJUNCTION," +
                            "MOMBY10," +
                            "momby9," +
                            "MomRepairWeld) " +
                            "VALUES(?,?,?,?,?,?,?," + extensionData.getMOMPLANQUANTITY() + ",0,?,TO_TIMESTAMP('" + extensionData.getMOMPLANSTARTTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + extensionData.getMOMPLANENDTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?," + extensionData.getMOMLENGTH() + ",?,'0',?,?,?,?,?,?,?,?,?,?)");
                    String JCBJHId = UUID.randomUUID().toString();
                    ids.add(JCBJHId);
                    Integer count = 0;
                    if (StringUtils.isNotEmpty(extensionData.getNOS())) {
                        String no = extensionData.getNOS();
                        if (no.contains("(")) {
                            String[] nos = StringUtils.substringsBetween(no, "(", ")");

                            for (String s : nos) {
                                no = no.replace(s, "");
                            }
                            count = no.split("\\+").length - 1;
                        } else {
                            count = extensionData.getNOS().split("\\+").length - 1;
                        }
                    }
                    Integer result2 = jdbcutils.update(conn, insertSql.toString(),
                            JCBJHId,
                            "0",
                            extensionData.getMOMBLANKINGLISTID(),
                            extensionData.getMOMPROJECTID(),
                            extensionData.getMOMPARTID(),
                            extensionData.getMOMSPELLINGID(),
                            0,
                            extensionData.getMOMPRODUCTIONLINESID(),
                            extensionData.getMOMUNITID(),
                            extensionData.getMOMISFULLTURN(),
                            new UserData().getUserData(),
                            "0",
                            extensionData.getMOMSPELLINGDETAIL(),
                            id,
                            id,
                            extensionData.getMOMPRODUCTIONORDERID(),
                            planId,
                            data.getID(),
                            extensionData.getMOMATYPEOFSTEEL(),
                            extensionData.getMOMDISCHARGELENGTH(),
                            extensionData.getMOMCLASSESID(),
                            extensionData.getNOS(),
                            extensionData.getWORKSHOPLD(),
                            extensionData.getMOMMACHINEWELDTYPE(),
                            extensionData.getMOMWELDTYPE(),
                            count,
                            extensionData.getMOMBY10(),
                            extensionData.getMOMBY9(),
                            extensionData.getMomRepairWeld()
                    );//添加接长计划数据
                    if (result2 == 0 || result1 == 0 || result3 == 0) {
                        throw new RuntimeException("保存数据失败！");
                    }
                }
                //拼法表添加零件订单id
                StringBuilder updatePFSql = new StringBuilder("update DGMOMPTDGMOMGLLXWLGLLJPFB set MOMPRODUCTIONORDERID=? where id=?");
                Integer result5 = jdbcutils.update(conn, updatePFSql.toString(), extensionData.getMOMPRODUCTIONORDERID(), extensionData.getMOMSPELLINGID());
                String updateSql = "";
                if (extensionData.getMOMISFULLTURN().equals("1")) {
                    BigDecimal planQty=jdbcutils.getValue(conn,"select momrootnumber from DGMOMPTDGMOMGLLXWLGLLJPFB where id=?",extensionData.getMOMSPELLINGID());
                    BigDecimal compQty=jdbcutils.getValue(conn,"select nvl(MomMachineWeldingOutput,0) from DGMOMPTDGMOMGLLXWLGLLJPFB where id=?",extensionData.getMOMSPELLINGID());
                    if(planQty.subtract(compQty).intValue()<(extensionData.getMOMPLANQUANTITY()))
                        throw new RuntimeException("整圈排产排产数量大于可派发数量!");
                    updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set MomMachineWeldingOutput=nvl(MomMachineWeldingOutput,0)+" + extensionData.getMOMPLANQUANTITY() + " where id='" + extensionData.getMOMSPELLINGID() + "'";
                } else
                    updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set momPublicScheduledproduction=nvl(momPublicScheduledproduction,0)+" + extensionData.getMOMPLANQUANTITY() + " where id='" + extensionData.getMOMSPELLINGID() + "'";

                Integer result4 = jdbcutils.update(conn, updateSql);//修改零件拼法已排产量字段
                jdbcutils.update(conn, "update DGMOMPTDGMOMGLLXWLGLLJPFB set momPublicScheduledproduction=MOMROOTNUMBER where momPublicScheduledproduction>=momrootnumber");
                if (result4 == 0 || result5 == 0) {
                    throw new RuntimeException("保存数据失败！");
                }
            } else {
                throw new RuntimeException("保存数据失败！");
            }

        }
        JS.put("data", ids);

        return JS;
    }

    /**
     * 保存103接长计划
     *
     * @param saveVo
     * @return
     */
    @Override
    public JSONObject saveSelectionData103(SaveVo saveVo) {

        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<String> ids = new ArrayList<>();
            Map<String,Integer> pljlbIds= new HashMap<>();
            for (int i = 0; i < saveVo.getExtensionDatas().size(); i++) {
                String pljlbid = jdbcutils.getValue(conn,
                        "select id MOMPLJLBID from DGMOMPTMOMGLLJWLGLPLJLB where MomProductionOrderId like '%"+saveVo.getExtensionDatas().get(i).getMOMPARTID()+"%' and momdatastate=0");
                pljlbIds.put(pljlbid,i);
            }
            if(pljlbIds.size()!=1){
                throw new RuntimeException("下发数据不属于同一排料卡！");
            }
            Map<String, String> uuMaps = new HashMap<>();
            saveVo.getExtensionDatas().forEach(e -> {
                if (!uuMaps.containsKey(e.getMOMPRODUCTIONLINESID() + "~" + e.getMOMPARTID() + "~" + e.getMOMSPELLINGDETAIL())) {
                    uuMaps.put(e.getMOMPRODUCTIONLINESID() + "~" + e.getMOMPARTID() + "~" + e.getMOMSPELLINGDETAIL(), UUID.randomUUID().toString());
                }
            });
            ids.addAll(uuMaps.values());
            String allPlanId=UUID.randomUUID().toString();
            for (int i = 0; i < saveVo.getExtensionDatas().size(); i++) {

                java.util.Date d = new java.util.Date(); //系统时间
                System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
                long time = d.getTime();
                System.out.println(time); //1671011534602;这其实是以毫秒为单位的
                Timestamp timestamp = new Timestamp(time);
                ExtensionData extensionData = saveVo.getExtensionDatas().get(i);
                if (extensionData.getMOMSCHEDULEPRODUCTION().compareTo(new BigDecimal("0")) == -1) {
                    throw new RuntimeException("本次排产量不得大于待排产量!");
                }
//                for (String str : extensionData.getMOMSPELLINGDETAIL().split("\\+")) {
//                    ExtensionData qtyData = jdbcutils.getInstance(conn, ExtensionData.class, selectXBKQtySql, extensionData.getMOMPRODUCTIONORDERID(), str);
//                    if (qtyData != null)
//                        if (qtyData.getQTY().subtract(new BigDecimal(qtyData.getMOMBY6())).compareTo(BigDecimal.valueOf(extensionData.getMOMPLANQUANTITY())) >= 0) {
//                            Integer result8 = jdbcutils.update(conn, updateXBKMOMBY6Sql, extensionData.getMOMPLANQUANTITY(), qtyData.getID());
//                            if (result8 == 0)
//                                throw new RuntimeException("管段库存不足!");
//                        } else {
//                            throw new RuntimeException("管段库存不足!");
//                        }
//                }

                //更新零件订单数据
                StringBuilder updateLjSql = new StringBuilder("UPDATE DGMOMPTCOMPONENTORDER  " +
                        "SET DELIVERYSTATUS = '1', " +
                        "MOMCREATEEDIT_LASTCHANGEDBY = '" + new UserData().getUserData() + "', " +
                        "MOMCREATEEDIT_LASTCHANGEDON =TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')  , " +
                        "PLANENDDATE=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
                        "WHERE " +
                        " id =?");
                Integer result3 = jdbcutils.update(conn, updateLjSql.toString(), timestamp.toString(), extensionData.getMOMPLANENDTIME(), extensionData.getMOMPRODUCTIONORDERID());

                StringBuilder selectFPSql = new StringBuilder("select bat.id from DGMOMPTCOMPONENTORDER er,DGMOMPTCOMPONENTBATCHORDER bat where bat.COMPONENTORDERID= er.id and er.id=?");
                ExtensionData data = jdbcutils.getInstance(conn, ExtensionData.class, selectFPSql.toString(), extensionData.getMOMPRODUCTIONORDERID());
                if (data != null && data.getID() != null) {
                    //更新派工单以及派工单明细数据
                    StringBuilder selectPGSql = new StringBuilder("select id,qty,TEAMPLANFINISHQTY from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and planstatus!='2' and (PROCESSNO='M214011110' or PROCESSNO='S20231101001')");
                    List<ExtensionData> list = jdbcutils.getForList(conn, ExtensionData.class, selectPGSql.toString(), data.getID());
                    String planId = UUID.randomUUID().toString();
                    Integer qty = extensionData.getMOMPLANQUANTITY();
                    if (extensionData.getMOMISFULLTURN().equals("0")) {
                        qty = 0;
                    }
                    for (ExtensionData e : list) {
                        Integer result;
                        if (e.getQTY().subtract(e.getTEAMPLANFINISHQTY()).compareTo(new BigDecimal(extensionData.getMOMPLANQUANTITY())) == 1)
                            result = jdbcutils.update(conn, updateDisSql, extensionData.getMOMPLANQUANTITY(), "1", e.getID());
                        else
                            result = jdbcutils.update(conn, updateDisSql, extensionData.getMOMPLANQUANTITY(), "2", e.getID());

                        //新增派工单明细
                        String id = UUID.randomUUID().toString();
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
                                qty,
                                e.getID(),
                                "0",
                                extensionData.getMOMCLASSESID(),
                                new UserData().getUserData(),
                                new UserData().getUserData(),
                                0);
                        if (extensionData.getMOMPLANSTARTTIME() == null || extensionData.getMOMPLANSTARTTIME().equals("")) {
                            extensionData.setMOMPLANSTARTTIME(new UserData().getNowTime().toString());
                        }
                        WorkShop workShop = jdbcutils.getInstance(conn, WorkShop.class, new UserData().getPartWokShopIdByIdSql(), extensionData.getMOMPARTID());
                        StringBuilder insertSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJSCZXJCBJH ( " +
                                " id, " +
                                " MomStatus, " +
                                " MomBlankingListId, " +
                                " MomProjectId, " +
                                " MomPartId, " +
                                " MomSpellingId, " +
                                " MomCompulsoryCheckSpelling, " +
                                " MomPlanQuantity," +
                                " MomCompleteQuantity, " +
                                " MomProductionLinesId, " +
                                " MomPlanStartTime, " +
                                " MomPlanEndTime, " +
                                " MomUnitId, " +
                                " MomIsFullTurn, " +
                                " MOMCREATEEDIT_CREATEDBY, " +
                                " MOMCREATEEDIT_CREATEDON, " +
                                "  MomDataState," +
                                " MomSpellingDetail," +
                                "MomDispatchingDetailOrderId," +
                                "MomProductionOrderId," +
                                "MomPlanId," +
                                "MOMBATCHPRODUCTIONORDERID," +
                                "MOMLENGTH," +
                                "MOMATYPEOFSTEEL," +
                                "MOMFLAWDETECTIONVERIFICATION," +
                                "MOMDISCHARGELENGTH," +
                                "MOMCLASSESID," +
                                "momnos," +
                                "MOMONEWELDJUNCTION," +
                                "WORKSHOPLD," +
                                "MomBatNo,MOMISSUED" +
                                ") " +
                                "VALUES(?,?,?,?,?,?,?," + extensionData.getMOMPLANQUANTITY() + ",0,?,TO_TIMESTAMP('" + extensionData.getMOMPLANSTARTTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + extensionData.getMOMPLANENDTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?," + extensionData.getMOMLENGTH() + ",?,'0',?,?,?,?,?,?,'0')");
                        String JCBJHId = UUID.randomUUID().toString();
                        saveVo.getExtensionDatas().get(i).setID(JCBJHId);
                        Integer count = 0;
                        if (StringUtils.isNotEmpty(extensionData.getMOMSPELLINGDETAIL())) {
                            String no = extensionData.getMOMSPELLINGDETAIL();
                            if (no.contains("(")) {
                                String[] nos = StringUtils.substringsBetween(no, "(", ")");
                                Integer subCount = 0;
                                for (String s : nos) {
                                    subCount += s.split("\\+").length;
                                }
                                count = extensionData.getMOMSPELLINGDETAIL().split("\\+").length - subCount - 1;
                            } else {
                                count = extensionData.getMOMSPELLINGDETAIL().split("\\+").length - 1;
                            }
                        }
                        Integer result2 = jdbcutils.update(conn, insertSql.toString(),
                                JCBJHId,
                                "0",
                                extensionData.getMOMBLANKINGLISTID(),
                                extensionData.getMOMPROJECTID(),
                                extensionData.getMOMPARTID(),
                                extensionData.getMOMSPELLINGID(),
                                0,
                                extensionData.getMOMPRODUCTIONLINESID(),
                                extensionData.getMOMUNITID(),
                                extensionData.getMOMISFULLTURN(),
                                new UserData().getUserData(),
                                "0",
                                extensionData.getMOMSPELLINGDETAIL(),
                                id,
                                extensionData.getMOMPRODUCTIONORDERID(),
                                planId,
                                data.getID(),
                                extensionData.getMOMATYPEOFSTEEL(),
                                extensionData.getMOMDISCHARGELENGTH(),
                                extensionData.getMOMCLASSESID(),
                                extensionData.getNOS(),
                                count,
                                workShop.getMOMWORKSHOPLD(),
                                uuMaps.get(extensionData.getMOMPRODUCTIONLINESID() + "~" + extensionData.getMOMPARTID() + "~" + extensionData.getMOMSPELLINGDETAIL())
                        );//添加接长计划数据
                        if (result == 0 || result2 == 0 || result1 == 0 || result3 == 0) {
                            throw new RuntimeException("保存数据失败！");
                        }
                        if (StringUtils.isEmpty(saveVo.getMomIsPKSL()) || !"0".equals(saveVo.getMomIsPKSL()))
                            //新增坡口上料记录数据
                            insertPKSL(conn, extensionData,workShop.getMOMWORKSHOPLD(),allPlanId);
                    }


                    //拼法表添加零件订单id
                    StringBuilder updatePFSql = new StringBuilder("update DGMOMPTDGMOMGLLXWLGLLJPFB set MOMPRODUCTIONORDERID=? where id=?");
                    Integer result5 = jdbcutils.update(conn, updatePFSql.toString(), extensionData.getMOMPRODUCTIONORDERID(), extensionData.getMOMSPELLINGID());
                    String updateSql = "";
                    if (extensionData.getMOMISFULLTURN().equals("1")) {
                        updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set MomMachineWeldingOutput=nvl(MomMachineWeldingOutput,0)+" + extensionData.getMOMPLANQUANTITY() + " where id='" + extensionData.getMOMSPELLINGID() + "'";
                    } else
                        updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set momPublicScheduledproduction=nvl(momPublicScheduledproduction,0)+" + extensionData.getMOMPLANQUANTITY() + " where id='" + extensionData.getMOMSPELLINGID() + "'";

                    Integer result4 = jdbcutils.update(conn, updateSql);//修改零件拼法已排产量字段

                    if (result4 == 0 || result5 == 0) {
                        throw new RuntimeException("保存数据失败！");
                    }
                } else {
                    throw new RuntimeException("保存数据失败！");
                }
            }
//            if(StringUtils.isEmpty(saveVo.getIsUsed())||!"0".equals(saveVo.getIsUsed()))
            //请求集控接口并保存转跨出库表
//            insertZKCK(conn, saveVo);
            JS.put("data", ids);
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
    /**
     * 增加坡口上料记录数据
     *
     * @param conn
     * @param data
     * @throws RuntimeException
     */
    private void insertPKSL(Connection conn, ExtensionData data,String workShopId,String planId) throws RuntimeException {
        //拼法id
        String pfId = data.getMOMSPELLINGID();
        //排料记录表id
        String pljlbid = jdbcutils.getValue(conn, queryPljlbIdSql, pfId);
        //接长形式
        String pfForm = jdbcutils.getValue(conn, queryPfFormSql, pfId);
        //工号
        String jobNumber = jdbcutils.getValue(conn, queryJobNumberSql, pfId);
        //部件图号集合
        String partDrawingNos = jdbcutils.getValue(conn,queryPartDrawNosSql , pfId);
        //产线名称
        String lineName = jdbcutils.getValue(conn, queryLineNameSql, data.getMOMPRODUCTIONLINESID());
        List<SpellingDetail> spellingDetailList = jdbcutils.getForList(conn, SpellingDetail.class, selectPFMXDataSql, pfId);
        if(CollectionUtil.isEmpty(spellingDetailList)||spellingDetailList.size()==0)
            throw new RuntimeException(String.format("通过拼法id[%s]未查询到拼法明细数据！", pfId));
        for (SpellingDetail spellingDetail : spellingDetailList) {
            Integer res = jdbcutils.update(conn, insertPKSlDataSql, UUID.randomUUID().toString(),
                    data.getMOMLENGTH(),
                    UserData.getInstance().getUserData(),
                    new UserData().getNowTime().toString(),
                    jobNumber,
                    spellingDetail.getMOMLEFTCHAMFER(),
                    spellingDetail.getMOMLENGTH(),
                    data.getMOMPRODUCTIONLINESID(),
                    lineName,
                    spellingDetail.getMOMMATERIAL(),
                    partDrawingNos,
                    data.getMOMPLANQUANTITY(),
                    spellingDetail.getMOMRIGHTCHAMFER(),
                    spellingDetail.getMOMSPECIFICATIONS(),
                    "0",
                    new UserData().getNowTime().toString(),
                    workShopId,
                    pfForm,
                    pljlbid,
                    planId
            );
            if (res == 0) {
                throw new RuntimeException("保存坡口上料数据失败!!!");
            }
        }
    }

    private void insertZKCK(Connection conn, SaveVo saveVo)  throws Exception{

            StringBuilder sql = new StringBuilder("SELECT pf.id,pf.MomJobNumber,lb.MomComponentDrawingNo MomPartDrawingNo,mx.MomLength,mx.MomMaterial,mx.MomSpecification,mx.MomLeftChamfer,mx.MomRightChamfer FROM DGMOMPTDGMOMGLLXWLGLLJPFB pf LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on pf.ID=mx.PARENTID LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB lb on lb.id=pf.MomPLJLBId  WHERE pf.momdatastate=0 and mx.momdatastate=0 and mx.MomLength>1200 and pf.id =?");
            Map<String, List<MergeData>> map = new HashMap<>();
            List<MergeData> dataList = new ArrayList<>();
            for (ExtensionData data : saveVo.getExtensionDatas()) {
                List<MergeData> mergeData = jdbcutils.getForList(conn, MergeData.class, sql.toString(), data.getMOMSPELLINGID());
                mergeData = mergeData.stream().map(obj -> {
                    obj.setQty(new BigDecimal(data.getMOMPLANQUANTITY()));
                    obj.setMomLineId(data.getMOMPRODUCTIONLINESID());
                    obj.setMomJhId(data.getID());
                    return obj;
                }).collect(Collectors.toList());
                dataList.addAll(mergeData);
            }

            map = dataList.stream().collect(Collectors.groupingBy(t -> t.getMomJobNumber() + "~" + t.getMomPartDrawingNo()
                    + "~" + t.getMomMaterial() + "~"
                    + t.getMomSpecification() + "~" + t.getMomLeftChamfer() + "~" + t.getMomRightChamfer() + "~" + t.getMomLength()));

            //集控参数
            Map<String, Object> paramsMap = new HashMap<>();
            List<Map<String, Object>> taskList = new ArrayList<>();
            String taskId = UUID.randomUUID().toString();

            for (Map.Entry<String, List<MergeData>> entr : map.entrySet()) {

                String[] keys = entr.getKey().split("~", -1);
                Map<String, List<MergeData>> lineMap = entr.getValue().stream().collect(Collectors.groupingBy(t -> t.getMomLineId()));
                Map<String, Object> childMap = new HashMap<>();
                List<Map<String, Object>> list = new ArrayList<>();
                int i = 1;
                for (Map.Entry<String, List<MergeData>> line : lineMap.entrySet()) {
                    StringBuilder lineSql = new StringBuilder("select momlinename from  DGMOMPTDGYJYLINEMANAGEMENT where id=?");
                    String lineName = jdbcutils.getValue(conn, lineSql.toString(), line.getKey());
                    int rackID = 0;
                    if (StringUtils.isEmpty(lineName))
                        throw new RuntimeException("该产线id:" + line.getKey() + "未找到产线名称!");
                    if (lineName.equals("对接焊一线"))
                        rackID = 4;
                    if (lineName.equals("对接焊二线"))
                        rackID = 3;
                    if (lineName.equals("对接焊三线"))
                        rackID = 2;
                    if (lineName.equals("对接焊四线"))
                        rackID = 1;
                    Map<String, Object> childMap1 = new HashMap<>();
                    childMap1.put("itemID", i++);
                    childMap1.put("rackID", rackID);
                    childMap1.put("material_number", line.getValue().stream().map(t -> t.getQty()).reduce(new BigDecimal("0"), BigDecimal::add));
                    list.add(childMap1);
                }
                childMap.put("locationID", "");
                childMap.put("material_number", entr.getValue().stream().map(t -> t.getQty()).reduce(new BigDecimal("0"), BigDecimal::add));
                childMap.put("priority", "");
                childMap.put("part_no", keys[0]);
                childMap.put("part_drawing_no", keys[1]);
                childMap.put("component_no", "");
                childMap.put("material_quality", keys[2]);
                childMap.put("outside_diameter", keys[3].split("×")[0].replace("φ", ""));
                childMap.put("wall_thickness", keys[3].split("×")[1]);
                childMap.put("material_length", keys[6]);
                childMap.put("material_reallength", keys[6]);
                childMap.put("broove_1", !"null".equals(keys[4]) ? 1 : 0);
                childMap.put("broove_2", !"null".equals(keys[5]) ? 1 : 0);
                childMap.put("plicing", "");
                childMap.put("list", list);
                taskList.add(childMap);
            }

            paramsMap.put("WorkCenterID", "5c74fbb4-97c7-45c1-84cc-68dc95d35f0f");
            paramsMap.put("TaskID", taskId);
            paramsMap.put("SourceWarehouseID", 1);
            paramsMap.put("DestWarehouseID", 2);
            paramsMap.put("taskList", taskList);
            log.info("请求集控参数:" + JSON.toJSONString(paramsMap));
            //请求集控系统
            getJkResult(paramsMap, saveVo.getInventoryVerification());
            //保存数据至转跨出库主子表
            String workShop = jdbcutils.getValue(conn, new UserData().getPartWokShopIdSql(), dataList.get(0).getMomJobNumber(), dataList.get(0).getMomPartDrawingNo());
            PreparedStatement ps = null;
            ps = conn.prepareStatement(TurnOverTaskSql.insertZBData);
            PreparedStatement ps1 = null;
            ps1 = conn.prepareStatement(TurnOverTaskSql.insertMXData);

            ps.setObject(1, taskId);
            ps.setObject(2, new UserData().getUserData());
            ps.setObject(3, new UserData().getNowTime().toString());
            ps.setObject(4, new UserData().getUserData());
            ps.setObject(5, new UserData().getNowTime().toString());
            ps.setObject(6, dataList.get(0).getMomJobNumber());
            ps.setObject(7, dataList.get(0).getMomMaterial());
            ps.setObject(8, dataList.get(0).getMomPartDrawingNo());
            ps.setObject(9, "接长");
            ps.setObject(10, dataList.get(0).getMomSpecification());
            ps.setObject(11, "0");
            ps.setObject(12, new UserData().getNowTime().toString());
            ps.setObject(13, StringUtils.isNotEmpty(workShop) ? workShop : "");
            ps.setObject(14, null);
            ps.setObject(15, 1);
            ps.setObject(16, saveVo.getExtensionDatas().stream().map(t -> t.getID()).collect(Collectors.joining(",")));
            ps.setObject(17, JSON.toJSONString(paramsMap).length()>=4000 ? JSON.toJSONString(paramsMap).substring(0,4000) : JSON.toJSONString(paramsMap));
            ps.addBatch();
            for (Map.Entry<String, List<MergeData>> entr : map.entrySet()) {
                String[] keys = entr.getKey().split("~", -1);
                ps1.setObject(1, UUID.randomUUID().toString());
                ps1.setObject(2, entr.getValue().stream().map(t -> t.getQty()).reduce(new BigDecimal("0"), BigDecimal::add));
                ps1.setObject(3, "");
                ps1.setObject(4, "null".equals(keys[4]) ? null : keys[4]);
                ps1.setObject(5, keys[6]);
                ps1.setObject(6, "null".equals(keys[5]) ? null : keys[5]);
                ps1.setObject(7, 0);
                ps1.setObject(8, taskId);
                ps1.setObject(9, entr.getValue().stream().map(t -> t.getMomLineId()).collect(Collectors.joining(",")));
                ps1.setObject(10, null);
                ps1.setObject(11, "");
                ps1.setObject(12, "");
                ps1.setObject(13, "");
                ps1.addBatch();
            }
            ps.executeBatch();
            ps1.executeBatch();

    }
    /**
     * 集控接口
     *
     * @param maps
     * @return
     */
    public void getJkResult(Map<String, Object> maps,String inventoryVerification) throws RuntimeException {

        long timestamp = new java.util.Date().getTime() / 1000L;
        String url = HttpUtil.ESB_ZS+"/"+HttpUtil.PostMaterialPlanOrder;

        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.PostMaterialPlanOrder)
                .body(JSON.toJSONString(maps), "application/json")
                .execute();
        if (res.getStatus() != HttpStatus.HTTP_OK)
            throw new RuntimeException("集控系统返回数据状态异常!");
        JSONObject data = JSON.parseObject(res.body());
        String code = data.getString("code");
        if (!"100".equals(code)&&"1".equals(inventoryVerification)) {
            throw new RuntimeException("请求集控报错:" + data.get("mesg"));
        }
    }
    //    private Integer isHasQty(ExtensionData extensionData){
//
//        Connection conn = null;
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//
//            conn.commit();
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//        }
//        return 1;
//    }

    @Override
    public JSONObject selectTubeQty(String spellingId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长管库存数据开始");
            List<SpellingDetail> data = jdbcutils.getForList(conn, SpellingDetail.class, selectPFMXDataSql, spellingId);
            JS.put("data", data == null ? new ArrayList<>() : data);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长管库存数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject withdrawJK(JSONObject jsonObject,String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "换线成功");
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            if (StringUtils.isEmpty(jsonObject))
                throw new RuntimeException("参数为空,请检查传参");
            long timestamp = new java.util.Date().getTime() / 1000L;
            String planId = (String) ((ArrayList) jsonObject.get("taskids")).get(0);
            List<ExtensionData> dataList=jdbcutils.getForList(conn,ExtensionData.class,"select id  from DGMOMPTDGMOMGLLJSCZXJCBJH where momBatNo=? and momstatus!=2",planId);
            for (ExtensionData e: dataList) {
                jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJSCZXJCBJH set MomChangeOverQty=MomPlanQuantity-nvl(MomCompleteQuantity,0),MomPlanQuantity=nvl(MomCompleteQuantity,0),MomIsChangeOver='1',momstatus='2' where id=?", e.getID());
            }
            if(!"2".equals(status)) {
                //请求集控撤回
                String url = HttpUtil.ESB_ZS + "/" + HttpUtil.PostTaskCancelOrder;
                String str = HttpRequest
                        .post(url)
                        .header("X-Timestamp", String.valueOf(timestamp))
                        .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                        .header("X-ECC-Current-Tenant", "921184")
                        .header("ClientId", HttpUtil.clientId)
                        .header("OperationCode", HttpUtil.PostTaskCancelOrder)
                        .body(jsonObject.toJSONString(), "application/json")
                        .execute().body();
                JSONObject data = JSON.parseObject(str);
                String code = data.getString("code");
                if ("100".equals(code)) {
                    JS.put("info", data.get("mesg").toString());
                    JS.put("status", 200);
                } else {
                    throw new RuntimeException(data.get("mesg").toString());
                }
            }
            List<ChangeLineData> returnData=jdbcutils.getForList(conn, ChangeLineData.class,"select jh.id,er.id eid,er.COMPONENTDRAWINGNUMBER,sum(jh.MomChangeOverQty) MomChangeOverQty,MOMBLANKINGLISTID,MOMSPELLINGID,MOMDISPATCHLISTID,MOMDISPATCHINGDETAILORDERID from DGMOMPTDGMOMGLLJSCZXJCBJH jh left join DGMOMPTCOMPONENTORDER er on jh.MOMPRODUCTIONORDERID=er.id left join DGMOMPTDGYJYLINEMANAGEMENT nt on jh.MOMPRODUCTIONLINESID=nt.id where jh.mombatno=? and jh.momdatastate=0 and er.hasdeleted=0 and nt.momdatastate=0 group by jh.id,er.id,er.COMPONENTDRAWINGNUMBER,MOMBLANKINGLISTID,MOMSPELLINGID,MOMDISPATCHLISTID,MOMDISPATCHINGDETAILORDERID",planId);
            returnData=returnData.stream().filter(t->t.getMomchangeoverqty()!=null).map(object->{
                object.setExtensionData(new ExtensionData());
                return object;
            }).collect(Collectors.toList());
            JS.put("data",returnData);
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
     * 撤回保存103接长计划
     *
     * @param changeLineDataVo
     * @return
     */
    @Override
    public JSONObject saveSelectionData103ByCh(ChangeLineDataVo changeLineDataVo) {

        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<String> ids = new ArrayList<>();
            Map<String,String> uuMaps=new HashMap<>();
            Map<String,BigDecimal> idMap=new HashMap<>();
            changeLineDataVo.getChangeLineData().forEach(e->{
                if(!uuMaps.containsKey(e.getExtensionData().getMOMPRODUCTIONLINESID()+"~"+e.getExtensionData().getMOMPARTID()+"~"+e.getExtensionData().getMOMSPELLINGDETAIL())){
                    uuMaps.put(e.getExtensionData().getMOMPRODUCTIONLINESID()+"~"+e.getExtensionData().getMOMPARTID()+"~"+e.getExtensionData().getMOMSPELLINGDETAIL(),UUID.randomUUID().toString());
                }
                if (!idMap.containsKey(e.getId()))
                    idMap.put(e.getId(),e.getMomchangeoverqty());
            });
            ids.addAll(uuMaps.values());

            for (Map.Entry<String,BigDecimal> id:idMap.entrySet()) {
                Integer qty=changeLineDataVo.getChangeLineData().stream().filter(t->t.getId().equals(id.getKey())).map(t->t.getExtensionData().getMOMPLANQUANTITY()).reduce(0, Integer::sum);
                if(qty>id.getValue().intValue())
                    throw new RuntimeException("派发数大于可换线数!");
            }
            for (ChangeLineData change : changeLineDataVo.getChangeLineData()) {

                java.util.Date d = new java.util.Date();
                System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
                long time = d.getTime();
                Timestamp timestamp = new Timestamp(time);

                //更新派工单以及派工单明细数据
                String planId = UUID.randomUUID().toString();
                WorkShop workShop = jdbcutils.getInstance(conn, WorkShop.class, new UserData().getPartWokShopIdByIdSql(), change.getExtensionData().getMOMPARTID());
                StringBuilder insertSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJSCZXJCBJH ( " +
                        " id, " +
                        " MomStatus, " +
                        " MomBlankingListId, " +
                        " MomProjectId, " +
                        " MomPartId, " +
                        " MomSpellingId, " +
                        " MomCompulsoryCheckSpelling, " +
                        " MomPlanQuantity," +
                        " MomCompleteQuantity, " +
                        " MomProductionLinesId, " +
                        " MomPlanStartTime, " +
                        " MomPlanEndTime, " +
                        " MomUnitId, " +
                        " MomIsFullTurn, " +
                        " MOMCREATEEDIT_CREATEDBY, " +
                        " MOMCREATEEDIT_CREATEDON, " +
                        "  MomDataState," +
                        " MomSpellingDetail," +
                        " MomDispatchListDetailId," +
                        "MomDispatchingDetailOrderId," +
                        "MomProductionOrderId," +
                        "MomPlanId," +
                        "MOMBATCHPRODUCTIONORDERID," +
                        "MOMLENGTH," +
                        "MOMATYPEOFSTEEL," +
                        "MOMFLAWDETECTIONVERIFICATION," +
                        "MOMDISCHARGELENGTH," +
                        "MOMCLASSESID," +
                        "momnos," +
                        "MOMONEWELDJUNCTION," +
                        "WORKSHOPLD," +
                        "MomIsChangeOver," +
                        "mombatno" +
                        ") " +
                        "VALUES(?,?,?,?,?,?,?," + change.getExtensionData().getMOMPLANQUANTITY() + ",0,?,TO_TIMESTAMP('" + change.getExtensionData().getMOMPLANSTARTTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + change.getExtensionData().getMOMPLANENDTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?," + change.getExtensionData().getMOMLENGTH() + ",?,'0',?,?,?,?,?,'1',?)");
                String JCBJHId = UUID.randomUUID().toString();
//                ids.add(JCBJHId);

                Integer count = 0;
                if (StringUtils.isNotEmpty(change.getExtensionData().getMOMSPELLINGDETAIL())) {
                    String no = change.getExtensionData().getMOMSPELLINGDETAIL();
                    if (no.contains("(")) {
                        String[] nos = StringUtils.substringsBetween(no, "(", ")");
                        Integer subCount = 0;
                        for (String s : nos) {
                            subCount += s.split("\\+").length;
                        }
                        count = change.getExtensionData().getMOMSPELLINGDETAIL().split("\\+").length - subCount - 1;
                    } else {
                        count = change.getExtensionData().getMOMSPELLINGDETAIL().split("\\+").length - 1;
                    }
                }
                Integer result2 = jdbcutils.update(conn, insertSql.toString(),
                        JCBJHId,
                        "0",
                        change.getExtensionData().getMOMBLANKINGLISTID(),
                        change.getExtensionData().getMOMPROJECTID(),
                        change.getExtensionData().getMOMPARTID(),
                        change.getExtensionData().getMOMSPELLINGID(),
                        0,
                        change.getExtensionData().getMOMPRODUCTIONLINESID(),
                        change.getExtensionData().getMOMUNITID(),
                        "1",
                        new UserData().getUserData(),
                        "0",
                        change.getExtensionData().getMOMSPELLINGDETAIL(),
                        change.getExtensionData().getDispDetailId(),
                        change.getExtensionData().getDispDetailId(),
                        change.getExtensionData().getCompOrderId(),
                        planId,
                        change.getExtensionData().getBatchOrderId(),
                        change.getExtensionData().getMOMATYPEOFSTEEL(),
                        change.getExtensionData().getMOMDISCHARGELENGTH(),
                        change.getExtensionData().getMOMCLASSESID(),
                        change.getExtensionData().getNOS(),
                        count,
                        workShop.getMOMWORKSHOPLD(),
                        uuMaps.get(change.getExtensionData().getMOMPRODUCTIONLINESID()+"~"+change.getExtensionData().getMOMPARTID()+"~"+change.getExtensionData().getMOMSPELLINGDETAIL())
                );//添加接长计划数据
                if (result2 == 0) {
                    throw new RuntimeException("保存接长计划数据失败！");
                }
                jdbcutils.update(conn,"update DGMOMPTDGMOMGLLJSCZXJCBJH set MomChangeOverQty=MomChangeOverQty-"+change.getExtensionData().getMOMPLANQUANTITY()+" where id=?",change.getId());

            }
            JS.put("data", ids);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    //103接长计划首页信息
    public JSONObject selectExtensionData103(ExtensionDataVo extensionDataVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据传输成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取部件订单数据
            String bqlStatement = "SELECT DISTINCT JH.ID JID," +
                    "  JH.MOMPLANID," +
                    "  JH.MOMSTATUS , " +
                    "  JH.MOMISFULLTURN, " +
                    "  JH.MOMPLANSTARTTIME," +
                    "  BZ.MOMTEAMNAME GROUPS," +
                    "  NT.MOMLINENAME , " +
                    "   FB.MOMBLANKINGID , " +
                    "  JH.MOMSPELLINGDETAIL SPELLING, " +
                    "  JH.MOMPLANQUANTITY , " +
                    "  JH.MOMCOMPLETEQUANTITY , " +
                    "  GL.MOMJOBNUMBER , " +
                    "  GL.MOMPROJECTNAME," +
                    "  GL.MOMPARTSDRAWINGNAME , " +
                    "  GL.MOMPARTSDRAWINGNUMBER , " +
                    "  FB.MOMCOMPONENTDRAWINGNO," +
                    "  JH.MOMCREATEEDIT_CREATEDON," +
                    "  JH.MOMCLASSESID," +
                    "  GE.MOMCLASSESNAME," +
                    "  JH.MOMISSUED," +
                    "  JH.MOMSYNCSTATUS," +
                    "  JH.MOMFLAWDETECTIONVERIFICATION," +
                    "  GL.MOMPROJECTPLAN PROJECTTIME," +
                    "  JH.MomChangeOverQty," +
                    "  JH.MomBlankingListId," +
                    "  JH.MomPartId," +
                    "  JH.MomBatchProductionOrderId ,jh.momSpellingId,jh.MomLength,jh.MomDischargeLength,jh.MomDispatchingDetailOrderId,jh.momProductionOrderId,jh.MomBatNo,gc.MOMFACTORYSHORTNAME,il.JHNO,jh.MOMWELDTYPE,jh.MOMPRODUCTIONLINESID  " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJSCZXJCBJH JH " +
                    " LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID " +
                    " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID=JH.MOMSPELLINGID " +
//                    " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX MX ON FB.ID = MX.PARENTID " +
                    " INNER JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID=GL.ID " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID=JH.MOMUNITID" +
                    " LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE GE ON GE.ID= JH.MOMCLASSESID  " +
                    " left join DGMOMPTGCJMSYMGCGL gc on gc.id=gl.MOMWORKSHOPLD " +
                    " left join DGMOMPTDISPATCHORDERDETAIL il on il.id=jh.MomDispatchingDetailOrderId " +
                    " WHERE JH.MOMDATASTATE='0' AND GL.HASDELETED='0'";
            String sql = bqlStatement;
            //班组
            if (extensionDataVo.getGROUPS() != null && !extensionDataVo.getGROUPS().equals("")) {
                bqlStatement = bqlStatement + " and bz.MOMTEAMNAME LIKE '%" + extensionDataVo.getGROUPS() + "%'";
            }
            //产线
            if (extensionDataVo.getPRODUCTIONLINE() != null && !extensionDataVo.getPRODUCTIONLINE().equals("")) {

                bqlStatement = bqlStatement + " AND NT.MOMLINENAME LIKE '%" + extensionDataVo.getPRODUCTIONLINE() + "%'";
            }
            //工号
            if (extensionDataVo.getJOBNUMBER() != null && !extensionDataVo.getJOBNUMBER().equals("")) {

                bqlStatement = bqlStatement + " AND GL.MOMJOBNUMBER LIKE '%" + extensionDataVo.getJOBNUMBER() + "%'";
            }
            //部件图号
            if (extensionDataVo.getPARTDRAWINGNUMBER() != null && !extensionDataVo.getPARTDRAWINGNUMBER().equals("")) {
                bqlStatement = bqlStatement + " AND GL.MOMPARTSDRAWINGNUMBER LIKE '%" + extensionDataVo.getPARTDRAWINGNUMBER() + "%'";
            }
            //零件图号
            if (extensionDataVo.getCOMPONENTDRAWINGNO() != null && !extensionDataVo.getCOMPONENTDRAWINGNO().equals("")) {

                bqlStatement = bqlStatement + " AND FB.MOMCOMPONENTDRAWINGNO LIKE '%" + extensionDataVo.getCOMPONENTDRAWINGNO() + "%'";
            }
            //计划时间
            if (extensionDataVo.getMOMPLANSTARTTIME() != null && !extensionDataVo.getMOMPLANSTARTTIME().equals("") && extensionDataVo.getMOMPLANENDTIME() != null && !extensionDataVo.getMOMPLANENDTIME().equals("")) {
                bqlStatement = bqlStatement + " AND TO_CHAR(JH.MOMPLANSTARTTIME,'YYYY-MM-DD HH24:MI:SS')>= '" + extensionDataVo.getMOMPLANSTARTTIME() + "'";
                bqlStatement = bqlStatement + " AND TO_CHAR(JH.MOMPLANSTARTTIME,'YYYY-MM-DD HH24:MI:SS')<= '" + extensionDataVo.getMOMPLANENDTIME() + "'";
            }
            //状态
            if (extensionDataVo.getSTATUS() != null && !extensionDataVo.getSTATUS().equals("")) {

                bqlStatement = bqlStatement + " AND JH.MOMSTATUS ='" + extensionDataVo.getSTATUS() + "' ";
            }
            //是否下发
            if(extensionDataVo.getMOMISSUED() != null && !extensionDataVo.getMOMISSUED().equals(""))
            {
                bqlStatement = bqlStatement + " AND JH.MOMISSUED ='" + extensionDataVo.getMOMISSUED() + "' ";
            }
            //计划id
            if(extensionDataVo.getJID() != null && !extensionDataVo.getJID().equals("")){
                bqlStatement = bqlStatement + " AND JH.ID ='" + extensionDataVo.getJID() + "' ";
            }
            //工厂短名
            if(extensionDataVo.getMOMFACTORYSHORTNAME() != null && !extensionDataVo.getMOMFACTORYSHORTNAME().equals("")){
                bqlStatement = bqlStatement + " AND gc.MOMFACTORYSHORTNAME ='" + extensionDataVo.getMOMFACTORYSHORTNAME() + "' ";
            }
            bqlStatement += " AND  GL.PRODUCTIONWORKSHOP IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ") ";
            sql = "SELECT COUNT(*)  FROM (" + bqlStatement + ")";//总数
            String dataSql = "SELECT DISTINCT" +
                    "  DK.MOMPLANID ID, " +
                    "  DK.JID," +
                    "  DK.MOMSTATUS STATUS, " +
                    "  DK.MOMISFULLTURN MODES, " +
                    "  DK.GROUPS," +
                    "  TO_CHAR(DK.MOMPLANSTARTTIME,'YYYY-MM-DD') PLANDATE, " +
                    "  DK.MOMLINENAME PRODUCTIONLINE, " +
                    "  DK.MOMBLANKINGID BLANKINGLISTNO, " +
                    "  DK.SPELLING, " +
                    "  DK.MOMPLANQUANTITY PLANQUANTITY, " +
                    "  DK.MOMCOMPLETEQUANTITY COMPLETEQUANTITY, " +
                    "  DK.MOMJOBNUMBER JOBNUMBER, " +
                    "  DK.MOMPROJECTNAME PROJECTNAME," +
                    "  DK.MOMPARTSDRAWINGNAME PARTNAME," +
                    "  DK.MOMPARTSDRAWINGNUMBER PARTDRAWINGNUMBER, " +
                    "  DK.MOMCOMPONENTDRAWINGNO COMPONENTDRAWINGNO," +
                    "  TO_CHAR(DK.MOMCREATEEDIT_CREATEDON , 'YYYY-MM-DD HH24:MI:SS') MOMCREATEEDIT_CREATEDON," +
                    "  DK.MOMCLASSESID," +
                    "  DK.MOMCLASSESNAME," +
                    "  DK.MOMISSUED," +
                    "  DK.MOMSYNCSTATUS," +
                    "  DK.MOMFLAWDETECTIONVERIFICATION, " +
                    "  DK.PROJECTTIME ,   " +
                    "  DK.MomChangeOverQty," +
                    "  DK.MomBlankingListId," +
                    "  DK.MomPartId," +
                    "  DK.MomBatchProductionOrderId," +
                    "  DK.momSpellingId,DK.MomLength,DK.MomDischargeLength,dk.MomDispatchingDetailOrderId,dk.momProductionOrderId,dk.MomBatNo,dk.MOMFACTORYSHORTNAME,dk.JHNO,dk.MOMWELDTYPE,dk.MOMPRODUCTIONLINESID   " +
                    " FROM ( SELECT D.*,ROWNUM R FROM (" + bqlStatement;
            dataSql = dataSql + " ORDER BY" +
                    " JH.MOMCREATEEDIT_CREATEDON DESC  " +
                    ") D " +
                    "WHERE" +
                    " ROWNUM <=  " + extensionDataVo.getPageSize() * extensionDataVo.getCurrentPage() +
                    " ORDER BY d.MOMCREATEEDIT_CREATEDON DESC" +
                    ") DK " +
                    " WHERE" +
                    " dk.R >=" + (extensionDataVo.getPageSize() * (extensionDataVo.getCurrentPage() - 1) + 1) +
                    " ORDER BY MOMCREATEEDIT_CREATEDON DESC ";
            List<ExtensionDataVo> list = jdbcutils.getForList(conn, ExtensionDataVo.class, dataSql);//获取首页数据
            list = list.stream().map(object -> {
                ExtensionDataVo extensionDataVo1 = new ExtensionDataVo();
                BeanUtils.copyProperties(object, extensionDataVo1);
                extensionDataVo1.setUNCOMPLETEQUANTITY(extensionDataVo1.getPLANQUANTITY().subtract(extensionDataVo1.getCOMPLETEQUANTITY()));
                if (extensionDataVo1.getMOMSYNCSTATUS() == null)
                    extensionDataVo1.setMOMSYNCSTATUS("0");
                return extensionDataVo1;
            })
                    .collect(Collectors.toList());
            BigDecimal countPage = jdbcutils.getValue(conn, sql);//排料数据总数
            JS.put("data", list);
            JS.put("countPage", countPage);
            conn.commit();//jdbc提交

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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长班计划列表数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    //102接长计划首页信息
    public JSONObject selectExtensionData102(ExtensionDataVo extensionDataVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据传输成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取部件订单数据
            String bqlStatement = "SELECT DISTINCT JH.MOMPLANID," +
                    "  JH.ID," +
                    "  JH.MOMSTATUS , " +
                    "  JH.MOMISFULLTURN, " +
                    "  JH.MOMPLANSTARTTIME," +
                    "  BZ.MOMTEAMNAME GROUPS," +
                    "  NT.MOMLINENAME , " +
                    "  FB.MOMBLANKINGID , " +
                    "  JH.MOMSPELLINGDETAIL SPELLING, " +
                    "  JH.MOMPLANQUANTITY , " +
                    "  JH.MOMCOMPLETEQUANTITY , " +
                    "  GL.MOMJOBNUMBER , " +
                    "  GL.MOMPROJECTNAME," +
                    "  GL.MOMPARTSDRAWINGNAME , " +
                    "  GL.MOMPARTSDRAWINGNUMBER , " +
                    "  FB.MOMCOMPONENTDRAWINGNO," +
                    "  JH.MOMFLAWDETECTIONVERIFICATION,  " +
                    "  JH.MOMISSUED,  " +
                    "  JH.MOMNOS NOS," +
                    "  JH.MOMCREATEEDIT_CREATEDBY USERNAME   " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJSCZXJCBJH JH " +
//                    " LEFT JOIN DGMOMPTDGMOMGLSYMXTSJSBTZ TZ ON JH.MOMPRODUCTIONLINESID = TZ.ID " +
                    " LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID=NT.ID" +
                    " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID=JH.MOMSPELLINGID " +
                    " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX MX ON FB.ID = MX.PARENTID " +
                    " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID=GL.ID " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID=JH.MOMUNITID AND BZ.MOMAFFFACTORY='102蛇形管分厂' " +
                    " WHERE JH.MOMDATASTATE='0'";
            //班组
            if (extensionDataVo.getGROUPS() != null && !extensionDataVo.getGROUPS().equals("")) {
                bqlStatement = bqlStatement + " and bz.MOMTEAMNAME like '%" + extensionDataVo.getGROUPS() + "%'";
            }
            //产线
            if (extensionDataVo.getPRODUCTIONLINE() != null && !extensionDataVo.getPRODUCTIONLINE().equals("")) {

                bqlStatement = bqlStatement + " and nt.MomLineName = '" + extensionDataVo.getPRODUCTIONLINE() + "'";
            }
            //工号
            if (extensionDataVo.getJOBNUMBER() != null && !extensionDataVo.getJOBNUMBER().equals("")) {

                bqlStatement = bqlStatement + " and gl.MOMJOBNUMBER like '%" + extensionDataVo.getJOBNUMBER() + "%'";
            }
            //部件图号
            if (extensionDataVo.getPARTSDRAWINGNUMBER() != null && !extensionDataVo.getPARTSDRAWINGNUMBER().equals("")) {
                bqlStatement = bqlStatement + " and gl.MOMPARTSDRAWINGNUMBER like '%" + extensionDataVo.getPARTSDRAWINGNUMBER() + "%'";
            }
            //零件图号
            if (extensionDataVo.getCOMPONENTDRAWINGNO() != null && !extensionDataVo.getCOMPONENTDRAWINGNO().equals("")) {

                bqlStatement = bqlStatement + " and fb.MomComponentDrawingNo like '%" + extensionDataVo.getCOMPONENTDRAWINGNO() + "%'";
            }
            //创建人
            if (StringUtils.isNotEmpty(extensionDataVo.getUSERNAME())) {
                bqlStatement = bqlStatement + " and jh.MOMCREATEEDIT_CREATEDBY like'%" + extensionDataVo.getUSERNAME() + "%'";
            }
            //计划时间
            if (extensionDataVo.getMOMPLANSTARTTIME() != null && !extensionDataVo.getMOMPLANSTARTTIME().equals("") && extensionDataVo.getMOMPLANENDTIME() != null && !extensionDataVo.getMOMPLANENDTIME().equals("")) {
                bqlStatement = bqlStatement + " and TO_CHAR(jh.MomPlanStartTime,'yyyy-MM-dd hh24:mi:ss')>= '" + extensionDataVo.getMOMPLANSTARTTIME() + "'";
                bqlStatement = bqlStatement + " and TO_CHAR(jh.MomPlanStartTime,'yyyy-MM-dd hh24:mi:ss')<= '" + extensionDataVo.getMOMPLANENDTIME() + "'";
            }
//            bqlStatement += " AND  GL.PRODUCTIONWORKSHOP IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ")";
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            String dataSql = "SELECT DISTINCT" +
                    "  dk.MomPlanId id, " +
                    "  dk.id jid," +
                    "  dk.MOMSTATUS STATUS, " +
                    "  dk.MomIsFullTurn MODES, " +
                    "  dk.groups," +
                    "  TO_CHAR(dk.MomPlanStartTime,'yyyy-MM-dd') PLANDATE, " +
                    "  dk.MomLineName PRODUCTIONLINE, " +
                    "  dk.MomBlankingId BLANKINGLISTNO, " +
                    "  dk.SPELLING, " +
                    "  dk.MomPlanQuantity PLANQUANTITY, " +
                    "  dk.MomCompleteQuantity COMPLETEQUANTITY, " +
                    "  dk.MOMJOBNUMBER JOBNUMBER, " +
                    "  dk.MOMPROJECTNAME PROJECTNAME," +
                    "  dk.MOMPARTSDRAWINGNAME partName," +
                    "  dk.MOMPARTSDRAWINGNUMBER PARTDRAWINGNUMBER, " +
                    "  dk.MomComponentDrawingNo COMPONENTDRAWINGNO," +
                    "  dk.MOMFLAWDETECTIONVERIFICATION," +
                    "  dk.momissued," +
                    "  dk.nos," +
                    "  dk.username " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql = dataSql + " ORDER BY" +
                    " jh.MomPlanStartTime DESC  " +
                    ") d " +
                    "WHERE" +
                    " ROWNUM <=  " + extensionDataVo.getPageSize() * extensionDataVo.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (extensionDataVo.getPageSize() * (extensionDataVo.getCurrentPage() - 1) + 1);
            List<ExtensionDataVo> list = jdbcutils.getForList(conn, ExtensionDataVo.class, dataSql);//获取首页数据
            list = list.stream().map(object -> {
                ExtensionDataVo extensionDataVo1 = new ExtensionDataVo();
                BeanUtils.copyProperties(object, extensionDataVo1);
                extensionDataVo1.setUNCOMPLETEQUANTITY(extensionDataVo1.getPLANQUANTITY().subtract(extensionDataVo1.getCOMPLETEQUANTITY()));
                if (StringUtils.isNotEmpty(extensionDataVo1.getID()))
                    extensionDataVo1.setISAPS("0");
                else
                    extensionDataVo1.setISAPS("1");
                return extensionDataVo1;
            })
                    .collect(Collectors.toList());
            ;
            BigDecimal countPage = jdbcutils.getValue(conn, sql);//排料数据总数
            JS.put("data", list);
            JS.put("countPage", countPage);
            conn.commit();//jdbc提交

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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长主页数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject modifyExtensionData103(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    "  jh.MomPlanId id, " +
                    "  TO_CHAR(jh.MomPlanStartTime,'yyyy-MM-dd') StartTime, " +
                    "  TO_CHAR(jh.MomPlanEndTime,'yyyy-MM-dd') EndTime," +
                    "  jh.momlength," +
                    "  jh.momatypeofsteel, " +
                    "  nt.id LineId, " +
                    "  nt.MomLineName, " +
                    "  jh.MomSpellingDetail spellingpreview, " +
                    "  jh.MomPlanQuantity Quantity, " +
                    "  gl.MOMJOBNUMBER jobnumber, " +
                    "  gl.MOMPARTSDRAWINGNUMBER partnumber, " +
                    "  fb.MomComponentDrawingNo  tubecoilnumber," +
                    "  fb.id SPELLINGID, " +
                    "  fb.MomNONumber TUBECOILNO," +
                    " bz.id teamid," +
                    "bz.MOMTEAMNAME teamname" +
                    " FROM " +
                    "  DGMOMPTDGMOMGLLJSCZXJCBJH jh " +
                    "  LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT nt ON jh.MomProductionLinesId = nt.id " +
                    "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB fb ON fb.id = jh.MomSpellingId " +
                    "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON fb.id = mx.parentid " +
                    "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON fb.MomPartOrderPlanId = gl.id" +
                    "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz on bz.id=jh.MomUnitId " +
                    "WHERE " +
                    "  jh.MOMDATASTATE = '0' and jh.MomPlanId='" + id + "'");
            List<ComponentDataVo> list = jdbcutils.getForList(conn, ComponentDataVo.class, sql.toString());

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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject teamData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    "  id, " +
                    "  MOMTEAMNAME " +
                    "FROM " +
                    "  DGMOMPTDGMOMGLHQYBZGL  " +
                    "WHERE " +
                    "  MOMDATASTATE = '0' ");
            sql.append(" AND  MOMASSOCIATEDFACTORY IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ")");
            List<TeamData> list = jdbcutils.getForList(conn, TeamData.class, sql.toString());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 102班组下拉
     *
     * @return
     */
    @Override
    public JSONObject teamData102() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = teamSql;
            sql += " AND  MOMASSOCIATEDFACTORY IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ") ";
            sql += " AND MOMTEAMNAME LIKE '%焊%'";
            List<TeamData> list = jdbcutils.getForList(conn, TeamData.class, sql, "102蛇形管分厂");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject line102() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = line102Sql;

            List<ProductionLine> list = jdbcutils.getForList(conn, ProductionLine.class, sql);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 撤回
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject withdraw102(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = selectJCBJHSql;

            JCBJHData data = jdbcutils.getInstance(conn, JCBJHData.class, sql, id);
            //修改派工单数据
            String updateDisSql = "update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=TEAMPLANFINISHQTY-? where id = (select DISTINCT er.id from DGMOMPTDISPATCHORDER er,DGMOMPTDISPATCHORDERDETAIL il where il.id=? AND il.DISPATCHORDERID=er.id)";
            Integer result = jdbcutils.update(conn, updateDisSql, data.getMOMPLANQUANTITY(), data.getMOMDISPATCHINGDETAILORDERID());
            String updateDisStatusSql = "update DGMOMPTDISPATCHORDER set PLANSTATUS='0' where id=(select DISTINCT er.id from DGMOMPTDISPATCHORDER er,DGMOMPTDISPATCHORDERDETAIL il where il.id=? AND il.DISPATCHORDERID=er.id) and (TEAMPLANFINISHQTY=0 or TEAMPLANFINISHQTY<0)";
            String updateDisStatusSql1 = "update DGMOMPTDISPATCHORDER set PLANSTATUS='1' where id=(select DISTINCT er.id from DGMOMPTDISPATCHORDER er,DGMOMPTDISPATCHORDERDETAIL il where il.id=? AND il.DISPATCHORDERID=er.id) and (TEAMPLANFINISHQTY<qty)";
            jdbcutils.update(conn, updateDisStatusSql, data.getMOMDISPATCHINGDETAILORDERID());
            jdbcutils.update(conn, updateDisStatusSql1, data.getMOMDISPATCHINGDETAILORDERID());
            //修改派工单明细
            String updateDisDetailSql = "update DGMOMPTDISPATCHORDERDETAIL set hasdeleted='1' where id=? ";
            Integer result2 = jdbcutils.update(conn, updateDisDetailSql, data.getMOMDISPATCHINGDETAILORDERID());
            //修改拼法数据
            Integer result4 = 1;
            if (data.getMOMISFULLTURN().equals("1")) {
                String updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set MomMachineWeldingOutput=nvl(MomMachineWeldingOutput,0)-" + data.getMOMPLANQUANTITY() + " where id='" + data.getMOMSPELLINGID() + "' and nvl(MomMachineWeldingOutput,0)>0 ";
                result4 = jdbcutils.update(conn, updateSql);//修改零件拼法已排产量数量
            }
            //修改接长班计划数据
            String updateJCBJHSql = "update DGMOMPTDGMOMGLLJSCZXJCBJH set momdatastate='1' where id=?";
            Integer result3 = jdbcutils.update(conn, updateJCBJHSql, id);//修改零件拼法已排产量数量
            if (result == 0 || result2 == 0 ) {
                throw new RuntimeException("撤回数据失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 撤回生产中
     *
     * @param id
     * @return
     */
    public JSONObject withdrawProducing102(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "撤回成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = selectJCBJHSql;

            JCBJHData data = jdbcutils.getInstance(conn, JCBJHData.class, sql, id);
//            if(data.getMOMCOMPLETEQUANTITY()!=null&&BigDecimal.ZERO.compareTo(data.getMOMCOMPLETEQUANTITY())==-1)
//                throw new RuntimeException("该工单已派工,不能撤回!");
            BigDecimal withdrawalQty = data.getMOMPLANQUANTITY().subtract(data.getMOMCOMPLETEQUANTITY());
            //修改派工单数据
            String updateDisSql = "update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=TEAMPLANFINISHQTY-? where id = (select DISTINCT er.id from DGMOMPTDISPATCHORDER er,DGMOMPTDISPATCHORDERDETAIL il where il.id=? AND il.DISPATCHORDERID=er.id)";
            Integer result = jdbcutils.update(conn, updateDisSql, withdrawalQty, data.getMOMDISPATCHINGDETAILORDERID());
            String updateDisStatusSql = "update DGMOMPTDISPATCHORDER set PLANSTATUS='0' where id=(select DISTINCT er.id from DGMOMPTDISPATCHORDER er,DGMOMPTDISPATCHORDERDETAIL il where il.id=? AND il.DISPATCHORDERID=er.id) and (TEAMPLANFINISHQTY=0 or TEAMPLANFINISHQTY<0)";
            String updateDisStatusSql1 = "update DGMOMPTDISPATCHORDER set PLANSTATUS='1' where id=(select DISTINCT er.id from DGMOMPTDISPATCHORDER er,DGMOMPTDISPATCHORDERDETAIL il where il.id=? AND il.DISPATCHORDERID=er.id) and (TEAMPLANFINISHQTY<qty)";
            jdbcutils.update(conn, updateDisStatusSql, data.getMOMDISPATCHINGDETAILORDERID());
            jdbcutils.update(conn, updateDisStatusSql1, data.getMOMDISPATCHINGDETAILORDERID());
            //修改派工单明细
            String updateDisDetailSql = "update DGMOMPTDISPATCHORDERDETAIL set DISPATCHNUMBER=REPORTQTY where id=? ";
            Integer result2 = jdbcutils.update(conn, updateDisDetailSql, data.getMOMDISPATCHINGDETAILORDERID());
            //修改拼法数据
            Integer result4 = 1;
            if (data.getMOMISFULLTURN().equals("1")) {
                String updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set MomMachineWeldingOutput=nvl(MomMachineWeldingOutput,0)-" + withdrawalQty + " where id='" + data.getMOMSPELLINGID() + "'";
                result4 = jdbcutils.update(conn, updateSql);//修改零件拼法已排产量数量
            }
            //修改接长班计划数据
            String updateJCBJHSql = "update DGMOMPTDGMOMGLLJSCZXJCBJH set  MOMPLANQUANTITY=MOMCOMPLETEQUANTITY,MOMSTATUS='2' where id=?";
            Integer result3 = jdbcutils.update(conn, updateJCBJHSql, id);//修改零件拼法已排产量数量
            if (result == 0 || result2 == 0 || result4 == 0) {
                throw new RuntimeException("撤回数据失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 探伤校验
     *
     * @param id
     * @param status
     * @return
     */
    @Override
    public JSONObject check102(String id, String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = updateCheckSql;
            Integer result = jdbcutils.update(conn, sql, status, id);
            if (result == 0) {
                throw new RuntimeException("修改数据失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 班次下拉
     *
     * @return
     */
    @Override
    public JSONObject classData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = classSql;
//            sql+=" AND MOMASSOCIATEDFACTORY IN (" + new LoginPersonInfo().getLoginPersonOrganizationIDAndFactoryId() + ") ";
            List<ClassData> classData = jdbcutils.getForList(conn, ClassData.class, sql);
            JS.put("data", classData == null ? new ArrayList<ClassData>() : classData);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 下发集控接口
     *
     * @param ids
     * @return
     */
    @Override
    public JSONObject issued(String[] ids) {
        JSONObject JS = new JSONObject();
        JS.put("info", "下发数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = issuedSql;
            String issuedSql = "update DGMOMPTDGMOMGLLJSCZXJCBJH set MomIssued='1' where momBatNo in (" + getStringIds(ids) + ")";
            Integer result = jdbcutils.update(conn, issuedSql);
            if (result == 0) {
                throw new RuntimeException("下发失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    //    private static  Map<String,String> map=new HashMap<>();
//    public static Map<String,String> fact(List<CommonSection> commonSections, int begin,int end,String com) {
//        if(begin == end) {
//            return array[begin];
//        }else {
//            return array[begin] + fact(array,begin + 1);
//        }
//    }
//}

    /**
     * 共用排产弹窗查询
     *
     * @param pid
     * @return
     */
    @Override
    public JSONObject commonSectionData(String pid) {
        JSONObject JS = new JSONObject();
        JS.put("info", "下发数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取当前拼法的所有明细
            List<CommonSection> commonSections = jdbcutils.getForList(conn, CommonSection.class, selectPFDataSqlById, pid);

            //获取当前拼法对应的排料id的所有的拼法的拼法明细
            List<CommonSection> commonSectionAll = jdbcutils.getForList(conn, CommonSection.class, selectPFDataSqlByPLJLBId, commonSections.get(0).getMOMPLJLBID());
            Map<String, String> map = new HashMap<>();
            String nos = String.join("+", commonSections.stream().collect(Collectors.groupingBy(e -> e.getMOMSERIALNUMBER())).keySet());
            List<CommonSection> newList = commonSections.stream().map(object -> {
                CommonSection detail = new CommonSection();
                BeanUtils.copyProperties(object, detail);
                String spelling = (detail.getMOMLEFTCHAMFER() == null ? "" : detail.getMOMLEFTCHAMFER()) + (detail.getMOMLENGTH() == null ? "" : detail.getMOMLENGTH()) + (detail.getMOMRIGHTCHAMFER() == null ? "" : detail.getMOMRIGHTCHAMFER());
                detail.setSPELLINGPREVIEW(spelling);
                return detail;
            }).collect(Collectors.toList());
            Map<String, String> spellings = newList.stream().collect(Collectors.toMap(CommonSection::getMOMSERIALNUMBER, CommonSection::getSPELLINGPREVIEW));
//            if (StringUtils.isNotEmpty(commonSections)) {
//                BigDecimal reduce = commonSections.stream().map(CommonSection::getMOMLENGTH)
//                        // 使用reduce聚合函数,实现累加器
//                        .reduce(BigDecimal.ZERO, BigDecimal::add);
//                  com1=reduce+String.join(",",commonSections.stream().collect(Collectors.groupingBy(e -> e.getMOMLEFTCHAMFER() + e.getMOMLEFTINSIDEBORING() + e.getMOMLEFTPOLISH() + e.getMOMLEFTWELD() + e.getMOMRIGHTCHAMFER() + e.getMOMRIGHTPOLISH() + e.getMOMRIGHTWELD() + e.getMOMRIGHTINSIDEBORING())).keySet());
//            }
            //筛选共用段调条件
            if (commonSectionAll != null && commonSectionAll.size() > 0) {
                Map<String, List<CommonSection>> collect = commonSectionAll.stream().filter(t -> t.getID() != commonSections.get(0).getID()).collect(Collectors.groupingBy(e -> e.getID()));
                for (String str : collect.keySet()) {
                    if (!str.equals(commonSections.get(0).getID())) {
                        //  BigDecimal reduce = collect.get(str).stream().map(CommonSection::getMOMLENGTH)
                        // 使用reduce聚合函数,实现累加器
                        //          .reduce(BigDecimal.ZERO, BigDecimal::add);
                        String com = "";
                        for (int i = 0; i < collect.get(str).size(); i++) {
                            if (i > 0) {
                                com += "," + collect.get(str).get(i).getMOMLENGTH() + collect.get(str).get(i).getMOMMATERIAL() +
                                        collect.get(str).get(i).getMOMSPECIFICATION() + collect.get(str).get(i).getMOMLEFTCHAMFER() +
                                        collect.get(str).get(i).getMOMLEFTINSIDEBORING() + collect.get(str).get(i).getMOMLEFTPOLISH() +
                                        collect.get(str).get(i).getMOMLEFTWELD() + collect.get(str).get(i).getMOMRIGHTCHAMFER() +
                                        collect.get(str).get(i).getMOMRIGHTPOLISH() + collect.get(str).get(i).getMOMRIGHTWELD() + collect.get(str).get(i).getMOMRIGHTINSIDEBORING();
                            } else
                                com = collect.get(str).get(i).getMOMLENGTH() + collect.get(str).get(i).getMOMMATERIAL() +
                                        collect.get(str).get(i).getMOMSPECIFICATION() + collect.get(str).get(i).getMOMLEFTCHAMFER() +
                                        collect.get(str).get(i).getMOMLEFTINSIDEBORING() + collect.get(str).get(i).getMOMLEFTPOLISH() +
                                        collect.get(str).get(i).getMOMLEFTWELD() + collect.get(str).get(i).getMOMRIGHTCHAMFER() +
                                        collect.get(str).get(i).getMOMRIGHTPOLISH() + collect.get(str).get(i).getMOMRIGHTWELD() + collect.get(str).get(i).getMOMRIGHTINSIDEBORING();
                        }
//                        String com = String.join(",", collect.get(str).stream().collect(Collectors.groupingBy(e -> e.getMOMLENGTH() + e.getMOMMATERIAL() + e.getMOMSPECIFICATION() + e.getMOMLEFTCHAMFER() + e.getMOMLEFTINSIDEBORING() + e.getMOMLEFTPOLISH() + e.getMOMLEFTWELD() + e.getMOMRIGHTCHAMFER() + e.getMOMRIGHTPOLISH() + e.getMOMRIGHTWELD() + e.getMOMRIGHTINSIDEBORING())).keySet());

                        for (int i = 0; i < commonSections.size() - 1; i++) {
                            CommonSection e = commonSections.get(i);
                            String no = e.getMOMSERIALNUMBER();
                            String comp = e.getMOMLENGTH() + e.getMOMMATERIAL() + e.getMOMSPECIFICATION() + e.getMOMLEFTCHAMFER() + e.getMOMLEFTINSIDEBORING() + e.getMOMLEFTPOLISH() + e.getMOMLEFTWELD() + e.getMOMRIGHTCHAMFER() + e.getMOMRIGHTPOLISH() + e.getMOMRIGHTWELD() + e.getMOMRIGHTINSIDEBORING();
                            for (int j = i + 1; j < commonSections.size(); j++) {
                                if ((i == 0 && j < commonSections.size() - 1) || (i > 0 && j < commonSections.size())) {
                                    CommonSection e1 = commonSections.get(j);
                                    String comp1 = e1.getMOMLENGTH() + e1.getMOMMATERIAL() + e1.getMOMSPECIFICATION() + e1.getMOMLEFTCHAMFER() + e1.getMOMLEFTINSIDEBORING() + e1.getMOMLEFTPOLISH() + e1.getMOMLEFTWELD() + e1.getMOMRIGHTCHAMFER() + e1.getMOMRIGHTPOLISH() + e1.getMOMRIGHTWELD() + e1.getMOMRIGHTINSIDEBORING();
                                    comp = comp + "," + comp1;
                                    no += "+" + e1.getMOMSERIALNUMBER();
                                    if (com.contains(comp))
                                        map.put(no, comp);
                                }
                            }
                        }

                    }
                }
            }
            List<CommonSection> returnData = new ArrayList<>();
            for (String no : map.keySet()) {
                CommonSection commonSection = new CommonSection();
                commonSection.setID(commonSections.get(0).getID());//拼法id
                String detailIds = String.join(",", commonSections.stream().filter(e -> no.contains(e.getMOMSERIALNUMBER())).collect(Collectors.groupingBy(e -> e.getMOMSPELLINGDETAILIDS())).keySet());
                commonSection.setMOMSPELLINGDETAILIDS(detailIds);//拼法明细ids
                commonSection.setNOS(no);//序号集
                commonSection.setMOMJOBNUMBER(commonSections.get(0).getMOMJOBNUMBER());//工号
                commonSection.setMOMPARTDRAWINGNO(commonSections.get(0).getMOMPARTDRAWINGNO());//部件图号
                commonSection.setMOMCOMPONENTDRAWINGNO(commonSections.get(0).getMOMCOMPONENTDRAWINGNO());//零件图号
                commonSection.setMOMNONUMBER(commonSections.get(0).getMOMNONUMBER());
                commonSection.setREQUIREMENT(commonSections.get(0).getREQUIREMENT().subtract(commonSections.get(0).getSCHEDULEDPRODUCTION()));
                String sql = getSelectJCBJHSqlSqlById;
                BigDecimal qty = jdbcutils.getValue(conn, sql, commonSection.getID(), commonSection.getNOS(), nos);

                commonSection.setMOMPUBLICSCHEDULEDPRODUCTION(qty == null ? new BigDecimal("0") : qty);
                if (commonSection.getREQUIREMENT().compareTo(new BigDecimal("0")) > 0)
                    commonSection.setMOMUNPUBLICSCHEDULEDPRODUCTION(commonSection.getREQUIREMENT().subtract(commonSection.getMOMPUBLICSCHEDULEDPRODUCTION()));
                else
                    commonSection.setMOMUNPUBLICSCHEDULEDPRODUCTION(new BigDecimal("0"));
                commonSection.setMOMISFULLTURN("0");
                String spelling = "";
                for (int i = 0; i < no.split("\\+").length; i++) {
                    if (StringUtils.isNotEmpty(spellings.get(no.split("\\+")[i])))
                        if (i < no.split("\\+").length - 1)
                            spelling += spellings.get(no.split("\\+")[i]) + "+";
                        else
                            spelling += spellings.get(no.split("\\+")[i]);
                }

                commonSection.setSPELLINGPREVIEW(spelling);
                returnData.add(commonSection);
                if (StringUtils.isNotEmpty(returnData)) {
                    Integer result = jdbcutils.update(conn, insertGYDBSql,
                            UUID.randomUUID().toString(),
                            commonSection.getID(),
                            commonSection.getNOS(),
                            commonSection.getMOMSPELLINGDETAILIDS(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            commonSection.getID(),
                            commonSection.getNOS());
                    if (result == 0) {
                        new RuntimeException("新增数据失败!");
                    }
                }
            }
            List<CommonSection> sections = jdbcutils.getForList(conn, CommonSection.class, getSelectJCBJHSqlSql, commonSections.get(0).getID());
            if (StringUtils.isNotEmpty(sections))
                for (int i = 0; i < sections.size(); i++) {
                    CommonSection commonSection = new CommonSection();
                    commonSection.setID(commonSections.get(0).getID());//拼法id
                    commonSection.setMOMSPELLINGDETAILIDS(sections.get(i).getMOMSPELLINGDETAILIDS());//拼法明细ids
                    commonSection.setNOS(nos.replace(sections.get(i).getNOS(), "(" + sections.get(i).getNOS() + ")"));//序号集
                    commonSection.setMOMJOBNUMBER(commonSections.get(0).getMOMJOBNUMBER());
                    commonSection.setMOMPARTDRAWINGNO(commonSections.get(0).getMOMPARTDRAWINGNO());
                    commonSection.setMOMCOMPONENTDRAWINGNO(commonSections.get(0).getMOMCOMPONENTDRAWINGNO());
                    commonSection.setMOMNONUMBER(commonSections.get(0).getMOMNONUMBER());
                    String subNos = commonSection.getNOS().substring(commonSection.getNOS().indexOf("(") + 1, commonSection.getNOS().indexOf(")"));
                    BigDecimal qty = jdbcutils.getValue(conn, getSelectJCBJHSqlById, commonSection.getID(), subNos, nos);
                    commonSection.setREQUIREMENT(qty == null ? new BigDecimal("0") : qty);
                    BigDecimal comQty = jdbcutils.getValue(conn, getSelectJCBJHSqlSqlById1, commonSection.getID(), commonSection.getNOS());
                    commonSection.setMOMPUBLICSCHEDULEDPRODUCTION(comQty == null ? new BigDecimal("0") : comQty);
                    if (commonSection.getREQUIREMENT().compareTo(new BigDecimal("0")) > 0)
                        commonSection.setMOMUNPUBLICSCHEDULEDPRODUCTION(commonSection.getREQUIREMENT().subtract(commonSection.getMOMPUBLICSCHEDULEDPRODUCTION()));
                    else
                        commonSection.setMOMUNPUBLICSCHEDULEDPRODUCTION(new BigDecimal("0"));
                    commonSection.setSPELLINGPREVIEW(String.join("+", spellings.values()));
                    commonSection.setMOMISFULLTURN("1");
                    returnData.add(commonSection);
                }

            JS.put("data", returnData);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject sectionMaterialPreparationData103(MaterialPlan materialPlan) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(getJCBJHDataSql);
            String idsStr = getStringIds(materialPlan.getIds());
            sql.append(" and jh.id in(" + idsStr + ")");
            List<MaterialPlan> plans = jdbcutils.getForList(conn, MaterialPlan.class, sql.toString());
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> map = new HashMap<>();
            List<Object> mains = new ArrayList<>();
            if (plans != null && plans.size() > 0)
                for (MaterialPlan plan : plans) {
                    List<Pipes> pipes = jdbcutils.getForList(conn, Pipes.class, getPFXDataSql, plan.getMOMSPELLINGID());
                    Map<String, Object> mainMap = new HashMap<>();
                    mainMap.put("line_id", plan.getMOMPRODUCTIONLINESID());
                    mainMap.put("line_name", plan.getMOMLINENAME());
                    mainMap.put("plan_task_id", plan.getID());
                    mainMap.put("class", plan.getMOMCLASS());
                    mainMap.put("plan_date", plan.getMOMPLANSTARTTIME());
                    mainMap.put("Part_no", plan.getMOMJOBNUMBER());
                    mainMap.put("Part_drawing_no", plan.getMOMPARTSDRAWINGNUMBER());
                    mainMap.put("DrawingNum", plan.getMOMCOMPONENTDRAWINGNO());
                    List<Object> childs = new ArrayList<>();

                    for (Pipes pipe : pipes) {
                        Map<String, Object> childMap = new HashMap<>();
                        childMap.put("material_quality", pipe.getMOMMATERIAL());
                        childMap.put("outside_diameter", Float.parseFloat(pipe.getMOMSPECIFICATION().split("×")[0].replace("φ", "")));
                        childMap.put("wall_thickness", Float.parseFloat(pipe.getMOMSPECIFICATION().split("×")[1]));
                        childMap.put("number", plan.getMOMPLANQUANTITY());
                        childMap.put("Length", pipe.getMOMLENGTH());
                        int zDJ = 0;
                        int yDJ = 0;
                        if (pipe != null) {
                            if (StringUtils.isNotEmpty(pipe.getMOMLEFTCHAMFER())) {
                                zDJ = getChamfer(pipe.getMOMLEFTCHAMFER());
                            }
                            if (StringUtils.isNotEmpty(pipe.getMOMRIGHTCHAMFER())) {
                                yDJ = getChamfer(pipe.getMOMRIGHTCHAMFER());
                            }
                        }
                        childMap.put("broove_1", zDJ);
                        childMap.put("broove_2", yDJ);
                        childMap.put("solicingfunc", plan.getSPELLING());
                        childs.add(childMap);
                    }
                    mainMap.put("pipes", childs);
                    mains.add(mainMap);
                }
            map.put("materialplan", mains);
            Integer result = getResult(map);
            if (result == 1) {
                StringBuilder sql1 = new StringBuilder(updateJCJKStatus);
                sql1.append(" and id in (" + getStringIds(materialPlan.getIds()) + ")");
                jdbcutils.update(conn, sql1.toString());
            } else {
                throw new RuntimeException("同步集控数据失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private Integer getChamfer(String chamfer) {
        Integer dJ = 0;
        if (chamfer.toUpperCase().contains("U")) {
            dJ = 1;
        } else if (chamfer.toUpperCase().contains("V")) {
            dJ = 2;
        }
        return dJ;
    }

    /**
     * 获取线边库库存
     *
     * @param saveVo
     * @return
     */
    @Override
    public JSONObject getXBKQtyData(SaveVo saveVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ComponentDataVo> list = new ArrayList<>();
            for (ExtensionData extensionData : saveVo.getExtensionDatas()) {
                for (String str : extensionData.getMOMSPELLINGDETAIL().split("\\+")) {
                    List<ComponentDataVo> data = jdbcutils.getForList(conn, ComponentDataVo.class, getXBKDataSql, extensionData.getMOMPRODUCTIONORDERID(), str);
                    if (data != null && data.size() > 0)
                        list.addAll(data);
                }
            }
            list = list.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(
                    Comparator.comparing(f -> f.getJOBNUMBER() + f.getPARTNUMBER() + f.getTUBECOILNUMBER() + f.getQUANTITY()))), ArrayList::new));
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 任务单查询接口
     *
     * @param maps
     * @return
     */
    public Integer getResult(Map<String, Object> maps) throws RuntimeException {
//        String appKey = "controlApi";
//        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new java.util.Date().getTime() / 1000L;
//        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
        String url = HttpUtil.ESB_ZS + "/"+ HttpUtil.PostMaterialPlanOrder;
        //esb
        //String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.getProductOrder?line_id=" + LineId;
        String str = HttpRequest
                .post(url)
                //.header("X-App-Key", appKey)
                //.header("X-Account", "mom")
                //.header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", HttpUtil.PostMaterialPlanOrder)
                .body(JSON.toJSONString(maps), "application/json")
                .execute().body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("100".equals(code)) {
            return 1;

        } else {
            return 0;
        }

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

    @Override
    public JSONObject userData(String username) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    "  id, " +
                    "  MOMTEAMNAME " +
                    "FROM " +
                    "  DGMOMPTDGMOMGLHQYBZGL  " +
                    "WHERE " +
                    "  MOMDATASTATE = '0' ");
            if (username != null && !username.equals("")) {
            }
            List<TeamData> list = jdbcutils.getForList(conn, TeamData.class, sql.toString());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject kitting(ExtensionKittingVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(selectKittingDataSql);
            if(ObjectUtil.isEmpty(vo))
                throw new RuntimeException("参数不能为空！");
            if(StringUtils.isNotEmpty(vo.getMomJobNumber()))
                sql.append(" and sc.MOMJOBNUMBER like '%" + vo.getMomJobNumber() + "%'");
            if(StringUtils.isNotEmpty(vo.getMomPartsDrawingNumber()))
                sql.append(" and sc.MOMPARTSDRAWINGNUMBER like '%" + vo.getMomPartsDrawingNumber() + "%'");
            sql.append("ORDER BY" +
                    " PF.ID,MX.MOMSERIALNUMBER ");
            List<ExtensionKitting> list = jdbcutils.getForList(conn, ExtensionKitting.class, sql.toString());
            Integer total = 0;
            Map<String,BigDecimal> map = new HashMap<>();
            if(list != null&& list.size() > 0) {
                total=list.size();

                list = list.stream().skip((vo.getCurrentPage() - 1) * vo.getPageSize())
                        .limit(vo.getPageSize()).collect(Collectors.toList());
                for (int i = 0; i < list.size(); i++) {
                    list.get(i).setMomQty(list.get(i).getMomRootNumber().subtract(list.get(i).getMomMachineWeldingOutput()));
                    if(!map.containsKey(list.get(i).getPId()))
                        map.put(list.get(i).getPId(),list.get(i).getMomQty());

                    //查询立库库存
                    Map<String, Object> params = new HashMap<>();
                    params.put("broove_1", 0);
                    params.put("broove_2", 0);
                    params.put("currentPage", 1);
                    params.put("material_length", list.get(i).getMomLength());
                    params.put("pageSize", 999);
                    params.put("part_drawing_no", list.get(i).getMomPartsDrawingNumber());
                    params.put("part_no", list.get(i).getMomJobNumber());
                    params.put("warehouseID", "1");
                    params.put("material_quality", list.get(i).getMomMaterial());
                    String[] specifications = list.get(i).getMomSpecification().split("[×x]");
                    params.put("outside_diameter", specifications[0].replace("φ",""));
                    params.put("wall_thickness", specifications.length > 1 ? specifications[1] : "");
                    params.put("pipe_property", "倒角");
                    JSONObject data = getData(params, inventoryQtyUrl);
                    log.info(">>>>>>>>>>>>>>>>>>>>>>查询立库库存数据结束");
                    if (data.getInteger("status") == 200) {
                        if (ObjectUtil.isNotEmpty(((JSONObject) data.get("data")).get("materialNumber")))
                            list.get(i).setMomInventoryQty(new BigDecimal((Integer) ((JSONObject) data.get("data")).get("materialNumber")));
                        else
                            list.get(i).setMomInventoryQty(new BigDecimal("0"));
                    }else {
                        throw new RuntimeException(((JSONObject) data.get("data")).get("Message").toString());
                    }
                    map.put(list.get(i).getPId(), map.get(list.get(i).getPId()).compareTo(list.get(i).getMomInventoryQty()) == -1 ?
                            map.get(list.get(i).getPId()) : list.get(i).getMomInventoryQty());
                }
                list = list.stream().map(obj -> {

                    if (map.containsKey(obj.getPId()))
                        obj.setMomWeldingQty(map.get(obj.getPId()));
                    return obj;
                }).collect(Collectors.toList());


            }
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长齐套数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getProductionOrderData(ExtensionKittingVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if(ObjectUtil.isEmpty(vo))
                throw new RuntimeException("参数不能为空！");
            StringBuilder sql = new StringBuilder(selectProductionOrderDataSql);
            if(vo.getStatus().equals("0"))
                sql.insert(0,"SELECT DISTINCT SC.MOMJOBNUMBER ");
            if(vo.getStatus().equals("1"))
                sql.insert(0,"SELECT DISTINCT SC.MOMPARTSDRAWINGNUMBER ");
            if(StringUtils.isNotEmpty(vo.getMomJobNumber()))
                sql.append(" and SC.MOMJOBNUMBER like '%" + vo.getMomJobNumber() + "%'");
            if(StringUtils.isNotEmpty(vo.getMomPartsDrawingNumber()))
                sql.append(" and SC.MOMPARTSDRAWINGNUMBER like '%" + vo.getMomPartsDrawingNumber() + "%'");

            List<ExtensionKitting> list = jdbcutils.getForList(conn, ExtensionKitting.class,sql.toString());
            Integer total=0;
            if (list != null&& list.size() > 0) {
                total = list.size();
                if (vo.getStatus().equals("0"))
                    list = list.stream().sorted(Comparator.comparing(ExtensionKitting::getMomJobNumber)).skip((vo.getCurrentPage() - 1) * vo.getPageSize())
                            .limit(vo.getPageSize()).collect(Collectors.toList());
                else if (vo.getStatus().equals("1"))
                    list = list.stream().sorted(Comparator.comparing(ExtensionKitting::getMomPartsDrawingNumber)).skip((vo.getCurrentPage() - 1) * vo.getPageSize())
                            .limit(vo.getPageSize()).collect(Collectors.toList());
            }
            JS.put("data",ObjectUtil.isEmpty(list)?new ArrayList<>():list);
            JS.put("total", ObjectUtil.isEmpty(list)?0:total);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }


    @Override
    public JSONObject inspectionReport(InspectionReportVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据开始");
            StringBuilder sql = new StringBuilder(inspectionDataSql);
            if(ObjectUtil.isNotEmpty(vo))
                if(StringUtils.isEmpty(vo.getStartTime())||StringUtils.isEmpty(vo.getEndTime()))
                    throw new RuntimeException("开始时间和结束时间不能为空！");
            if(StringUtils.isNotEmpty(vo.getProcessName())) {
                sql=new StringBuilder(sql.toString().replace("GROUP BY","AND R.NAME='"+vo.getProcessName()+"'"+" GROUP BY "));
            }
            List<InspectionReport> list = jdbcutils.getForList(conn, InspectionReport.class, sql.toString(),vo.getStartTime(),vo.getEndTime());
            if(list!=null&&list.size()>0)
                list=list.stream().map(obj->{
                    if(StringUtils.isNotEmpty(obj.getInspectionContent())&&obj.getInspectionContent().contains("跟踪处理情况")){
                        obj.setHandlingSituation(obj.getInspectionContent().split("跟踪处理情况  ")[1].split("\\n")[0]);
                    }
                    return obj;
                }).collect(Collectors.toList());
            JS.put("data",ObjectUtil.isEmpty(list)?new ArrayList<>():list);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getProcessData(InspectionReportVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据开始");
            StringBuilder sql=new StringBuilder(getProcessDataSql);
            if(StringUtils.isNotEmpty(vo.getProcessName()))
                sql.append(" AND NAME LIKE '%" + vo.getProcessName() + "%'");
            List<InspectionReport> list = jdbcutils.getForList(conn, InspectionReport.class, sql.toString());
            JS.put("data",ObjectUtil.isEmpty(list)?new ArrayList<>():list);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }


    private JSONObject getData(Map<String, Object> map,String url) throws RuntimeException {
        JSONObject JS = new JSONObject();
        long timestamp = new java.util.Date().getTime() / 1000L;
        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Accept-Language", "zh-CHS")
                .body(JSON.toJSONString(map), "application/json")
                .execute();

        JS.put("data", StringUtils.isEmpty(res.body()) ? "" : JSON.parseObject(res.body()));
        JS.put("status", res.getStatus());
        return JS;
    }

    public static final String getProcessDataSql="select DISTINCT NAME TASKNAME from DGMOMPTINSPECTTASK where FORMTEMPLATENAME LIKE '%103%'";
    public static final String inspectionDataSql="SELECT " +
            " R.ID TASKID, " +
            " R.JOBNUMBER JOBNUMBER, " +
            " R.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER, " +
            " R.NAME TASKNAME, " +
            " TO_CHAR( R.GENERATETIME, 'YYYY-MM-DD' ) TASKTIME, " +
            " R.REPORTER REPORTER, " +
            " TO_CHAR( R.REPORTTIME, 'YYYY-MM-DD' ) REPORTTIME, " +
            "CASE " +
            " R.TASKSTATUS  " +
            " WHEN '0' THEN " +
            " '待巡检'  " +
            " WHEN '1' THEN " +
            " '已巡检'  " +
            " END TASKSTATUS, " +
            "CASE " +
            " R.QUALIFIED  " +
            " WHEN '0' THEN " +
            " '合格'  " +
            " WHEN '1' THEN " +
            " '不合格'  " +
            " WHEN '2' THEN " +
            " '未检'  " +
            " END QUALIFIED, " +
            " J.QCGROUPNAME ITEMGROUPING, " +
            " LISTAGG ( J.QCITEMNAME || '  ' || J.QCRESULT, '\\n' ) within GROUP ( ORDER BY J.QCITEMNAME || J.QCRESULT ) INSPECTIONCONTENT, " +
            " '每' || " +
            "CASE " +
            " R.CYCLE  " +
            " WHEN '1' THEN " +
            " '小时'  " +
            " WHEN '2' THEN " +
            " '天'  " +
            " WHEN '3' THEN " +
            " '周'  " +
            " WHEN '4' THEN " +
            " '月'  " +
            " WHEN '5' THEN " +
            " '季度'  " +
            " WHEN '6' THEN " +
            " '年'  " +
            " END || R.FREQUENCY || '次' INSPECTIONFREQUENCY, " +
            " R.FORMTEMPLATENAME TEMPLATENAME, " +
            " nvl( 'http://10.81.132.33:5200' || RYFZ.MOMESIGNATURE, R.REPORTER ) ELECTRONICSIGNATURE, " +
            " R.HASCHECKITEMS ISINSPECTIONITEMS  " +
            "FROM " +
            " DGMOMPTINSPECTTASK R " +
            " LEFT JOIN DGMOMPTQcTypeInResult J ON J.QCRELATIONID = R.ID " +
            " LEFT JOIN DGMOMPTQCREPORTRECORD JL ON R.ID = JL.REPORTSOURCEID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXRYFZXX RYFZ ON JL.REPORTWORKERID = RYFZ.ID  " +
            "WHERE " +
            " TO_CHAR( R.GENERATETIME, 'YYYY-MM-DD' ) >= ?  " +
            " AND TO_CHAR( R.GENERATETIME, 'YYYY-MM-DD' ) <= ?  " +
            " AND R.FORMTEMPLATENAME LIKE '%103%'  " +
            "GROUP BY " +
            " R.ID, " +
            " R.JOBNUMBER, " +
            " R.PARTSDRAWINGNUMBER, " +
            " R.NAME, " +
            " R.GENERATETIME, " +
            " R.REPORTER, " +
            " R.REPORTTIME, " +
            " R.TASKSTATUS, " +
            " R.QUALIFIED, " +
            " J.QCGROUPNAME, " +
            " R.CYCLE, " +
            " R.FREQUENCY, " +
            " R.FORMTEMPLATENAME, " +
            " RYFZ.MOMESIGNATURE, " +
            " R.HASCHECKITEMS  " +
            " ORDER BY " +
            " instr( '焊接工序,弯管,坡口机加,管子下料,附件装配,管屏与集箱装配,正火丶回火丶固溶,马弗炉局部热处理,焊材库抽查,零件库抽查,计量,其它(销钉),临时附件抽查,其它', R.NAME ),\n" +
            " TASKTIME, " +
            " ITEMGROUPING";
    public static final String extensionFormUrl="http://"+ IpConfig.getRealIp()+":5200/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getExtensionType";
    public static final String inventoryQtyUrl="http://"+ IpConfig.getRealIp()+":5200/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList";
    public static final String selectProductionOrderDataSql=" FROM DGMOMPTDGMOMGLCLFSCGL SC LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PF ON PF.MOMPARTORDERPLANID=SC.ID WHERE SC.MOMWORKSHOPLD='ba78a506-8f9f-49d3-8632-e548746c7b56' AND SC.HASDELETED=0 AND  PF.MOMDATASTATE=0  "
//            "AND PF.MOMROOTNUMBER>NVL(PF.MOMMACHINEWELDINGOUTPUT,0) "
            ;
    public static final String selectKittingDataSql = "SELECT " +
            " SC.ID, " +
            " PF.ID PID, " +
            " SC.MOMJOBNUMBER, " +
            " SC.MOMPARTSDRAWINGNUMBER, " +
            " PF.MOMCOMPONENTDRAWINGNO, " +
            " PF.MOMBLANKINGLENGTH, " +
            " PF.MOMROOTNUMBER,  " +
            " NVL(PF.MOMMACHINEWELDINGOUTPUT,0) MOMMACHINEWELDINGOUTPUT, " +
            " MX.MOMMATERIAL, " +
            " MX.MOMSPECIFICATION, " +
            " CONCAT(MX.MOMLEFTCHAMFER, CONCAT(MX.MOMLENGTH, MX.MOMRIGHTCHAMFER)) PIPESECTION," +
            " MX.MOMLEFTCHAMFER,MX.MOMRIGHTCHAMFER,MX.MOMLENGTH " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL SC " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PF ON PF.MOMPARTORDERPLANID=SC.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX MX ON PF.ID=MX.PARENTID " +
            " WHERE  " +
            " SC.HASDELETED=0 " +
            " AND PF.MOMDATASTATE=0 " +
            " AND MX.MOMDATASTATE=0 " +
            " AND SC.MOMWORKSHOPLD='ba78a506-8f9f-49d3-8632-e548746c7b56' "
//            " AND PF.MOMROOTNUMBER>NVL(PF.MOMMACHINEWELDINGOUTPUT,0) "
            ;
    public static final String selectPFMXDataSql = "select MomLength,MOMMATERIAL,MOMSPECIFICATION MOMSPECIFICATIONS, MomLeftChamfer, MomRightChamfer,MOMUSENUMBER from DGMOMPTDGMOMGLLXWLGLLJPFBMX where PARENTID=? ";
    public static final String updateJCJKStatus = "update DGMOMPTDGMOMGLLJSCZXJCBJH set MomSyncStatus='1' where momdatastate='0' ";
    public static final String updateXBKMOMBY6Sql = "update  DGMOMPTDGMOMGLLJEJKGLXBK set momby6=to_char(to_number(nvl(momby6,0))+?) where id=? ";
    public static final String getXBKDataSql = "SELECT " +
            " MOMJOBNUMBER jobnumber," +
            " MOMCOMPONENTDRAWINGNO partnumber," +
            " MOMPARTDRAWINGNUMBER tubecoilnumber," +
            " momnumber quantity  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.HASDELETED='0' " +
            "WHERE " +
            "er.id=? " +
            "AND " +
            "xbk.MOMJOBNUMBER=er.JOBNUMBER " +
            "AND " +
            "xbk.MOMCOMPONENTDRAWINGNO=er.PARTSDRAWINGNUMBER " +
            "AND " +
            "xbk.MOMPARTDRAWINGNUMBER=er.COMPONENTDRAWINGNUMBER " +
            "AND  " +
            "xbk.MOMRELATEDPROCESSES='倒角' " +
            "and " +
            "xbk.momby10=? ";
    public static final String getQtySql = "SELECT " +
            " sum(MOMNUMBER)  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.HASDELETED='0' " +
            "WHERE " +
            "er.id=? " +
            "AND " +
            "xbk.MOMJOBNUMBER=er.JOBNUMBER " +
            "AND " +
            "xbk.MOMCOMPONENTDRAWINGNO=er.PARTSDRAWINGNUMBER " +
            "AND " +
            "xbk.MOMPARTDRAWINGNUMBER=er.COMPONENTDRAWINGNUMBER " +
            "AND  " +
            "xbk.MOMRELATEDPROCESSES='倒角' " +
            "and " +
            "xbk.momby10=? ";
    public static final String selectXBKQtySql = "SELECT " +
            " xbk.id," +
            " to_char(nvl(xbk.momby6,0)) momby6," +
            " xbk.momnumber qty " +
            "FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.HASDELETED='0' " +
            "WHERE " +
            "er.id=? " +
            "AND " +
            "xbk.MOMJOBNUMBER=er.JOBNUMBER " +
            "AND " +
            "xbk.MOMCOMPONENTDRAWINGNO=er.PARTSDRAWINGNUMBER " +
            "AND " +
            "xbk.MOMPARTDRAWINGNUMBER=er.COMPONENTDRAWINGNUMBER " +
            "AND  " +
            "xbk.MOMRELATEDPROCESSES='倒角' " +
            "and " +
            "xbk.momby10=? ";
    public static final String getPFXDataSql = "SELECT  " +
            "  MOMMATERIAL,  " +
            "  MOMSPECIFICATION,  " +
            "  MOMLENGTH,  " +
            "  MOMLEFTCHAMFER,  " +
            "  MOMRIGHTCHAMFER   " +
            "FROM  " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFBMX   " +
            "WHERE  " +
            "  PARENTID = ?   " +
            "  AND MOMDATASTATE = '0'" +
            "  AND MOMLENGTH>1200 ";
    public static final String getJCBJHDataSql = "SELECT DISTINCT " +
            " jh.id id, " +
            " to_char(jh.MomPlanStartTime,'YYYY-MM-DD HH24:MI:SS') MomPlanStartTime, " +
            " jh.MOMPRODUCTIONLINESID, " +
            " nt.MomLineName, " +
            " fb.MomBlankingId, " +
            " jh.MomSpellingDetail SPELLING, " +
            " jh.MomPlanQuantity, " +
            " gl.MOMJOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER, " +
            " fb.MomComponentDrawingNo, " +
            " bc.MOMCLASSESNAME MOMCLASS," +
            " jh.MOMSPELLINGID " +
            "FROM " +
            " DGMOMPTDGMOMGLLJSCZXJCBJH jh " +
            " LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT nt ON jh.MomProductionLinesId = nt.id " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB fb ON fb.id = jh.MomSpellingId " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON fb.id = mx.parentid " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON fb.MomPartOrderPlanId = gl.id " +
            " LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE bc on bc.id=jh.MomClassesId" +
            " WHERE " +
            " jh.MOMDATASTATE = '0'  ";
    public static final String getSelectJCBJHSqlSqlById = "select Sum(MomPlanQuantity) from DGMOMPTDGMOMGLLJSCZXJCBJH where  MomSpellingId=? and  MomNos like '%'||?||'%' and REPLACE(REPLACE(momnos,'('), ')')!=?";
    public static final String getSelectJCBJHSqlById = "select Sum(MomPlanQuantity) from DGMOMPTDGMOMGLLJSCZXJCBJH where  MomSpellingId=? and   MomNos =? and momnos!=?";
    public static final String getSelectJCBJHSqlSqlById1 = "select Sum(MomPlanQuantity) from DGMOMPTDGMOMGLLJSCZXJCBJH where  MomSpellingId=? and  MomNos like '%'||?||'%'";

    public static final String getSelectJCBJHSqlSql = "select DISTINCT jh.MomNos NOS,jh.MomPlanQuantity REQUIREMENT,db.MomSpllingDetailIds MOMSPELLINGDETAILIDS from DGMOMPTDGMOMGLLJSCZXJCBJH jh,DGMOMPTDGMOMGLLJJGYDB db where jh.MomSpellingId=? AND jh.MomSpellingId=db.MomSpllingId and db.MomPartNo=jh.MomNos";
    public static final String insertGYDBSql = "insert into  DGMOMPTDGMOMGLLJJGYDB(" +
            "id," +
            "MomSpllingId," +
            "MOMPARTNO," +
            "MomSpllingDetailIds," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "momdatastate) select ?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0' from dual where not exists (select * from DGMOMPTDGMOMGLLJJGYDB where  MomSpllingId =? and MOMPARTNO =? )";
    public static final String selectPFDataSqlByPLJLBId = "SELECT " +
            " pf.id,  " +
            " pf.MOMJOBNUMBER, " +
            " pf.MOMPARTDRAWINGNO, " +
            " pf.MOMCOMPONENTDRAWINGNO, " +
            " pf.MOMNONUMBER, " +
            " mx.MOMLEFTCHAMFER, " +
            " mx.MOMLEFTINSIDEBORING, " +
            " mx.MOMLEFTPOLISH, " +
            " mx.MOMLEFTWELD, " +
            " mx.MOMLENGTH, " +
            " mx.MOMRIGHTCHAMFER, " +
            " mx.MOMRIGHTINSIDEBORING, " +
            " mx.MOMRIGHTPOLISH, " +
            " mx.MOMRIGHTWELD, " +
            " mx.MOMMATERIAL, " +
            " mx.MOMSPECIFICATION," +
            " mx.MomSerialNumber," +
            " pf.MomPLJLBId " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = pf.id " +
            " WHERE " +
            " pf.MOMDATASTATE='0' " +
            " AND pf.MomPLJLBId=? ";
    public static final String selectPFDataSqlById = "SELECT " +
            " pf.id," +
            " mx.id MOMSPELLINGDETAILIDS,  " +
            " pf.MOMJOBNUMBER, " +
            " pf.MOMPARTDRAWINGNO, " +
            " pf.MOMCOMPONENTDRAWINGNO, " +
            " pf.MOMNONUMBER, " +
            " mx.MOMLEFTCHAMFER, " +
            " mx.MOMLEFTINSIDEBORING, " +
            " mx.MOMLEFTPOLISH, " +
            " mx.MOMLEFTWELD, " +
            " mx.MOMLENGTH, " +
            " mx.MOMRIGHTCHAMFER, " +
            " mx.MOMRIGHTINSIDEBORING, " +
            " mx.MOMRIGHTPOLISH, " +
            " mx.MOMRIGHTWELD, " +
            " mx.MOMMATERIAL, " +
            " mx.MOMSPECIFICATION," +
            " mx.MomSerialNumber," +
            " pf.MomPLJLBId, " +
            " pf.MomRootNumber REQUIREMENT,  " +
            " nvl(pf.MomMachineWeldingOutput,0) SCHEDULEDPRODUCTION," +
            " nvl(pf.MOMPUBLICSCHEDULEDPRODUCTION,0)  MOMPUBLICSCHEDULEDPRODUCTION " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.PARENTID = pf.id " +
            " WHERE " +
            " pf.MOMDATASTATE='0' " +
            " AND pf.id=? " +
            " order by mx.MomSerialNumber ";
    public static final String selectJCBJHSql = "select MomProductionOrderId,MomSpellingId,MomDispatchingDetailOrderId,MomPlanQuantity,MOMISFULLTURN,MOMCOMPLETEQUANTITY from DGMOMPTDGMOMGLLJSCZXJCBJH  where id=?";
    public static final String updateCheckSql = "update DGMOMPTDGMOMGLLJSCZXJCBJH set MomFlawDetectionVerification=? where id=?";
    public static final String updateDisSql = "update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=nvl(TEAMPLANFINISHQTY,0)+?,PLANSTATUS=? where id=?";
    public static final String updateDisDetail = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+?,REPORTSTATUS='1' where id=?";
    public static final String teamSql = "SELECT DISTINCT " +
            " id,     " +
            " MOMTEAMNAME " +
            " FROM " +
            " DGMOMPTDGMOMGLHQYBZGL" +
            " WHERE    " +
            " MOMDATASTATE = '0'  " +
            " AND MOMAFFFACTORY=?";
    public static final String line102Sql = "SELECT id,MomLineName from DGMOMPTDGYJYLINEMANAGEMENT where MOMLINENAME LIKE '102%焊%'";
    public static final String classSql = "select id,MOMCLASSESNAME from DGMOMPTDGYJYCLASSESMANAGE where momdatastate='0'";
    public static final String issuedSql = "update DGMOMPTDGMOMGLLJSCZXJCBJH set MomIssued='1' where id in (?)";

    public static final String queryLineNameSql = "SELECT MOMLINENAME FROM DGMOMPTDGYJYLINEMANAGEMENT WHERE ID=?";
    public static final String queryJobNumberSql = " SELECT MOMJOBNUMBER from DGMOMPTDGMOMGLLXWLGLLJPFB where ID = ? AND MOMDATASTATE = '0' " ;
    public static final String queryPartDrawNosSql = " SELECT  " +
            " pl.MOMCOMPONENTDRAWINGNO " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON pl.id = pf.MOMPLJLBID  " +
            "WHERE " +
            " pf.ID = ?  " +
            " AND pf.MOMDATASTATE = '0'  " +
            " AND pl.MOMDATASTATE = '0'";
    public static final String queryPfFormSql = "SELECT DISTINCT " +
            " LISTAGG ( to_char( t.FORM ), '+' ) WITHIN GROUP ( ORDER BY t.MOMSERIALNUMBER ) MOMFORM  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " pf.id," +
            " CASE" +
            " WHEN ( mx.MOMISSTANDARDEND = '1' AND REGEXP_LIKE ( mx.MOMORIENTATION, '上|左' ) ) THEN " +
            " concat( mx.MOMORIENTATION, mx.MOMLENGTH )  " +
            " WHEN ( mx.MOMISSTANDARDEND = '1' AND NOT REGEXP_LIKE ( mx.MOMORIENTATION, '上|左' ) ) THEN " +
            " concat( mx.MOMLENGTH, mx.MOMORIENTATION ) ELSE to_char( mx.MOMLENGTH )  " +
            " END AS FORM, " +
            " mx.MOMSERIALNUMBER, " +
            " pf.MOMBLANKINGLENGTH  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON pf.id = mx.parentid  " +
            " AND mx.MOMDATASTATE = '0'  " +
            " WHERE " +
            " pf.id = ?  " +
            " AND pf.MOMDATASTATE = '0'  " +
            " ) t  " +
            "GROUP BY " +
            " t.id, " +
            " t.MOMBLANKINGLENGTH";
    public static final String queryPljlbIdSql = "SELECT MOMPLJLBID  FROM DGMOMPTDGMOMGLLXWLGLLJPFB WHERE ID=? " ;
    public static final String insertPKSlDataSql = "INSERT INTO DGMOMPTDGMOMGLLJPKSLJLB " +
            "(ID, MOMCOMPLENGTH, MOMCREATEEDIT_CREATEDBY,  MOMCREATEEDIT_CREATEDON," +
            "  MOMDATASTATE, MOMJOBNUMBER, MOMLEFTCHAMFER, MOMLENGTH, MOMLINEID, MOMLINENAME," +
            " MOMMATERIAL, MOMPARTDRAWNOS, MOMQTY, MOMRIGHTCHAMFER, MOMSPECIFICATION, MOMSTATUS," +
            " VERSION, WORKSHOPLD, MOMEXTENDFORM,MOMPLJLBID,MOMBY1) " +
            "VALUES (?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), '0', ?, ?, ?, ?, " +
            "?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?,?)";
}
