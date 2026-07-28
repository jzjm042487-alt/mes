package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean.MaterialTypeKitting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean.PartType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean.ProcessCard;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean.ProcessingPeriod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.service.ProcessingPeriodService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.sql.ProcessingPeriodSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.BaseUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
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

public class ProcessingPeriodServiceImpl implements ProcessingPeriodService {

    public JSONObject queryDataList(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryProcessingPeriodSql = ProcessingPeriodSql.queryProcessingPeriodSql(queryVo);
            StringBuilder queryCountSql = ProcessingPeriodSql.queryCountSql(queryVo);
            if(StringUtils.isNotEmpty(queryVo.getMompartid())){
                queryProcessingPeriodSql.append(" and j.MOMPARTID = '" + queryVo.getMompartid() + "'");
                queryCountSql.append(" and j.MOMPARTID = '" + queryVo.getMompartid() + "'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMompartname())){
                queryProcessingPeriodSql.append(" and j.MOMPARTNAME like '%" + queryVo.getMompartname() + "%'");
                queryCountSql.append(" and j.MOMPARTNAME like '%" + queryVo.getMompartname() + "%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomprocessname())){
                queryProcessingPeriodSql.append(" and j.MOMPROCESSNAME like '%" + queryVo.getMomprocessname() + "%'");
                queryCountSql.append(" and j.MOMPROCESSNAME like '%" + queryVo.getMomprocessname() + "%'");
            }
            queryProcessingPeriodSql.append("order by j.MOMPARTNAME,CAST(j.MOMSERIALNUMBER as int) ASC ");
            List<ProcessingPeriod> dataList = JDBCUtils.getForList(conn,ProcessingPeriod.class, StringUtils.getPageSqlByOracle(
                    queryProcessingPeriodSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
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

    public JSONObject queryPartTyeList() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryPartTypeSql = ProcessingPeriodSql.queryPartTypeSql();
            queryPartTypeSql.append(" and MOMWORKSHOP = 'a25ba54e-3a09-479b-aaff-d6b4181bce86' ");
            List<PartType> dataList = JDBCUtils.getForList(conn, PartType.class,queryPartTypeSql.toString());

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

    public JSONObject queryProcessList(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryProcessSql = ProcessingPeriodSql.queryProcessSql(queryVo);
            List<ProcessCard> dataList = JDBCUtils.getForList(conn,ProcessCard.class, StringUtils.getPageSqlByOracle(
                    queryProcessSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());


            StringBuilder queryCountSql = ProcessingPeriodSql.queryProcessCountSql(queryVo);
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

    public JSONObject addProcessingPeriod(List<ProcessingPeriod> periodList) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();

            List<ProcessingPeriod> insertList = new ArrayList<>();
            List<ProcessingPeriod> updateList = new ArrayList<>();
            for(ProcessingPeriod period:periodList){
                //根据是否有id判断新增还是修改
                if(StringUtils.isEmpty(period.getId())){
                    period.setId(UUID.randomUUID().toString());
                    period.setVersion(new Timestamp(new Date().getTime()));
                    period.setMomdatastate("0");
                    period.setMomlsabandon("0");
                    period.setMomcreateedit_createdby(curSession.getUserName());
                    period.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));

                    insertList.add(period);
                }else{
                    updateList.add(period);
                }
            }
            PreparedStatement ps = null;
            if(StringUtils.isNotEmpty(insertList) && insertList.size()>0){
                StringBuilder sql = ProcessingPeriodSql.addProcessingPeriodSql();
                ps = conn.prepareStatement(sql.toString());
                for(ProcessingPeriod insert:insertList){
                    ps.setObject(1,insert.getId());
                    ps.setObject(2,insert.getVersion());
                    ps.setObject(3,insert.getMomdatastate());
                    ps.setObject(4,insert.getMomlsabandon());
                    ps.setObject(5,insert.getMomcreateedit_createdby());
                    ps.setObject(6,insert.getMomcreateedit_createdon());
                    ps.setObject(7,insert.getWorkshopid());
                    ps.setObject(8,insert.getMomserialnumber());
                    ps.setObject(9,insert.getMompartid());
                    ps.setObject(10,insert.getMompartname());
                    ps.setObject(11,insert.getMomprocessname());
                    ps.setObject(12,insert.getMomproductiontime());
                    ps.setObject(13,insert.getMomstartprocessid());
                    ps.setObject(14,insert.getMomstartprocesscode());
                    ps.setObject(15,insert.getMomendprocessid());
                    ps.setObject(16,insert.getMomendprocesscode());
                    ps.setObject(17,insert.getMomkittingreminder());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            if(StringUtils.isNotEmpty(updateList) && updateList.size()>0){
                StringBuilder updateProcessingPeriodSql = ProcessingPeriodSql.updateProcessingPeriodSql();
                ps = conn.prepareStatement(updateProcessingPeriodSql.toString());
                for(ProcessingPeriod update:updateList){
                    ps.setObject(1,update.getMomserialnumber());
                    ps.setObject(2,update.getMompartid());
                    ps.setObject(3,update.getMompartname());
                    ps.setObject(4,update.getMomprocessname());
                    ps.setObject(5,update.getMomproductiontime());
                    ps.setObject(6,update.getMomstartprocessid());
                    ps.setObject(7,update.getMomstartprocesscode());
                    ps.setObject(8,update.getMomendprocessid());
                    ps.setObject(9,update.getMomendprocesscode());
                    ps.setObject(10,update.getMomkittingreminder());
                    ps.setObject(11,update.getId());
                    ps.addBatch();
                }
                ps.executeBatch();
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

    public JSONObject deleteProcessingPeriod(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //判断是否绑定物料
            StringBuilder queryKittingCountSql = ProcessingPeriodSql.queryKittingCountSql();
            queryKittingCountSql.append(" and PARENTID in (" + StringUtils.conversionDataForIn(queryVo.getIds()) + ")");
            BigDecimal count = JDBCUtils.getValue(conn, queryKittingCountSql.toString());
            if(count.compareTo(BigDecimal.ZERO) > 0 ){
                throw new RuntimeException("当前大工序已绑定物料，不能删除！");
            }

            StringBuilder sql = ProcessingPeriodSql.deleteProcessingPeriodSql();
            sql.append(" where ID in (" + StringUtils.conversionDataForIn(queryVo.getIds()) + ")");
            JDBCUtils.update(conn,sql.toString());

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

    public JSONObject addMaterialTypeKitting(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //删除后重新关联
            StringBuilder sql = ProcessingPeriodSql.deleteProcessingPeriodKittingSql();
            sql.append(" where PARENTID = '" + queryVo.getParentId() + "'");
            JDBCUtils.update(conn,sql.toString());

            List<MaterialTypeKitting> kittingList = new ArrayList<>();
            String materialTypeIds = queryVo.getMaterialTypeIds();
            if(StringUtils.isNotEmpty(materialTypeIds)){
                String[] ids = materialTypeIds.split(",");
                for(String materialTypeId:ids){
                    MaterialTypeKitting kitting = new MaterialTypeKitting();
                    kitting.setId(UUID.randomUUID().toString());
                    kitting.setParentid(queryVo.getParentId());
                    kitting.setMomMaterialTypeId(materialTypeId);
                    kitting.setMomlsabandon("0");
                    kitting.setMomdatastate("0");

                    kittingList.add(kitting);
                }

                PreparedStatement ps = null;
                StringBuilder insertSql = ProcessingPeriodSql.addProcessingPeriodKittingSql();
                ps = conn.prepareStatement(insertSql.toString());
                for(MaterialTypeKitting insert:kittingList){
                    ps.setObject(1,insert.getId());
                    ps.setObject(2,insert.getMomdatastate());
                    ps.setObject(3,insert.getMomlsabandon());
                    ps.setObject(4,insert.getParentid());
                    ps.setObject(5,insert.getMomMaterialTypeId());
                    ps.addBatch();
                }
                ps.executeBatch();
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

    public JSONObject queryMaterialTypeKitting(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = ProcessingPeriodSql.queryProcessingPeriodKittingSql();
            sql.append(" and PARENTID = '" + queryVo.getParentId() + "'");

            List<MaterialTypeKitting> kittingList = JDBCUtils.getForList(conn,MaterialTypeKitting.class,sql.toString());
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
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
