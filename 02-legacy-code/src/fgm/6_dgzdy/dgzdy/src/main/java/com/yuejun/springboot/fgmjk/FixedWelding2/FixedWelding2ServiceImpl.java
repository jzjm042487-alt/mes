package com.yuejun.springboot.fgmjk.FixedWelding2;

import com.yuejun.springboot.fgmjk.ExtensionPlan.ExtensionPlanServiceImpl102;
import com.yuejun.springboot.fgmjk.util.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FixedWelding2ServiceImpl {


    /**
     * 查询工号
     *
     * @param dgMomDispatchorder
     * @return
     */
    public AjaxResult queryJobNumber(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //支持搜索
            StringBuilder sql = FixedWelding2Sql.queryJobNumber(dgMomDispatchorder);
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
            StringBuilder sql = FixedWelding2Sql.queryPartNumber(dgMomDispatchorder);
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
            if (dgMomDispatchorder.getSSBJID() != null && !dgMomDispatchorder.getSSBJID().equals("")) {
                //支持搜索
                StringBuilder sql = FixedWelding2Sql.queryComponentNumber(dgMomDispatchorder);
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


    public AjaxResult queryGqComponentNumber(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomDispatchorder> forList = new ArrayList<>();
            //如果SSBJID为空，视为没有零件
            if (dgMomDispatchorder.getSSBJID() != null && !dgMomDispatchorder.getSSBJID().equals("")) {
                //支持搜索
                StringBuilder sql = FixedWelding2Sql.queryGqComponentNumber(dgMomDispatchorder);
                forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
                //根据管圈，查询管屏图号；
                for (DgMomDispatchorder momDispatchorder : forList) {
                    String seqno = momDispatchorder.getSEQNO().split("/")[0];
                    StringBuilder gpSql = FixedWelding2Sql.queryGPComponentNumber(seqno, dgMomDispatchorder.getSSBJID());
                    DgMomDispatchorder gpTh = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, gpSql.toString());
                    if (gpTh != null) {
                        momDispatchorder.setGPDRAWING(gpTh.getCOMPONENTDRAWINGNUMBER());
                    }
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


    public AjaxResult queryTotalButtWelds(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (StringUtils.isNull(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())) {
                throwException("零件图号不能为空!", -1);
            }
            if (StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())) {
                throwException("工号不能为空!", -1);
            }
            if (StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())) {
                throwException("部件图号不能为空!", -1);
            }
            StringBuilder sql = FixedWelding2Sql.queryTotalButtWeldsSql(dgMomDispatchorder);
            DgMomDispatchorder result = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, sql.toString());
            if (result == null || result.getTOTALBUTTWELDS() == null) {
                result = new DgMomDispatchorder();
                result.setTOTALBUTTWELDS(BigDecimal.ZERO);
            }
            conn.commit();
            return AjaxResult.success(result);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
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
            StringBuilder sql = FixedWelding2Sql.queryWeldingProcedure(dgMomDispatchorder);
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

//            *    <span v-if="row.checkStatus==0"> 待审核</span>
//            *    <span v-if="row.checkStatus==1" >撤销</span>
//            *    <span v-if="row.checkStatus==2"> 驳回</span>
//            *    <span v-if="row.checkStatus==3"> 生产中</span>
//            *    <span v-if="row.checkStatus==4"> 已完成</span>
//            *    <span v-if="row.checkStatus==5"> 已审核</span>

    public AjaxResult saveWeldingTask(List<DgMomDispatchorder> dgMomDispatchorderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = FixedWelding2Sql.queryWeldingProcedure(null);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            if (forList == null || forList.size() == 0) {
                throwException("没有维护固定焊大工序", -1);
            }
            if (dgMomDispatchorderList != null && dgMomDispatchorderList.size() > 0) {
                for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList) {
                    String momTaskGroup = UUID.randomUUID().toString();
                    String checkstatus = "0";
                    //参数校验;
                    weldingParameterCheck(dgMomDispatchorder);
                    //假如是自动生成的任务，默认已审核，并且该工段计划不可再次下发;
                    String dispatchtype = dgMomDispatchorder.getDISPATCHTYPE();
                    //dispatchtype ： 5:固定焊手动生成,    6:工段计划自动生成
                    if (dispatchtype.equals("6")) {
                        //更新工段计划
                        StringBuilder gdjhSql = FixedWelding2Sql.updateGdJhSql(dgMomDispatchorder.getPARTORDERPLANID());
                        int update = JDBCUtils.update(conn, gdjhSql.toString());
                        if (update == 0) {
                            throwException("工段计划更新SQL异常!", -1);
                        }
                        //固定焊任务，默认已审核
                        checkstatus = "5";
                        //判断工段计划是不是新增了焊口
                        BigDecimal addweldsnumber = dgMomDispatchorder.getADDWELDSNUMBE();
                        String redeliverystatus = dgMomDispatchorder.getREDELIVERYSTATUS();
                        if (addweldsnumber != null && StringUtils.isNotEmpty(redeliverystatus)) {
                            if (addweldsnumber.intValue() > 0 && redeliverystatus.equals("1")) {
                                //新增焊口逻辑;
                                //判断对接焊任务的状态；
                                String partorderplanid = dgMomDispatchorder.getPARTORDERPLANID();
                                StringBuilder dispathorderSql = FixedWelding2Sql.findDispathorderSql(partorderplanid);
                                DgMomDispatchorder instance = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, dispathorderSql.toString());
                                if (instance.getPRODUCTIONSTATUS().equals("0") || instance.getPRODUCTIONSTATUS().equals("1")) {
                                    //主需要增加数量即可
                                    StringBuilder updateDJS = FixedWelding2Sql.updateDgMomDispatchorderJHS(instance.getID(), dgMomDispatchorder.getMOMDJHNUMBER(), dgMomDispatchorder.getAPSCURRENTNUM());
                                    int update1 = JDBCUtils.update(conn, updateDJS.toString());
                                    if (update1 == 0) {
                                        throwException("派工单更新SQL异常!", -1);
                                    }
                                } else {
                                    //2,已完工，既要修改数量，又要更新状态；
                                    //报工
                                    String productionstatus = "1";
                                    checkstatus = "3";
                                    StringBuilder updateDJS = FixedWelding2Sql.updateDgMomDispatchorderJHSZT(instance.getID(), dgMomDispatchorder.getMOMDJHNUMBER(), productionstatus, checkstatus);
                                    int update1 = JDBCUtils.update(conn, updateDJS.toString());
                                    if (update1 == 0) {
                                        throwException("派工单更新SQL异常!", -1);
                                    }
                                }
                                continue;
                            }
                        }
                    }
                    // 固定焊手动生成，工段计划自动生成
                    // 对接焊,角焊缝作为2个任务，生成2个任务单;
                    if (dgMomDispatchorder.getMOMDJHNUMBER() != null && dgMomDispatchorder.getMOMDJHNUMBER().intValue() != 0) {
                        DgMomDispatchorder dgMomDispatchorder111 = new DgMomDispatchorder();
                        BeanUtils.copyProperties(dgMomDispatchorder, dgMomDispatchorder111);
                        //对接焊
                        dgMomDispatchorder111.setQTY(dgMomDispatchorder111.getMOMDJHNUMBER());
                        dgMomDispatchorder111.setMOMTASKGROUP(momTaskGroup);
                        dgMomDispatchorder111.setHASDELETED("0");
                        dgMomDispatchorder111.setCOMPONENTTYPE("9");   //固定焊,对接焊,订单
                        for (DgMomDispatchorder momDispatchorder : forList) {
                            if (momDispatchorder.getMOMPROCESSNAME().contains("对接焊")) {
                                dgMomDispatchorder111.setPROCESSNAME(momDispatchorder.getMOMPROCESSNAME());
                                dgMomDispatchorder111.setROUTINGDETAILID(momDispatchorder.getID());
                            }
                        }
                        dgMomDispatchorder111.setID(UUID.randomUUID().toString());
                        dgMomDispatchorder111.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMomDispatchorder111.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMomDispatchorder111.setCHECKSTATUS(checkstatus);

                        dgMomDispatchorder111.setPRODUCTIONSTATUS("0");

                        StringBuilder insertDgMomDispatchorderSql = FixedWelding2Sql.insertDgMomDispatchorderSql(dgMomDispatchorder111);
                        int update = JDBCUtils.update(conn, insertDgMomDispatchorderSql.toString(),
                                dgMomDispatchorder111.getID(), dgMomDispatchorder111.getCOMPONENTDRAWINGNUMBER(), dgMomDispatchorder111.getCOMPONENTGID(),
                                dgMomDispatchorder111.getHASDELETED(), dgMomDispatchorder111.getJOBNUMBER(), dgMomDispatchorder111.getMOMCREATEEDIT_CREATEDBY(),
                                dgMomDispatchorder111.getMOMCREATEEDIT_CREATEDON(), dgMomDispatchorder111.getMOMWORKSHOPLD(), dgMomDispatchorder111.getPARTORDERPLANID(),
                                dgMomDispatchorder111.getPARTSDRAWINGNAME(), dgMomDispatchorder111.getPARTSDRAWINGNUMBER(), dgMomDispatchorder111.getPROCESSNAME(),
                                dgMomDispatchorder111.getPROJECTNAME(), dgMomDispatchorder111.getQTY(), dgMomDispatchorder111.getROUTINGDETAILID(),
                                dgMomDispatchorder111.getREMARK(), dgMomDispatchorder111.getCOMPONENTTYPE(), dgMomDispatchorder111.getMRL(),
                                dgMomDispatchorder111.getWALLTHICK(), dgMomDispatchorder111.getDIAMETER(),
                                dgMomDispatchorder111.getMOMTASKGROUP(), dgMomDispatchorder111.getAPSCURRENTNUM(), dgMomDispatchorder111.getDISPATCHTYPE(),
                                dgMomDispatchorder111.getCHECKSTATUS(),
                                dgMomDispatchorder111.getMOMLONG(), dgMomDispatchorder111.getMOMWIDTH(), dgMomDispatchorder111.getMOMHEIGHT(),
                                dgMomDispatchorder111.getPRODUCTIONSTATUS());
                        if (update == 0) {
                            throwException("保存焊接任务SQL异常!", -1);
                        }
                    }
                    //角焊缝
                    if (dgMomDispatchorder.getMOMJHFNUMBER() != null && dgMomDispatchorder.getMOMJHFNUMBER().intValue() != 0) {
                        DgMomDispatchorder dgMomDispatchorder111 = new DgMomDispatchorder();
                        BeanUtils.copyProperties(dgMomDispatchorder, dgMomDispatchorder111);
                        //对接焊
                        dgMomDispatchorder111.setQTY(dgMomDispatchorder111.getMOMJHFNUMBER());
                        dgMomDispatchorder111.setMOMTASKGROUP(momTaskGroup);
                        dgMomDispatchorder111.setHASDELETED("0");
                        dgMomDispatchorder111.setCOMPONENTTYPE("10");   //固定焊,角焊缝订单
                        for (DgMomDispatchorder momDispatchorder : forList) {
                            if (momDispatchorder.getMOMPROCESSNAME().contains("角焊缝")) {
                                dgMomDispatchorder111.setPROCESSNAME(momDispatchorder.getMOMPROCESSNAME());
                                dgMomDispatchorder111.setROUTINGDETAILID(momDispatchorder.getID());
                            }
                        }
                        dgMomDispatchorder111.setID(UUID.randomUUID().toString());
                        dgMomDispatchorder111.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMomDispatchorder111.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMomDispatchorder111.setCHECKSTATUS(checkstatus);

                        dgMomDispatchorder111.setPRODUCTIONSTATUS("0");

                        StringBuilder insertDgMomDispatchorderSql = FixedWelding2Sql.insertDgMomDispatchorderSql(dgMomDispatchorder111);
                        int update = JDBCUtils.update(conn, insertDgMomDispatchorderSql.toString(),
                                dgMomDispatchorder111.getID(), dgMomDispatchorder111.getCOMPONENTDRAWINGNUMBER(), dgMomDispatchorder111.getCOMPONENTGID(),
                                dgMomDispatchorder111.getHASDELETED(), dgMomDispatchorder111.getJOBNUMBER(), dgMomDispatchorder111.getMOMCREATEEDIT_CREATEDBY(),
                                dgMomDispatchorder111.getMOMCREATEEDIT_CREATEDON(), dgMomDispatchorder111.getMOMWORKSHOPLD(), dgMomDispatchorder111.getPARTORDERPLANID(),
                                dgMomDispatchorder111.getPARTSDRAWINGNAME(), dgMomDispatchorder111.getPARTSDRAWINGNUMBER(), dgMomDispatchorder111.getPROCESSNAME(),
                                dgMomDispatchorder111.getPROJECTNAME(), dgMomDispatchorder111.getQTY(), dgMomDispatchorder111.getROUTINGDETAILID(),
                                dgMomDispatchorder111.getREMARK(), dgMomDispatchorder111.getCOMPONENTTYPE(), dgMomDispatchorder111.getMRL(),
                                dgMomDispatchorder111.getWALLTHICK(), dgMomDispatchorder111.getDIAMETER(),
                                dgMomDispatchorder111.getMOMTASKGROUP(), dgMomDispatchorder111.getAPSCURRENTNUM(), dgMomDispatchorder111.getDISPATCHTYPE(),
                                dgMomDispatchorder111.getCHECKSTATUS(),
                                dgMomDispatchorder111.getMOMLONG(), dgMomDispatchorder111.getMOMWIDTH(), dgMomDispatchorder111.getMOMHEIGHT(),
                                dgMomDispatchorder111.getPRODUCTIONSTATUS());

                        if (update == 0) {
                            throwException("保存焊接任务SQL异常!", -1);
                        }
                    }
                }
            } else {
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


            StringBuilder sql = FixedWelding2Sql.queryWeldingProcedure(null);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            if (forList == null || forList.size() == 0) {
                throwException("没有维护固定焊大工序", -1);
            }


            if (dgMomDispatchorderList != null && dgMomDispatchorderList.size() > 0) {
                for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList) {
//                    if(StringUtils.isNull(dgMomDispatchorder.getID())){
//                        throwException("焊接任务ID不能为空!", -1);
//                    }
                    //参数校验;
                    weldingParameterCheck111(dgMomDispatchorder);
                    //校验数据状态；(已驳回和待审批的单子才可以进行修改)
                    String checkstatus = dgMomDispatchorder.getCHECKSTATUS();
                    StringBuilder editDgMomDispatchorderSql = FixedWelding2Sql.editDgMomDispatchorderSql();
                    if (checkstatus.equals("0") || checkstatus.equals("2")) {
                        //任务组
                        String momtaskgroup = dgMomDispatchorder.getMOMTASKGROUP();
                        BigDecimal momdjhnumber = dgMomDispatchorder.getMOMDJHNUMBER();
                        BigDecimal momjhfnumber = dgMomDispatchorder.getMOMJHFNUMBER();
                        String componenttype = "";
                        //对接焊
                        if (momdjhnumber != null && momdjhnumber.intValue() > 0) {


                            for (DgMomDispatchorder momDispatchorder : forList) {
                                if (momDispatchorder.getMOMPROCESSNAME().contains("对接焊")) {
                                    dgMomDispatchorder.setPROCESSNAME(momDispatchorder.getMOMPROCESSNAME());
                                    dgMomDispatchorder.setROUTINGDETAILID(momDispatchorder.getID());
                                }
                            }


                            componenttype = "9";
                            int update = JDBCUtils.update(conn, editDgMomDispatchorderSql.toString(),
                                    momdjhnumber, dgMomDispatchorder.getROUTINGDETAILID(),
                                    dgMomDispatchorder.getREMARK(), dgMomDispatchorder.getMRL(),
                                    dgMomDispatchorder.getWALLTHICK(), dgMomDispatchorder.getDIAMETER(),
                                    dgMomDispatchorder.getPROCESSNAME(), dgMomDispatchorder.getAPSCURRENTNUM(),
                                    dgMomDispatchorder.getMOMLONG(), dgMomDispatchorder.getMOMWIDTH(), dgMomDispatchorder.getMOMHEIGHT(), dgMomDispatchorder.getCOMPONENTGID(),
                                    momtaskgroup, componenttype
                            );
                            if (update == 0) {
                                throwException("更新焊接任务SQL异常!", -1);
                            }
                        }
                        //角焊缝
                        if (momjhfnumber != null && momjhfnumber.intValue() > 0) {

                            for (DgMomDispatchorder momDispatchorder : forList) {
                                if (momDispatchorder.getMOMPROCESSNAME().contains("角焊缝")) {
                                    dgMomDispatchorder.setPROCESSNAME(momDispatchorder.getMOMPROCESSNAME());
                                    dgMomDispatchorder.setROUTINGDETAILID(momDispatchorder.getID());
                                }
                            }

                            componenttype = "10";
                            int update = JDBCUtils.update(conn, editDgMomDispatchorderSql.toString(),
                                    momjhfnumber, dgMomDispatchorder.getROUTINGDETAILID(),
                                    dgMomDispatchorder.getREMARK(), dgMomDispatchorder.getMRL(),
                                    dgMomDispatchorder.getWALLTHICK(), dgMomDispatchorder.getDIAMETER(),
                                    dgMomDispatchorder.getPROCESSNAME(), dgMomDispatchorder.getAPSCURRENTNUM(),
                                    dgMomDispatchorder.getMOMLONG(), dgMomDispatchorder.getMOMWIDTH(), dgMomDispatchorder.getMOMHEIGHT(), dgMomDispatchorder.getCOMPONENTGID(),
                                    momtaskgroup, componenttype
                            );
                            if (update == 0) {
                                throwException("更新焊接任务SQL异常!", -1);
                            }
                        }
                    } else {
                        throwException("已驳回和待审批的任务单才可以进行修改!", -1);
                    }
                }
            } else {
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
        if (StringUtils.isNull(dgMomDispatchorder.getPARTORDERPLANID())) {
            throwException("部件ID不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())) {
            throwException("工号不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())) {
            throwException("部件图号不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getAPSCURRENTNUM())) {
            throwException("焊口总数量不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getMOMDJHNUMBER()) && StringUtils.isNull(dgMomDispatchorder.getMOMJHFNUMBER())) {
            throwException("对接焊，角焊缝，焊口数量不能同时为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getDISPATCHTYPE())) {
            throwException("生成方式不能为空!", -1);
        }
    }


    private void weldingParameterCheck111(DgMomDispatchorder dgMomDispatchorder) throws BaseException {
        if (StringUtils.isNull(dgMomDispatchorder.getPARTORDERPLANID())) {
            throwException("部件ID不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())) {
            throwException("工号不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())) {
            throwException("部件图号不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getAPSCURRENTNUM())) {
            throwException("焊口总数量不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getMOMDJHNUMBER()) && StringUtils.isNull(dgMomDispatchorder.getMOMJHFNUMBER())) {
            throwException("对接焊，角焊缝，焊口数量不能同时为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getDISPATCHTYPE())) {
            throwException("生成方式不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getMOMTASKGROUP())) {
            throwException("任务组不能为空!", -1);
        }
    }


    /**
     * 抛出错误
     *
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }

    public AjaxResult findWeldingTaskList(DgMomDispatchorder dgMomDispatchorder, Integer limitLength, Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = FixedWelding2Sql.findWeldingTaskList(dgMomDispatchorder);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if (forList != null && forList.size() > 0) {
                //查询个数；
                List<DgMomDispatchorder> forList1 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功", forList, totality);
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
            if (dgMomDispatchorderList == null || dgMomDispatchorderList.size() == 0) {
                throwException("请求参数不能为空!", -1);
            }
            //参数校验
            for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList) {
                checkWeldingParameter(dgMomDispatchorder);
                //执行修改操作；
                StringBuilder sql = FixedWelding2Sql.updateDgMomDispatchorder();
                if (dgMomDispatchorder.getCHECKSTATUS().equals("true")) {
                    dgMomDispatchorder.setCHECKSTATUS("2");  //驳回
                } else {
                    dgMomDispatchorder.setCHECKSTATUS("5");  //已审核
                }
                int update = JDBCUtils.update(conn, sql.toString(), dgMomDispatchorder.getCHECKSTATUS(), dgMomDispatchorder.getREASON(), dgMomDispatchorder.getMOMTASKGROUP());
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
        if (StringUtils.isNull(dgMomDispatchorder.getMOMTASKGROUP())) {
            throwException("固定焊任务任务组ID不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getCHECKSTATUS())) {
            throwException("审核状态不能为空!", -1);
        }
        if (dgMomDispatchorder.getCHECKSTATUS().equals("true")) {
            //驳回；
            //驳回原因必填
            if (StringUtils.isNull(dgMomDispatchorder.getREASON())) {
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
            StringBuilder sql = FixedWelding2Sql.findWeldingWorkStep(dgMomDispatchorder.getROUTINGDETAILID());
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomDispatchorder momDispatchorder : forList) {
                    BigDecimal finishednum = new BigDecimal("0");
                    String gbid = momDispatchorder.getID();
                    //查询报工详情;
                    //报工明细查询
                    StringBuilder sqlmx = FixedWelding2Sql.weldingTaskReportRecordsMX(rwId, gbid);
                    List<DgMomBgRecords> dgMomBgRecordsList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sqlmx.toString());
                    if (dgMomBgRecordsList != null && dgMomBgRecordsList.size() > 0) {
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


    public synchronized AjaxResult weldingTaskReport(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //判断参数；
            weldingTaskReportParam(dgMomDispatchorder);
            //新增报工记录；
            String processid = dgMomDispatchorder.getPROCESSID();

            //记录派工单的报工人及报工时间;MOMEMPLOYEEID
            ExtensionPlanServiceImpl102.toRecordsDispatchOrderReportWorkPersonnelandTime(dgMomDispatchorder.getID(), LoginPersonInfo.getLoginPersonInfo(), conn);


            String[] split = processid.split(",");
            for (String s : split) {
                //封装报工记录信息
                DgMomBgRecords dgMomBgRecords = new DgMomBgRecords();
                //长度
                dgMomBgRecords.setMOMBY2(dgMomDispatchorder.getMOMWELDLENGTH());
                //宽度
                dgMomBgRecords.setMOMBY3(dgMomDispatchorder.getMOMWELDWIDTH());
                //厚度
                dgMomBgRecords.setMOMBY4(dgMomDispatchorder.getMOMWELDTHICKNESS());

                dgMomBgRecords.setID(UUID.randomUUID().toString());
                dgMomBgRecords.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
                dgMomBgRecords.setMOMENDTIME(new java.sql.Date(new Date().getTime()));
                dgMomBgRecords.setMOMDISPATCHORDER(dgMomDispatchorder.getID());
                dgMomBgRecords.setMOMPARTID(dgMomDispatchorder.getPARTORDERPLANID());
                dgMomBgRecords.setMOMCOMPLETEDQUANTNO(dgMomDispatchorder.getHKNUMBER().toString());
                //派工单明细ID，用来存放工步的ID
                dgMomBgRecords.setMOMDISPATCHORDERDETAIL(s);
                //焊口编号
                dgMomBgRecords.setMOMWELDINGNUMBER(dgMomDispatchorder.getWELDINGNUMBER());
                //零件订单ID字段，临时存放零件ID；
                dgMomBgRecords.setMOMCOMPONENTORDERID(dgMomDispatchorder.getCOMPONENTGID());
                //查询零件的 材质，壁厚，直径；
                if (dgMomDispatchorder.getCOMPONENTGID() != null && !dgMomDispatchorder.getCOMPONENTGID().equals("")) {
                    //零件存在查询零件表，获取零件信息；
                    StringBuilder sql = FixedWelding2Sql.queryComponentInfo2(dgMomDispatchorder);
                    List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
                    if (forList != null && forList.size() > 0) {
                        DgMomDispatchorder dgMomDispatchorder1 = forList.get(0);
                        dgMomBgRecords.setMOMGDHMRL(dgMomDispatchorder1.getMRL());
                        dgMomBgRecords.setMOMGDHDIAMETER(dgMomDispatchorder1.getDIAMETER());
                        dgMomBgRecords.setMOMGDHWALLTHICK(dgMomDispatchorder1.getWALLTHICK());
                    } else {
                        //零件信息为空；查询另一种获取零件的方式
                        StringBuilder sql2 = FixedWelding2Sql.queryComponentInfo22(dgMomDispatchorder);
                        List<DgMomDispatchorder> forList1 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql2.toString());
                        if (forList1 != null && forList1.size() > 0) {
                            dgMomDispatchorder.setMOMLEVELCODE(forList1.get(0).getMOMLEVELCODE());
                            StringBuilder sql3 = FixedWelding2Sql.queryComponentInfo33(dgMomDispatchorder);
                            forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql3.toString());
                            if (forList != null && forList.size() > 0) {
                                DgMomDispatchorder dgMomDispatchorder1 = forList.get(0);
                                dgMomBgRecords.setMOMGDHMRL(dgMomDispatchorder1.getMRL());
                                dgMomBgRecords.setMOMGDHDIAMETER(dgMomDispatchorder1.getDIAMETER());
                                dgMomBgRecords.setMOMGDHWALLTHICK(dgMomDispatchorder1.getWALLTHICK());
                            }
                        }
                    }
                } else {
                    //零件不存在；查询派工单表，获取材质等信息;
                    StringBuilder pgdSql = FixedWelding2Sql.findDgMomDispatchorderInfo111(dgMomDispatchorder.getID());
                    DgMomDispatchorder instance = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, pgdSql.toString());
                    dgMomBgRecords.setMOMGDHMRL(instance.getMRL());
                    dgMomBgRecords.setMOMGDHDIAMETER(instance.getDIAMETER());
                    dgMomBgRecords.setMOMGDHWALLTHICK(instance.getWALLTHICK());
                }


                //判断该工序是否是最后一道工序；
                StringBuilder sqlWorkStep = FixedWelding2Sql.findWeldingWorkStep1(dgMomDispatchorder.getROUTINGDETAILID(), s);
                DgMomDispatchorder dgMomDispatchorder1 = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, sqlWorkStep.toString());
                String momweldingnumber1 = dgMomBgRecords.getMOMWELDINGNUMBER();
                if (!StringUtils.isNull(momweldingnumber1)) {
                    Integer now_start = Integer.parseInt(momweldingnumber1.split("-")[0]);
                    Integer now_end = Integer.parseInt(momweldingnumber1.split("-")[1]);
                    //焊口编号是否合理;
                    //查询历史报工记录；
                    StringBuilder sqll = FixedWelding2Sql.weldingTaskReportRecordsMXI(dgMomBgRecords.getMOMDISPATCHORDER(), dgMomBgRecords.getMOMDISPATCHORDERDETAIL(), dgMomBgRecords.getMOMCOMPONENTORDERID());
                    List<DgMomBgRecords> forList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sqll.toString());
                    if (forList != null && forList.size() > 0) {
                        for (DgMomBgRecords momBgRecords : forList) {
                            String momweldingnumber = momBgRecords.getMOMWELDINGNUMBER();
                            Integer ls_start = Integer.parseInt(momweldingnumber.split("-")[0]);
                            Integer ls_end = Integer.parseInt(momweldingnumber.split("-")[1]);
                            if (StringUtils.checkRangeOverlap(now_start, now_end, ls_start, ls_end)) {
                                throwException(dgMomDispatchorder1.getMOMPROCESSNAME() + "焊口编号与历史报工编号有交差！", -1);
                            }
                        }
                    }
                }


                // 对接焊焊口数量校验
                if (dgMomDispatchorder.getPROCESSNAME().contains("对接焊")) {
                    validateButtWeldCount(conn, dgMomDispatchorder, dgMomBgRecords);
                }

                BigDecimal hknumber111 = dgMomDispatchorder.getHKNUMBER();
                List<DgMomDispatchorder> mxbList = new ArrayList<>();
                if (dgMomDispatchorder1.getMOMPROCESSNAME().equals("盖面")) {
                    BigDecimal totalButtWelds = dgMomDispatchorder.getTOTALBUTTWELDS();
                    if (totalButtWelds != null && totalButtWelds.intValue() > 0) {
                        // 判断是否是对接焊且需要占用焊缝
                        if (dgMomDispatchorder.getPROCESSNAME().contains("对接焊")) {

                            String partOrderPlanId = dgMomDispatchorder.getPARTORDERPLANID();
                            String componentGid = dgMomDispatchorder.getCOMPONENTGID();
                            // 获取零件图号
                            String componentDrawingNumber = getComponentDrawingNumber(conn, componentGid);

                            if (StringUtils.isNull(componentDrawingNumber)) {
                                throwException("零件图号不能为空!", -1);
                            }

                            // 查询焊缝表主表
                            DgMomDispatchorder hfbInfo = queryHfbInfo(conn, partOrderPlanId, componentDrawingNumber);
                            if (hfbInfo == null || hfbInfo.getID() == null) {
                                throwException("未找到对应的焊缝配置信息!", -1);
                            }
                            // 查询空闲焊缝列表
                            mxbList = queryFreeWeldList(conn, hfbInfo.getID());
                            // 校验空闲焊口数量
                            validateFreeWeldCount(mxbList, hknumber111.intValue());
                            // 占用焊缝
                            occupyWelds(conn, mxbList, hknumber111.intValue());
                        }
                    }
                }

                String momby5 = null;
                if (mxbList != null && mxbList.size() > 0 && hknumber111 != null) {
                    momby5 = mxbList.stream()
                            .limit(hknumber111.intValue())
                            .map(DgMomDispatchorder::getMOMWELDCODE)
                            .collect(Collectors.joining(","));
                }

                //新增到报工记录表中
                StringBuilder sql = FixedWelding2Sql.insertDgMomBgRecordsSql(dgMomBgRecords);
                int update = JDBCUtils.update(conn, sql.toString(),
                        dgMomBgRecords.getID(), dgMomBgRecords.getMOMPEPORTINGWORKER(), dgMomBgRecords.getMOMENDTIME(),
                        dgMomBgRecords.getMOMDISPATCHORDER(), dgMomBgRecords.getMOMPARTID(), dgMomBgRecords.getMOMCOMPLETEDQUANTNO(),
                        dgMomBgRecords.getMOMDISPATCHORDERDETAIL(), dgMomBgRecords.getMOMWELDINGNUMBER(),
                        dgMomBgRecords.getMOMCOMPONENTORDERID(),
                        dgMomBgRecords.getMOMBY2(), dgMomBgRecords.getMOMBY3(), dgMomBgRecords.getMOMBY4(),
                        dgMomBgRecords.getMOMGDHMRL(), dgMomBgRecords.getMOMGDHDIAMETER(), dgMomBgRecords.getMOMGDHWALLTHICK(), momby5);
                if (update == 0) {
                    throwException("新增报工记录SQL异常!", -1);
                }
                if (dgMomDispatchorder1.getMOMPROCESSNAME().equals("盖面")) {
                    //代表最后一道工序
                    //更新派工单表的生产状态和生成数量；
                    String productionstatus = "0";
                    String checkstatus = "3";
                    StringBuilder updateDispatchorderSql = FixedWelding2Sql.updateDispatchorderStatue();
                    //实时查询派工单的数量
                    Integer finishednum = 0;
                    StringBuilder findDispatchorderInfoSql = FixedWelding2Sql.findDispatchorderInfo(dgMomDispatchorder.getID());
                    DgMomDispatchorder dispatchorderInfo = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, findDispatchorderInfoSql.toString());
                    if (dispatchorderInfo != null) {
                        if (StringUtils.isNull(dispatchorderInfo.getFINISHEDNUM())) {
                            dgMomDispatchorder.setFINISHEDNUM(new BigDecimal("0"));
                        } else {
                            finishednum = dispatchorderInfo.getFINISHEDNUM().intValue();
                        }
                    } else {
                        finishednum = 0;
                    }
                    Integer hknumber = dgMomDispatchorder.getHKNUMBER().intValue();
                    Integer qty = dgMomDispatchorder.getQTY().intValue();
                    Integer zbg = MathUtil.addPlus(finishednum, hknumber, 2).intValue();
                    if (zbg.intValue() == qty.intValue()) {
                        //完工；
                        productionstatus = "2";
                        checkstatus = "4";
                    } else {
                        //报工
                        productionstatus = "1";
                        checkstatus = "3";
                    }
                    int update1 = JDBCUtils.update(conn, updateDispatchorderSql.toString(), zbg, productionstatus, checkstatus, dgMomDispatchorder.getID());
                    if (update1 == 0) {
                        throwException("更新派工单SQL异常!", -1);
                    }


                } else {
                    String productionstatus = "1";
                    String checkstatus = "3";
                    StringBuilder updateDispatchorderSql = FixedWelding2Sql.updateDispatchorderStatue111();
                    int update1 = JDBCUtils.update(conn, updateDispatchorderSql.toString(), productionstatus, checkstatus, dgMomDispatchorder.getID());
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
        if (StringUtils.isNull(dgMomDispatchorder.getID())) {
            throwException("固定焊任务ID不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getHKNUMBER())) {
            throwException("本次报工焊口数量不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getPROCESSID())) {
            throwException("焊接工步不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getPROCESSNAME())) {
            throwException("工序名称不能为空!", -1);
        }
        if (StringUtils.isNull(dgMomDispatchorder.getPARTORDERPLANID())) {
            throwException("部件计划ID不能为空!", -1);
        }
        //if(StringUtils.isNull(dgMomDispatchorder.getCOMPONENTGID())){
        //    throwException("零件清单ID不能为空!", -1);
        //}
//        if(dgMomDispatchorder.getPROCESSNAME().contains("对接焊")){
//            //判断焊口编号
//            if(StringUtils.isNull(dgMomDispatchorder.getWELDINGNUMBER())){
//                throwException("对接焊报工,焊口编号不能为空!", -1);
//            }
//        }
    }


    public AjaxResult weldingTaskReportRecords(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //报工明细查询
            StringBuilder sql = FixedWelding2Sql.weldingTaskReportRecords(dgMomDispatchorder);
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
     * 获取下一次报工的起始编号
     */
    public AjaxResult getNextWeldingStartNumber(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            
            if (StringUtils.isNull(dgMomDispatchorder.getID())) {
                throwException("派工单ID不能为空!", -1);
            }
            
            StringBuilder sql = FixedWelding2Sql.queryNextWeldingStartNumber(dgMomDispatchorder);
            List<DgMomBgRecords> recordsList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sql.toString());
            
            int maxNumber = 0;
            if (recordsList != null && !recordsList.isEmpty()) {
                for (DgMomBgRecords record : recordsList) {
                    String weldingNumber = record.getMOMWELDINGNUMBER();
                    if (weldingNumber != null && !weldingNumber.isEmpty()) {
                        int currentMax = extractMaxNumber(weldingNumber);
                        if (currentMax > maxNumber) {
                            maxNumber = currentMax;
                        }
                    }
                }
            }
            
            int nextStartNumber = maxNumber + 1;
            DgMomDispatchorder result = new DgMomDispatchorder();
            result.setNEXTSTARTNUMBER(String.valueOf(nextStartNumber));
            
            conn.commit();
            return AjaxResult.success(result);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 从MOMWELDINGNUMBER中提取最大编号
     * 格式如 "1-5" 返回5，"6-20" 返回20
     */
    private int extractMaxNumber(String weldingNumber) {
        if (weldingNumber == null || weldingNumber.isEmpty()) {
            return 0;
        }
        
        String[] parts = weldingNumber.split("-");
        if (parts.length == 2) {
            try {
                return Integer.parseInt(parts[1].trim());
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        
        try {
            return Integer.parseInt(weldingNumber.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 确认返修报工
     */
//     * 1返修
//     * 2撤回
    public AjaxResult weldingTaskRepairReport(List<DgMomBgRecords> dgMomBgRecordsList, Integer cztype) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //确认返修报工；
            //参数校验；
            repairReportParam(dgMomBgRecordsList);
            Integer bczfxs = 0;

            //记录返修数量
            String momby1 = "0";
            if (!StringUtils.isNull(dgMomBgRecordsList.get(0).getMOMBY1())) {
                momby1 = dgMomBgRecordsList.get(0).getMOMBY1();
            }

            //记录撤回数量
            String momby5 = "0";
            if (!StringUtils.isNull(dgMomBgRecordsList.get(0).getMOMBY5())) {
                momby5 = dgMomBgRecordsList.get(0).getMOMBY5();
            }
            //封装参数；
            for (DgMomBgRecords dgMomBgRecords : dgMomBgRecordsList) {
                DgMomBgRecordsMx dgMomBgRecordsMx = new DgMomBgRecordsMx();
                dgMomBgRecordsMx.setID(UUID.randomUUID().toString());
                dgMomBgRecordsMx.setMOMEMPLOYEEID(LoginPersonInfo.getLoginPersonInfo());
                dgMomBgRecordsMx.setPARENTID(dgMomBgRecords.getID());
                dgMomBgRecordsMx.setMOMCOMPLETEDQUANTNO(dgMomBgRecords.getMOMREPAIRSNUMBER().toString());
                //焊口编号
                dgMomBgRecordsMx.setMOMBY1(dgMomBgRecords.getMOMSINGLEWELDINGNUMBER());
                dgMomBgRecordsMx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomBgRecordsMx.setBGTYPE(cztype + "");
                //保存数据；
                StringBuilder sql = FixedWelding2Sql.insertDgMomBgRecordsMx();
                int update = JDBCUtils.update(conn, sql.toString(),
                        dgMomBgRecordsMx.getID(), dgMomBgRecordsMx.getMOMEMPLOYEEID(), dgMomBgRecordsMx.getPARENTID(),
                        dgMomBgRecordsMx.getMOMCOMPLETEDQUANTNO(), dgMomBgRecordsMx.getMOMBY1(), dgMomBgRecordsMx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomBgRecordsMx.getBGTYPE());
                if (update == 0) {
                    throwException("新增返修报工记录SQL异常!", -1);
                }
                bczfxs += Integer.parseInt(dgMomBgRecords.getMOMREPAIRSNUMBER().toString());
            }
            DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
            dgMomBgRecords1.setID(dgMomBgRecordsList.get(0).getID());


            //     * 1返修
            //     * 2撤回
            if (cztype == 1) {
                dgMomBgRecords1.setMOMBY5(momby5);
                dgMomBgRecords1.setMOMBY1((bczfxs + Integer.parseInt(momby1)) + "");
            }
            if (cztype == 2) {
                dgMomBgRecords1.setMOMBY1(momby1);
                dgMomBgRecords1.setMOMBY5((bczfxs + Integer.parseInt(momby5)) + "");
            }

            //更新返修数;
            StringBuilder sql22 = FixedWelding2Sql.updateDgMomBgRecords(dgMomBgRecords1);
            int update1 = JDBCUtils.update(conn, sql22.toString());
            if (update1 == 0) {
                throwException("更新返修数量SQL异常!", -1);
            }

            if (true) {
                //更新固定焊任务主表数据
                String momdispatchorder = dgMomBgRecordsList.get(0).getMOMDISPATCHORDER();
                StringBuilder sql = FixedWelding2Sql.findDgMomDispatchorderInfo(momdispatchorder);
                DgMomDispatchorder instance = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, sql.toString());
                if (instance == null) {
                    throwException("查询固定焊任务SQL异常!", -1);
                }
                BigDecimal wasteqty = instance.getWASTEQTY();
                if (wasteqty == null) {
                    wasteqty = new BigDecimal("0");
                }
                BigDecimal chnumber = instance.getCHNUMBER();
                if (chnumber == null) {
                    chnumber = new BigDecimal("0");
                }
                if (cztype == 1) {
                    //1返修
                    Integer zs = bczfxs + wasteqty.intValue();
                    //更新主表；
                    StringBuilder sqlMomDispatchOrder = FixedWelding2Sql.updateSqlMomDispatchOrder();
                    int update = JDBCUtils.update(conn, sqlMomDispatchOrder.toString(), new BigDecimal(zs), momdispatchorder);
                    if (update == 0) {
                        throwException("更新固定焊任务的返修数量SQL异常!", -1);
                    }
                }
                if (cztype == 2) {
                    //2撤回
                    Integer zs = bczfxs + chnumber.intValue();
                    //更新主表；
                    StringBuilder sqlMomDispatchOrder = FixedWelding2Sql.updateSqlMomDispatchOrder111();
                    int update = JDBCUtils.update(conn, sqlMomDispatchOrder.toString(), new BigDecimal(zs), momdispatchorder);
                    if (update == 0) {
                        throwException("更新固定焊任务的返修数量SQL异常!", -1);
                    }
                }
            }
            if (cztype == 2) {
                ////////////////////////////////////////////////////////////////////////////////////////////////////
                //删除报工记录；
                StringBuilder delDispatchOrder = FixedWelding2Sql.delDispatchOrder(dgMomBgRecordsList.get(0).getID());
                int update111 = JDBCUtils.update(conn, delDispatchOrder.toString());
                if (update111 == 0) {
                    throwException("删除报工记录SQL异常!", -1);
                }
                //删除报工记录明细；
                StringBuilder delDispatchOrder222 = FixedWelding2Sql.delDispatchOrder222(dgMomBgRecordsList.get(0).getID());
                int update222 = JDBCUtils.update(conn, delDispatchOrder222.toString());
                if (update222 == 0) {
                    throwException("删除报工记录明细SQL异常!", -1);
                }

                //查看该任务的返修量；
                StringBuilder bzbgInfo = FixedWelding2Sql.findDispatchorderBgInfo(dgMomBgRecordsList.get(0).getID());
                DgMomBgRecords instance = JDBCUtils.getInstance(conn, DgMomBgRecords.class, bzbgInfo.toString());
                Integer fxnumber = 0;
                if (instance.getMOMBY1() != null) {
                    fxnumber = Integer.parseInt(instance.getMOMBY1());
                }
                //返修数量
                Integer momrepairsnumber = 0;
                for (DgMomBgRecords dgMomBgRecords : dgMomBgRecordsList) {
                    momrepairsnumber += dgMomBgRecords.getMOMREPAIRSNUMBER().intValue();
                }


                if (dgMomBgRecordsList.get(0).getMOMPROCESSNAME().contains("盖面")) {
                    //更新派工单的报工数，返修数，撤回数;
                    StringBuilder sql333 = FixedWelding2Sql.updateDgMomDispatchorderDataSql(momrepairsnumber, dgMomBgRecordsList.get(0).getMOMDISPATCHORDER(), fxnumber);
                    int update333 = JDBCUtils.update(conn, sql333.toString());
                    if (update333 == 0) {
                        throwException("更新派工单SQL异常!", -1);
                    }
                } else {
                    //更新派工单的 返修数，撤回数;
                    StringBuilder sql333 = FixedWelding2Sql.updateDgMomDispatchorderDataSql111(momrepairsnumber, dgMomBgRecordsList.get(0).getMOMDISPATCHORDER(), fxnumber);
                    int update333 = JDBCUtils.update(conn, sql333.toString());
                    if (update333 == 0) {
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

    private void repairReportParam(List<DgMomBgRecords> dgMomBgRecordsList) throws BaseException {
        if (dgMomBgRecordsList == null || dgMomBgRecordsList.size() == 0) {
            throwException("请求参数不能为空!", -1);
        }
        for (DgMomBgRecords dgMomBgRecords : dgMomBgRecordsList) {
            if (dgMomBgRecords.getMOMWELDINGNUMBER() != null) {
                //判断焊口编号
                if (StringUtils.isNull(dgMomBgRecords.getMOMSINGLEWELDINGNUMBER())) {
                    throwException("返修时焊口编号不能为空!", -1);
                }
            }
            if (StringUtils.isNull(dgMomBgRecords.getMOMREPAIRSNUMBER())) {
                throwException("返修数量不能为空!", -1);
            }
        }
    }

    public AjaxResult findRepairReportRecords(DgMomBgRecords dgMomBgRecords, Integer cztype) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomBgRecordsMx> forList = new ArrayList<>();
            String id = dgMomBgRecords.getID();
            StringBuilder sql = FixedWelding2Sql.findRepairReportRecordsList(id, cztype);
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
            String momtaskgroup = dgMomDispatchorder.getMOMTASKGROUP();
            if (StringUtils.isNull(momtaskgroup)) {
                throwException("请选择要撤销的数据!", -1);
            }
            //判断选中的数据是否是待审核的;
            StringBuilder sql = FixedWelding2Sql.findDgMomDispatchorderList(momtaskgroup);
            BigDecimal value = JDBCUtils.getValue(conn, sql.toString());
            if (value == null) {
                throwException("查询选中的固定焊任务SQL异常!", -1);
            }
            if (value.intValue() != momtaskgroup.split(",").length) {
                throwException("只有已驳回和待审批的单子可以做撤回操作!", -1);
            }
            //更新固定焊任务；
            StringBuilder updatSql = FixedWelding2Sql.updateDgMomDispatchorderList(momtaskgroup);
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
     * 大多数的情况管子与管屏的图号一致。
     * 还有少数的管子图号与管屏的图号不一致。
     * 现在这种查询逻辑如果返回为空则查询它的下级零件名称包含管子，钢管。内螺纹管的材质规格。但是这种会返回多条，你只取第一条就行了
     */
    public AjaxResult queryComponentInfo(DgMomDispatchorder dgMomDispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomDispatchorder> forList = new ArrayList<>();
            List<DgMomDispatchorder> forList111 = new ArrayList<>();
            //如果SSBJID为空，视为没有零件  ssbjid
            if (dgMomDispatchorder.getSSBJID() != null && !dgMomDispatchorder.getSSBJID().equals("")) {
                StringBuilder sql = FixedWelding2Sql.queryComponentInfo(dgMomDispatchorder);
                forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
                if (forList != null && forList.size() > 0) {
                    forList111.add(forList.get(0));
                } else {
                    StringBuilder sql2 = FixedWelding2Sql.queryComponentInfo22(dgMomDispatchorder);
                    List<DgMomDispatchorder> forList1 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql2.toString());
                    if (forList1 != null && forList1.size() > 0) {
                        dgMomDispatchorder.setMOMLEVELCODE(forList1.get(0).getMOMLEVELCODE());
                        StringBuilder sql3 = FixedWelding2Sql.queryComponentInfo33(dgMomDispatchorder);
                        forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql3.toString());
                        if (forList != null && forList.size() > 0) {
                            forList111.add(forList.get(0));
                        }
                    }
                }
            }
            conn.commit();
            return AjaxResult.success(forList111);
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
     * 查询工段计划
     */
    public AjaxResult findGdPlanList(DgMomGdPlan dgMomGdPlan) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = FixedWelding2Sql.findGdPlanListSql(dgMomGdPlan);
            List<DgMomGdPlan> dgMomGdPlanList = JDBCUtils.getForList(conn, DgMomGdPlan.class, sql.toString());
            conn.commit();
            return AjaxResult.success(dgMomGdPlanList);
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
     * 固定焊任务查看；
     */
    public AjaxResult findGdhPlanList(DgMomGdPlan dgMomGdPlan, Integer limitLength, Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomDispatchorder> dgMomDispatchorderList = new ArrayList<>();
            //以部件为维度，查询固定焊派工单
            StringBuilder sql = FixedWelding2Sql.findGdhDispatchorder(dgMomGdPlan);
            List<DgMomDispatchorder> dgMomDispatchorderList111 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            Integer totality = 0;
            if (dgMomDispatchorderList111 != null && dgMomDispatchorderList111.size() > 0) {
                List<DgMomDispatchorder> dgMomDispatchorderListCount = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
                totality = dgMomDispatchorderListCount.size();
                for (DgMomDispatchorder dgMomDispatchorder : dgMomDispatchorderList111) {
                    //以具体焊接任务为维度，查询固定焊派工单
                    StringBuilder sql222 = FixedWelding2Sql.findGdhDispatchorder222(dgMomDispatchorder);
                    List<DgMomDispatchorder> dgMomDispatchorderList222 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql222.toString());
                    if (dgMomDispatchorderList222 != null && dgMomDispatchorderList222.size() > 0) {
                        DgMomDispatchorder dgMomDispatchorder_temp = new DgMomDispatchorder();
                        BeanUtils.copyProperties(dgMomDispatchorderList222.get(0), dgMomDispatchorder_temp);
                        for (DgMomDispatchorder momDispatchorder : dgMomDispatchorderList222) {
                            String componenttype = momDispatchorder.getCOMPONENTTYPE();
                            if (componenttype.equals("9")) {
                                //固定焊,对接焊,订单
                                dgMomDispatchorder_temp.setMOMDJHNUMBER(momDispatchorder.getQTY());
                            }
                            if (componenttype.equals("10")) {
                                //固定焊,角焊缝,订单
                                dgMomDispatchorder_temp.setMOMJHFNUMBER(momDispatchorder.getQTY());
                            }
                        }
                        /**
                         *    <span v-if="row.checkStatus==0"> 待审核</span>
                         *    <span v-if="row.checkStatus==1" >撤销</span>
                         *    <span v-if="row.checkStatus==2"> 驳回</span>
                         *    <span v-if="row.checkStatus==3"> 生产中 </span>  --
                         *    <span v-if="row.checkStatus==4"> 已完成</span>   --
                         *    <span v-if="row.checkStatus==5"> 已下发</span>
                         */
                        if (dgMomDispatchorder_temp.getCHECKSTATUS().equals("0")
                                || dgMomDispatchorder_temp.getCHECKSTATUS().equals("1")
                                || dgMomDispatchorder_temp.getCHECKSTATUS().equals("2")) {
                            System.out.println("=============状态不变！");
                        } else {
                            dgMomDispatchorder_temp.setCHECKSTATUS("3");
                            Integer scz = 0;
                            Integer ywc = 0;
                            Integer yxf = 0;
                            for (DgMomDispatchorder momDispatchorder : dgMomDispatchorderList222) {
                                if (momDispatchorder.getCHECKSTATUS().equals("3")) {
                                    scz = 2;
                                    break;
                                }
                                if (momDispatchorder.getCHECKSTATUS().equals("4")) {
                                    ywc++;
                                }
                                if (momDispatchorder.getCHECKSTATUS().equals("5")) {
                                    yxf++;
                                }
                            }
                            if (scz.intValue() == 2) {
                                dgMomDispatchorder_temp.setCHECKSTATUS("3");
                            }
                            if (ywc.intValue() == 2) {
                                dgMomDispatchorder_temp.setCHECKSTATUS("4");
                            }
                            if (yxf.intValue() == 2) {
                                dgMomDispatchorder_temp.setCHECKSTATUS("5");
                            }
                        }
                        dgMomDispatchorderList.add(dgMomDispatchorder_temp);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！", dgMomDispatchorderList, totality);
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
     * 固定焊任务查看;(以部件为维度,任务分开查看)
     */
    public AjaxResult findGdhPlanList222(DgMomGdPlan dgMomGdPlan, Integer limitLength, Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            //以具体焊接任务为维度，查询固定焊派工单
            StringBuilder sql222 = FixedWelding2Sql.findGdhRwDispatchorder(dgMomGdPlan);
            List<DgMomDispatchorder> dgMomDispatchorderList222 = JDBCUtils.getForList(conn, DgMomDispatchorder.class, StringUtils.getPageSqlByOracle(sql222.toString(), limitLength, startPage).toString());
            if (dgMomDispatchorderList222 != null && dgMomDispatchorderList222.size() > 0) {
                List<DgMomDispatchorder> dgMomDispatchorderListCount = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql222.toString());
                totality = dgMomDispatchorderListCount.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功!", dgMomDispatchorderList222, totality);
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


    public AjaxResult findGdhPlanList333(DgMomGdPlan dgMomGdPlan, Integer limitLength, Integer startPage) {
        Connection conn = null;
        try {
            Integer totality = 0;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = FixedWelding2Sql.findAllMomJobnumber(dgMomGdPlan);
            List<DgMomGdPlan> forList = JDBCUtils.getForList(conn, DgMomGdPlan.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if (forList != null && forList.size() > 0) {
                List<DgMomGdPlan> dgMomGdPlanListCount = JDBCUtils.getForList(conn, DgMomGdPlan.class, sql.toString());
                totality = dgMomGdPlanListCount.size();
                //分析数据状态；
                for (DgMomGdPlan momGdPlan : forList) {
                    //查询工号下的所有固定焊任务；
                    //未执行0，执行中1，已完成2；
                    StringBuilder gdhSql = FixedWelding2Sql.findGdhStatue(momGdPlan);
                    List<DgMomGdPlan> forList2 = JDBCUtils.getForList(conn, DgMomGdPlan.class, gdhSql.toString());
                    if (forList2 == null || forList2.size() == 0) {
                        throwException("查询固定焊任务SQL异常!", -1);
                    }
                    String productionstatus = forList2.stream().map(DgMomGdPlan::getPRODUCTIONSTATUS).collect(Collectors.joining(","));
                    if (productionstatus.equals("0")) {
                        momGdPlan.setEXECUTIONSTATE(0);
                    } else if (productionstatus.equals("2")) {
                        momGdPlan.setEXECUTIONSTATE(2);
                    } else {
                        momGdPlan.setEXECUTIONSTATE(1);
                    }
                }
                if (!StringUtils.isEmpty(dgMomGdPlan.getEXECUTIONSTATES())) {
                    //数据过滤;
                    List<DgMomGdPlan> forList_temp = new ArrayList<>();
                    for (DgMomGdPlan momGdPlan : forList) {
                        if (dgMomGdPlan.getEXECUTIONSTATES().contains(momGdPlan.getEXECUTIONSTATE() + "")) {
                            forList_temp.add(momGdPlan);
                        }
                    }
                    conn.commit();
                    return AjaxResult.success("查询成功!", forList_temp, totality);
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功!", forList, totality);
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
     * 工段计划焊口数新增
     */
    public AjaxResult addHkTask(String id) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //1.工段计划我没有下发,没有做固定焊计划；
            StringBuilder sql = FixedWelding2Sql.findGdPlanListByIdSql(id);
            List<DgMomDispatchorder> forList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
            if (forList == null || forList.size() == 0) {
                //1.工段计划我没有下发,没有做固定焊计划；
            } else {
                //2.工段计划我下发了,已做固定焊计划；
                //DGMOMPTWORKSHOPSECTION   =======添加个字段：重新下发状态 RedeliveryStatus  ，新增焊口数 AddWeldsNumbe
                //查询当前计划的任务量；
                StringBuilder gdjhSql = FixedWelding2Sql.findGdPlanNumberByIdSql(id);
                DgMomDispatchorder dgmomdispatchorder = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, gdjhSql.toString());
                int gdjh_hks = dgmomdispatchorder.getWELDINGJOINTTOTALNUM().intValue();
                int gdh_hks = forList.get(0).getQTY().intValue();
                if (gdjh_hks > gdh_hks) {
                    //工段计划的焊口数增加了；
                    //新增焊口数
                    BigDecimal addweldsnumbe = new BigDecimal(gdjh_hks - gdh_hks);
                    //重新下发状态
                    String redeliverystatus = "1";
                    //固定焊下发状态
                    String gdhxf = "0";
                    //更新工段计划;
                    StringBuilder updateGDJHSql = FixedWelding2Sql.updateGDJHSql(id);
                    int update = JDBCUtils.update(conn, updateGDJHSql.toString(), addweldsnumbe, redeliverystatus, gdhxf);
                    if (update == 0) {
                        throwException("更新工段计划SQL异常!", -1);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("操作成!");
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

    public AjaxResult qrGqComponentXH(DgMomDispatchorder dgmomdispatchorder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = FixedWelding2Sql.updateSqlComList(dgmomdispatchorder);
            int update = JDBCUtils.update(conn, sql.toString());
            if (update == 0) {
                throwException("管段更新SQL异常!", -1);
            }


//            int i = 1;
//            for (DgMomDispatchorder dgMomDispatchorder : forList) {
//                dgMomDispatchorder.setUDA8(i+"");
//                i++;
//            }
//            for (DgMomDispatchorder dgMomDispatchorder : forList) {
//                //批量更新；
//                StringBuilder sql = FixedWelding2Sql.updateSqlComList(dgMomDispatchorder);
//                int update = JDBCUtils.update(conn, sql.toString());
//                if(update==0){
//                    throwException("管段更新SQL异常!", -1);
//                }
//            }


            conn.commit();
            return AjaxResult.success("操作成功!");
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
     * 根据零件GID获取零件图号
     */
    private String getComponentDrawingNumber(Connection conn, String componentGid) {
        if (StringUtils.isNull(componentGid)) {
            return "";
        }

        StringBuilder sql = FixedWelding2Sql.queryComponentDrawingByGid(componentGid);
        DgMomDispatchorder componentInfo = JDBCUtils.getInstance(conn, DgMomDispatchorder.class, sql.toString());
        return (componentInfo != null && componentInfo.getCOMPONENTDRAWINGNUMBER() != null)
                ? componentInfo.getCOMPONENTDRAWINGNUMBER() : "";
    }

    /**
     * 查询焊缝表主表信息
     */
    private DgMomDispatchorder queryHfbInfo(Connection conn, String partOrderPlanId, String componentDrawingNumber) {
        StringBuilder sql = FixedWelding2Sql.queryHfbByPartOrderPlanIdAndDrawing(partOrderPlanId, componentDrawingNumber);
        return JDBCUtils.getInstance(conn, DgMomDispatchorder.class, sql.toString());
    }

    /**
     * 查询空闲焊缝列表
     */
    private List<DgMomDispatchorder> queryFreeWeldList(Connection conn, String hfbId) {
        StringBuilder sql = FixedWelding2Sql.queryHfmxbByHfbId(hfbId);
        List<DgMomDispatchorder> mxbList = JDBCUtils.getForList(conn, DgMomDispatchorder.class, sql.toString());
        return mxbList != null ? mxbList : new ArrayList<>();
    }

    /**
     * 校验空闲焊口数量
     */
    private void validateFreeWeldCount(List<DgMomDispatchorder> mxbList, int requireCount) throws BaseException {
        int freeCount = mxbList.size();
        if (freeCount < requireCount) {
            throwException("空闲焊口小于报工焊口，空闲焊口数量：" + freeCount + "，报工焊口数量：" + requireCount, -1);
        }
    }

    /**
     * 占用焊缝
     */
    private void occupyWelds(Connection conn, List<DgMomDispatchorder> mxbList, int occupyCount) throws BaseException {
        StringBuilder updateSql = FixedWelding2Sql.updateWeldOccupyStatus();

        for (int i = 0; i < occupyCount; i++) {
            String mxbId = mxbList.get(i).getID();
            int updateResult = JDBCUtils.update(conn, updateSql.toString(), mxbId);

            if (updateResult == 0) {
                throwException("更新焊口占用状态失败，焊口ID：" + mxbId, -1);
            }
        }
    }

    /**
     * 校验对接焊焊口数量
     */
    private void validateButtWeldCount(Connection conn, DgMomDispatchorder dispatchOrder, DgMomBgRecords bgRecords) throws BaseException {
        // 获取总焊口数
        BigDecimal totalButtWelds = dispatchOrder.getTOTALBUTTWELDS();
        if (totalButtWelds == null || totalButtWelds.intValue() == 0) {
            return;
        }

        // 获取本次报工数量
        String currentCompleted = bgRecords.getMOMCOMPLETEDQUANTNO();
        int currentCount = parseIntOrDefault(currentCompleted, 0);

        // 获取历史累计报工数量
        int historyCount = getHistoryCompletedCount(conn, bgRecords);

        // 校验焊口数量
        int totalReported = currentCount + historyCount;
        if (totalButtWelds.intValue() < totalReported) {
            throwException("焊口报超了", -1);
        }
    }

    /**
     * 获取历史累计报工数量
     */
    private int getHistoryCompletedCount(Connection conn, DgMomBgRecords bgRecords) {
        StringBuilder sql = FixedWelding2Sql.weldingTaskReportRecordsMXI(
                bgRecords.getMOMDISPATCHORDER(),
                bgRecords.getMOMDISPATCHORDERDETAIL(),
                bgRecords.getMOMCOMPONENTORDERID()
        );

        List<DgMomBgRecords> historyList = JDBCUtils.getForList(conn, DgMomBgRecords.class, sql.toString());
        if (historyList == null || historyList.isEmpty()) {
            return 0;
        }

        return historyList.stream()
                .mapToInt(record -> parseIntOrDefault(record.getMOMCOMPLETEDQUANTNO(), 0))
                .sum();
    }

    /**
     * 将字符串转换为整数，失败时返回默认值
     */
    private int parseIntOrDefault(String str, int defaultValue) {
        if (StringUtils.isNull(str)) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }


}


