package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.sql.ManHourSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.vo.AllocationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.vo.QueryManHourVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.BaseUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class ManHourServiceImpl implements ManHourService{

    private Logger logger = LoggerFactory.getLogger(ManHourServiceImpl.class);

    public JSONObject queryDgxList() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryManHourSql = ManHourSql.queryManHourSql();

            List<MajorProcess> dataList = JDBCUtils.getForList(conn, MajorProcess.class, queryManHourSql.toString());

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

    public JSONObject queryManHourList(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryManhourSql = ManHourSql.queryManhourSql();
            StringBuilder queryCountSql = ManHourSql.queryCountSql();
            if(StringUtils.isNotEmpty(queryVo.getMomteamid())){
                queryManhourSql.append(" and MOMTEAMID = '" +queryVo.getMomteamid() + "'");
                queryCountSql.append(" and MOMTEAMID = '" +queryVo.getMomteamid() + "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomallocateprocessid())){
                queryManhourSql.append(" and MOMALLOCATEPROCESSID = '" +queryVo.getMomallocateprocessid() + "'");
                queryCountSql.append(" and MOMALLOCATEPROCESSID = '" +queryVo.getMomallocateprocessid() + "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomallocationmonth())){
                queryManhourSql.append(" and MOMALLOCATIONMONTH =  '" + queryVo.getMomallocationmonth()+ "'");
                queryCountSql.append(" and MOMALLOCATIONMONTH = '" +queryVo.getMomallocateprocessid() + "'");
            }
            List<ManHour> dataList = JDBCUtils.getForList(conn, ManHour.class, StringUtils.getPageSqlByOracle(
                    queryManhourSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

            JS.put("data", dataList);
            if(StringUtils.isEmpty(dataList) || dataList.size() == 0){
                JS.put("count", new BigDecimal(0));
            }else{
                JS.put("count", count);
            }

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

    public JSONObject queryManHourDetailList(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryManHourDetailSql = ManHourSql.queryManHourDetailSql();
            queryManHourDetailSql.append(" and PARENTID = '" + queryVo.getId()+ "'");

            List<ManHourDetail> dataList = JDBCUtils.getForList(conn, ManHourDetail.class, queryManHourDetailSql.toString());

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

    public JSONObject queryManHourStaffList(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryManHourStaffSql = ManHourSql.queryManHourStaffSql();
            queryManHourStaffSql.append(" and PARENTID = '" + queryVo.getId()+ "'");

            List<ManHourStaff> dataList = JDBCUtils.getForList(conn, ManHourStaff.class, queryManHourStaffSql.toString());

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

    public JSONObject queryTeamByProcessid(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryTeamByProcessIdSql = ManHourSql.queryTeamByProcessIdSql();
            queryTeamByProcessIdSql.append(" and g.PARENTID = '" + queryVo.getProcessid() + "'");

            List<Team> dataList = JDBCUtils.getForList(conn, Team.class, queryTeamByProcessIdSql.toString());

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

    public JSONObject queryPartPlanList(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = ManHourSql.queryPartPlanSql();
            StringBuilder queryCountSql = ManHourSql.queryPartPlanCountSql();
            if(StringUtils.isNotEmpty(queryVo.getMomjobnumber())){
                sql.append(" and MOMJOBNUMBER like '%"+queryVo.getMomjobnumber()+"%'");
                queryCountSql.append(" and MOMJOBNUMBER like '%"+queryVo.getMomjobnumber()+"%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMompartdrawingno())){
                sql.append(" and MOMPARTSDRAWINGNUMBER like '%"+queryVo.getMompartdrawingno()+"%'");
                queryCountSql.append(" and MOMPARTSDRAWINGNUMBER like '%"+queryVo.getMompartdrawingno()+"%'");
            }
            sql.append(" and MOMWORKSHOPLD = '14720016-072c-4752-8a16-d37d1ad866af' ");
            queryCountSql.append(" and MOMWORKSHOPLD = '14720016-072c-4752-8a16-d37d1ad866af' ");
            sql.append(" ORDER BY MOMPROJECTPLAN ASC ");
            List<ManHourDetail> planList = JDBCUtils.getForList(conn,ManHourDetail.class, StringUtils.getPageSqlByOracle(
                    sql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());
            //查询可分配数和已分配数
            for(ManHourDetail plan:planList){

                //总数量
                StringBuilder queryAllocationNumberSql = ManHourSql.queryAllocationNumberSql();
                BigDecimal momtotalallocation = JDBCUtils.getValue(conn,queryAllocationNumberSql.toString(),plan.getMompartorderplanid());
                if(StringUtil.isEmpty(momtotalallocation)){
                    momtotalallocation = BigDecimal.ZERO;
                }
                //查询已分配数
                StringBuilder queryAllocatedNumberSql = ManHourSql.queryAllocatedNumberSql();
                BigDecimal momallocatednumber = JDBCUtils.getValue(conn,queryAllocatedNumberSql.toString(),plan.getMompartorderplanid());
                if(StringUtil.isEmpty(momallocatednumber)){
                    momallocatednumber = BigDecimal.ZERO;
                }
                plan.setMomallocatednumber(momallocatednumber);
                plan.setMomunallocatednumber(momtotalallocation.subtract(momallocatednumber));
                plan.setMomtotalallocationnumber(momtotalallocation);
            }


            JS.put("data", planList);
            if(StringUtils.isEmpty(planList) || planList.size() == 0){
                JS.put("count", new BigDecimal(0));
            }else{
                JS.put("count", count);
            }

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

    public JSONObject queryTeamUserList(QueryManHourVo queryVo) {

        JSONObject JS = new JSONObject();
        JS.put("info", "数据查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryUserSql = new StringBuilder("select u.ID,u.NAME_CHS,b.MOMTEAMNAME,au.PARENTID as momteamid from DGMOMPTABOUTUSERS au LEFT JOIN GSPUSER u on u.ID = au.MOMEMPLOYEEID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b on b.id = au.parentid " +
                    " where au.MOMDATASTATE = '0' and au.PARENTID in (" + StringUtils.conversionDataForIn(queryVo.getMomteamid())+ ")");
            List<GspUser> userList = JDBCUtils.getForList(conn, GspUser.class, queryUserSql.toString());

            JS.put("data", userList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {

            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject addManHour(ManHour manHour) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据新增成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());
            String id = UUID.randomUUID().toString();
            JDBCUtils.update(conn, ManHourSql.addManhourSql().toString(),id,new Timestamp(new Date().getTime()),"0","0",curSession.getUserId(),new Timestamp(new Date().getTime()),workShop.getMOMWORKSHOPLD(),
                    curSession.getUserName(),curSession.getUserId(),
                    manHour.getMomtotalallocation(),manHour.getMomteamname(),manHour.getMomteamid(),manHour.getMomtotalallocatedmanhour(),
                    manHour.getMomallocateprocess(),manHour.getMomallocateprocessid(),manHour.getMomallocationmonth());

            List<ManHourDetail> detailList = manHour.getDetailList();
            if(StringUtils.isNotEmpty(detailList) && detailList.size() > 0){
                PreparedStatement ps = null;
                ps = conn.prepareStatement(ManHourSql.addManhourDetailSql().toString());
                for(ManHourDetail detail:detailList){
                    ps.setObject(1, UUID.randomUUID().toString());
                    ps.setObject(2, id);
                    ps.setObject(3, "0");
                    ps.setObject(4, "0");
                    ps.setObject(5, curSession.getUserId());
                    ps.setObject(6, new Timestamp(new Date().getTime()));
                    ps.setObject(7, workShop.getMOMWORKSHOPLD());
                    ps.setObject(8, detail.getMompartorderplanid());
                    ps.setObject(9, detail.getMomjobnumber());
                    ps.setObject(10, detail.getMompartdrawingno());
                    ps.setObject(11, detail.getMomallocationnumber());
                    ps.setObject(12, detail.getMomallocatednumber());
                    ps.setObject(13, detail.getMomunallocatednumber());
                    ps.setObject(14, detail.getMomallocationmanhour());

                    ps.addBatch();
                }
                ps.executeBatch();

                List<ManHourStaff> staffList = manHour.getStaffList();
                ps = conn.prepareStatement(ManHourSql.addManhourStaffSql().toString());
                for(ManHourStaff staff:staffList){
                    ps.setObject(1, UUID.randomUUID().toString());
                    ps.setObject(2, id);
                    ps.setObject(3, "0");
                    ps.setObject(4, "0");
                    ps.setObject(5, curSession.getUserId());
                    ps.setObject(6, new Timestamp(new Date().getTime()));
                    ps.setObject(7, workShop.getMOMWORKSHOPLD());
                    ps.setObject(8, staff.getMomuserid());
                    ps.setObject(9, staff.getMomusername());
                    ps.setObject(10, staff.getMomallocatedmanhour());
                    ps.setObject(11, staff.getMomproportion());
                    ps.setObject(12, staff.getMomteamid());
                    ps.setObject(13, staff.getMomteamname());

                    ps.addBatch();
                }
                ps.executeBatch();
            }

            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {

            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryAllocatioManHour(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            BigDecimal momtotalallocatedmanhour = BigDecimal.ZERO;
            List<AllocationVo> allocationList = queryVo.getAllocationList();
            for(AllocationVo allocation:allocationList){
                //当前部件分配工时
                BigDecimal partAllocatedmanhour = BigDecimal.ZERO;
                List<MajorProcessDetail> detailList = JDBCUtils.getForList(conn,MajorProcessDetail.class,ManHourSql.queryProcessSql().toString(),
                        queryVo.getProcessid(),allocation.getSsbjid());
                //计算工时
                if(StringUtils.isNotEmpty(detailList) && detailList.size() > 0){
                    //单件工时 * 比例 * 数量
                    //单件工时转分钟
                    for(MajorProcessDetail detail:detailList){

                        BigDecimal allocatedmanhour = getAllocatedmanhour(queryVo,allocation,detail,conn);
                        partAllocatedmanhour = partAllocatedmanhour.add(allocatedmanhour);
                        momtotalallocatedmanhour = momtotalallocatedmanhour.add(allocatedmanhour);
                    }
                }
                allocation.setAllocatedmanhour(partAllocatedmanhour);
            }
            queryVo.setMomtotalallocatedmanhour(momtotalallocatedmanhour);
            JS.put("data", queryVo);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {

            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private BigDecimal getAllocatedmanhour(QueryManHourVo queryVo, AllocationVo allocation,MajorProcessDetail detail,Connection conn) {
        BigDecimal  allocatedmanhour = BigDecimal.ZERO;
        BigDecimal djgs = new BigDecimal(convertTimeToMinute(detail.getDjgs()));
        BigDecimal hjgs = new BigDecimal(convertTimeToMinute(detail.getHjgs()));
        BigDecimal distributionratio = detail.getDistributionratio();
        if(detail.getGxbm().equals("S924011201")){
            switch (queryVo.getProcessesname().replace("-装焊","")) {
                case "装点":
                    distributionratio = new BigDecimal(0.25);
                    djgs = hjgs.divide(allocation.getMomtotalallocationnumber(),2, RoundingMode.HALF_UP);
                    break;
                case "正面焊":
                    distributionratio = new BigDecimal(0.125);
                    djgs = hjgs.divide(allocation.getMomtotalallocationnumber(),2, RoundingMode.HALF_UP);
                    break;
                case "反面焊":
                    distributionratio = new BigDecimal(0.125);
                    djgs = hjgs.divide(allocation.getMomtotalallocationnumber(),2, RoundingMode.HALF_UP);
                    break;
                default:
                    distributionratio = detail.getDistributionratio();
            }

        }
        if(detail.getGxbm().equals("S924010301")){
            distributionratio = new BigDecimal(1);

            //查询工序编码为S132301210的工作量
            MajorProcessDetail process = JDBCUtils.getInstance(conn,MajorProcessDetail.class,ManHourSql.querySpecialProcessSql().toString(),
                    allocation.getSsbjid());
            if(StringUtil.isEmpty(process)){
                throw new RuntimeException("未找到工序编码为S132301210的管子工艺卡!");
            }
            if(StringUtil.isEmpty(process.getGzl())){
                throw new RuntimeException("工序编码为S132301210的工作量值为空!");
            }
            switch (queryVo.getProcessesname().replace("-装焊","")) {
                case "装点" :
                    djgs = ((new BigDecimal(process.getGzl()).divide(new BigDecimal(8)).multiply(new BigDecimal(3)))).divide(allocation.getMomtotalallocationnumber(),2, RoundingMode.HALF_UP);
                    break;
                case "正面焊":
                    djgs = ((new BigDecimal(process.getGzl()).divide(new BigDecimal(8)).multiply(new BigDecimal(3)))).divide(allocation.getMomtotalallocationnumber(),2, RoundingMode.HALF_UP);
                    break;
                case "反面焊":
                    djgs = ((new BigDecimal(process.getGzl()).divide(new BigDecimal(8)).multiply(new BigDecimal(3)))).divide(allocation.getMomtotalallocationnumber(),2, RoundingMode.HALF_UP);
                    break;
                default:
                    distributionratio = detail.getDistributionratio();
            }
        }
        allocatedmanhour = djgs.multiply(distributionratio).multiply(allocation.getMomallocationnumber());
        return allocatedmanhour;
    }

    public Integer convertTimeToMinute(String time){

        if(StringUtil.isEmpty(time) || !time.contains(":")){
            return 0;
        }
        Integer min = 0;

        String [] split = time.split(":");
        if(Integer.valueOf(split[0])>0){

            min =   min + Integer.valueOf(split[0]) * 60 ;
        }

        if(Integer.valueOf(split[1])>0){
            String minute = split[1];
            if(minute.length() > 2){
                minute = minute.substring(0,minute.length() - 1);
            }
            min =  min + Integer.valueOf(minute)  ;
        }
        return min;
    }

    public JSONObject deleteManHour(QueryManHourVo param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder deleteManhourSql = ManHourSql.deleteManhourSql();
            deleteManhourSql.append(" where ID in (" + StringUtils.conversionDataForIn(param.getIds())+ ")");
            JDBCUtils.update(conn, deleteManhourSql.toString());

            StringBuilder deleteManhourDetailSql = ManHourSql.deleteManhourDetailSql();
            deleteManhourDetailSql.append(" where PARENTID in (" + StringUtils.conversionDataForIn(param.getIds())+ ")");
            JDBCUtils.update(conn, deleteManhourDetailSql.toString());

            StringBuilder deleteManhourStaffSql = ManHourSql.deleteManhourStaffSql();
            deleteManhourStaffSql.append(" where PARENTID in (" + StringUtils.conversionDataForIn(param.getIds())+ ")");
            JDBCUtils.update(conn, deleteManhourStaffSql.toString());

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

    public JSONObject querStaffList(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryStaffDataSql = ManHourSql.queryStaffDataGroupSql();

            if(StringUtils.isNotEmpty(queryVo.getProcessid())){
                queryStaffDataSql.append(" and g.MOMALLOCATEPROCESSID =  '" + queryVo.getProcessid()+ "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomallocationmonth())){
                queryStaffDataSql.append(" and g.MOMALLOCATIONMONTH =  '" + queryVo.getMomallocationmonth()+ "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomteamid())){
                queryStaffDataSql.append(" and r.MOMTEAMID =  '" + queryVo.getMomteamid()+ "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomuserid())){
                queryStaffDataSql.append(" and r.MOMUSERID =  '" + queryVo.getMomuserid()+ "'");
            }
            queryStaffDataSql.append(" group by r.MOMTEAMID,r.MOMTEAMNAME,r.MOMUSERID,r.MOMUSERNAME,r.MOMPROPORTION, g.MOMALLOCATEPROCESSID,g.MOMALLOCATEPROCESS,g.MOMALLOCATIONMONTH ");
            List<ManHourStaff> dataList = JDBCUtils.getForList(conn, ManHourStaff.class, StringUtils.getPageSqlByOracle(
                    queryStaffDataSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());

            StringBuilder queryCountSql = new StringBuilder("SELECT COUNT(*) FROM (");
            queryCountSql.append(queryStaffDataSql);
            queryCountSql.append(")");
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

            if(StringUtils.isEmpty(dataList) || dataList.size() == 0){
                JS.put("count", new BigDecimal(0));
            }else{
                JS.put("count", count);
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

    public JSONObject querStaffDetailList(QueryManHourVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

//            StringBuilder queryManHourDetailSql = ManHourSql.queryManHourDetailSql();
//            queryManHourDetailSql.append(" and PARENTID = '" + queryVo.getId()+ "'");
            StringBuilder queryManHourDetailSql = ManHourSql.queryDetailSql();
            if(StringUtils.isNotEmpty(queryVo.getProcessid())){
                queryManHourDetailSql.append(" and g.MOMALLOCATEPROCESSID =  '" + queryVo.getProcessid()+ "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomallocationmonth())){
                queryManHourDetailSql.append(" and g.MOMALLOCATIONMONTH =  '" + queryVo.getMomallocationmonth()+ "'");

            }
            if(StringUtils.isNotEmpty(queryVo.getMomteamid())){
                queryManHourDetailSql.append(" and r.MOMTEAMID =  '" + queryVo.getMomteamid()+ "'");

            }
            if(StringUtils.isNotEmpty(queryVo.getMomuserid())){
                queryManHourDetailSql.append(" and r.MOMUSERID =  '" + queryVo.getMomuserid()+ "'");
            }

            List<ManHourDetail> dataList = JDBCUtils.getForList(conn, ManHourDetail.class, queryManHourDetailSql.toString());
            for(ManHourDetail detail:dataList){

                detail.setMomallocationmanhour(detail.getMomallocationmanhour().multiply(detail.getMomproportion()));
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
}
