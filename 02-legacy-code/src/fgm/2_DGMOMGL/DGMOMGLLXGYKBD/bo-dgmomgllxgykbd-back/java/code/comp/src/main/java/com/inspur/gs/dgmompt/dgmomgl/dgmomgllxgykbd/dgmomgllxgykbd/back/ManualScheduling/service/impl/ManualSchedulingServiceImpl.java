package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.bean.ManualScheduling;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.service.ManualSchedulingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.sql.ManualSchedulingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.vo.PartPlanData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean.MaterialTypeKitting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.sql.ProcessingPeriodSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.BaseUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class ManualSchedulingServiceImpl implements ManualSchedulingService {
    public JSONObject queryComponentList(PartPlanData queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryDrawingnumberSql = new StringBuilder("select ID, PARTORDERPLANID,PARTSDRAWINGNUMBER,COMPONENTDRAWINGNUMBER,COMPONENTDRAWINGNAME from DGMOMPTCOMPONENTORDER where HASDELETED = '0' ");
            queryDrawingnumberSql.append(" and PARTORDERPLANID = '" + queryVo.getId() + "'");
            queryDrawingnumberSql.append(" order by COMPONENTDRAWINGNUMBER ");
            List<PartPlanData> dataList = JDBCUtils.getForList(conn, PartPlanData.class, queryDrawingnumberSql.toString());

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
        }
        return JS;
    }
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    public JSONObject queryDgxList(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询是否发布过
            StringBuilder queryDgxSql = new StringBuilder("select sd.ID,sd.MOMPARTORDERPLANID,sd.MOMJOBNUMBER,sd.MOMPARTDRAWINGNO,sd.MOMPARTTYPENAME,sd.MOMPROJECTPLAN,sd.MOMPROCESSID,sd.MOMSERIALNUMBER,sd.MOMPROCESSNAME,sd.MOMPRODUCTIONTIME," +
                    "to_char(sd.BEGINDATE, 'yyyy-MM-dd' ) planBeginDate,to_char(sd.ENDDATE, 'yyyy-MM-dd') planEndDate, to_char(sd.PRACTICALBEGINDATE, 'yyyy-MM-dd') practicalBeginDateStr," +
                    "to_char(sd.PRACTICALENDDATE, 'yyyy-MM-dd') practicalEndDateStr,sd.PRACTICALPRODUCTIONTIME,sd.MOMKITTINGREMINDER,sd.COMPONENTDRAWINGNUMBER,sd.COMPONENTORDERID," +
                    "p1.gxbm as startgxbm,p2.gxbm endgxbm from DGMOMPTDGMOMGLLXSDPC sd ");
            queryDgxSql.append(" LEFT JOIN DGMOMPTDGMOMGLLXJGQLB jg  on jg.ID = sd.MOMPROCESSID ");
            queryDgxSql.append(" LEFT JOIN DGMOMPTDGFGMPROCESSCARD p1 on p1.id = jg.MOMSTARTPROCESSID ");
            queryDgxSql.append(" LEFT JOIN DGMOMPTDGFGMPROCESSCARD p2 on p2.id = jg.MOMENDPROCESSID ");
            queryDgxSql.append(" where sd.MOMDATASTATE = '0' and sd.COMPONENTORDERID = ? ");
            queryDgxSql.append(" order by sd.MOMSERIALNUMBER asc ");
            List<ManualScheduling> dataList = JDBCUtils.getForList(conn, ManualScheduling.class, queryDgxSql.toString(),queryVo.getComponentOrderId());
            if(StringUtils.isEmpty(dataList) || dataList.size() ==0){
                queryDgxSql = new StringBuilder("select sc.ID as MomPartOrderPlanId,sc.MOMJOBNUMBER,sc.MOMPARTSDRAWINGNUMBER as momPartDrawingNo,cor.id as COMPONENTORDERID,cor.COMPONENTDRAWINGNUMBER," +
                        "j.MOMPARTNAME as momPartTypeName,sc.MOMPROJECTPLAN,j.MOMPARTNAME, j.ID as momProcessId,j.MOMSERIALNUMBER,j.MOMPROCESSNAME,j.MOMKITTINGREMINDER,j.MomProductionTime," +
                        "p1.gxbm as startgxbm,p2.gxbm endgxbm from DGMOMPTDGMOMGLLXJGQLB j  ");
                queryDgxSql.append(" LEFT JOIN DGMOMPTCOMPONENTORDER cor on cor.COMPONENTDRAWINGNAME = j.MOMPARTNAME ");
                queryDgxSql.append(" LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc on sc.ID = cor.PARTORDERPLANID ");
                queryDgxSql.append(" LEFT JOIN DGMOMPTDGFGMPROCESSCARD p1 on p1.id = j.MOMSTARTPROCESSID ");
                queryDgxSql.append(" LEFT JOIN DGMOMPTDGFGMPROCESSCARD p2 on p2.id = j.MOMENDPROCESSID ");
                queryDgxSql.append(" where j.MOMDATASTATE = '0' and cor.id = ? ");
                queryDgxSql.append(" order by j.MOMSERIALNUMBER desc ");
                dataList = JDBCUtils.getForList(conn, ManualScheduling.class, queryDgxSql.toString(),queryVo.getComponentOrderId());
            }
            //查询实际生产周期和开始结束时间
            if(StringUtil.isNotEmpty(dataList) && dataList.size() > 0){
                Date momProjectPlan = sdf.parse(dataList.get(0).getMomProjectPlan());
                for(ManualScheduling scheduling:dataList){
                    if(StringUtil.isEmpty(scheduling.getMomProductionTime())){
                        scheduling.setMomProductionTime(BigDecimal.ZERO);
                    }
                    //根据项目计划以及理论周期计算利润开始结束时间
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(momProjectPlan);
                    calendar.add(Calendar.DAY_OF_MONTH, -scheduling.getMomProductionTime().intValue());

//                    scheduling.setBeginDate(calendar.getTime());
//                    scheduling.setEndDate(momProjectPlan);
                    scheduling.setPlanBeginDate(sdf.format(calendar.getTime()));
                    scheduling.setPlanEndDate(sdf.format(momProjectPlan));
                    momProjectPlan = calendar.getTime();

                    String gxbm = scheduling.getStartgxbm() + "," + scheduling.getEndgxbm();
                    //根据派工单表查询实际生产周期和开始结束时间
                    //对应派工单状态
                    StringBuilder queryOrderSql = new StringBuilder(" select min(dor.PRODUCTIONSTATUS) PRODUCTIONSTATUS,to_char(min(bb.MomEndTime), 'yyyy-MM-dd') practicalBeginDateStr ,to_char(max(bb.MomEndTime), 'yyyy-MM-dd') practicalEndDateStr FROM DGMOMPTDISPATCHORDER dor " +
                            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER cbo on cbo.id = dor.BATCHCOMPONENTORDERID " +
                            " LEFT JOIN DGMOMPTCOMPONENTORDER cor on cor.id = cbo.COMPONENTORDERID " +
                            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bb on bb.MOMDISPATCHORDER = dor.id");
                    queryOrderSql.append(" where dor.HASDELETED = '0' and cor.id = '" + scheduling.getComponentorderId() + "'");
                    queryOrderSql.append(" and dor.PROCESSNO in (" + StringUtil.conversionDataForIn(gxbm) + ")");
                    ManualScheduling order = JDBCUtils.getInstance(conn,ManualScheduling.class,queryOrderSql.toString());
                    if(StringUtil.isNotEmpty(order)){
                        scheduling.setPracticalBeginDateStr(order.getPracticalBeginDateStr());
                        if(("2").equals(order.getProductionStatus()) || ("3").equals(order.getProductionStatus())){
                            scheduling.setPracticalEndDateStr(order.getPracticalEndDateStr());
                            //计算实际生产周期
                            Date practicalBeginDate = sdf.parse(order.getPracticalBeginDateStr());
                            Calendar cal1 = Calendar.getInstance();
                            cal1.setTime(practicalBeginDate);

                            Date practicalEndDate = sdf.parse(order.getPracticalEndDateStr());
                            Calendar cal2 = Calendar.getInstance();
                            cal2.setTime(practicalEndDate);

                            long millisDiff = Math.abs(cal2.getTimeInMillis() - cal1.getTimeInMillis());
                            long daysDiff = millisDiff / (1000 * 60 * 60 * 24);
                            scheduling.setPracticalProductionTime(new BigDecimal(daysDiff));
                        }
                    }
                }

                dataList.sort(Comparator.comparing(ManualScheduling::getMomSerialNumber));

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
        }
        return JS;
    }

    public JSONObject addManualScheduling(List<ManualScheduling> dataList) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            if(StringUtils.isEmpty(dataList) || dataList.size() ==0){
                throw new RuntimeException("数据为空！");
            }
            PreparedStatement ps = null;
            ps = conn.prepareStatement(ManualSchedulingSql.insertManualSchedulingSql);
            for(ManualScheduling scheduling:dataList){
                if(StringUtils.isNotEmpty(scheduling.getPlanBeginDate())){
                    scheduling.setBeginDate(new Timestamp(sdf.parse(scheduling.getPlanBeginDate()).getTime()));
                }
                if(StringUtils.isNotEmpty(scheduling.getPlanEndDate())){
                    scheduling.setEndDate(new Timestamp(sdf.parse(scheduling.getPlanEndDate()).getTime()));
                }
                if(StringUtils.isNotEmpty(scheduling.getPracticalBeginDateStr())){
                    scheduling.setPracticalBeginDate(new Timestamp(sdf.parse(scheduling.getPracticalBeginDateStr()).getTime()));
                }
                if(StringUtils.isNotEmpty(scheduling.getPracticalEndDateStr())){
                    scheduling.setPracticalEndDate(new Timestamp(sdf.parse(scheduling.getPracticalEndDateStr()).getTime()));
                }

                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, new Timestamp(new Date().getTime()));
                ps.setObject(3, "0");
                ps.setObject(4, "0");
                ps.setObject(5, new Timestamp(new Date().getTime()));
                ps.setObject(6, curSession.getUserName());
                ps.setObject(7, workShop.getMOMWORKSHOPLD());
                ps.setObject(8, scheduling.getMomPartOrderPlanId());
                ps.setObject(9, scheduling.getMomJobNumber());
                ps.setObject(10, scheduling.getMomPartDrawingNo());
                ps.setObject(11, scheduling.getMomPartTypeName());
                ps.setObject(12, scheduling.getMomProjectPlan());
                ps.setObject(13, scheduling.getMomProcessId());
                ps.setObject(14, scheduling.getMomSerialNumber());
                ps.setObject(15, scheduling.getMomProcessName());
                ps.setObject(16, scheduling.getMomProductionTime());
                ps.setObject(17, scheduling.getBeginDate());
                ps.setObject(18, scheduling.getEndDate());
                ps.setObject(10, scheduling.getPracticalBeginDate());
                ps.setObject(20, scheduling.getPracticalEndDate());
                ps.setObject(21, scheduling.getPracticalProductionTime());
                ps.setObject(22, scheduling.getMomKittingReminder());
                ps.setObject(23, scheduling.getComponentDrawingNumber());
                ps.setObject(24, scheduling.getComponentorderId());

                ps.addBatch();
            }
            ps.executeBatch();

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
        }
        return JS;
    }

    public JSONObject queryKittingInfo(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = ProcessingPeriodSql.queryProcessingPeriodKittingSql();
            sql.append(" and PARENTID = '" + queryVo.getMomProcessId() + "'");

            List<MaterialTypeKitting> kittingList = JDBCUtils.getForList(conn,MaterialTypeKitting.class,sql.toString());

            //对比库存数量返回齐套状态
            for(MaterialTypeKitting kitting:kittingList){
                kitting.setKittingStatus("0");
            }

            JS.put("data", kittingList);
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
        }
        return JS;

    }
}
