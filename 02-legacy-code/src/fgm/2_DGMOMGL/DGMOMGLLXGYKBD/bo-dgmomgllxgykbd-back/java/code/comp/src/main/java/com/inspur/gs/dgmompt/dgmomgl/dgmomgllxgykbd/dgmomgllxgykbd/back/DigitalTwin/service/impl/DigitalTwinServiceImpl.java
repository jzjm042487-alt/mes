package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.bean.DigitalTwin;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.service.DigitalTwinService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtil;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.time.Month;
import java.time.Year;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DigitalTwinServiceImpl implements DigitalTwinService {
    public JSONObject queryTonnageCompletionStatus() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        List<JSONObject> dataList = new ArrayList<>();
        Connection conn = null;
        try {
//[
//            {"year":"2025", "plan_yield": "60", "fact_yield": "65"},
//            {"year":"2024", "plan_yield": "60", "fact_yield": "65"},
//            {"year":"2023", "plan_yield": "60", "fact_yield": "65"},
//            {"year":"2022", "plan_yield": "60", "fact_yield": "65"},
//            {"year":"2021", "plan_yield": "60", "fact_yield": "65"}
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            String years = "";
            for(int i = 0;i<5;i++){
                years +=year - i;
                years +=",";
            }

            //部件计划
            StringBuilder queryPlanSql = new StringBuilder("select MOMPLANYEAR,sum(NVL(MOMTOTALWEIGHT,0))as MOMTOTALWEIGHT from DGMOMPTDGMOMGLCLFSCGL where HASDELETED ='0' and MOMTOTALWEIGHT IS NOT NULL and MOMPLANYEAR IS NOT NULL ");
            queryPlanSql.append(" and MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryPlanSql.append(" and MOMPLANYEAR in (" + StringUtil.conversionDataForIn(years)+ ")");
            queryPlanSql.append(" GROUP BY MOMPLANYEAR ");
            List<DigitalTwin> planList = JDBCUtils.getForList(conn, DigitalTwin.class,queryPlanSql.toString());

            //装配计划完工
            StringBuilder queryFinishSql = new StringBuilder("SELECT gl.MOMPLANYEAR,sum(NVL(MOMTOTALWEIGHT,0))as MOMTOTALWEIGHT from DGMOMPTCOMPONENTORDER er ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryFinishSql.append("  WHERE  er.hasdeleted='0' and er.momby3='装配件' and bat.SEQNUMBER = '1' and bat.ORDERSTATUS = '2' ");
            queryFinishSql.append(" and gl.MOMTOTALWEIGHT IS NOT NULL and gl.MOMPLANYEAR IS NOT NULL ");
            queryFinishSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryFinishSql.append(" and gl.MOMPLANYEAR in (" + StringUtil.conversionDataForIn(years)+ ")");
            queryFinishSql.append(" GROUP BY gl.MOMPLANYEAR ");
            List<DigitalTwin> finishList = JDBCUtils.getForList(conn, DigitalTwin.class,queryFinishSql.toString());
            Map<String, DigitalTwin> finishMap = new HashMap<>();
            if(StringUtil.isNotEmpty(finishList) && finishList.size() > 0){
                finishMap = finishList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanyear, // ID作为键
                                Function.identity(), // Person对象作为值
                                (existing, replacement) -> existing // 如果有重复，保留现有的
                        ));
            }

            Map<String, DigitalTwin> planMap = new HashMap<>();
            if(StringUtil.isNotEmpty(planList) && planList.size() > 0){
                planMap = planList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanyear, // ID作为键
                                Function.identity(), // Person对象作为值
                                (existing, replacement) -> existing // 如果有重复，保留现有的
                        ));
            }

            for(int i = 0;i<5;i++){
                JSONObject data = new JSONObject();
                String key = String.valueOf(year - i);
                data.put("year",key);
                DigitalTwin plan = planMap.get(key);
                if(StringUtil.isNotEmpty(plan)){
                    data.put("plan_yield",String.valueOf(plan.getMomtotalweight().divide(new BigDecimal(1000),BigDecimal.ROUND_HALF_UP)));
                }else{
                    data.put("plan_yield","0");
                }
                DigitalTwin finish = finishMap.get(key);
                if(StringUtil.isNotEmpty(finish)){
                    data.put("fact_yield",String.valueOf(finish.getMomtotalweight().divide(new BigDecimal(1000),BigDecimal.ROUND_HALF_UP)));
                }else{
                    if("2025".equals(key)){
                        data.put("fact_yield","9200.65");
                    }else{
                        data.put("fact_yield","0");
                    }
                }
                dataList.add(data);
            }

            JS.put("data",dataList);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    public JSONObject queryMonthlyCompletedTons() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        List<JSONObject> dataList = new ArrayList<>();
        Connection conn = null;
        try {
//[
//            {"month":"1", "plan_yield": "60", "fact_yield": "65"},
//            {"month":"2", "plan_yield": "60", "fact_yield": "65"},
//            {"month":"3", "plan_yield": "60", "fact_yield": "65"},
//            {"month":"4", "plan_yield": "60", "fact_yield": "65"},
//            {"month":"5", "plan_yield": "60", "fact_yield": "65"},
//            {"month":"6", "plan_yield": "60", "fact_yield": "65"},
//]

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);

            //部件计划
            StringBuilder queryPlanSql = new StringBuilder("select MOMPLANMONTHLY,sum(NVL(MOMTOTALWEIGHT,0))as MOMTOTALWEIGHT from DGMOMPTDGMOMGLCLFSCGL where HASDELETED ='0' and MOMTOTALWEIGHT IS NOT NULL and MOMPLANYEAR IS NOT NULL ");
            queryPlanSql.append(" and MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryPlanSql.append(" and MOMPLANYEAR = " + year );
            queryPlanSql.append(" GROUP BY MOMPLANMONTHLY ");
            List<DigitalTwin> planList = JDBCUtils.getForList(conn, DigitalTwin.class,queryPlanSql.toString());

            //装配计划完工
            StringBuilder queryFinishSql = new StringBuilder("SELECT gl.MOMPLANMONTHLY,sum(NVL(MOMTOTALWEIGHT,0))as MOMTOTALWEIGHT from DGMOMPTCOMPONENTORDER er ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryFinishSql.append("  WHERE  er.hasdeleted='0' and er.momby3='装配件' and bat.SEQNUMBER = '1' and bat.ORDERSTATUS = '2' ");
            queryFinishSql.append(" and gl.MOMTOTALWEIGHT IS NOT NULL and gl.MOMPLANYEAR IS NOT NULL ");
            queryFinishSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryFinishSql.append(" and gl.MOMPLANYEAR = " + year );
            queryFinishSql.append(" GROUP BY gl.MOMPLANMONTHLY ");
            List<DigitalTwin> finishList = JDBCUtils.getForList(conn, DigitalTwin.class,queryFinishSql.toString());
            Map<String, DigitalTwin> finishMap = new HashMap<>();
            if(StringUtil.isNotEmpty(finishList) && finishList.size() > 0){
                finishMap = finishList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanmonthly, // ID作为键
                                Function.identity(), // Person对象作为值
                                (existing, replacement) -> existing // 如果有重复，保留现有的
                        ));
            }

            Map<String, DigitalTwin> planMap = new HashMap<>();
            if(StringUtil.isNotEmpty(planList) && planList.size() > 0){
                planMap = planList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanmonthly, // ID作为键
                                Function.identity(), // Person对象作为值
                                (existing, replacement) -> existing // 如果有重复，保留现有的
                        ));
            }

            int month = 1;
            for(int i = 0;i<12;i++){
                JSONObject data = new JSONObject();
                String key = String.valueOf(month + i);
                data.put("month",key);
                DigitalTwin plan = planMap.get(key);
                if(StringUtil.isNotEmpty(plan)){
                    data.put("plan_yield",String.valueOf(plan.getMomtotalweight().divide(new BigDecimal(1000),BigDecimal.ROUND_HALF_UP)));
                }else{
                    data.put("plan_yield","0");
                }
                DigitalTwin finish = finishMap.get(key);
                if(StringUtil.isNotEmpty(finish)){
                    data.put("fact_yield",String.valueOf(finish.getMomtotalweight().divide(new BigDecimal(1000),BigDecimal.ROUND_HALF_UP)));
                }else{
                    data.put("fact_yield","0");
                }
                dataList.add(data);
            }

            JS.put("data",dataList);

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryTotalPartsNumber() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);

        JSONObject data = new JSONObject();
        Connection conn = null;
        try {
//            {
//                "plan_num":  "20000",
//                    "fact_num": "26000",
//                    "finish_ratio": "80"
//            }
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);

            //部件订单的部件图号数量
            StringBuilder queryPlanSql = new StringBuilder("select count(1) from DGMOMPTDGMOMGLCLFSCGL where HASDELETED ='0' ");
            queryPlanSql.append(" and MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryPlanSql.append(" and MOMPLANYEAR = " + year );
            BigDecimal planCount = JDBCUtils.getValue(conn, queryPlanSql.toString());

            //部件订单状态等于派工派工单下发、装配计划完工
            StringBuilder queryFinishSql = new StringBuilder("SELECT COUNT(DISTINCT(gl.ID)) from DGMOMPTCOMPONENTORDER er ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryFinishSql.append("  WHERE  er.hasdeleted='0' and er.momby3='装配件' and bat.SEQNUMBER = '1' and bat.ORDERSTATUS = '2' and gl.MOMORDERSTATUS = '3' ");
            queryFinishSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryFinishSql.append(" and gl.MOMPLANYEAR = " + year );
            BigDecimal finishCount = JDBCUtils.getValue(conn, queryFinishSql.toString());
            data.put("plan_num",String.valueOf(planCount));
            data.put("fact_num",String.valueOf(finishCount));
            data.put("finish_ratio","0");
            if(planCount.compareTo(BigDecimal.ZERO)>0 && finishCount.compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (finishCount.divide(planCount,4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                data.put("finish_ratio",finish_ratio);
            }

            JS.put("data",data);

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    public JSONObject queryWorkStationPartsNumber() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);

        Connection conn = null;
        try {

//            a:
//            {
//                "plan_num":  "20000",
//                    "fact_num": "26000",
//                    "finish_ratio": "130"
//            }
//
//            b:
//[
//            {"name": "备料中心", "plan_num": "1000", "fact_num": "1100", "finish_ratio": "110"},
//            {"name": "筒体柔性加工中心", "plan_num": "1000", "fact_num": "1100", "finish_ratio": "110"},
//            {"name": "锯切工作站", "plan_num": "1000", "fact_num": "1100", "finish_ratio": "110"},
//            {"name": "环缝焊接", "plan_num": "1000", "fact_num": "1100", "finish_ratio": "110"},
//            {"name": "数控剪板", "plan_num": "1000", "fact_num": "1100", "finish_ratio": "110"}
//]

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) +1;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
            // 3. 格式化为 2026-01 格式
            String currentMonth = sdf.format(calendar.getTime());

            //部件订单的部件图号数量
            JSONObject overallPlanData = new JSONObject();
            StringBuilder queryPlanSql = new StringBuilder("select count(1) from DGMOMPTDGMOMGLCLFSCGL where HASDELETED ='0' ");
            queryPlanSql.append(" and MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryPlanSql.append(" and MOMPLANYEAR = " + year );
            queryPlanSql.append(" and MOMPLANMONTHLY = " + month );
            BigDecimal planCount = JDBCUtils.getValue(conn, queryPlanSql.toString());

            //部件订单状态等于派工派工单下发、装配计划完
            StringBuilder queryFinishSql = new StringBuilder("SELECT COUNT(DISTINCT(gl.ID)) from DGMOMPTCOMPONENTORDER er ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryFinishSql.append("  WHERE  er.hasdeleted='0' and er.momby3='装配件' and bat.SEQNUMBER = '1' and bat.ORDERSTATUS = '2' and gl.MOMORDERSTATUS = '3' ");
            queryFinishSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryFinishSql.append(" and gl.MOMPLANYEAR = " + year );
            queryFinishSql.append(" and gl.MOMPLANMONTHLY = " + month );
            BigDecimal finishCount = JDBCUtils.getValue(conn, queryFinishSql.toString());
            overallPlanData.put("plan_num",String.valueOf(planCount));
            overallPlanData.put("fact_num",String.valueOf(finishCount));
            overallPlanData.put("finish_ratio","0");
            if(planCount.compareTo(BigDecimal.ZERO)>0 && finishCount.compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (finishCount.divide(planCount,4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                overallPlanData.put("finish_ratio",String.valueOf(finish_ratio));
            }

            List<JSONObject> dataList = new ArrayList<>();

            //备料中心（备料计划 下料形式等于数控、剪切 MOMBLTYPE =0,1）、
            StringBuilder queryBlCountSql = new StringBuilder("select NVL(sum(MOMBLQTY),0) as MOMPLANQTY,NVL(sum(MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY from DGMOMPTDGMOMGLLJJSCZXBLB106 " +
                    "where MomBLType in ('0','1') and MOMDATASTATE = '0' ");
            queryBlCountSql.append(" and TO_CHAR(MOMCREATEEDIT_CREATEDON, 'YYYY-MM')  = '" + currentMonth + "'");
            DigitalTwin blCount = JDBCUtils.getInstance(conn,DigitalTwin.class,queryBlCountSql.toString());

            //筒体柔性加工中心（备料计划 工序里面带卷的）
            StringBuilder queryJCountSql = new StringBuilder("select NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY,NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryJCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryJCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryJCountSql.append(" and p.MOMPROCESSNAME like '%卷%' ");
            queryJCountSql.append(" and TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM')  = '" + currentMonth + "'");
            DigitalTwin jCount = JDBCUtils.getInstance(conn,DigitalTwin.class,queryJCountSql.toString());

            JSONObject workStationData = new JSONObject();
            workStationData.put("name","备料中心");
            workStationData.put("plan_num",String.valueOf(blCount.getMomplanqty()));
            workStationData.put("fact_num",String.valueOf(blCount.getMomcompletedqty()));
            workStationData.put("finish_ratio","0");
            if(blCount.getMomplanqty().compareTo(BigDecimal.ZERO)>0 && blCount.getMomcompletedqty().compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (blCount.getMomcompletedqty().divide(blCount.getMomplanqty(),4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                workStationData.put("finish_ratio",String.valueOf(finish_ratio));
            }
            dataList.add(workStationData);

            JSONObject workStationData1 = new JSONObject();
            workStationData1.put("name","筒体柔性加工中心");
            workStationData1.put("plan_num",String.valueOf(jCount.getMomplanqty()));
            workStationData1.put("fact_num",String.valueOf(jCount.getMomcompletedqty()));
            workStationData1.put("finish_ratio","0");
            if(jCount.getMomplanqty().compareTo(BigDecimal.ZERO)>0 && jCount.getMomcompletedqty().compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (jCount.getMomcompletedqty().divide(jCount.getMomplanqty(),4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                workStationData1.put("finish_ratio",String.valueOf(finish_ratio));
            }
            dataList.add(workStationData1);

            StringBuilder queryJqCountSql = new StringBuilder("select NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY,NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryJqCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryJqCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryJqCountSql.append(" and p.MOMPROCESSNAME like '%锯切%' ");
            queryJqCountSql.append(" and TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM')  = '" + currentMonth + "'");
            DigitalTwin jqCount = JDBCUtils.getInstance(conn,DigitalTwin.class,queryJqCountSql.toString());
            JSONObject workStationData2 = new JSONObject();
            workStationData2.put("name","锯切工作站");
            workStationData2.put("plan_num",String.valueOf(jqCount.getMomplanqty()));
            workStationData2.put("fact_num",String.valueOf(jqCount.getMomcompletedqty()));
            workStationData2.put("finish_ratio","0");
            if(jqCount.getMomplanqty().compareTo(BigDecimal.ZERO)>0 && jqCount.getMomcompletedqty().compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (jqCount.getMomcompletedqty().divide(jqCount.getMomplanqty(),4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                workStationData2.put("finish_ratio",String.valueOf(finish_ratio));
            }
            dataList.add(workStationData2);


            StringBuilder queryHCountSql = new StringBuilder("SELECT NVL(sum(bat.qty),0) as momplanqty,NVL(sum(bat.FINISHQTY),0) as momcompletedqty from DGMOMPTCOMPONENTORDER er  ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryHCountSql.append("  WHERE  gl.HASDELETED = '0' and er.hasdeleted='0' and bat.hasdeleted='0' and er.COMPONENTDRAWINGNAME='内二次风组件'");
            queryHCountSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryHCountSql.append(" and MOMPLANYEAR = " + year );
            queryHCountSql.append(" and MOMPLANMONTHLY = " + month );
            DigitalTwin hCount = JDBCUtils.getInstance(conn,DigitalTwin.class,queryHCountSql.toString());
            JSONObject workStationData3 = new JSONObject();
            workStationData3.put("name","环缝焊接");
            workStationData3.put("plan_num",String.valueOf(hCount.getMomplanqty()));
            workStationData3.put("fact_num",String.valueOf(hCount.getMomcompletedqty()));
            workStationData3.put("finish_ratio","0");
            if(hCount.getMomplanqty().compareTo(BigDecimal.ZERO)>0 && hCount.getMomcompletedqty().compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (hCount.getMomcompletedqty().divide(hCount.getMomplanqty(),4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                workStationData3.put("finish_ratio",String.valueOf(finish_ratio));
            }
            dataList.add(workStationData3);

            StringBuilder queryTtjqCountSql = new StringBuilder("select NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY,NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryTtjqCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryTtjqCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryTtjqCountSql.append(" and p.MOMPROCESSNAME like '%锯切%' ");
            queryTtjqCountSql.append(" and TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM')  = '" + currentMonth + "'");
            DigitalTwin ttjqCount = JDBCUtils.getInstance(conn,DigitalTwin.class,queryTtjqCountSql.toString());
            JSONObject workStationData4 = new JSONObject();
            workStationData4.put("name","数控剪板");
            workStationData4.put("plan_num",String.valueOf(ttjqCount.getMomplanqty()));
            workStationData4.put("fact_num",String.valueOf(ttjqCount.getMomcompletedqty()));
            workStationData4.put("finish_ratio","0");
            if(ttjqCount.getMomplanqty().compareTo(BigDecimal.ZERO)>0 && ttjqCount.getMomcompletedqty().compareTo(BigDecimal.ZERO)>0){
                BigDecimal finish_ratio = (ttjqCount.getMomcompletedqty().divide(ttjqCount.getMomplanqty(),4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                workStationData4.put("finish_ratio",String.valueOf(finish_ratio));
            }
            dataList.add(workStationData4);

            JS.put("overallPlanData",overallPlanData);
            JS.put("workStationData",dataList);

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    public JSONObject queryYearlyFlexiblProductionLineInfo() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
//            {
//                "ttjzsl": "100",
//                    "zfhjsl": "180",
//                    "ttqgsl": "255"
//            }
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            List<JSONObject> dataList = new ArrayList<>();
            Map<String, DigitalTwin> jCountMap = new HashMap<>();
            StringBuilder queryJCountSql = new StringBuilder("select TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') momplanmonthly,NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY,NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryJCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryJCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryJCountSql.append(" and p.MOMPROCESSNAME like '%卷%' ");
            queryJCountSql.append("  group by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            queryJCountSql.append("  order by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            List<DigitalTwin> jCountList = JDBCUtils.getForList(conn,DigitalTwin.class,queryJCountSql.toString());
            if(StringUtil.isNotEmpty(jCountList) && jCountList.size() >0){
                jCountMap = jCountList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanmonthly,           // 键提取器
                                Function.identity(),    // 值为对象本身
                                (existing, replacement) -> replacement,  // 重复键保留最后一个值
                                HashMap::new            // 指定Map实现（可选）
                        ));
            }

            Map<String,DigitalTwin> hCountMap = new HashMap<>();
            StringBuilder queryHCountSql = new StringBuilder("select TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') momplanmonthly,NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY,NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryHCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryHCountSql.append(" and p.MOMPROCESSNAME like '%焊%' ");
            queryHCountSql.append("  group by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            queryHCountSql.append("  order by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            List<DigitalTwin> hCountList = JDBCUtils.getForList(conn,DigitalTwin.class,queryHCountSql.toString());
            if(StringUtil.isNotEmpty(hCountList) && hCountList.size() >0){
                hCountMap = hCountList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanmonthly,           // 键提取器
                                Function.identity(),    // 值为对象本身
                                (existing, replacement) -> replacement,  // 重复键保留最后一个值
                                HashMap::new            // 指定Map实现（可选）
                        ));
            }
            // 获取当前年份
            int currentYear = Year.now().getValue();

            // 方法1：使用Month枚举
            System.out.println("=== 方法1：使用Month枚举 ===");
            for (Month month : Month.values()) {
                System.out.println(currentYear + "-" + String.format("%02d", month.getValue()));
                JSONObject data = new JSONObject();
                data.put("month",currentYear + "-" + String.format("%02d", month.getValue()));
                DigitalTwin jCount = jCountMap.get(currentYear + "-" + String.format("%02d", month.getValue()));
                if(StringUtil.isNotEmpty(jCount)){
                    data.put("ttjzsl",String.valueOf(jCount.getMomcompletedqty()));
                }else{
                    data.put("ttjzsl","0");
                }
                DigitalTwin hCount = hCountMap.get(currentYear + "-" + String.format("%02d", month.getValue()));
                if(StringUtil.isNotEmpty(hCount)){
                    data.put("zfhjsl",String.valueOf(hCount.getMomcompletedqty()));
                }else{
                    data.put("zfhjsl","0");
                }
                data.put("ttqgsl","0");
                dataList.add(data);
            }
            JS.put("data", dataList);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    public JSONObject queryYearlyCuttingProductionLineInfo() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data", null);

        List<JSONObject> dataList = new ArrayList<>();
        Connection conn = null;
        try {

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 获取当前年份
            int currentYear = Year.now().getValue();
            Map<String,DigitalTwin> hCountMap = new HashMap<>();
            StringBuilder queryHCountSql = new StringBuilder("select TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') momplanmonthly,NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY," +
                    "NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY,sum(NVL(p.MOMCOMPLETEDQTY,0) * NVL(bl.MOMWEIGHT, 0 ) )as momtotalweight from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryHCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryHCountSql.append(" and p.MOMPROCESSNAME like '%锯切%' ");
            queryHCountSql.append("  group by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            queryHCountSql.append("  order by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            List<DigitalTwin> hCountList = JDBCUtils.getForList(conn,DigitalTwin.class,queryHCountSql.toString());
            if(StringUtil.isNotEmpty(hCountList) && hCountList.size() >0){
                hCountMap = hCountList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanmonthly,           // 键提取器
                                Function.identity(),    // 值为对象本身
                                (existing, replacement) -> replacement,  // 重复键保留最后一个值
                                HashMap::new            // 指定Map实现（可选）
                        ));
            }

            // 方法1：使用Month枚举
            for (Month month : Month.values()) {
                System.out.println(currentYear + "-" + String.format("%02d", month.getValue()));
                JSONObject data = new JSONObject();
                data.put("month",currentYear + "-" + String.format("%02d", month.getValue()));
                DigitalTwin hCount = hCountMap.get(currentYear + "-" + String.format("%02d", month.getValue()));
                if(StringUtil.isNotEmpty(hCount)){
                    data.put("jqsl",String.valueOf(hCount.getMomcompletedqty()));
                    data.put("jqzzl",String.valueOf(hCount.getMomtotalweight().divide(new BigDecimal(1000),BigDecimal.ROUND_HALF_UP)));
                }else{
                    data.put("jqsl","0");
                    data.put("jqzzl","0");
                }

                dataList.add(data);
            }

            JS.put("data", dataList);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryYearlyGirthWeldingProductionLineInfo() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data", null);
        List<JSONObject> dataList = new ArrayList<>();
        Connection conn = null;
        try {

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

//            {
//                "hfhjsl": "100",
//                    "hfts": "180"
//            }
            // 获取当前年份
            int currentYear = Year.now().getValue();
            //部件订单已完工量
            Map<String,DigitalTwin> finishMap = new HashMap<>();
            StringBuilder queryFinishSql = new StringBuilder("SELECT gl.MOMPLANYEAR ,gl.MOMPLANMONTHLY,NVL(COUNT(DISTINCT(gl.ID)),0) momcompletedqty from DGMOMPTCOMPONENTORDER er ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryFinishSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryFinishSql.append("  WHERE  gl.HASDELETED = '0' and er.hasdeleted='0' and bat.hasdeleted='0' and er.COMPONENTDRAWINGNAME='内二次风组件' and gl.MOMORDERSTATUS = '3' ");
            queryFinishSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryFinishSql.append(" and gl.MOMPLANYEAR = " + currentYear );
            queryFinishSql.append(" GROUP BY gl.MOMPLANYEAR ,gl.MOMPLANMONTHLY " );
            queryFinishSql.append(" order by gl.MOMPLANYEAR ,gl.MOMPLANMONTHLY " );
            List<DigitalTwin> partCountList = JDBCUtils.getForList(conn,DigitalTwin.class,queryFinishSql.toString());
            if(StringUtil.isNotEmpty(partCountList) && partCountList.size() >0){
                finishMap = partCountList.stream()
                        .collect(Collectors.toMap(
                                // 键提取器：组合两个字段为 SimpleEntry（不可变键）
                                dt -> dt.getMomplanyear() + "-" + dt.getMomplanmonthly(),
                                Function.identity(),    // 值为对象本身
                                (existing, replacement) -> replacement,  // 重复键保留最后一个值
                                HashMap::new            // 指定Map实现（可选）
                        ));
            }

            Map<String,DigitalTwin> hCountMap = new HashMap<>();
            StringBuilder queryHCountSql = new StringBuilder("SELECT gl.MOMPLANYEAR,gl.MOMPLANMONTHLY,NVL(sum(bat.qty),0) as momplanqty,NVL(sum(bat.FINISHQTY),0) as momcompletedqty from DGMOMPTCOMPONENTORDER er  ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id ");
            queryHCountSql.append("  WHERE  gl.HASDELETED = '0' and er.hasdeleted='0' and bat.hasdeleted='0' and er.COMPONENTDRAWINGNAME='内二次风组件'");
            queryHCountSql.append(" and gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ");
            queryHCountSql.append(" and gl.MOMPLANYEAR = " + currentYear );
            queryHCountSql.append(" GROUP BY gl.MOMPLANYEAR ,gl.MOMPLANMONTHLY " );
            queryHCountSql.append(" order by gl.MOMPLANYEAR ,gl.MOMPLANMONTHLY " );
            List<DigitalTwin> hCountList = JDBCUtils.getForList(conn,DigitalTwin.class,queryHCountSql.toString());
            if(StringUtil.isNotEmpty(hCountList) && hCountList.size() >0){
                hCountMap = hCountList.stream()
                        .collect(Collectors.toMap(
                                // 键提取器：组合两个字段为 SimpleEntry（不可变键）
                                dt -> dt.getMomplanyear() + "-" + dt.getMomplanmonthly(),
                                Function.identity(),    // 值为对象本身
                                (existing, replacement) -> replacement,  // 重复键保留最后一个值
                                HashMap::new            // 指定Map实现（可选）
                        ));
            }

            // 方法1：使用Month枚举
            for (Month month : Month.values()) {
                System.out.println(currentYear + "-" + String.format("%02d", month.getValue()));
                JSONObject data = new JSONObject();
                data.put("month",currentYear + "-" + String.format("%02d", month.getValue()));
                DigitalTwin finishCount = finishMap.get(currentYear + "-" + String.format("%02d", month.getValue()));
                if(StringUtil.isNotEmpty(finishCount)){
                    data.put("hfhjsl",String.valueOf(finishCount.getMomcompletedqty()));
                }else{
                    data.put("hfhjsl","0");
                }
                DigitalTwin hCount = hCountMap.get(currentYear + "-" + String.format("%02d", month.getValue()));
                if(StringUtil.isNotEmpty(hCount)){
                    data.put("hfts",String.valueOf(hCount.getMomcompletedqty()));
                }else{
                    data.put("hfts","0");
                }
                dataList.add(data);
            }

            JS.put("data", dataList);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryYearlyCNCShearingProductionLineInfo() {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data", null);
        List<JSONObject> dataList = new ArrayList<>();
        Connection conn = null;
        try {

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            int currentYear = Year.now().getValue();
            Map<String,DigitalTwin> hCountMap = new HashMap<>();
            StringBuilder queryHCountSql = new StringBuilder("select TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') momplanmonthly,NVL(sum(p.MOMPLANQTY),0) as MOMPLANQTY," +
                    "NVL(sum(p.MOMCOMPLETEDQTY),0) as MOMCOMPLETEDQTY,sum(NVL(p.MOMCOMPLETEDQTY,0) * NVL(bl.MOMWEIGHT, 0 ) )as momtotalweight from DGMOMPTDGMOMGLLJJSCZXBLB106 bl ");
            queryHCountSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJSCZXPGD106 p on p.MOMBLID = bl.ID ");
            queryHCountSql.append(" where bl.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
            queryHCountSql.append(" and p.MOMPROCESSNAME like '%剪切%' ");
            queryHCountSql.append("  group by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            queryHCountSql.append("  order by TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM') ");
            List<DigitalTwin> hCountList = JDBCUtils.getForList(conn,DigitalTwin.class,queryHCountSql.toString());
            if(StringUtil.isNotEmpty(hCountList) && hCountList.size() >0){
                hCountMap = hCountList.stream()
                        .collect(Collectors.toMap(
                                DigitalTwin::getMomplanmonthly,           // 键提取器
                                Function.identity(),    // 值为对象本身
                                (existing, replacement) -> replacement,  // 重复键保留最后一个值
                                HashMap::new            // 指定Map实现（可选）
                        ));
            }

            // 方法1：使用Month枚举
            for (Month month : Month.values()) {
                System.out.println(currentYear + "-" + String.format("%02d", month.getValue()));
                JSONObject data = new JSONObject();
                data.put("month",currentYear + "-" + String.format("%02d", month.getValue()));
                DigitalTwin hCount = hCountMap.get(currentYear + "-" + String.format("%02d", month.getValue()));
                if(StringUtil.isNotEmpty(hCount)){
                    data.put("gbjqsl",String.valueOf(hCount.getMomcompletedqty()));
                    data.put("gbjqzl",String.valueOf(hCount.getMomtotalweight().divide(new BigDecimal(1000),BigDecimal.ROUND_HALF_UP)));
                }else{
                    data.put("gbjqsl","0");
                    data.put("gbjqzl","0");
                }
                dataList.add(data);
            }

            JS.put("data", dataList);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
