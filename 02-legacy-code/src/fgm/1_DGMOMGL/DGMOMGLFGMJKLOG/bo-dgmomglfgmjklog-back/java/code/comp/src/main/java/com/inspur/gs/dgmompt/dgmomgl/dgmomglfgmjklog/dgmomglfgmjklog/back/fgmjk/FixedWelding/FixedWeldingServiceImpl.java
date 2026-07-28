package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class FixedWeldingServiceImpl implements FixedWeldingService{


    /**
     * 查询工号
     * @param dgMomDispatchorder
     * @return
     */
    public AjaxResult queryJobNumber(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //支持搜索
            StringBuilder sql = FixedWeldingSql.queryJobNumber(dgMomDispatchorder);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    public AjaxResult queryPartNumber(DgMomDispatchorder dgMomDispatchorder) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //支持搜索
            StringBuilder sql = FixedWeldingSql.queryPartNumber(dgMomDispatchorder);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult queryComponentNumber(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomDispatchorder> forList = new ArrayList<>();
            //如果SSBJID为空，视为没有零件
            if(dgMomDispatchorder.getSSBJID() != null && !dgMomDispatchorder.getSSBJID().equals("")){
                //支持搜索
                StringBuilder sql = FixedWeldingSql.queryComponentNumber(dgMomDispatchorder);
                forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            }
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult queryWeldingProcedure(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = FixedWeldingSql.queryWeldingProcedure(dgMomDispatchorder);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult saveWeldingTask(List<DgMomDispatchorder> dgMomDispatchorderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(dgMomDispatchorderList != null && dgMomDispatchorderList.size() > 0){
                for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList) {
                    //参数校验;
                    weldingParameterCheck(dgMomDispatchorder);
                    dgMomDispatchorder.setHASDELETED("0");
                    dgMomDispatchorder.setCOMPONENTTYPE("8");   //固定焊订单
                    dgMomDispatchorder.setID(UUID.randomUUID().toString());
                    dgMomDispatchorder.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                    dgMomDispatchorder.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                    StringBuilder insertDgMomDispatchorderSql =  FixedWeldingSql.insertDgMomDispatchorderSql(dgMomDispatchorder);
                    int update = JDBCUtils.update(conn, insertDgMomDispatchorderSql.toString(),
                            dgMomDispatchorder.getID(),dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER(),dgMomDispatchorder.getCOMPONENTGID(),
                            dgMomDispatchorder.getHASDELETED(),dgMomDispatchorder.getJOBNUMBER(),dgMomDispatchorder.getMOMCREATEEDIT_CREATEDBY(),
                            dgMomDispatchorder.getMOMCREATEEDIT_CREATEDON(),dgMomDispatchorder.getMOMWORKSHOPLD(),dgMomDispatchorder.getPARTORDERPLANID(),
                            dgMomDispatchorder.getPARTSDRAWINGNAME(),dgMomDispatchorder.getPARTSDRAWINGNUMBER(),dgMomDispatchorder.getPROCESSNAME(),
                            dgMomDispatchorder.getPROJECTNAME(),dgMomDispatchorder.getQTY(),dgMomDispatchorder.getROUTINGDETAILID(),
                            dgMomDispatchorder.getREMARK(),dgMomDispatchorder.getCOMPONENTTYPE(),dgMomDispatchorder.getMRL(),
                            dgMomDispatchorder.getWALLTHICK(),dgMomDispatchorder.getDIAMETER());
                    if (update == 0) {
                        throwException("保存焊接任务SQL异常!", -1);
                    }
                }
            }else{
                throwException("请求参数为空!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    public AjaxResult editSaveWeldingTask(List<DgMomDispatchorder> dgMomDispatchorderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(dgMomDispatchorderList != null && dgMomDispatchorderList.size() > 0){
                for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList) {
                    //参数校验;
                    weldingParameterCheck1(dgMomDispatchorder);
                    //校验数据状态；(已驳回和待审批的单子才可以进行修改)
                    String checkstatus = dgMomDispatchorder.getCHECKSTATUS();
                    if(checkstatus.equals("0") || checkstatus.equals("2")){
                        StringBuilder editDgMomDispatchorderSql =  FixedWeldingSql.editDgMomDispatchorderSql();
                        int update = JDBCUtils.update(conn, editDgMomDispatchorderSql.toString(),
                                dgMomDispatchorder.getQTY(),dgMomDispatchorder.getROUTINGDETAILID(),
                                dgMomDispatchorder.getREMARK(),dgMomDispatchorder.getMRL(),
                                dgMomDispatchorder.getWALLTHICK(),dgMomDispatchorder.getDIAMETER(),
                                dgMomDispatchorder.getPROCESSNAME(),dgMomDispatchorder.getID());
                        if (update == 0) {
                            throwException("更新焊接任务SQL异常!", -1);
                        }
                    }else{
                        throwException("已驳回和待审批的任务单才可以进行修改!", -1);
                    }
                }
            }else{
                throwException("请求参数为空!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    private void weldingParameterCheck(DgMomDispatchorder dgMomDispatchorder) throws BaseException {

        if(StringUtils.isNull(dgMomDispatchorder.getPARTORDERPLANID())){
            throwException("部件ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())){
            throwException("零件图号不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getMRL())){
            throwException("材质不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getWALLTHICK())){
            throwException("壁厚不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getDIAMETER())){
            throwException("直径不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getQTY())){
            throwException("焊后数量不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())){
            throwException("工号不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPROJECTNAME())){
            throwException("项目名称不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())){
            throwException("部件图号不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNAME())){
            throwException("部件名称不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getROUTINGDETAILID())){
            throwException("关键工序ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPROCESSNAME())){
            throwException("关键工序名称不能为空!", -1);
        }



    }


    private void weldingParameterCheck1(DgMomDispatchorder dgMomDispatchorder) throws BaseException {
        if(StringUtils.isNull(dgMomDispatchorder.getID())){
            throwException("焊接任务ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPARTORDERPLANID())){
            throwException("部件ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())){
            throwException("零件图号不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getMRL())){
            throwException("材质不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getWALLTHICK())){
            throwException("壁厚不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getDIAMETER())){
            throwException("直径不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getQTY())){
            throwException("焊后数量不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())){
            throwException("工号不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPROJECTNAME())){
            throwException("项目名称不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())){
            throwException("部件图号不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNAME())){
            throwException("部件名称不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getROUTINGDETAILID())){
            throwException("关键工序ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPROCESSNAME())){
            throwException("关键工序名称不能为空!", -1);
        }



    }
    /**
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }

    public AjaxResult findWeldingTaskList(DgMomDispatchorder dgMomDispatchorder,Integer limitLength,Integer startPage) {


        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = FixedWeldingSql.findWeldingTaskList(dgMomDispatchorder);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if(forList != null && forList.size() > 0){
                //查询个数；
                List<DgMomDispatchorder> forList1 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功",forList,totality);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult checkWeldingTask(List<DgMomDispatchorder> dgMomDispatchorderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(dgMomDispatchorderList == null || dgMomDispatchorderList.size() == 0){
                throwException("请求参数不能为空!", -1);
            }
            //参数校验
            for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList) {
                checkWeldingParameter(dgMomDispatchorder);
                //执行修改操作；
                StringBuilder sql = FixedWeldingSql.updateDgMomDispatchorder();
                if(dgMomDispatchorder.getCHECKSTATUS().equals("true")){
                    dgMomDispatchorder.setCHECKSTATUS("2");
                }else{
                    dgMomDispatchorder.setCHECKSTATUS("5");
                }
                int update = JDBCUtils.update(conn, sql.toString(), dgMomDispatchorder.getCHECKSTATUS(), dgMomDispatchorder.getREASON(), dgMomDispatchorder.getID());
                if (update == 0) {
                    throwException("审核焊接任务SQL异常!", -1);
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    private void checkWeldingParameter(DgMomDispatchorder dgMomDispatchorder) throws BaseException {
        if(StringUtils.isNull(dgMomDispatchorder.getID())){
            throwException("固定焊任务ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getCHECKSTATUS())){
            throwException("审核状态不能为空!", -1);
        }
        if(dgMomDispatchorder.getCHECKSTATUS().equals("2")){
            //驳回；
            //驳回原因必填
            if(StringUtils.isNull(dgMomDispatchorder.getREASON())){
                throwException("驳回原因必填!", -1);
            }
        }
    }


    public AjaxResult findWeldingWorkStep(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询焊接工步;
            String rwId = dgMomDispatchorder.getID();
            StringBuilder sql = FixedWeldingSql.findWeldingWorkStep(dgMomDispatchorder.getROUTINGDETAILID());
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            if(forList!=null && forList.size() > 0){
                for (DgMomDispatchorder momDispatchorder : forList) {
                    BigDecimal finishednum =  new BigDecimal("0");
                    String gbid = momDispatchorder.getID();
                    //查询报工详情;
                    //报工明细查询
                    StringBuilder sqlmx = FixedWeldingSql.weldingTaskReportRecordsMX(rwId,gbid);
                    List<DgMomBgRecords> dgMomBgRecordsList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sqlmx.toString());
                    if(dgMomBgRecordsList != null && dgMomBgRecordsList.size() > 0){
                        finishednum = dgMomBgRecordsList.get(0).getFINISHEDNUM();
                    }
                    momDispatchorder.setFINISHEDNUM(finishednum);
                }
            }
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult weldingTaskReport(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //判断参数；
            weldingTaskReportParam(dgMomDispatchorder);
            //新增报工记录；
            String processid = dgMomDispatchorder.getPROCESSID();
            String[] split = processid.split(",");
            for (String s : split) {
                //封装报工记录信息
                DgMomBgRecords dgMomBgRecords = new DgMomBgRecords();
                dgMomBgRecords.setID(UUID.randomUUID().toString());
                dgMomBgRecords.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
                dgMomBgRecords.setMOMENDTIME(new java.sql.Date(new Date().getTime()));
                dgMomBgRecords.setMOMDISPATCHORDER(dgMomDispatchorder.getID());
                dgMomBgRecords.setMOMPARTID(dgMomDispatchorder.getPARTORDERPLANID());
                dgMomBgRecords.setMOMCOMPLETEDQUANTNO(dgMomDispatchorder.getHKNUMBER().toString());
                //派工单明细ID，用来存放工步的ID
                dgMomBgRecords.setMOMDISPATCHORDERDETAIL(s);
                dgMomBgRecords.setMOMWELDINGNUMBER(dgMomDispatchorder.getWELDINGNUMBER());
                //判断该工序是否是最后一道工序；
                StringBuilder sqlWorkStep = FixedWeldingSql.findWeldingWorkStep1(dgMomDispatchorder.getROUTINGDETAILID(),s);
                DgMomDispatchorder dgMomDispatchorder1 = JDBCUtils.getInstance(conn,DgMomDispatchorder.class,sqlWorkStep.toString());
                String momweldingnumber1 = dgMomBgRecords.getMOMWELDINGNUMBER();
                if(!StringUtils.isNull(momweldingnumber1)){
                    Integer now_start = Integer.parseInt(momweldingnumber1.split("-")[0]);
                    Integer now_end = Integer.parseInt(momweldingnumber1.split("-")[1]);
                    //焊口编号是否合理;
                    //查询历史报工记录；
                    StringBuilder sqll = FixedWeldingSql.weldingTaskReportRecordsMXI(dgMomBgRecords.getMOMDISPATCHORDER(),dgMomBgRecords.getMOMDISPATCHORDERDETAIL());
                    List<DgMomBgRecords> forList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sqll.toString());
                    if(forList != null && forList.size() > 0){
                        for (DgMomBgRecords momBgRecords : forList) {
                            String momweldingnumber = momBgRecords.getMOMWELDINGNUMBER();
                            Integer ls_start = Integer.parseInt(momweldingnumber.split("-")[0]);
                            Integer ls_end = Integer.parseInt(momweldingnumber.split("-")[1]);
                            if(StringUtils.checkRangeOverlap(now_start,now_end,ls_start,ls_end)){
                                throwException(dgMomDispatchorder1.getMOMPROCESSNAME()+"焊口编号与历史报工编号有交差！", -1);
                            }
                        }
                    }

                }

                //新增到报工记录表中
                StringBuilder sql = FixedWeldingSql.insertDgMomBgRecordsSql(dgMomBgRecords);
                int update = JDBCUtils.update(conn, sql.toString(),
                        dgMomBgRecords.getID(),dgMomBgRecords.getMOMPEPORTINGWORKER(),dgMomBgRecords.getMOMENDTIME(),
                        dgMomBgRecords.getMOMDISPATCHORDER(),dgMomBgRecords.getMOMPARTID(),dgMomBgRecords.getMOMCOMPLETEDQUANTNO(),
                        dgMomBgRecords.getMOMDISPATCHORDERDETAIL(),dgMomBgRecords.getMOMWELDINGNUMBER());
                if (update == 0) {
                    throwException("新增报工记录SQL异常!", -1);
                }
                if(dgMomDispatchorder1.getMOMPROCESSNAME().equals("盖面")){
                    //代表最后一道工序
                    //更新派工单表的生产状态和生成数量；
                    String productionstatus = "0";
                    String checkstatus = "3";
                    StringBuilder updateDispatchorderSql = FixedWeldingSql.updateDispatchorderStatue();
                    //实时查询派工单的数量
                    StringBuilder findDispatchorderInfoSql = FixedWeldingSql.findDispatchorderInfo(dgMomDispatchorder.getID());
                    DgMomDispatchorder dispatchorderInfo = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, findDispatchorderInfoSql.toString());
                    Integer finishednum = 0;
                    if(dispatchorderInfo != null){
                        if(StringUtils.isNull(dispatchorderInfo.getFINISHEDNUM())){
                            dgMomDispatchorder.setFINISHEDNUM(new BigDecimal("0"));
                        }else{
                            finishednum = dispatchorderInfo.getFINISHEDNUM().intValue();
                        }
                    }else{
                        finishednum = 0;
                    }

                    Integer hknumber = dgMomDispatchorder.getHKNUMBER().intValue();
                    Integer qty = dgMomDispatchorder.getQTY().intValue();
                    Integer zbg = MathUtil.addPlus(finishednum, hknumber, 2).intValue();
                    if( zbg == qty){
                        //完工；
                        productionstatus = "2";
                        checkstatus = "4";
                    }else{
                        //报工
                        productionstatus = "1";
                        checkstatus = "3";
                    }
                    int update1 = JDBCUtils.update(conn, updateDispatchorderSql.toString(), zbg, productionstatus,checkstatus, dgMomDispatchorder.getID());
                    if (update1 == 0) {
                        throwException("更新派工单SQL异常!", -1);
                    }
                }else{
                    String productionstatus = "0";
                    String checkstatus = "3";
                    StringBuilder updateDispatchorderSql = FixedWeldingSql.updateDispatchorderStatue111();
                    int update1 = JDBCUtils.update(conn, updateDispatchorderSql.toString(), productionstatus,checkstatus, dgMomDispatchorder.getID());
                    if (update1 == 0) {
                        throwException("更新派工单SQL异常!", -1);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    private void weldingTaskReportParam(DgMomDispatchorder dgMomDispatchorder) throws BaseException {
        if(StringUtils.isNull(dgMomDispatchorder.getID())){
            throwException("固定焊任务ID不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getHKNUMBER())){
            throwException("本次报工焊口数量不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPROCESSID())){
            throwException("焊接工步不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPROCESSNAME())){
            throwException("工序名称不能为空!", -1);
        }
        if(StringUtils.isNull(dgMomDispatchorder.getPARTORDERPLANID())){
            throwException("部件计划ID不能为空!", -1);
        }
        if(dgMomDispatchorder.getPROCESSNAME().contains("对接焊")){
            //判断焊口编号
            if(StringUtils.isNull(dgMomDispatchorder.getWELDINGNUMBER())){
                throwException("对接焊报工,焊口编号不能为空!", -1);
            }
        }
    }


    public AjaxResult weldingTaskReportRecords(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //报工明细查询
            StringBuilder sql = FixedWeldingSql.weldingTaskReportRecords(dgMomDispatchorder);
            List<DgMomBgRecords> forList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /**
     * 确认返修报工
     */
    public AjaxResult weldingTaskRepairReport(List<DgMomBgRecords> dgMomBgRecordsList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //确认返修报工；
            //参数校验；
            repairReportParam(dgMomBgRecordsList);
            Integer bczfxs = 0;
            String momby1 = "0";
            if(!StringUtils.isNull(dgMomBgRecordsList.get(0).getMOMBY1())){
                momby1 = dgMomBgRecordsList.get(0).getMOMBY1();
            }
            //封装参数；
            for (DgMomBgRecords dgMomBgRecords : dgMomBgRecordsList) {
                DgMomBgRecordsMx dgMomBgRecordsMx = new DgMomBgRecordsMx();
                dgMomBgRecordsMx.setID(UUID.randomUUID().toString());
                dgMomBgRecordsMx.setMOMEMPLOYEEID(LoginPersonInfo.getLoginPersonInfo());
                dgMomBgRecordsMx.setPARENTID(dgMomBgRecords.getID());
                dgMomBgRecordsMx.setMOMCOMPLETEDQUANTNO(dgMomBgRecords.getMOMREPAIRSNUMBER().toString());
                dgMomBgRecordsMx.setMOMBY1(dgMomBgRecords.getMOMSINGLEWELDINGNUMBER());
                dgMomBgRecordsMx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                //保存数据；
                StringBuilder sql = FixedWeldingSql.insertDgMomBgRecordsMx();
                int update = JDBCUtils.update(conn, sql.toString(),
                        dgMomBgRecordsMx.getID(), dgMomBgRecordsMx.getMOMEMPLOYEEID(), dgMomBgRecordsMx.getPARENTID(),
                        dgMomBgRecordsMx.getMOMCOMPLETEDQUANTNO(),dgMomBgRecordsMx.getMOMBY1(),dgMomBgRecordsMx.getMOMCREATEEDIT_CREATEDON());
                if (update == 0) {
                    throwException("新增返修报工记录SQL异常!", -1);
                }
                bczfxs += Integer.parseInt(dgMomBgRecords.getMOMREPAIRSNUMBER().toString());
            }
            DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
            dgMomBgRecords1.setID(dgMomBgRecordsList.get(0).getID());
            dgMomBgRecords1.setMOMBY1((bczfxs+Integer.parseInt(momby1))+"");
            //更新返修数;
            StringBuilder sql22 = FixedWeldingSql.updateDgMomBgRecords(dgMomBgRecords1);
            int update1 = JDBCUtils.update(conn, sql22.toString());
            if (update1 == 0) {
                throwException("更新返修数量SQL异常!", -1);
            }
            if(dgMomBgRecordsList.get(0).getMOMPROCESSNAME().contains("盖面")){
                //更新固定焊任务主表数据
                String momdispatchorder = dgMomBgRecordsList.get(0).getMOMDISPATCHORDER();
                StringBuilder sql = FixedWeldingSql.findDgMomDispatchorderInfo(momdispatchorder);
                DgMomDispatchorder instance = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, sql.toString());
                if(instance == null){
                    throwException("查询固定焊任务SQL异常!", -1);
                }
                BigDecimal wasteqty = instance.getWASTEQTY();
                if(wasteqty == null){
                    wasteqty = new BigDecimal("0");
                }
                Integer zs = bczfxs + wasteqty.intValue();
                //更新主表；
                StringBuilder sqlMomDispatchOrder = FixedWeldingSql.updateSqlMomDispatchOrder();
                int update = JDBCUtils.update(conn, sqlMomDispatchOrder.toString(), new BigDecimal(zs), momdispatchorder);
                if (update == 0) {
                    throwException("更新固定焊任务的返修数量SQL异常!", -1);
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private void repairReportParam(List<DgMomBgRecords> dgMomBgRecordsList) throws BaseException {
        if(dgMomBgRecordsList == null || dgMomBgRecordsList.size() == 0){
            throwException("请求参数不能为空!", -1);
        }
        for (DgMomBgRecords dgMomBgRecords : dgMomBgRecordsList) {
            if(dgMomBgRecords.getMOMWELDINGNUMBER()!=null){
                //判断焊口编号
                if(StringUtils.isNull(dgMomBgRecords.getMOMSINGLEWELDINGNUMBER())){
                    throwException("返修时焊口编号不能为空!", -1);
                }
            }
            if(StringUtils.isNull(dgMomBgRecords.getMOMREPAIRSNUMBER())){
                throwException("返修数量不能为空!", -1);
            }
        }
    }

    public AjaxResult findRepairReportRecords(DgMomBgRecords dgMomBgRecords) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomBgRecordsMx> forList = new ArrayList<>();
            String id = dgMomBgRecords.getID();
            StringBuilder sql = FixedWeldingSql.findRepairReportRecordsList(id);
            forList = JDBCUtils.getForList(conn, DgMomBgRecordsMx.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult deleteWeldingTask(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String id = dgMomDispatchorder.getID();
            if(StringUtils.isNull(id)){
                throwException("请选择要撤销的数据!", -1);
            }
            //判断选中的数据是否是待审核的;
            StringBuilder sql = FixedWeldingSql.findDgMomDispatchorderList(id);
            BigDecimal value = JDBCUtils.getValue(conn, sql.toString());
            if(value == null){
                throwException("查询选中的固定焊任务SQL异常!", -1);
            }
            if(value.intValue() != id.split(",").length){
                throwException("只有已驳回和待审批的单子可以做撤回操作!", -1);
            }
            //更新固定焊任务；
            StringBuilder updatSql = FixedWeldingSql.updateDgMomDispatchorderList(id);
            int update = JDBCUtils.update(conn, updatSql.toString());
            if (update == 0) {
                throwException("固定焊任务撤回SQL异常!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /**
     * 查询，材质，外径，壁厚；
     */
    public AjaxResult queryComponentInfo(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomDispatchorder> forList = new ArrayList<>();
            //如果SSBJID为空，视为没有零件  ssbjid
            if(dgMomDispatchorder.getSSBJID() != null && !dgMomDispatchorder.getSSBJID().equals("")){
                StringBuilder sql = FixedWeldingSql.queryComponentInfo(dgMomDispatchorder);
                forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            }
            conn.commit();
            return AjaxResult.success(forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

}


