package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.service.impl;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.entity.DateStatus;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.entity.FactoryData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.entity.ProcessDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.service.ProcessTemplateService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.vo.ProcessVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglbzgxmb.vo.SaveProcessVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.JobAndPart;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2023/10/11$
 * @see
 */
public class ProcessTemplateServiceImpl implements ProcessTemplateService {
    JDBCUtils jdbcutils = new JDBCUtils();
    @Override
    //获取部件类型信息
    public JSONObject getPartTypeData() {
        JSONObject JS = new JSONObject();
        JS.put("info","获取部件类型数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder partTypeSql = new StringBuilder("SELECT DISTINCT id,momPartType PARTTYPE FROM DGMOMPTDGFGMPARTTYPE where MOMDATASTATE='0' and momdatatype='质量'");//获取部件类型数据
            List<JobAndPart> partTypeList=jdbcutils.getForList(conn,JobAndPart.class,partTypeSql.toString());
            partTypeList=partTypeList.stream().filter(part -> part.getPARTTYPE() != null).collect(Collectors.toList());//去除部件类型为null的数据
            JS.put("data", partTypeList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //获取零件类型信息
    public JSONObject getComponentTypeData() {
        JSONObject JS = new JSONObject();
        JS.put("info","获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder componentTypeSql = new StringBuilder("SELECT DISTINCT MOMCOMPONENTTYPENAME COMPONENTTYPE FROM DGMOMPTDGYJYPARTCATEGORY where MOMDATASTATE='0'");//获取零件类型数据
            List<JobAndPart> componentTypeList=jdbcutils.getForList(conn,JobAndPart.class,componentTypeSql.toString());
            componentTypeList=componentTypeList.stream().filter(part -> part.getCOMPONENTTYPE() != null).collect(Collectors.toList());//去除零件类型为null的数据
            JS.put("data", componentTypeList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //获取工序信息
    public JSONObject getProcessDetailData(String factoryId) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder processDetailSql = new StringBuilder("SELECT " +
                    " id MOMPROCESSID, " +
                    " MOMPROCESSCODE, " +
                    " MOMPROCESSNAME, " +
                    " MOMCONTROLPOINT MOMQUALITYPOINT, " +
                    " dbms_lob.substr(MOMPROCESSCONTENT,4000,1) momNotes  " +
                    "FROM " +
                    " DGMOMPTDGYJYSTANDARDPROCESS" +
                    " where MOMAFFILIATEDFACTORY='"+factoryId+"' and MOMDATASTATE='0'");//工序模板详情
            List<ProcessDetail> processDetailList=jdbcutils.getForList(conn, ProcessDetail.class,processDetailSql.toString());
            processDetailList=processDetailList.stream().filter(part -> part.getMOMPROCESSNAME() != null).collect(Collectors.toList());
            JS.put("data", processDetailList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //获取工厂数据
    public JSONObject getFactoryData() {
        JSONObject JS = new JSONObject();
        JS.put("info","获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder factorySql = new StringBuilder("select id MOMFACTORYID,momFactoryShortName MOMFACTORYNAME from DGMOMPTGCJMSYMGCGL where MOMDATASTATE='0'");
            List<FactoryData> factoryList = jdbcutils.getForList(conn, FactoryData.class, factorySql.toString());//车间
            factoryList=factoryList.stream().filter(factory -> factory.getMOMFACTORYNAME() != null).collect(Collectors.toList());
            JS.put("data", factoryList);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //新增保存
    public JSONObject saveInsertProcessData(SaveProcessVo saveProcessVo) {
        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info","新增数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String pid = UUID.randomUUID().toString();
            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            StringBuilder processSql = new StringBuilder("INSERT into DGMOMPTDGMOMGLLJBZGXMB(" +
                    "id," +
                    "MomPartCategory," +
                    "MomComponentCategory," +
                    "MomTemplateType," +
                    "MomNotes," +
                    "MomProcessTemplateName," +
                    "MomlsAbandon," +
                    "MomDataState," +
                    "MOMCREATEEDIT_CREATEDBY," +
                    "MOMCREATEEDIT_CREATEDON," +
                    "MOMCREATEEDIT_LASTCHANGEDBY," +
                    "MOMCREATEEDIT_LASTCHANGEDON," +
                    "MOMFACTORYID " +
                    ") VALUES(?,?,?,?,?,?,?,?,?,TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF'),?)");//工序模板详情
            //新增标准工序模板主表数据
            Integer result=jdbcutils.update(conn,processSql.toString(),
                    pid,
                    saveProcessVo.getProcess().getMOMPARTCATEGORY(),
                    saveProcessVo.getProcess().getMOMCOMPONENTCATEGORY(),
                    saveProcessVo.getProcess().getMOMTEMPLATETYPE(),
                    saveProcessVo.getProcess().getMOMNOTES(),
                    saveProcessVo.getProcess().getMOMPROCESSTEMPLATENAME(),
                    "0",
                    "0",
                    curSession.getUserName(),
                    curSession.getUserName(),
                    saveProcessVo.getProcess().getMOMFACTORYID()
            );
            if (result==0){
                throw new RuntimeException("新增数据失败！");
            }
            saveProcessDetail(conn,pid,timestamp,saveProcessVo,curSession);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //编辑
    public JSONObject modifyProcessData(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            SaveProcessVo saveProcessVo=new SaveProcessVo();
            StringBuilder processSql = new StringBuilder("SELECT DISTINCT " +
                    "id," +
                    "MomPartCategory,  " +
                    "MomComponentCategory,  " +
                    "MomTemplateType,  " +
                    "MomNotes,  " +
                    "MomProcessTemplateName," +
                    "momFactoryID " +
                    "FROM DGMOMPTDGMOMGLLJBZGXMB where id=? and MOMDATASTATE='0'");
            Process process=jdbcutils.getInstance(conn, Process.class,processSql.toString(),id);
            //获取标准工序模板主表数据
            saveProcessVo.setProcess(process);
            StringBuilder processDetailSql = new StringBuilder("SELECT DISTINCT " +
                    "  mb.id," +
                    "  mb.ParentID,  " +
                    "  mb.MomProcessCode,  " +
                    "  mb.MomProcessName,  " +
                    "  mb.MomQualityPoint,  " +
                    "  mb.MomNotes,  " +
                    "  mb.MomSerialNumber," +
                    "  mb.MOMPROCESSID," +
                    "  mb.MomNeedDistributeControl," +
                    "  sb.MomProcessParameterName " +
                    " FROM DGMOMPTDGMOMGLLJBZGXMXB mb" +
                    " left join DGMOMPTDGMOMGLLJGXGYCSB sb on mb.id=sb.parentId and sb.MOMDATASTATE='0'" +
                    " where mb.parentId=? and mb.MOMDATASTATE='0'" +
                    " order by mb.momserialnumber ASC ");
            List<ProcessDetail> processDetails=jdbcutils.getForList(conn, ProcessDetail.class,processDetailSql.toString(),id);
            //获取标准工序模板明细表数据
            saveProcessVo.setProcessDetails(processDetails);
            JS.put("data", saveProcessVo);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //编辑保存
    public JSONObject saveModifyProcessData(SaveProcessVo saveProcessVo) {
        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info","获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String pid ;
            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            StringBuilder processSql = new StringBuilder("update  DGMOMPTDGMOMGLLJBZGXMB set " +
                    "MomPartCategory=?," +
                    "MomComponentCategory=?," +
                    "MomTemplateType=?," +
                    "MomNotes=?," +
                    "MOMFACTORYID=?," +
                    "MomProcessTemplateName=?," +
                    "MOMCREATEEDIT_LASTCHANGEDBY=?," +
                    "MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF') where id=?");//工序模板详情
            Integer result=jdbcutils.update(conn,processSql.toString(),
                    saveProcessVo.getProcess().getMOMPARTCATEGORY(),
                    saveProcessVo.getProcess().getMOMCOMPONENTCATEGORY(),
                    saveProcessVo.getProcess().getMOMTEMPLATETYPE(),
                    saveProcessVo.getProcess().getMOMNOTES(),
                    saveProcessVo.getProcess().getMOMFACTORYID(),
                    saveProcessVo.getProcess().getMOMPROCESSTEMPLATENAME(),
                    curSession.getUserName(),
                    saveProcessVo.getProcess().getID());
            if (result==0){
                throw new RuntimeException("新增数据失败！");
            }


            pid=saveProcessVo.getProcess().getID();
            String deleteDetailSql="update   DGMOMPTDGMOMGLLJBZGXMXB set momdatastate='1'  where parentid = ?";
            String deleteParameterSql="update   DGMOMPTDGMOMGLLJGXGYCSB set momdatastate='1' where parentId in (select id from DGMOMPTDGMOMGLLJBZGXMXB where parentid = ?)";
            Integer result2=jdbcutils.update(conn,deleteDetailSql,pid);
            Integer result5=jdbcutils.update(conn,deleteParameterSql,pid);
//            if (result2==0||result5==0){
//                throw new RuntimeException("新增数据失败！");
//            }

            saveProcessDetail(conn,pid,timestamp,saveProcessVo,curSession);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //获取首页数据
    public JSONObject getProcessListData(ProcessVo processVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据传输成功!");
        JS.put("status", 200);
        Connection conn = null;
        BigDecimal totality;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            //通过jdbc获取部件订单数据
            String bqlStatement = "SELECT DISTINCT " +
                    "mb.id," +
                    "mb.MomPartCategory," +
                    "pe.momPartType," +
                    "mb.MomTemplateType," +
                    "mb.MomNotes," +
                    "mb.MomProcessTemplateName," +
                    "mb.MOMCOMPONENTCATEGORY," +
                    "mb.MomlsAbandon," +
                    "mb.MomDataState," +
                    "gl.MOMFACTORYSHORTNAME MOMFACTORYNAME," +
                    "mb.momFactoryId," +
                    "mb.MOMCREATEEDIT_CREATEDBY," +
                    "TO_CHAR(mb.MOMCREATEEDIT_CREATEDON,'yyyy-MM-dd') MOMCREATEEDIT_CREATEDON," +
                    "mb.MOMCREATEEDIT_LASTCHANGEDBY," +
                    "TO_CHAR(mb.MOMCREATEEDIT_LASTCHANGEDON,'yyyy-MM-dd') MOMCREATEEDIT_LASTCHANGEDON," +
                    "mb.MomNeedDistributeControl  " +
                    "  FROM  " +
                    "  DGMOMPTDGMOMGLLJBZGXMB mb  " +
                    "  LEFT JOIN DGMOMPTDGMOMGLLJBZGXMXB sb ON mb.id=sb.parentId and sb.MOMDATASTATE='0'" +
                    "  left join DGMOMPTDGFGMPARTTYPE pe on pe.id=mb.MomPartCategory and pe.MOMDATASTATE='0'" +
                    "  left join DGMOMPTGCJMSYMGCGL gl on gl.id=mb.momFactoryId and gl.MOMDATASTATE='0'" +
                    "  WHERE  " +
                    "  mb.MOMDATASTATE='0'";
            if (processVo.getProcess().getMOMPARTTYPE()!=null&&!processVo.getProcess().getMOMPARTTYPE().equals("")){
                bqlStatement=bqlStatement+" and pe.momPartType like '%"+processVo.getProcess().getMOMPARTTYPE()+"%'";
            }
            if (processVo.getProcess().getMOMCOMPONENTCATEGORY()!=null&&!processVo.getProcess().getMOMCOMPONENTCATEGORY().equals("")){
                bqlStatement=bqlStatement+" and mb.MOMCOMPONENTCATEGORY like '%"+processVo.getProcess().getMOMCOMPONENTCATEGORY()+"%'";
            }
            if (processVo.getProcess().getMOMPROCESSTEMPLATENAME()!=null&&!processVo.getProcess().getMOMPROCESSTEMPLATENAME().equals("")){
                bqlStatement=bqlStatement+" and mb.MOMPROCESSTEMPLATENAME like '%"+processVo.getProcess().getMOMPROCESSTEMPLATENAME()+"%'";
            }
            String sql = "select count(*)  from (" + bqlStatement + ")";//总数
            String dataSql = "SELECT DISTINCT " +
                    "dk.id," +
                    "dk.MomPartCategory," +
                    "dk.momPartType," +
                    "dk.MomTemplateType," +
                    "dk.MomNotes," +
                    "dk.MomProcessTemplateName," +
                    "dk.MomlsAbandon," +
                    "dk.MOMFACTORYNAME," +
                    "dk.MOMCOMPONENTCATEGORY," +
                    "dk.MomDataState," +
                    "dk.momFactoryId," +
                    "dk.MOMCREATEEDIT_CREATEDBY," +
                    "dk.MOMCREATEEDIT_CREATEDON," +
                    "dk.MOMCREATEEDIT_LASTCHANGEDBY," +
                    "dk.MOMCREATEEDIT_LASTCHANGEDON, " +
                    "dk.MomNeedDistributeControl  " +
                    " FROM ( select d.*,ROWNUM r from (" + bqlStatement;
            dataSql = dataSql +
                    " ) d " +
                    "WHERE" +
                    " ROWNUM <=  " + processVo.getPageSize() * processVo.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (processVo.getPageSize() * (processVo.getCurrentPage() - 1) + 1);
            List<Process> processes=jdbcutils.getForList(conn,Process.class,dataSql);
            totality= jdbcutils.getValue(conn, sql);
            if(totality==null)
                totality=new BigDecimal("0");
            JS.put("data",processes);
            JS.put("totality",totality);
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
    //删除工序模板数据
    public JSONObject deleteProcessData(DateStatus dateStatus) {
        JSONObject JS = new JSONObject();
        JS.put("info","删除数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String ids="";
            for (int i = 0; i < dateStatus.getIds().length; i++) {
                if (i<dateStatus.getIds().length-1)
                    ids=ids+"'"+dateStatus.getIds()[i]+"',";
                else
                    ids=ids+"'"+dateStatus.getIds()[i]+"'";
            }
            StringBuilder deleteSql = new StringBuilder("update DGMOMPTDGMOMGLLJBZGXMB set MOMDATASTATE='1' where id in ("+ids+")");
            Integer result =jdbcutils.update(conn,deleteSql.toString());
            if (result==0){
                throw new RuntimeException("删除数据失败!");
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    //启用、停用
    public JSONObject ProcessDataStatus(DateStatus dateStatus) {
        JSONObject JS = new JSONObject();
        if(dateStatus.getStatus().equals(0)){
            JS.put("info","启用数据成功!");
        }else if(dateStatus.getStatus().equals(1)){
            JS.put("info","停用数据成功!");
        }
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String ids="";
            for (int i = 0; i < dateStatus.getIds().length; i++) {
                if (i<dateStatus.getIds().length-1)
                    ids=ids+"'"+dateStatus.getIds()[i]+"',";
                else
                    ids=ids+"'"+dateStatus.getIds()[i]+"'";
            }
            StringBuilder deleteSql = new StringBuilder("update DGMOMPTDGMOMGLLJBZGXMB set MomlsAbandon='"+dateStatus.getStatus()+"' where id in ("+ids+")");
            Integer result =jdbcutils.update(conn,deleteSql.toString());
            if (result==0&&dateStatus.getStatus().equals(0)){
                throw new RuntimeException("启用数据失败!");
            }else if (result==0&&dateStatus.getStatus().equals(1)){
                throw new RuntimeException("停用数据失败!");
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    //保存方法
    private void  saveProcessDetail(Connection conn,String pid,Timestamp timestamp, SaveProcessVo saveProcessVo,CafSession cafSession) throws RuntimeException{
        for (ProcessDetail processDetail:saveProcessVo.getProcessDetails()) {
            String id = UUID.randomUUID().toString();
            StringBuilder processDetailSql = new StringBuilder("INSERT into DGMOMPTDGMOMGLLJBZGXMXB(" +
                    "  id,  " +
                    "  ParentID,  " +
                    "  MomProcessCode,  " +
                    "  MomProcessName,  " +
                    "  MomQualityPoint,  " +
                    "  MomNotes,  " +
                    "  MomSerialNumber,  " +
                    "  MomDataState,  " +
                    "  MOMCREATEEDIT_CREATEDBY,  " +
                    "  MOMCREATEEDIT_CREATEDON,  " +
                    "  MOMCREATEEDIT_LASTCHANGEDBY,  " +
                    "  MOMCREATEEDIT_LASTCHANGEDON," +
                    "  MOMPROCESSID," +
                    "  MomNeedDistributeControl  " +
                    ") VALUES(?,?,?,?,?,?,?,?,?,TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF'),?,?)");//工序模板详情
            Integer result3=jdbcutils.update(conn,processDetailSql.toString(),
                    id,
                    pid,
                    processDetail.getMOMPROCESSCODE(),
                    processDetail.getMOMPROCESSNAME(),
                    processDetail.getMOMQUALITYPOINT(),
                    processDetail.getMOMNOTES(),
                    processDetail.getMOMSERIALNUMBER(),
                    "0",
                    cafSession.getUserName(),
                    cafSession.getUserName(),
                    processDetail.getMOMPROCESSID(),
                    processDetail.getMOMNEEDDISTRIBUTECONTROL());
            if(processDetail.getMOMPROCESSPARAMETERNAME()!=null) {
                StringBuilder processParameterSql = new StringBuilder("INSERT into DGMOMPTDGMOMGLLJGXGYCSB(" +
                        "  id,  " +
                        "  ParentID,  " +
                        "  MomProcessParameterName," +
                        "  MomDataState,  " +
                        "  MOMCREATEEDIT_CREATEDBY,  " +
                        "  MOMCREATEEDIT_CREATEDON,  " +
                        "  MOMCREATEEDIT_LASTCHANGEDBY,  " +
                        "  MOMCREATEEDIT_LASTCHANGEDON" +
                        ") VALUES(?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'))");//工序模板详情
                Integer result4 = jdbcutils.update(conn, processParameterSql.toString(),
                        UUID.randomUUID().toString(),
                        id,
                        processDetail.getMOMPROCESSPARAMETERNAME(),
                        "0",
                        cafSession.getUserName(),
                        cafSession.getUserName()
                );
                if (result4==0){
                    throw new RuntimeException("新增参数数据失败！");
                }
            }
            if (result3==0){
                throw new RuntimeException("新增明细数据失败！");
            }
        }
    }

}
