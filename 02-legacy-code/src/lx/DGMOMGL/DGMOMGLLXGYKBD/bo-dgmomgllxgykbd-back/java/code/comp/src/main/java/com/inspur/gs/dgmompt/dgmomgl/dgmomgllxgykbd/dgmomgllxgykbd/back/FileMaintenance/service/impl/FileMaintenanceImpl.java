package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.FileMaintenance;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.PartPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.UserData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.service.FileMaintenanceService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.sql.FileMaintenanceSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.vo.QueryFileVo;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;


public class FileMaintenanceImpl implements FileMaintenanceService {

    public JSONObject queryDataList(QueryFileVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryFileMaintenanceSql = FileMaintenanceSql.queryFileMaintenanceSql();
            queryFileMaintenanceSql.append(" AND MOMPARTORDERPLANID = '" + queryVo.getMompartorderplanid()+ "'");
            queryFileMaintenanceSql.append(" order by MOMSERIALNUMBER ASC ");
            StringBuilder queryCountSql = FileMaintenanceSql.queryCountSql();
            queryCountSql.append(" AND MOMPARTORDERPLANID = '" + queryVo.getMompartorderplanid()+ "'");
            List<FileMaintenance> dataList = JDBCUtils.getForList(conn,FileMaintenance.class, StringUtils.getPageSqlByOracle(
                    queryFileMaintenanceSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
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

    public JSONObject queryPartPlanList(QueryFileVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = getWokShopIdBySysId(conn,curSession.getSysOrgId());

            StringBuilder sql = FileMaintenanceSql.queryPartPlanSql();
            StringBuilder queryCountSql = FileMaintenanceSql.queryPartPlanCountSql();
            if(StringUtils.isNotEmpty(queryVo.getMomjobnumber())){
                sql.append(" and MOMJOBNUMBER like '%"+queryVo.getMomjobnumber()+"%'");
                queryCountSql.append(" and MOMJOBNUMBER like '%"+queryVo.getMomjobnumber()+"%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMompartsdrawingnumber())){
                sql.append(" and MOMPARTSDRAWINGNUMBER like '%"+queryVo.getMompartsdrawingnumber()+"%'");
                queryCountSql.append(" and MOMPARTSDRAWINGNUMBER like '%"+queryVo.getMompartsdrawingnumber()+"%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomprojectplan())){
                sql.append(" and TO_CHAR(TO_DATE(MOMPROJECTPLAN, 'YYYY-MM-DD'), 'YYYY-MM') = '"+queryVo.getMomprojectplan()+"'");
                queryCountSql.append(" and TO_CHAR(TO_DATE(MOMPROJECTPLAN, 'YYYY-MM-DD'), 'YYYY-MM') = '"+queryVo.getMomprojectplan()+"'");
            }

            sql.append(" and MOMWORKSHOPLD = '" + workShop.getMOMWORKSHOPLD() + "'");
            queryCountSql.append(" and MOMWORKSHOPLD = '" + workShop.getMOMWORKSHOPLD() + "'");

            sql.append(" ORDER BY MOMPROJECTPLAN ASC ");
            List<PartPlan> planList = JDBCUtils.getForList(conn,PartPlan.class, StringUtils.getPageSqlByOracle(
                    sql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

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

    public JSONObject addFile(PartPlan partPlan) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            List<FileMaintenance> fileList = partPlan.getFileList();

            List<FileMaintenance> insertList = new ArrayList<>();
            List<FileMaintenance> updateList = new ArrayList<>();
            for(FileMaintenance file:fileList){
                //根据是否有id判断新增还是修改
                if(StringUtils.isEmpty(file.getId())){
                    file.setId(UUID.randomUUID().toString());
                    file.setMompartorderplanid(partPlan.getId());

                    insertList.add(file);
                }else{
                    updateList.add(file);
                }
            }

            PreparedStatement ps = null;
            if(StringUtils.isNotEmpty(insertList) && insertList.size()>0){
                StringBuilder sql = FileMaintenanceSql.addFileMaintenanceSql();
                ps = conn.prepareStatement(sql.toString());
                for(FileMaintenance insert:insertList){
                    ps.setObject(1,insert.getId());
                    ps.setObject(2,new Timestamp(new Date().getTime()));
                    ps.setObject(3,"0");
                    ps.setObject(4,"0");
                    ps.setObject(5,curSession.getUserName());
                    ps.setObject(6,new Timestamp(new Date().getTime()));
                    ps.setObject(7,workShop.getMOMWORKSHOPLD());
                    ps.setObject(8,insert.getMomserialnumber());
                    ps.setObject(9,insert.getMompartorderplanid());
                    ps.setObject(10,insert.getMomfileid());
                    ps.setObject(11,insert.getMomfilename());
                    ps.setObject(12,insert.getMomfiletype());
                    ps.setObject(13,curSession.getUserName());
                    ps.setObject(14,new Timestamp(new Date().getTime()));
                    ps.addBatch();
                }
                ps.executeBatch();
            }
            if(StringUtils.isNotEmpty(updateList) && updateList.size()>0){
                StringBuilder updateSql = FileMaintenanceSql.updateFileMaintenanceSql();
                ps = conn.prepareStatement(updateSql.toString());
                for(FileMaintenance update:updateList){
                    ps.setObject(1,update.getMomserialnumber());
                    ps.setObject(2,update.getMompartorderplanid());
                    ps.setObject(3,update.getMomfileid());
                    ps.setObject(4,update.getMomfilename());
                    ps.setObject(5,update.getMomfiletype());

                    ps.setObject(6,update.getId());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            updateDocumentCount(partPlan.getId(),conn);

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

    private void updateDocumentCount(String partPlanId,Connection conn) throws Exception {
        //更新部件计划维护文件数
        //根据部件计划id查询文件数量
        StringBuilder queryCountSql = FileMaintenanceSql.queryCountSql();
        queryCountSql.append(" and MOMPARTORDERPLANID = '" + partPlanId + "'");
        BigDecimal documentCount = JDBCUtils.getValue(conn, queryCountSql.toString());

        StringBuilder updateDocumentCountSql = FileMaintenanceSql.updateDocumentCountSql();
        JDBCUtils.update(conn,updateDocumentCountSql.toString(),documentCount,partPlanId);
    }

    public JSONObject deleteFile(QueryFileVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder deleteDocumentCountSql = FileMaintenanceSql.deleteDocumentCountSql();
            deleteDocumentCountSql.append(" where ID in (" + StringUtils.conversionDataForIn(queryVo.getIds())+ ")");
            JDBCUtils.update(conn,deleteDocumentCountSql.toString());

            updateDocumentCount(queryVo.getMompartorderplanid(),conn);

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

    public WorkShop getWokShopIdBySysId(Connection conn, String sysId) throws Exception {

        WorkShop workShop = JDBCUtils.getInstance(conn, WorkShop.class, new UserData().getWokShopIdBySysIdSql(), sysId);
        if(StringUtil.isEmpty(workShop)){
            throw new RuntimeException("根据用户关联的组织未找到车间信息！");
        }

        return workShop;
    }
}
