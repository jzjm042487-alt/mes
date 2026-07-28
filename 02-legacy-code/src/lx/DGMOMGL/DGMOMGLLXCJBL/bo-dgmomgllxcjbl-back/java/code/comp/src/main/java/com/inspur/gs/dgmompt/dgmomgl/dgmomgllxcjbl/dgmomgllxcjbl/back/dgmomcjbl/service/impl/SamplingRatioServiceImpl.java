package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.entity.Factory;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.entity.SamplingRatio;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.entity.StandarProcess;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.service.SamplingRatioService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.sql.SamplingRatioSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.vo.QuerySamplingRatioVo;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class SamplingRatioServiceImpl implements SamplingRatioService {

    public JSONObject queryStandarProcessList() {


        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryStandarProcessSql = SamplingRatioSql.queryStandarProcessSql();
            List<StandarProcess> standarProcessList = JDBCUtils.getForList(conn,StandarProcess.class,queryStandarProcessSql.toString());

            JS.put("data",standarProcessList);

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

    public JSONObject queryFactoryList() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryFactorySql = SamplingRatioSql.queryFactorySql();
            List<Factory> userList = JDBCUtils.getForList(conn, Factory.class, queryFactorySql.toString());

            JS.put("data", userList);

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

    public JSONObject addSamplingRatio(SamplingRatio samplingRatio) {

        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //判断该工序和车间是否已经新增过
            StringBuilder querySamplingRatioSql = SamplingRatioSql.querySamplingRatioSql();
            querySamplingRatioSql.append(" and MOMPROCESSID = '" + samplingRatio.getMomprocessid() + "'");
            querySamplingRatioSql.append(" and MOMFACTORYID = '" + samplingRatio.getMomfactoryid() + "'");

            SamplingRatio result = JDBCUtils.getInstance(conn,SamplingRatio.class,querySamplingRatioSql.toString());
            if(StringUtil.isEmpty(result)){
                samplingRatio.setId(UUID.randomUUID().toString());
                samplingRatio.setMomdatastate("0");
                samplingRatio.setMomlsabandon("0");
                samplingRatio.setMomcreateedit_createdby(curSession.getUserName());
                samplingRatio.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
                samplingRatio.setVersion(new Timestamp(new Date().getTime()));
                samplingRatio.setWorkshopid(curSession.getSysOrgId());

                //新增
                StringBuilder saveSamplingRatioSql = SamplingRatioSql.saveSamplingRatioSql();
                int saveSamplingRatioCount = JDBCUtils.update(conn,saveSamplingRatioSql.toString(),samplingRatio.getId(),samplingRatio.getVersion(),samplingRatio.getMomprocessid(),
                        samplingRatio.getMomprocesscode(),samplingRatio.getMomprocessname(),samplingRatio.getMomfactoryid(),samplingRatio.getMomsamplingratio(),
                        samplingRatio.getWorkshopid(),samplingRatio.getMomdatastate(),samplingRatio.getMomlsabandon(),samplingRatio.getMomcreateedit_createdby(),
                        samplingRatio.getMomcreateedit_createdon());

                if(saveSamplingRatioCount == 0){
                    throw new RuntimeException("新增抽检比例失败！");
                }
            }else{

                samplingRatio.setId(result.getId());
                samplingRatio.setMomcreateedit_lastchangedby(curSession.getUserName());
                samplingRatio.setMomcreateedit_lastchangedon(new Timestamp(new Date().getTime()));

                //修改
                StringBuilder updateSamplingRatioSql = SamplingRatioSql.updateSamplingRatioSql();
                int updateSamplingRatioCount = JDBCUtils.update(conn,updateSamplingRatioSql.toString(),samplingRatio.getMomprocessid()
                        ,samplingRatio.getMomprocesscode(),samplingRatio.getMomprocessname(),samplingRatio.getMomfactoryid(),samplingRatio.getMomsamplingratio()
                        ,samplingRatio.getMomcreateedit_lastchangedby(),samplingRatio.getMomcreateedit_lastchangedon(),samplingRatio.getId());

                if(updateSamplingRatioCount == 0){
                    throw new RuntimeException("修改抽检比例失败！");
                }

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

    public JSONObject updateSamplingRatio(SamplingRatio samplingRatio) {

        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            samplingRatio.setMomcreateedit_lastchangedby(curSession.getUserName());
            samplingRatio.setMomcreateedit_lastchangedon(new Timestamp(new Date().getTime()));

            //判断该工序和车间是否已经新增过
            StringBuilder querySamplingRatioSql = SamplingRatioSql.querySamplingRatioSql();
            querySamplingRatioSql.append(" and MOMPROCESSID = '" + samplingRatio.getMomprocessid() + "'");
            querySamplingRatioSql.append(" and MOMFACTORYID = '" + samplingRatio.getMomfactoryid() + "'");

            SamplingRatio result = JDBCUtils.getInstance(conn,SamplingRatio.class,querySamplingRatioSql.toString());
            if(StringUtil.isNotEmpty(result)){

                if(!result.getId().equals(samplingRatio.getId())){
                    throw new RuntimeException("当前工序和车间已经维护过抽检比例！");
                }
            }

            //修改
            StringBuilder updateSamplingRatioSql = SamplingRatioSql.updateSamplingRatioSql();
            int updateSamplingRatioCount = JDBCUtils.update(conn,updateSamplingRatioSql.toString(),samplingRatio.getMomprocessid()
                    ,samplingRatio.getMomprocesscode(),samplingRatio.getMomprocessname(),samplingRatio.getMomfactoryid(),samplingRatio.getMomsamplingratio()
                    ,samplingRatio.getMomcreateedit_lastchangedby(),samplingRatio.getMomcreateedit_lastchangedon(),samplingRatio.getId());

            if(updateSamplingRatioCount == 0){
                throw new RuntimeException("修改抽检比例失败！");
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

    public JSONObject querySamplingRatioList(QuerySamplingRatioVo querySamplingRatioVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder querySamplingRatioSql = SamplingRatioSql.querySamplingRatioSql();
            String searchValue = querySamplingRatioVo.getSearchValue();
            if(StringUtils.isNotEmpty(searchValue)){
                querySamplingRatioSql.append(" and (cj.MOMPROCESSCODE like '%" + searchValue + "%'");
                querySamplingRatioSql.append(" or cj.MOMPROCESSNAME like '%" + searchValue + "%' )");
            }
            querySamplingRatioSql.append(" order by MOMPROCESSCODE ASC ");
            List<SamplingRatio> ratioList = JDBCUtils.getForList(conn,SamplingRatio.class, StringUtils.getPageSqlByOracle(
                    querySamplingRatioSql.toString(), querySamplingRatioVo.getLimitlength(), querySamplingRatioVo.getStartpage()).toString());
            StringBuilder querySamplingRatioCount = SamplingRatioSql.querySamplingRatioCount(querySamplingRatioVo.getSearchValue());
            BigDecimal count = JDBCUtils.getValue(conn, querySamplingRatioCount.toString());

            JS.put("data", ratioList);
            JS.put("count", count);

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

    public JSONObject deleteSamplingRatio(QuerySamplingRatioVo querySamplingRatioVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder deleteSamplingRatioSql = SamplingRatioSql.deleteSamplingRatioSql(querySamplingRatioVo.getIds());
            int deleteCount = JDBCUtils.update(conn,deleteSamplingRatioSql.toString());
            if( deleteCount == 0){
                throw new RuntimeException("删除抽检比例失败！");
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
}
