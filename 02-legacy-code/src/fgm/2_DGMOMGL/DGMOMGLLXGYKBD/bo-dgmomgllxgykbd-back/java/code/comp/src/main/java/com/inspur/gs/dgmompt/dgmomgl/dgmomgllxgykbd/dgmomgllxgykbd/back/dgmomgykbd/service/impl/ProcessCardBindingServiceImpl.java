package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.entity.ProcessCardBinding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.service.ProcessCardBindingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.sql.ProcessCardBindingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.vo.QueryBindingVo;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;


public class ProcessCardBindingServiceImpl implements ProcessCardBindingService {

    private Logger logger = LoggerFactory.getLogger(ProcessCardBindingServiceImpl.class);

    public JSONObject queryComponentList(ProcessCardBinding processCardBinding) {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String farm = "";
            String ssbjid = processCardBinding.getSsbjid();

            StringBuilder querySsbjidSql = ProcessCardBindingSql.querySsbjidSql(processCardBinding.getMompartdrawingno(),ssbjid);
            ProcessCardBinding result = JDBCUtils.getInstance(conn,ProcessCardBinding.class,querySsbjidSql.toString());
            if(StringUtil.isNotEmpty(result)){
                if(StringUtils.isEmpty(ssbjid)){
                    ssbjid = JDBCUtils.getValue(conn,querySsbjidSql.toString());
                }
                farm = result.getFarm();
            }

            List<ProcessCardBinding> tubeComponentList = new ArrayList<>();
            StringBuilder queryBindingedSql = ProcessCardBindingSql.queryBindingedSql();
            tubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,queryBindingedSql.toString(),ssbjid);
            if(StringUtils.isEmpty(tubeComponentList) || tubeComponentList.size() == 0){
                if(farm.equals("103")){
                    StringBuilder queryComponentSql103 = ProcessCardBindingSql.queryComponentSql103();
                    tubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,queryComponentSql103.toString(),ssbjid);
                }else if (farm.equals("102")){
                    StringBuilder queryComponentSql102 = ProcessCardBindingSql.queryComponentSql102();
                    tubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,queryComponentSql102.toString(),ssbjid);
                }
            }

            JS.put("data",tubeComponentList);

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

    public JSONObject addProcessCardBinding(List<ProcessCardBinding> bindingList) {

        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            List<ProcessCardBinding> insertList = new ArrayList<>();
            List<ProcessCardBinding> updateList = new ArrayList<>();

            for(ProcessCardBinding binding:bindingList){
                //根据是否有id判断新增还是修改
                if(StringUtils.isEmpty(binding.getId())){
                    binding.setId(UUID.randomUUID().toString());
                    binding.setVersion(new Timestamp(new Date().getTime()));
                    binding.setMomdatastate("0");
                    binding.setMomlsabandon("0");
                    binding.setMomcreateedit_createdby(curSession.getUserName());
                    binding.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
                    binding.setWorkshopid(curSession.getSysOrgId());

                    insertList.add(binding);
                }else{

                    binding.setMomdatastate("0");
                    binding.setMomcreateedit_lastchangedby(curSession.getUserName());
                    binding.setMomcreateedit_lastchangedon(new Timestamp(new Date().getTime()));
                    updateList.add(binding);
                }
            }
            PreparedStatement ps = null;
            if(StringUtils.isNotEmpty(insertList) && insertList.size()>0){
                StringBuilder sql = ProcessCardBindingSql.saveProcessCardBindingSql();
                ps = conn.prepareStatement(sql.toString());
                for(ProcessCardBinding insert:insertList){

                    ps.setObject(1,insert.getId());
                    ps.setObject(2,insert.getVersion());
                    ps.setObject(3,insert.getSsbjid());
                    ps.setObject(4,insert.getMompartdrawingno());
                    ps.setObject(5,insert.getMomcomponentid());
                    ps.setObject(6,insert.getMomcomponentdrawingno());
                    ps.setObject(7,insert.getMomfilennmber());
                    ps.setObject(8,insert.getWorkshopid());
                    ps.setObject(9,insert.getMomdatastate());
                    ps.setObject(10,insert.getMomlsabandon());
                    ps.setObject(11,insert.getMomcreateedit_createdby());
                    ps.setObject(12,insert.getMomcreateedit_createdon());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            if(StringUtils.isNotEmpty(updateList) && updateList.size()>0){
                StringBuilder sql = ProcessCardBindingSql.updateProcessCardBindingSql();
                ps = conn.prepareStatement(sql.toString());
                for(ProcessCardBinding update:updateList){
                    ps.setObject(1,update.getMomfilennmber());
                    ps.setObject(2,update.getMomcreateedit_lastchangedby());
                    ps.setObject(3,update.getMomcreateedit_lastchangedon());
                    ps.setObject(4,update.getSsbjid());
                    ps.setObject(5,update.getMomcomponentid());
                    ps.setObject(6,update.getId());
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

    public JSONObject queryBindingSumList(QueryBindingVo queryBindingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryBindingSumList = ProcessCardBindingSql.queryBindingSumList(queryBindingVo.getMompartdrawingno());
            List<ProcessCardBinding> bindingList = JDBCUtils.getForList(conn,ProcessCardBinding.class, StringUtils.getPageSqlByOracle(
                    queryBindingSumList.toString(), queryBindingVo.getLimitlength(), queryBindingVo.getStartpage()).toString());
            for(ProcessCardBinding binding:bindingList){
                //管屏数
                StringBuilder queryGpCount = ProcessCardBindingSql.queryGpCount();
                BigDecimal gpCount = JDBCUtils.getValue(conn, queryGpCount.toString(),binding.getSsbjid());
                binding.setGpCount(gpCount);
                //已维护数
                StringBuilder queryMaintainedCount = ProcessCardBindingSql.queryMaintainedCount();
                BigDecimal maintainedCount = JDBCUtils.getValue(conn, queryMaintainedCount.toString(),binding.getSsbjid());
                binding.setMaintainedCount(maintainedCount);
            }

            StringBuilder queryBindingSumCount = ProcessCardBindingSql.queryBindingSumCount(queryBindingVo.getMompartdrawingno());
            BigDecimal count = JDBCUtils.getValue(conn, queryBindingSumCount.toString());

            JS.put("data", bindingList);
            if(StringUtils.isEmpty(bindingList) || bindingList.size() == 0){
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

    public JSONObject queryBindingList(QueryBindingVo queryBindingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryBindingList = ProcessCardBindingSql.queryBindingList();
            List<ProcessCardBinding> bindingList = JDBCUtils.getForList(conn,ProcessCardBinding.class,queryBindingList.toString(),queryBindingVo.getSsbjid());

            JS.put("data",bindingList);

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

    public JSONObject deleteProcessCardBinding(QueryBindingVo queryBindingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder deleteProcessCardBindingSql = ProcessCardBindingSql.deleteProcessCardBindingSql(queryBindingVo.getSsbjids());
            int deleteCount = JDBCUtils.update(conn,deleteProcessCardBindingSql.toString());
            if( deleteCount == 0){
                throw new RuntimeException("删除工艺卡绑定数据失败！");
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

    public JSONObject syncSsbjbb(ProcessCardBinding processCardBinding) {

        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "同步成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String farm = "";
            String ssbjid = "";

            //查询当前部件最新版本是否与已绑定工艺卡的相同
            StringBuilder querySsbjidSql = ProcessCardBindingSql.querySsbjidSql(processCardBinding.getMompartdrawingno(),null);
            ProcessCardBinding result = JDBCUtils.getInstance(conn,ProcessCardBinding.class,querySsbjidSql.toString());
            if(StringUtil.isNotEmpty(result)){
                if(StringUtils.isEmpty(ssbjid)){
                    ssbjid = JDBCUtils.getValue(conn,querySsbjidSql.toString());
                }
                farm = result.getFarm();
            }

            //最新版本管屏数据
            List<ProcessCardBinding> tubeComponentList = new ArrayList<>();
            //已绑定管屏数据
            List<ProcessCardBinding> bindTubeComponentList = new ArrayList<>();
            //最新版本与工艺卡当前绑定版本不相同，同步最新版本号
            if(StringUtils.isNotEmpty(ssbjid) && !ssbjid.equals(processCardBinding.getSsbjid())){
                if(farm.equals("103")){
                    StringBuilder queryComponentSql103 = ProcessCardBindingSql.queryComponentSql103();
                    tubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,queryComponentSql103.toString(),ssbjid);
                    bindTubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,ProcessCardBindingSql.queryBindingedSql().toString(),processCardBinding.getSsbjid());
                }else if (farm.equals("102")){
                    StringBuilder queryComponentSql102 = ProcessCardBindingSql.queryComponentSql102();
                    tubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,queryComponentSql102.toString(),ssbjid);
                    bindTubeComponentList = JDBCUtils.getForList(conn,ProcessCardBinding.class,ProcessCardBindingSql.queryBindingedSql().toString(),processCardBinding.getSsbjid());
                }
                Map<String,ProcessCardBinding> tubeComponentMap = new HashMap<>();
                //对比两组管屏数据，进行更新
                tubeComponentMap = tubeComponentList.stream().collect(Collectors.toMap(
                        obj -> obj.getMomcomponentdrawingno(),
                        obj -> obj,
                        (key1, key2) -> key1
                ));
                List<ProcessCardBinding> updateList = new ArrayList<>();
                for(ProcessCardBinding bindTubeComponent:bindTubeComponentList){
                    ProcessCardBinding tubeComponent = tubeComponentMap.get(bindTubeComponent.getMomcomponentdrawingno());
                    if(StringUtil.isNotEmpty(tubeComponent)){
                        bindTubeComponent.setSsbjid(tubeComponent.getSsbjid());
                        bindTubeComponent.setMomcomponentid(tubeComponent.getMomcomponentid());
                        bindTubeComponent.setMomcreateedit_lastchangedon(new Timestamp(new Date().getTime()));
                        bindTubeComponent.setMomcreateedit_lastchangedby(curSession.getUserName());
                        updateList.add(bindTubeComponent);

                        tubeComponentMap.remove(bindTubeComponent.getMomcomponentdrawingno());
                    }
                }

                List<ProcessCardBinding> insertList = new ArrayList<>();
                if(StringUtils.isNotEmpty(tubeComponentMap) && tubeComponentMap.size() >0 ){
                    for (String key : tubeComponentMap.keySet()) {
                        ProcessCardBinding insert = tubeComponentMap.get(key);
                        insert.setId(UUID.randomUUID().toString());
                        insert.setVersion(new Timestamp(new Date().getTime()));
                        insert.setMomdatastate("0");
                        insert.setMomlsabandon("0");
                        insert.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
                        insert.setMomcreateedit_createdby(curSession.getUserName());
                        insert.setWorkshopid(curSession.getSysOrgId());
                        insertList.add(insert);
                    }
                }

                PreparedStatement ps = null;
                if(StringUtils.isNotEmpty(insertList) && insertList.size()>0){
                    StringBuilder sql = ProcessCardBindingSql.saveProcessCardBindingSql();
                    ps = conn.prepareStatement(sql.toString());
                    for(ProcessCardBinding insert:insertList){

                        ps.setObject(1,insert.getId());
                        ps.setObject(2,insert.getVersion());
                        ps.setObject(3,insert.getSsbjid());
                        ps.setObject(4,insert.getMompartdrawingno());
                        ps.setObject(5,insert.getMomcomponentid());
                        ps.setObject(6,insert.getMomcomponentdrawingno());
                        ps.setObject(7,insert.getMomfilennmber());
                        ps.setObject(8,insert.getWorkshopid());
                        ps.setObject(9,insert.getMomdatastate());
                        ps.setObject(10,insert.getMomlsabandon());
                        ps.setObject(11,insert.getMomcreateedit_createdby());
                        ps.setObject(12,insert.getMomcreateedit_createdon());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }

                if(StringUtils.isNotEmpty(updateList) && updateList.size()>0){
                    StringBuilder sql = ProcessCardBindingSql.updateComponentidSql();
                    ps = conn.prepareStatement(sql.toString());
                    for(ProcessCardBinding update:updateList){
                        ps.setObject(1,update.getMomcomponentid());
                        ps.setObject(2,update.getSsbjid());
                        ps.setObject(3,update.getMomcreateedit_lastchangedby());
                        ps.setObject(4,update.getMomcreateedit_lastchangedon());
                        ps.setObject(5,update.getId());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }

                //更新数据SSBJID为最新的
                JDBCUtils.update(conn,ProcessCardBindingSql.updateSsbjidSql().toString()
                        ,ssbjid,curSession.getUserName(),new Timestamp(new Date().getTime()),processCardBinding.getSsbjid());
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
