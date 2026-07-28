package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ConstantAllocation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApprove;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import okhttp3.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class StockPlanServiceImpl implements StockPlanService{


    /**
     *
     * 查询工号;
     */
    public AjaxResult queryJobNumber(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询工号；
            StringBuilder findPartPlanSql = StockPlanSql.findPardPlanSql(layoutApprove);
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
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
     *
     * 查询部件号;
     */
    public AjaxResult queryPartNumber(LayoutApprove layoutApprove) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询工号；
            StringBuilder findPartPlanSql = StockPlanSql.findPardPlanInfoSql(layoutApprove);
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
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
     * 102产线查询；
     */
    public AjaxResult queryLineManagementList(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = StockPlanSql.queryLineManagementSql();
            List<DgMomLineManagement> forList = JDBCUtils.getForList(conn, DgMomLineManagement.class, sql.toString());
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
     * 查询备料产线排料数据
     */
    public AjaxResult queryPartSchedulingDate(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<Map<String,Object>> mapList = new ArrayList<>();
            //查询派工单明细；
            StringBuilder sql = PartSchedulingSql.findDgMomptdispatchorderdetailListSql111(layoutApprove);
            List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, sql.toString());
            if(dgMomptdispatchorderdetailList != null && dgMomptdispatchorderdetailList.size() > 0) {
                for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetailList) {
                    //查询切法信息；
                    String cuttingwayid = dgMomptdispatchorderdetail.getCUTTINGWAYID();
                    StringBuilder qf_sql = PartSchedulingSql.findQfInfoByIDSql(cuttingwayid);
                    Dgmomptmomglljwlglpljgqfb instance = JDBCUtils.getInstance(conn, Dgmomptmomglljwlglpljgqfb.class, qf_sql.toString());
                    if (instance == null) {
                        throwException("切法主表的数据为空!!!", -1);
                    }
                    //把切法的信息完善到派工单上；
                    dgMomptdispatchorderdetail.setQFBID(instance.getID());
                    dgMomptdispatchorderdetail.setQFBMOMLENGTH(instance.getMOMLENGTH());
                    dgMomptdispatchorderdetail.setQFBMOMMATERIALQUALITY(instance.getMOMMATERIALQUALITY());
                    dgMomptdispatchorderdetail.setQFBMOMNUMBER(instance.getMOMNUMBER());
                    dgMomptdispatchorderdetail.setQFBMOMPIPESECTION(instance.getMOMPIPESECTION());
                    dgMomptdispatchorderdetail.setQFBMOMPLJLBID(instance.getMOMPLJLBID());
                    dgMomptdispatchorderdetail.setQFBMOMSPECIFICATIONS(instance.getMOMSPECIFICATIONS());
                    dgMomptdispatchorderdetail.setQFBMOMPARTORDERPLANIDS(instance.getMOMPARTORDERPLANIDS());
                    dgMomptdispatchorderdetail.setQFBMOMRAWMATERIALID(instance.getMOMMATERIALID());
                    dgMomptdispatchorderdetail.setQFBMOMOUTSIDEDIAMETER(instance.getMOMOUTSIDEDIAMETER());
                    dgMomptdispatchorderdetail.setQFBMOMWALLTHICKNESS(instance.getMOMWALLTHICKNESS());
                    //分组使用
                    dgMomptdispatchorderdetail.setFZZD(dgMomptdispatchorderdetail.getQFBID()+
                            ","+dgMomptdispatchorderdetail.getPLANDATESTR()+
                            ","+dgMomptdispatchorderdetail.getPLANENDDATESTR()+
                            ","+dgMomptdispatchorderdetail.getGROUPNO()+
                            ","+dgMomptdispatchorderdetail.getMOMLINENAME());
                }
                //将派工单明细，按照（切法ID，计划开始时间，计划结束时间，分组号,产线的名称）进行分组;
                Map<String, List<DgMomptdispatchorderdetail>> collect = dgMomptdispatchorderdetailList.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getFZZD));
                for (String s : collect.keySet()) {
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailsList = collect.get(s);

                    DgMomptdispatchorderdetail dgMomptdispatchorderdetail = dgMomptdispatchorderdetailsList.get(0);
                    //封装参数；
                    Map<String,Object>  blxxxMap = new HashMap<>();
                    //计划ID（唯一标识）
                    blxxxMap.put("plan_id",dgMomptdispatchorderdetail.getFZZD());
                    //切法ID号
                    blxxxMap.put("plan_task_id",dgMomptdispatchorderdetail.getQFBID());
                    //查询部件图号；
                    StringBuilder partOrderIdSql = PartSchedulingSql.findPlZbById(dgMomptdispatchorderdetail.getQFBMOMPLJLBID());
                    DgMomGlljwlglpljlb instance1 = JDBCUtils.getInstance(conn, DgMomGlljwlglpljlb.class, partOrderIdSql.toString());
                    if(instance1==null){
                        throwException("排料主表的数据为空!!!", -1);
                    }
                    //查询部件计划表；
                    StringBuilder bjjh_sql = PartSchedulingSql.findPardPlanSqlByID(instance1.getMOMPRODUCTIONORDERID());
                    List<DgMomglclfscgl> forList = JDBCUtils.getForList(conn, DgMomglclfscgl.class, bjjh_sql.toString());
                    if(forList==null || forList.size() == 0){
                        throwException("查不到部件计划信息!!!", -1);
                    }
                    String mompartsdrawingnumbers = forList.stream().map(DgMomglclfscgl::getMOMPARTSDRAWINGNUMBER).collect(Collectors.joining(","));
                    //部件图号（多个）
                    //切法ID--》排料主表，获取排料主表中的部件图号
                    blxxxMap.put("part_drawing_no",mompartsdrawingnumbers);
                    //零件图号
                    blxxxMap.put("component_no",null);
                    //产线ID
                    //派工单明细表产线ID字段
                    blxxxMap.put("line_id",dgMomptdispatchorderdetail.getPRODUCTIONLINEID());
                    //产线名称
                    //关联产线表，获取产线名称
                    blxxxMap.put("line_name",dgMomptdispatchorderdetail.getMOMLINENAME());
                    //计划开始时间
                    //派工单明细表计划开始时间
                    blxxxMap.put("plan_start_time",dgMomptdispatchorderdetail.getPLANDATESTR());
                    //计划结束时间
                    //派工单明细表计划结束时间
                    blxxxMap.put("plan_end_time",dgMomptdispatchorderdetail.getPLANENDDATESTR());
                    //班次
                    //派工单明细表班次
                    blxxxMap.put("classes",dgMomptdispatchorderdetail.getMOMCLASSESNAME());
                    //分组号（计划生产顺序：A、B...）
                    //派工单明细表的分组号
                    blxxxMap.put("sequence_no",dgMomptdispatchorderdetail.getGROUPNO());
                    //零件所属工号（订单）
                    //切法ID--》排料主表ID--》工号
                    String momjobnumbers = forList.stream().map(DgMomglclfscgl::getMOMJOBNUMBER).collect(Collectors.joining(","));
                    blxxxMap.put("part_no",momjobnumbers);
                    //排料主表ID
                    blxxxMap.put("discharge_id",dgMomptdispatchorderdetail.getQFBMOMPLJLBID());
                    //原材料材质
                    //切法表
                    blxxxMap.put("materia_quality",dgMomptdispatchorderdetail.getQFBMOMMATERIALQUALITY());
                    //原材料外径
                    //切法表
                    blxxxMap.put("outside_diameter",dgMomptdispatchorderdetail.getQFBMOMOUTSIDEDIAMETER());
                    //原材料壁厚
                    //切法表
                    blxxxMap.put("wall_thickness",dgMomptdispatchorderdetail.getQFBMOMWALLTHICKNESS());
                    //原材料长度
                    //切法表
                    blxxxMap.put("material_length",dgMomptdispatchorderdetail.getQFBMOMLENGTH());

                    blxxxMap.put("material_number",dgMomptdispatchorderdetail.getPARTQUANTITY());

                    blxxxMap.put("qfbmompipesection",dgMomptdispatchorderdetail.getQFBMOMPIPESECTION());

                    //派工单ID
                    blxxxMap.put("id",dgMomptdispatchorderdetailsList.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(",")));

                    mapList.add(blxxxMap);
                }
            }else{
                throwException("没有要下发的派工单明细!!!", -1);
            }
            conn.commit();
            return AjaxResult.success(mapList);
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



    /**
     * 组装数据
     * 请求集控系统接口
     * 自动备料线
     */
    public AjaxResult momToJKPostProductionPlanBLX(DgMomPartPlanInfo dgMomPartPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Set<String> bjxxSet = new HashSet<>();
            List qfxf_list = new ArrayList();
            String ids = dgMomPartPlanInfo.getID();
            if(ids == null || ids.equals("")){
                throwException("请选择数据!!!", -1);
            }
            //查询派工单明细；
            StringBuilder sql = PartSchedulingSql.findDgMomptdispatchorderdetailListSql(ids);
            List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, sql.toString());
            if (dgMomptdispatchorderdetailList != null && dgMomptdispatchorderdetailList.size() > 0) {
                for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetailList) {
                    String jobnumber = dgMomptdispatchorderdetail.getJOBNUMBER();
                    String partsdrawingnumber = dgMomptdispatchorderdetail.getPARTSDRAWINGNUMBER();
                    String bjxx = "【"+jobnumber+" : "+partsdrawingnumber+"】";
                    bjxxSet.add(bjxx);
                }
                for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetailList) {
                    //查询切法信息；
                    String cuttingwayid = dgMomptdispatchorderdetail.getCUTTINGWAYID();
                    StringBuilder qf_sql = PartSchedulingSql.findQfInfoByIDSql(cuttingwayid);
                    Dgmomptmomglljwlglpljgqfb instance = JDBCUtils.getInstance(conn, Dgmomptmomglljwlglpljgqfb.class, qf_sql.toString());
                    if (instance == null) {
                        throwException("切法主表的数据为空!!!", -1);
                    }
                    //把切法的信息完善到派工单上；
                    dgMomptdispatchorderdetail.setQFBID(instance.getID());
                    dgMomptdispatchorderdetail.setQFBMOMLENGTH(instance.getMOMLENGTH());
                    dgMomptdispatchorderdetail.setQFBMOMMATERIALQUALITY(instance.getMOMMATERIALQUALITY());
                    dgMomptdispatchorderdetail.setQFBMOMNUMBER(instance.getMOMNUMBER());
                    dgMomptdispatchorderdetail.setQFBMOMPIPESECTION(instance.getMOMPIPESECTION());
                    dgMomptdispatchorderdetail.setQFBMOMPLJLBID(instance.getMOMPLJLBID());
                    dgMomptdispatchorderdetail.setQFBMOMSPECIFICATIONS(instance.getMOMSPECIFICATIONS());
                    dgMomptdispatchorderdetail.setQFBMOMPARTORDERPLANIDS(instance.getMOMPARTORDERPLANIDS());
                    dgMomptdispatchorderdetail.setQFBMOMRAWMATERIALID(instance.getMOMMATERIALID());
                    dgMomptdispatchorderdetail.setQFBMOMOUTSIDEDIAMETER(instance.getMOMOUTSIDEDIAMETER());
                    dgMomptdispatchorderdetail.setQFBMOMWALLTHICKNESS(instance.getMOMWALLTHICKNESS());

                    //分组使用
                    dgMomptdispatchorderdetail.setFZZD(dgMomptdispatchorderdetail.getQFBID() +
                            "," + dgMomptdispatchorderdetail.getPLANDATESTR() +
                            "," + dgMomptdispatchorderdetail.getPLANENDDATESTR() +
                            "," + dgMomptdispatchorderdetail.getGROUPNO() +
                            "," + dgMomptdispatchorderdetail.getMOMLINENAME());


                }
                //将派工单明细，按照（切法ID，计划开始时间，计划结束时间，分组号,产线的名称）进行分组;
                Map<String, List<DgMomptdispatchorderdetail>> collect = dgMomptdispatchorderdetailList.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getFZZD));

                for (String s : collect.keySet()) {
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailsList = collect.get(s);
                    DgMomptdispatchorderdetail dgMomptdispatchorderdetail = dgMomptdispatchorderdetailsList.get(0);

                    //产线名称
                    String momlinename = dgMomptdispatchorderdetail.getMOMLINENAME();

                    //封装参数；
                    Map<String, Object> blxxxMap = new HashMap<>();



                    String qfbmompipesection = dgMomptdispatchorderdetail.getQFBMOMPIPESECTION();
                    List<String> strings = Arrays.asList(qfbmompipesection.split(","));
                    Map<String, List<String>> collect4 = strings.stream().collect(Collectors.groupingBy(String::toString));
                    List<PxBean> pxBeanList = new ArrayList<>();
                    for (String s1 : collect4.keySet()) {
                        List<String> strings1 = collect4.get(s1);
                        int size = strings1.size();
                        PxBean pxbean = new PxBean();
                        pxbean.setLength(Integer.parseInt(s1));
                        pxbean.setNumber(size);
                        pxBeanList.add(pxbean);
                    }
                    pxBeanList = pxBeanList.stream().sorted(Comparator.comparing(PxBean::getLength)).collect(Collectors.toList());
                    String aaa = "L"+dgMomptdispatchorderdetail.getQFBMOMLENGTH()+"=";
                    for (PxBean pxBean : pxBeanList) {
                        aaa = aaa + pxBean.getLength()+"×"+pxBean.getNumber()+"+";
                    }
                    //切法预览
                    blxxxMap.put("CUTINGWAY", aaa.substring(0,aaa.length()-1));



                    //计划ID（唯一标识）
                    blxxxMap.put("plan_id", dgMomptdispatchorderdetail.getFZZD());
                    //切法ID号
                    blxxxMap.put("plan_task_id", dgMomptdispatchorderdetail.getQFBID());
                    //物料编码
                    //根据材质，外径，壁厚；
                    StringBuilder dgMomCPMLSql = PartSchedulingSql.findDgMomCPMLList(dgMomptdispatchorderdetail.getQFBMOMMATERIALQUALITY(),
                            dgMomptdispatchorderdetail.getQFBMOMOUTSIDEDIAMETER(),dgMomptdispatchorderdetail.getQFBMOMWALLTHICKNESS());
                    List<DgMomCPML> dgMomCPML = JDBCUtils.getForList(conn,DgMomCPML.class,dgMomCPMLSql.toString());
                    if(dgMomCPML == null || dgMomCPML.size() == 0){
                        throwException("材质:"+dgMomptdispatchorderdetail.getQFBMOMMATERIALQUALITY()+"," +
                                "外径:"+dgMomptdispatchorderdetail.getQFBMOMOUTSIDEDIAMETER()+"," +
                                "壁厚:"+dgMomptdispatchorderdetail.getQFBMOMWALLTHICKNESS()+"找不到物料编码", -1);
                    }
                    blxxxMap.put("itemNo", dgMomCPML.get(0).getITEMNO());
                    //查询部件图号；
                    StringBuilder partOrderIdSql = PartSchedulingSql.findPlZbById(dgMomptdispatchorderdetail.getQFBMOMPLJLBID());
                    DgMomGlljwlglpljlb instance1 = JDBCUtils.getInstance(conn, DgMomGlljwlglpljlb.class, partOrderIdSql.toString());
                    if (instance1 == null) {
                        throwException("排料主表的数据为空!!!", -1);
                    }
                    //查询部件计划表；
                    StringBuilder bjjh_sql = PartSchedulingSql.findPardPlanSqlByID(instance1.getMOMPRODUCTIONORDERID());
                    List<DgMomglclfscgl> forList = JDBCUtils.getForList(conn, DgMomglclfscgl.class, bjjh_sql.toString());
                    if (forList == null || forList.size() == 0) {
                        throwException("查不到部件计划信息!!!", -1);
                    }
                    String mompartsdrawingnumbers = forList.stream().map(DgMomglclfscgl::getMOMPARTSDRAWINGNUMBER).collect(Collectors.joining(","));
                    //部件图号（多个）
                    //切法ID--》排料主表，获取排料主表中的部件图号
                    blxxxMap.put("part_drawing_no", mompartsdrawingnumbers);
                    //零件图号
                    blxxxMap.put("component_num", null);
                    //产线ID
                    //派工单明细表产线ID字段
                    blxxxMap.put("line_id", dgMomptdispatchorderdetail.getPRODUCTIONLINEID());
                    //产线名称
                    //关联产线表，获取产线名称
                    blxxxMap.put("line_name", dgMomptdispatchorderdetail.getMOMLINENAME());
                    //计划开始时间
                    //派工单明细表计划开始时间
                    blxxxMap.put("plan_start_time", dgMomptdispatchorderdetail.getPLANDATESTR());
                    //计划结束时间
                    //派工单明细表计划结束时间
                    blxxxMap.put("plan_end_time", dgMomptdispatchorderdetail.getPLANENDDATESTR());
                    //班次
                    //派工单明细表班次
                    blxxxMap.put("classes", dgMomptdispatchorderdetail.getMOMCLASSESNAME());
                    //分组号（计划生产顺序：A、B...）
                    //派工单明细表的分组号
                    blxxxMap.put("sequence_no", dgMomptdispatchorderdetail.getGROUPNO());
                    //零件所属工号（订单）
                    //切法ID--》排料主表ID--》工号
                    String momjobnumbers = forList.stream().map(DgMomglclfscgl::getMOMJOBNUMBER).collect(Collectors.joining(","));
                    blxxxMap.put("part_no", momjobnumbers);



                    //排料主表ID
                    blxxxMap.put("discharge_id", dgMomptdispatchorderdetail.getQFBMOMPLJLBID());
                    //原材料材质
                    //切法表
                    blxxxMap.put("material_quality", dgMomptdispatchorderdetail.getQFBMOMMATERIALQUALITY());
                    //原材料外径
                    //切法表
                    blxxxMap.put("outside_diameter", dgMomptdispatchorderdetail.getQFBMOMOUTSIDEDIAMETER());
                    //原材料壁厚
                    //切法表
                    blxxxMap.put("wall_thickness", dgMomptdispatchorderdetail.getQFBMOMWALLTHICKNESS());


                    //切割段数
                    blxxxMap.put("cutting_segments_no", 0);
                    //根据切法ID，查询切法明细；
                    String qfbid = dgMomptdispatchorderdetail.getQFBID();
                    StringBuilder findQfMxListSql = PartSchedulingSql.findQfMxListSql(qfbid);
                    List<DgMomqfmxb> forList2 = JDBCUtils.getForList(conn, DgMomqfmxb.class, findQfMxListSql.toString());
                    if (forList2 != null && forList2.size() > 0) {
                        blxxxMap.put("cutting_segments_no", forList2.size());
                    }


                    //是否等距（0否1是）is_equidistant
                    blxxxMap.put("is_equidistant", 0);
                    List<Integer> qFMxLength = new ArrayList<>();
                    for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailsList) {
                        String momqfbmxids = momptdispatchorderdetail.getMOMQFBMXIDS();
                        qFMxLength.add(momqfbmxids.split(",").length);
                    }
                    Integer qFMxNumber = qFMxLength.stream().max(Integer::compareTo).get();
                    if (qFMxNumber == forList2.size()) {
                        blxxxMap.put("is_equidistant", 1);
                    }


                    //==================================加工详情========================
                    //对组内的元素进行二次分组;
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList1 = new ArrayList<>();
                    //多个切法明细
                    for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailsList) {
                        //假如，派工单明细中的切法明细ID有多个，数据要拆开；
                        String momqfbmxids = momptdispatchorderdetail.getMOMQFBMXIDS();
                        if (momqfbmxids.contains(",")) {
                            //存在多段
                            String[] split = momqfbmxids.split(",");
                            for (String s1 : split) {
                                DgMomptdispatchorderdetail momptdispatchorderdetail_new = new DgMomptdispatchorderdetail();
                                BeanUtils.copyProperties(momptdispatchorderdetail, momptdispatchorderdetail_new);
                                momptdispatchorderdetail_new.setMOMQFBMXID(s1);


                                //查询切法明细表;
                                StringBuilder qfmxSql = PartSchedulingSql.findQfMxListSql111(s1);
                                List<DgMomptdispatchorderdetail> forList1 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, qfmxSql.toString());
                                if(forList1 != null && forList1.size() > 0){
                                    momptdispatchorderdetail_new.setQFMXLENGTH(forList1.get(0).getQFMXLENGTH());
                                }


                                dgMomptdispatchorderdetailList1.add(momptdispatchorderdetail_new);
                            }
                        } else {
                            momptdispatchorderdetail.setMOMQFBMXID(momptdispatchorderdetail.getMOMQFBMXIDS());
                            //查询切法明细表;
                            StringBuilder qfmxSql = PartSchedulingSql.findQfMxListSql111(momptdispatchorderdetail.getMOMQFBMXIDS());
                            List<DgMomptdispatchorderdetail> forList1 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, qfmxSql.toString());
                            if(forList1 != null && forList1.size() > 0){
                                momptdispatchorderdetail.setQFMXLENGTH(forList1.get(0).getQFMXLENGTH());
                            }
                            dgMomptdispatchorderdetailList1.add(momptdispatchorderdetail);
                        }
                    }
                    //对组内的元素进行二次分组;
                    for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailList1) {
                        momptdispatchorderdetail.setERFZZD(momptdispatchorderdetail.getBATCHCOMPONENTORDERID() + "DG" + momptdispatchorderdetail.getMOMQFBMXID());
                    }
                    List<Map<String, Object>> task_details_list = new ArrayList<>();
                    Map<String, List<DgMomptdispatchorderdetail>> collect1 = dgMomptdispatchorderdetailList1.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getERFZZD));
                    for (String s1 : collect1.keySet()) {
                        List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailsList111 = collect1.get(s1);
                        DgMomptdispatchorderdetail dgMomptdispatchorderdetail111 = dgMomptdispatchorderdetailsList111.get(0);
                        Map<String, Object> task_details_map = new HashMap<>();
                        //生产订单分批ID
                        //task_details_map.put("task_id", dgMomptdispatchorderdetail111.getBATCHCOMPONENTORDERID());
//                         //是否切换产线0代表否1代表是
//                         //判断生产订单分批下，本次分组号下的所有派工单明细表绑定的产线是否相同，假如不同，则标志则为1，假如相同则0
//                         //根据生产订单分批的ID,查询订单下所有的派工单；判断派工单绑定的工作产线是否一致；
//                         StringBuilder findDisPatchOrderSql = PartSchedulingSql.findDisPatchOrderList(dgMomptdispatchorderdetail.getBATCHCOMPONENTORDERID());
//                         List<DgMomptdispatchorderdetail> forList1 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, findDisPatchOrderSql.toString());
//                         if(forList1 == null || forList1.size() == 0){
//                             throwException("查询不到派工单明细信息!!!", -1);
//                         }
//                         //判断是否有多个产线；
//                         Map<String, List<DgMomptdispatchorderdetail>> collect2 = forList1.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getPRODUCTIONLINEID));
//                         task_details_map.put("is_change",collect2.size() == 1 ? 0 : 1);
                        task_details_map.put("is_change", 0);
                        //计划开始时间
                        //派工单明细表计划开始时间
                        task_details_map.put("start_time", dgMomptdispatchorderdetail111.getPLANDATESTR());
                        //计划结束时间
                        //派工单明细表计划结束时间
                        task_details_map.put("end_time", dgMomptdispatchorderdetail111.getPLANENDDATESTR());
                        //班次
                        task_details_map.put("classes", dgMomptdispatchorderdetail111.getMOMCLASSESNAME());
                        //查询切法明细表,获取当前切法的顺序号;
                        String momqfbmxid = dgMomptdispatchorderdetail111.getMOMQFBMXID();
                        StringBuilder qfbInfoSql = PartSchedulingSql.findQfMxInfoByIDSql(momqfbmxid);
                        DgMomqfmxb instance = JDBCUtils.getInstance(conn, DgMomqfmxb.class, qfbInfoSql.toString());
                        //顺序号(原材料内的顺序号)
                        task_details_map.put("sequence_num", instance.getMOMSEGMENTNUMBER().intValue());

                        //生产订单分批ID
                        task_details_map.put("task_id", dgMomptdispatchorderdetail111.getBATCHCOMPONENTORDERID()+"#"+instance.getMOMSEGMENTNUMBER().intValue());

                        //根据这些条件查询;
                        String plandatestr = dgMomptdispatchorderdetail111.getPLANDATESTR();
                        String planenddatestr = dgMomptdispatchorderdetail111.getPLANENDDATESTR();
                        String qfbid1 = dgMomptdispatchorderdetail.getQFBID();
                        String groupno = dgMomptdispatchorderdetail.getGROUPNO();
                        StringBuilder sqlTJ = PartSchedulingSql.findDgMomptdispatchorderdetailListSqlTJ(plandatestr, planenddatestr, qfbid1, groupno);
                        List<DgMomptdispatchorderdetail> forList1 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, sqlTJ.toString());
                        if (forList1.size() == 1) {
                            task_details_map.put("Loading_Position", 0);
                        } else {
                            Set<String> collect2 = forList1.stream().map(DgMomptdispatchorderdetail::getMOMLINENAME).collect(Collectors.toSet());
                            String collect3 = collect2.stream().collect(Collectors.joining(","));
                            if (collect3.contains("三") && collect3.contains("二")) {
                                task_details_map.put("loading_position", 3);
                            } else {
                                task_details_map.put("loading_position", 2);
                            }
                        }

                        //查询102的工序模版数据;
                        String cj = "102";
                        String ljlb = "管段";
                        StringBuilder gxmbSql = PartSchedulingSql.findGxmbSql(cj, ljlb);
                        List<DgMomPartPlanInfo> forList3 = JDBCUtils.getForList(conn, DgMomPartPlanInfo.class, gxmbSql.toString());
                        if (forList3 == null || forList3.size() == 0) {
                            throwException("102车间的工序模版数据为空!!!", -1);
                        }
                        Map<String, Integer> gxMap = new HashMap<>();
                        for (DgMomPartPlanInfo momPartPlanInfo : forList3) {
                            gxMap.put(momPartPlanInfo.getMOMPROCESSNAME(), 0);
                        }

                        //封装组内的派工单;
                        List<Object> pgd_task_order_list = new ArrayList<>();
                        for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailsList111) {
                            Map<String, Object> pgdMap = new HashMap<>();
                            pgdMap.put("order_id", momptdispatchorderdetail.getID());
                            pgdMap.put("processes", momptdispatchorderdetail.getPROCESSNAME());
                            gxMap.put(momptdispatchorderdetail.getPROCESSNAME(), 1);
                            //加工参数的封装；
                            toMachiningParameter(pgdMap, momptdispatchorderdetail.getPROCESSNAME(), momptdispatchorderdetail,dgMomptdispatchorderdetail111,momlinename,dgMomptdispatchorderdetailsList111);
                            pgd_task_order_list.add(pgdMap);
                        }
                        //循环Map,判断未被占用的工序；
                        for (String s2 : gxMap.keySet()) {
                            if (gxMap.get(s2) == 0) {
                                //该工序未被使用;
                                Map<String, Object> pgdMap = new HashMap<>();
                                pgdMap.put("order_id", "0");
                                pgdMap.put("processes", s2);
                                //加工参数的封装；
                                toMachiningParameter(pgdMap, s2, null,dgMomptdispatchorderdetail111,momlinename,dgMomptdispatchorderdetailsList111);
                                pgd_task_order_list.add(pgdMap);
                            }
                        }
                        task_details_map.put("task_order", pgd_task_order_list);

                        //获取pgd_task_order_list,切管里的长度；
                        for (Object o : pgd_task_order_list) {
                            Map<String, Object> o1 = (Map<String, Object>) o;
                            if(o1.get("processes").equals("切管")){
                                //获取切管的长度
                                Map<String, Object> map = (Map<String, Object>) o1.get("machining");
                                Integer length = Integer.parseInt(map.get("length")+"");
                                task_details_map.put("qglength",length);
                                break;
                            }
                        }


                        task_details_list.add(task_details_map);
                    }


                    // 使用Collections.sort()和自定义Comparator进行排序
                    Collections.sort(task_details_list, new Comparator<Map<String, Object>>() {
                        @Override
                        public int compare(Map<String, Object> map1, Map<String, Object> map2) {
                            // 获取两个Map中"name"键对应的值
                            Integer value1 = Integer.parseInt(map1.get("qglength")+"");
                            Integer value2 = Integer.parseInt(map2.get("qglength")+"");
                            // 根据这些值进行比较。这里我们假设它们都是可比较的，比如String或实现了Comparable接口的对象。
                            // 如果不是，你可能需要使用其他逻辑来确定它们的顺序。
                            return value1.compareTo(value2); // 这里简单地将值转换为字符串并比较
                        }
                    });
                    //移除制定属性;
                    for (Map<String, Object> map : task_details_list) {
                        map.remove("qglength");
                    }


                    blxxxMap.put("task_details", task_details_list);



                    //原材料长度
                    //切法表
                    blxxxMap.put("material_length", dgMomptdispatchorderdetail.getQFBMOMLENGTH());
                    //原材料数量
                    //零件的数量/切法明细ID值
                    blxxxMap.put("material_number", dgMomptdispatchorderdetail.getPARTQUANTITY());


                    if(momlinename.equals("智能备料二线短管加工站")){
                        Map<String, Object> map1 = (Map<String, Object>) task_details_list.get(0);
                        List<Object> list1 = (List<Object>) map1.get("task_order");
                        for (Object o : list1) {
                            Map<String, Object> map2 = (Map<String, Object>) o;
                            if(map2.get("processes").toString().equals("切管")){
                                if(map2.get("order_id").toString().equals("0")){
                                    Map<String, Object> map3 = (Map<String, Object>) map2.get("machining");
                                    //原材料长度
                                    //切法表
                                    blxxxMap.put("material_length", map3.get("length").toString());
                                    blxxxMap.put("material_number", dgMomptdispatchorderdetail.getDISPATCHNUMBER());
                                }
                            }
                        }
                    }
                    qfxf_list.add(blxxxMap);
                }
            } else {
                throwException("没有要下发的派工单明细!!!", -1);
            }

            //保存排产
            String bjids = ids;
            DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
            dgMombjpcglcz.setID(UUID.randomUUID().toString());
            dgMombjpcglcz.setMOMBY1(bjids);
            dgMombjpcglcz.setMOMBY2(bjxxSet.stream().collect(Collectors.joining(",")));
            dgMombjpcglcz.setMOMBY3("自动备料线接口日志");
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMombjpcglcz.setMOMDATASTATE("0");
            dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
            dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
            dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
            //保存
            StringBuilder sql1 =  PartSchedulingSql.saveDgMombjpcglcz();
            int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                    JSONUtils.list2Json(qfxf_list),
                    dgMombjpcglcz.getID(),dgMombjpcglcz.getMOMBY1(),dgMombjpcglcz.getMOMBY2(),dgMombjpcglcz.getMOMBY3(),
                    dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(),dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                    dgMombjpcglcz.getMOMDATASTATE(),dgMombjpcglcz.getMOMPROSCHEDULPER(),dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                    dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
            if(update111 == 0){
                throwException("保存排产时SQL失败!!!", -1);
            }
            //==========================================================================================================
//            //已下发的派工单不能重复下发
//            String idss = dgMomptdispatchorderdetailList.stream()
//                    .map(DgMomptdispatchorderdetail::getDISPATCHORDERID)
//                    .collect(Collectors.joining(","));
//            StringBuilder updateDispatchorderdetailSql = PartSchedulingSql.updateDispatchorderdetailSql(idss);
//            int update = JDBCUtils.update(conn, updateDispatchorderdetailSql.toString());
//            if(update==0){
//                throwException("派工单的排产状态更新失败!!!", -1);
//            }
            //System.out.println(">>>>>>>>>>>>>>>>>>>自动备料线接口下发");
            //System.out.println(">>>>>>>>>>>>>>>>>>>请求参数："+JSONUtils.list2Json(qfxf_list));
            //System.out.println(">>>>>>>>>>>>>>>>>>>自动备料线接口下发");
            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.list2Json(qfxf_list));
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.ESB_ZS+"/"+ConstantAllocation.POSTPRODUCTIONPLANBLX)
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.scada")
                    .addHeader("OperationCode", ConstantAllocation.POSTPRODUCTIONPLANBLX)
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                //System.out.println(">>>>>>>>>>>>>>>>>>>自动备料线接口下发返回结果");
                //System.out.println(">>>>>>>>>>>>>>>>>>>返回结果："+returnDate);
                //System.out.println(">>>>>>>>>>>>>>>>>>>自动备料线接口下发返回结果");
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("data");
                    if(!returnStaute){
                        throwException(map.get("mesg")+"", -1);
                    }
                }else{
                    throwException("集控系统接口异常", -1);
                }
            } catch (IOException e) {
                throwException("集控系统接口异常:"+e.getMessage(), -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功");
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
     * 加工参数的封装；
     * @param pgdmap_p
     * @param processname
     */

    private void toMachiningParameter(Map<String, Object> pgdmap_p, String processname,DgMomptdispatchorderdetail momptdispatchorderdetail, DgMomptdispatchorderdetail dgMomptdispatchorderdetail111,String momlinename,List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailsList111) {
        Map<String, Object> pgdMap = new HashMap<>();
        switch(processname){
            case "切管":
//                if(momlinename.equals("备料2线短管加工站") && momptdispatchorderdetail == null){
//                    pgdMap.put("length",dgMomptdispatchorderdetail111.getQFBMOMLENGTH());
//                }else{
//                    pgdMap.put("length",dgMomptdispatchorderdetail111.getQFBMOMLENGTH());
//                }

                if(momptdispatchorderdetail==null){
                    pgdMap.put("length",dgMomptdispatchorderdetailsList111.get(0).getQFMXLENGTH());
                }else{
                    pgdMap.put("length",momptdispatchorderdetail.getQFMXLENGTH());
                }

                break;
            case "左倒角":
                if(momptdispatchorderdetail==null){
                    pgdMap.put("broove_1",0);
                    pgdMap.put("DK_1","0");
                }else{
                    //左倒角
                    String leftchamfer = momptdispatchorderdetail.getLEFTCHAMFER();
                    if(StringUtils.isNull(leftchamfer)){
                        leftchamfer = "null";
                    }
                    //左内镗
                    String leftinsideboring = momptdispatchorderdetail.getLEFTINSIDEBORING();
                    if(StringUtils.isNull(leftinsideboring)){
                        leftinsideboring = "null";
                    }
                    if(leftchamfer.contains("Ｕ")){
                        pgdMap.put("broove_1",1);
                    }else if(leftchamfer.equals("null") &&  leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",0);
                    }else if(leftchamfer.contains("V") &&  leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",2);
                    }else if(leftchamfer.contains("V") &&  !leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",3);
                    }
                    if(leftinsideboring.equals("null")){
                        pgdMap.put("DK_1","0");
                    }else{
                        pgdMap.put("DK_1",leftinsideboring);
                    }
                }
                break;
            case "右倒角":
                //右倒角
                if(momptdispatchorderdetail == null){
                    pgdMap.put("broove_2",0);
                    pgdMap.put("DK_2","0");
                }else{
                    String rightchamfer = momptdispatchorderdetail.getRIGHTCHAMFER();
                    if(StringUtils.isNull(rightchamfer)){
                        rightchamfer = "null";
                    }
                    //右内镗
                    String rightlnsideboring = momptdispatchorderdetail.getRIGHTLNSIDEBORING();
                    if(StringUtils.isNull(rightlnsideboring)){
                        rightlnsideboring = "null";
                    }
                    if(rightchamfer.contains("Ｕ")){
                        pgdMap.put("broove_2",1);
                    }else if(rightchamfer.equals("null") &&  rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",0);
                    }else if(rightchamfer.contains("V") &&  rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",2);
                    }else if(rightchamfer.contains("V") &&  !rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",3);
                    }
                    if(rightlnsideboring.equals("null")){
                        pgdMap.put("DK_2","0");
                    }else{
                        pgdMap.put("DK_2",rightlnsideboring);
                    }
                }
                break;
            case "左磨光":
                if(momptdispatchorderdetail == null){
                    pgdMap.put("polish_1",0);
                }else{
                    String leftpolish = momptdispatchorderdetail.getLEFTPOLISH();
                    if(StringUtils.isNull(leftpolish)){
                        leftpolish = "null";
                    }
                    if(leftpolish.equals("null")){
                        pgdMap.put("polish_1",0);
                    }else{
                        pgdMap.put("polish_1",1);
                    }
                }
                break;
            case "右磨光":
                if(momptdispatchorderdetail == null){
                    pgdMap.put("polish_2",0);
                }else{
                    String rightpolish = momptdispatchorderdetail.getRIGHTPOLISH();
                    if(StringUtils.isNull(rightpolish)){
                        rightpolish = "null";
                    }
                    if(rightpolish.equals("null")){
                        pgdMap.put("polish_2",0);
                    }else{
                        pgdMap.put("polish_2",1);
                    }
                }
                break;
            default:
                pgdMap.put("DK",0);
                break;
        }
        pgdmap_p.put("machining",pgdMap);
    }



    public AjaxResult findPartPlanProductionSchedulingJL103(DgMombjpcglcz dgMombjpcglcz, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            dgMombjpcglcz.setMOMBY3("自动备料线接口日志103");
            Integer totality = 0;
            StringBuilder sql = PartSchedulingSql.findPartPlanProductionSchedulingJL(dgMombjpcglcz);
            List<DgMombjpcglcz> forList = JDBCUtils.getForList(conn, DgMombjpcglcz.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size()>0){
                List<DgMombjpcglcz> forList1 = JDBCUtils.getForList(conn, DgMombjpcglcz.class,sql.toString());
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

    public AjaxResult findZDHProductionSchedulingJL103(DgMombjpcglcz dgMombjpcglcz, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            dgMombjpcglcz.setMOMBY3("自动焊计划下发集控103");
            Integer totality = 0;
            StringBuilder sql = PartSchedulingSql.findPartPlanProductionSchedulingJL(dgMombjpcglcz);
            List<DgMombjpcglcz> forList = JDBCUtils.getForList(conn, DgMombjpcglcz.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size()>0){
                List<DgMombjpcglcz> forList1 = JDBCUtils.getForList(conn, DgMombjpcglcz.class,sql.toString());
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
    public AjaxResult findPartPlanProductionSchedulingJL(DgMombjpcglcz dgMombjpcglcz, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            dgMombjpcglcz.setMOMBY3("自动备料线接口日志");
            Integer totality = 0;
            StringBuilder sql = PartSchedulingSql.findPartPlanProductionSchedulingJL(dgMombjpcglcz);
            List<DgMombjpcglcz> forList = JDBCUtils.getForList(conn, DgMombjpcglcz.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size()>0){
                List<DgMombjpcglcz> forList1 = JDBCUtils.getForList(conn, DgMombjpcglcz.class,sql.toString());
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

    public AjaxResult findPartSchedulingParamterAndResult(DgMombjpcglcz dgMombjpcglcz) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List resultValues = null;
            String id = dgMombjpcglcz.getID();
            /**
             * 参数类型
             * 1:查看请求参数
             * 2:查看返回结果
             */
            Integer paramtype = dgMombjpcglcz.getPARAMTYPE();
            if(paramtype==1){
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingParamter(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMREQUESTPARAMETER",sql.toString());
                if(instance != null && instance.getMOMREQUESTPARAMETER()!=null){
                    String blobValues = instance.getMOMREQUESTPARAMETER();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues,List.class);
                    }
                }
            }else{
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingResult(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMRETURNRESULT",sql.toString());
                if(instance != null && instance.getMOMRETURNRESULT()!=null){
                    String blobValues = instance.getMOMRETURNRESULT();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues,List.class);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功",resultValues);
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

    public AjaxResult findBendingPlanSchedulingJL(DgMombjpcglcz dgMombjpcglcz, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            dgMombjpcglcz.setMOMBY3("弯管任务接口日志");
            Integer totality = 0;
            StringBuilder sql = PartSchedulingSql.findPartPlanProductionSchedulingJL(dgMombjpcglcz);
            List<DgMombjpcglcz> forList = JDBCUtils.getForList(conn, DgMombjpcglcz.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size()>0){
                List<DgMombjpcglcz> forList1 = JDBCUtils.getForList(conn, DgMombjpcglcz.class,sql.toString());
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


    public AjaxResult findBendingPlanSchedulingParamterAndResult(DgMombjpcglcz dgMombjpcglcz) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List resultValues = null;
            String id = dgMombjpcglcz.getID();
            /**
             * 参数类型
             * 1:查看请求参数
             * 2:查看返回结果
             */
            Integer paramtype = dgMombjpcglcz.getPARAMTYPE();
            if(paramtype==1){
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingParamter(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMREQUESTPARAMETER",sql.toString());
                if(instance != null && instance.getMOMREQUESTPARAMETER()!=null){
                    String blobValues = instance.getMOMREQUESTPARAMETER();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues,List.class);
                    }
                }
            }else{
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingResult(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMRETURNRESULT",sql.toString());
                if(instance != null && instance.getMOMRETURNRESULT()!=null){
                    String blobValues = instance.getMOMRETURNRESULT();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues,List.class);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功",resultValues);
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
     * 组装数据 103  自动备料线:请求集控系统接口
     * @param dgMomPartPlanInfo
     * @return
     */
    public AjaxResult ZF_momToJKPostProductionPlanBLX103(DgMomPartPlanInfo dgMomPartPlanInfo) {
        Connection conn = null;
        List<Map<String,Object>> jkdata = new ArrayList<>();
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //操作的派工单
            List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList_temp  = new ArrayList<>();

            List<DgMomLjwlglpljgqfb> qfbInfoListTemp = new ArrayList<>();
            //查询排料记录主表；
            StringBuilder pljlSql = PartSchedulingSql.findPlJlZBSql(dgMomPartPlanInfo.getID());
            DgMomLjwlglpljgqfb instance = JDBCUtils.getInstance(conn, DgMomLjwlglpljgqfb.class, pljlSql.toString());
            if(instance == null || instance.getMOMPRODUCTIONORDERID() == null){
                throwException("查询异常，找不到部件计划!!!", -1);
            }
            //查询备料计划表；获取开始和结束时间；
            StringBuilder bljhListSql = PartSchedulingSql.findBljhList(instance);
            DgMomlljjjhglbljh instance1 = JDBCUtils.getInstance(conn, DgMomlljjjhglbljh.class, bljhListSql.toString());
            if(instance1 == null || instance1.getID() == null){
                throwException("备料计划未下发!!!", -1);
            }
            //查询该部件计划下所有的管段的派工单
            StringBuilder dispatchOrderDetailSql = PartSchedulingSql.findDispatchOrderListSql(instance);
            List<DgMomptdispatchorderdetail> dispatchOrderDetailList = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, dispatchOrderDetailSql.toString());
            if(dispatchOrderDetailList == null || dispatchOrderDetailList.size() == 0){
                throwException("查询异常，找不到管段的派工单!!!", -1);
            }
            //根据排料的ID查询切法表；
            StringBuilder qfbList = PartSchedulingSql.findQfbListSql(instance,dgMomPartPlanInfo.getQFIDS());
            List<DgMomLjwlglpljgqfb> qfbInfoList = JDBCUtils.getForList(conn, DgMomLjwlglpljgqfb.class, qfbList.toString());
            if(qfbInfoList == null || qfbInfoList.size() == 0){
                throwException("查询异常，找不到切法数据!!!", -1);
            }
            //切法数据拆分;
            for (DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb : qfbInfoList) {

                String mompipesection = dgMomLjwlglpljgqfb.getMOMPIPESECTION();
                String momstockdemand = dgMomLjwlglpljgqfb.getMOMSTOCKDEMAND();
                List<String> splitZs = null;
                String mompracticalpipesection = dgMomLjwlglpljgqfb.getMOMPRACTICALPIPESECTION();
                if(!StringUtils.isEmpty(mompracticalpipesection)){
                    splitZs = new ArrayList<>(Arrays.asList(mompracticalpipesection.split(",")));
                }

                List<String> split = new ArrayList<>(Arrays.asList(mompipesection.split(",")));


                for (int i = 0;i < split.size();i++) {
                    String s = split.get(i);
                    DgMomLjwlglpljgqfb dgmomljwlglpljgqfb = new DgMomLjwlglpljgqfb();
                    String gdlength = s;
                    String momnumber = dgMomLjwlglpljgqfb.getMOMNUMBER();
                    BeanUtils.copyProperties(dgMomLjwlglpljgqfb,dgmomljwlglpljgqfb);
                    dgmomljwlglpljgqfb.setMOMSTOCKDEMAND("0");
                    dgmomljwlglpljgqfb.setGDLENGTH(gdlength);
                    dgmomljwlglpljgqfb.setSCSL(Integer.parseInt(momnumber));
                    if(splitZs != null && splitZs.size() > 0){
                        dgmomljwlglpljgqfb.setREALLENGTH(splitZs.get(i));
                    }else{
                        dgmomljwlglpljgqfb.setREALLENGTH(gdlength);
                    }
                    if(i == split.size()-1){
                        if(momstockdemand != null && momstockdemand.equals("1")){
                            dgmomljwlglpljgqfb.setMOMSTOCKDEMAND("1");
                        }
                    }

                    if(StringUtils.isNotEmpty(dgMomLjwlglpljgqfb.getMOMPURPOSE())){
                        String[] qfyt = dgMomLjwlglpljgqfb.getMOMPURPOSE().split(",");
                        dgmomljwlglpljgqfb.setMOMPURPOSE(qfyt[i]);
                    }

                    qfbInfoListTemp.add(dgmomljwlglpljgqfb);
                }
            }
            //按照切法ID进行分组；
            Map<String, List<DgMomLjwlglpljgqfb>> collect = qfbInfoListTemp.stream().collect(Collectors.groupingBy(DgMomLjwlglpljgqfb::getID));
            for (String s : collect.keySet()) {
                List<DgMomLjwlglpljgqfb> dgMomLjwlglpljgqfbs = collect.get(s);
                Map<String,Object> mapLeve1 = new HashMap<>();
                //计划ID（唯一标识)
                mapLeve1.put("plan_id",s);
                //切法ID号
                mapLeve1.put("plan_task_id",s);


                String[] split111 = instance.getMOMCOMPONENTDRAWINGNO().split(",");
                String part_drawing_no = Arrays.stream(split111).distinct().collect(Collectors.joining(","));

                //部件图号（103多个用，分割）
                mapLeve1.put("part_drawing_no",part_drawing_no);
                //零件图号（103多个用，分割）
                mapLeve1.put("component_no",dgMomLjwlglpljgqfbs.get(0).getMOMCOMPONENTDRAWINGNO());


                //产线ID
                mapLeve1.put("line_id","");
                //产线名称
                mapLeve1.put("line_name","");

                //计划开始时间
                mapLeve1.put("plan_start_time",instance1.getMOMCREATEEDITCREATEDONSTR());
                //计划结束时间
                mapLeve1.put("plan_end_time",instance1.getMOMCOMPETETIMESTR());



                //班次
                mapLeve1.put("classes","");


                //计划生产顺序：1、2、3
                mapLeve1.put("sequence_no",dgMomLjwlglpljgqfbs.get(0).getMOMBY3());


                //零件所属工号（103订单多个用，分割）

                String[] split222 = instance.getMOMJOBNUMBER().split(",");
                String part_no = Arrays.stream(split222).distinct().collect(Collectors.joining(","));
                mapLeve1.put("part_no",part_no);
                //排料主表ID
                mapLeve1.put("discharge_id",instance.getID());
                //原材料材质
                mapLeve1.put("material_quality",dgMomLjwlglpljgqfbs.get(0).getMOMMATERIALQUALITY());
                //原材料外径mm
                mapLeve1.put("outside_diameter",dgMomLjwlglpljgqfbs.get(0).getMOMOUTSIDEDIAMETER());
                //原材料壁厚mm
                mapLeve1.put("wall_thickness",dgMomLjwlglpljgqfbs.get(0).getMOMWALLTHICKNESS());
                //原材料长度mm
                mapLeve1.put("material_length",dgMomLjwlglpljgqfbs.get(0).getMOMLENGTH());
                //原材料数量
                mapLeve1.put("material_number",dgMomLjwlglpljgqfbs.get(0).getMOMNUMBER());
                //是否等距（0否1是）
                mapLeve1.put("is_equidistant",0);
                //切割段数
                mapLeve1.put("cutting_segments_no",dgMomLjwlglpljgqfbs.get(0).getMOMPIPESECTION().split(",").length);
                //======================================================================================================
                List<Map<String,Object>> taskDetailsList = new ArrayList<>();
                int sequence_num = 0;
                //循环切法下不同长度的管段
                for (DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb : dgMomLjwlglpljgqfbs) {
                    sequence_num++;
                    //需求数；1m需要生产10根
                    Integer xqNumber = dgMomLjwlglpljgqfb.getSCSL();

                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList = new ArrayList<>();




                    //根据【材质，规格，长度】查找对应的派工单；//查找派工单;
                    //1、管子长度不为空  合并长度为空 取管子长度  优先级1
                    StringBuilder pgdInfoListSql111 = PartSchedulingSql.findPpDispatchOrderListSql111(dgMomLjwlglpljgqfb,instance);
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList111 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, pgdInfoListSql111.toString());
                    if(dgMomptdispatchorderdetailList111 != null && dgMomptdispatchorderdetailList111.size() > 0){
                        //throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                        dgMomptdispatchorderdetailList.addAll(dgMomptdispatchorderdetailList111);
                    }
                    //2、管子长度不为  合并长度不为空 但是管子长度=合并长度 取管子长度 优先级2
                    //根据【材质，规格，长度】查找对应的派工单；//查找派工单;
                    StringBuilder pgdInfoListSql222 = PartSchedulingSql.findPpDispatchOrderListSql222(dgMomLjwlglpljgqfb,instance,dgMomptdispatchorderdetailList111);
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList222 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, pgdInfoListSql222.toString());
                    if(dgMomptdispatchorderdetailList222 != null || dgMomptdispatchorderdetailList222.size() > 0){
                        //throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                        dgMomptdispatchorderdetailList.addAll(dgMomptdispatchorderdetailList222);
                    }
                    //3、管子长度不为  合并长度不为空 但是管子长度=合并长度 取管子长度 优先级2
                    //根据【材质，规格，长度】查找对应的派工单；//查找派工单;
                    StringBuilder pgdInfoListSql333 = PartSchedulingSql.findPpDispatchOrderListSql333(dgMomLjwlglpljgqfb,instance,dgMomptdispatchorderdetailList111,dgMomptdispatchorderdetailList222);
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList333 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, pgdInfoListSql333.toString());
                    if(dgMomptdispatchorderdetailList333 != null || dgMomptdispatchorderdetailList333.size() > 0){
                        //throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                        dgMomptdispatchorderdetailList.addAll(dgMomptdispatchorderdetailList333);
                    }





                    if(dgMomptdispatchorderdetailList == null || dgMomptdispatchorderdetailList.size() == 0){
                        throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                    }
                    boolean flag = true;
                    //根据生产订单ID分组；
                    Map<String, List<DgMomptdispatchorderdetail>> collect1 = dgMomptdispatchorderdetailList.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getBATCHCOMPONENTORDERID));
                    List<DgMomptdispatchorderdetailPlus> dgMomptdispatchorderdetailPlusList = new ArrayList<>();
                    for (String s1 : collect1.keySet()) {
                        DgMomptdispatchorderdetailPlus dgMomptdispatchorderdetailPlus = new DgMomptdispatchorderdetailPlus();
                        dgMomptdispatchorderdetailPlus.setId(s1);
                        dgMomptdispatchorderdetailPlus.setDispatchnumber(collect1.get(s1).get(0).getDISPATCHNUMBER());
                        dgMomptdispatchorderdetailPlus.setDgmomptdispatchorderdetaillist(collect1.get(s1));
                        dgMomptdispatchorderdetailPlusList.add(dgMomptdispatchorderdetailPlus);
                    }
                    Collections.sort(dgMomptdispatchorderdetailPlusList, new Comparator<DgMomptdispatchorderdetailPlus>() {
                        public int compare(DgMomptdispatchorderdetailPlus s1, DgMomptdispatchorderdetailPlus s2) {
                            /**
                             * 升序排的话就是第一个参数.compareTo(第二个参数);
                             * 降序排的话就是第二个参数.compareTo(第一个参数);
                             */
                            return s2.getDispatchnumber().compareTo(s1.getDispatchnumber());
                        }
                    });


                    for (DgMomptdispatchorderdetailPlus dgMomptdispatchorderdetailPlus : dgMomptdispatchorderdetailPlusList) {
                        if(!flag){
                            break;
                        }
                        List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetails222 = dgMomptdispatchorderdetailPlus.getDgmomptdispatchorderdetaillist();

                        Map<String,Object> mapLeve2 = new HashMap<>();
                        //生产订单分批ID
                        mapLeve2.put("task_id",dgMomptdispatchorderdetails222.get(0).getBATCHCOMPONENTORDERID());
                        //长度
                        mapLeve2.put("length",dgMomLjwlglpljgqfb.getGDLENGTH());

                        //用途
                        mapLeve2.put("pipe_property",dgMomLjwlglpljgqfb.getMOMPURPOSE());

                        //是否切换产线0代表否1代表是）
                        mapLeve2.put("is_change",0);
                        //计划开始时间
                        mapLeve2.put("start_time",instance1.getMOMCREATEEDITCREATEDONSTR());
                        //计划结束时间
                        mapLeve2.put("end_time",instance1.getMOMCOMPETETIMESTR());

//                        //计划开始时间
//                        mapLeve2.put("start_time","2024-04-20");
//                        //计划结束时间
//                        mapLeve2.put("end_time","2024-04-30");

                        //班次
                        mapLeve2.put("classes","");
                        //分组号
                        mapLeve2.put("sequence_num",sequence_num);
                        List<Map<String,Object>> task_order_list = new ArrayList<>();

                        //派工单的计划数;
                        BigDecimal dispatchnumber = dgMomptdispatchorderdetails222.get(0).getDISPATCHNUMBER();
                        //派工单已排产数;
                        BigDecimal momblxfs = dgMomptdispatchorderdetails222.get(0).getMOMBLXFS();
                        if(momblxfs==null){
                            momblxfs = new BigDecimal("0");
                        }
                        //剩余可分配数；
                        int sykfps = dispatchnumber.intValue() - momblxfs.intValue();
                        if(xqNumber <= sykfps){
                            mapLeve2.put("sc_number",xqNumber);
                            //一个生成订单就可以完成
                            for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetails222) {
                                //该派工单即可做完；
                                Map<String,Object> mapLeve3 = new HashMap<>();
                                mapLeve3.put("order_id",dgMomptdispatchorderdetail.getID());
                                mapLeve3.put("processes",dgMomptdispatchorderdetail.getPROCESSNAME());
                                //加工参数的封装；
                                toMachiningParameter103(mapLeve3, dgMomptdispatchorderdetail.getPROCESSNAME(),dgMomptdispatchorderdetail,dgMomLjwlglpljgqfb);
                                task_order_list.add(mapLeve3);
                            }


                            //匹配没有的工序;-------------切管，左右倒角
                            List<String> allGx = new ArrayList<>();
                            allGx.add("切管");
                            allGx.add("左倒角");
                            allGx.add("右倒角");
                            for (Map<String, Object> map : task_order_list) {
                                String processes = map.get("processes").toString();
                                for (String gx : allGx) {
                                    if(gx.equals(processes)){
                                        allGx.remove(gx);
                                        break;
                                    }
                                }
                            }
                            if(allGx != null && allGx.size() > 0){
                                for (String gx : allGx) {
                                    Map<String,Object> mapLeve3 = new HashMap<>();
                                    mapLeve3.put("order_id",null);
                                    mapLeve3.put("processes",gx);
                                    Map<String, Object> pgdMap = new HashMap<>();
                                    pgdMap.put("reallength",0);
                                    pgdMap.put("shortpipe",false);
                                    pgdMap.put("remainder",false);
                                    pgdMap.put("residues",false);
                                    pgdMap.put("length",new BigDecimal("0"));
                                    pgdMap.put("broove_1",0);
                                    pgdMap.put("DK_1","0");
                                    pgdMap.put("broove_2",0);
                                    pgdMap.put("DK_2","0");
                                    mapLeve3.put("machining",pgdMap);
                                    task_order_list.add(mapLeve3);
                                }
                            }


                            flag = false;
                            //更新==================
                            String ispatchorderdetailIds = dgMomptdispatchorderdetails222.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
                            int zxmomblxfs = momblxfs.intValue() + xqNumber.intValue();
                            StringBuilder updatePgdFpsSql = PartSchedulingSql.updatePgdFpsSql(ispatchorderdetailIds);
                            int update = JDBCUtils.update(conn, updatePgdFpsSql.toString(), Double.parseDouble(zxmomblxfs + ""));
                            if(update==0){
                                throwException("更新派工单的下发数量异常!!!", -1);
                            }

                            DgMomptdispatchorderdetail dgMomptdispatchorderdetail_temp = new DgMomptdispatchorderdetail();
                            dgMomptdispatchorderdetail_temp.setID(ispatchorderdetailIds);
                            dgMomptdispatchorderdetail_temp.setQFBMOMNUMBER(xqNumber.toString());
                            dgMomptdispatchorderdetail_temp.setQFBID(s);
                            dgMomptdispatchorderdetailList_temp.add(dgMomptdispatchorderdetail_temp);


                        }else{
                            //需要多个生成订单就可以完成
                            for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetails222) {
                                //该派工单即可做完；
                                Map<String,Object> mapLeve3 = new HashMap<>();
                                mapLeve3.put("order_id",dgMomptdispatchorderdetail.getID());
                                mapLeve3.put("processes",dgMomptdispatchorderdetail.getPROCESSNAME());
                                //加工参数的封装；
                                toMachiningParameter103(mapLeve3, dgMomptdispatchorderdetail.getPROCESSNAME(),dgMomptdispatchorderdetail,dgMomLjwlglpljgqfb);
                                task_order_list.add(mapLeve3);
                            }

                            //匹配没有的工序;-------------切管，左右倒角
                            List<String> allGx = new ArrayList<>();
                            allGx.add("切管");
                            allGx.add("左倒角");
                            allGx.add("右倒角");
                            for (Map<String, Object> map : task_order_list) {
                                String processes = map.get("processes").toString();
                                for (String gx : allGx) {
                                    if(gx.equals(processes)){
                                        allGx.remove(gx);
                                        break;
                                    }
                                }
                            }
                            if(allGx != null && allGx.size() > 0){
                                for (String gx : allGx) {
                                    Map<String,Object> mapLeve3 = new HashMap<>();
                                    mapLeve3.put("order_id",null);
                                    mapLeve3.put("processes",gx);
                                    Map<String, Object> pgdMap = new HashMap<>();
                                    pgdMap.put("reallength",0);
                                    pgdMap.put("shortpipe",false);
                                    pgdMap.put("remainder",false);
                                    pgdMap.put("residues",false);
                                    pgdMap.put("length",new BigDecimal("0"));
                                    pgdMap.put("broove_1",0);
                                    pgdMap.put("DK_1","0");
                                    pgdMap.put("broove_2",0);
                                    pgdMap.put("DK_2","0");
                                    mapLeve3.put("machining",pgdMap);
                                    task_order_list.add(mapLeve3);
                                }
                            }


                            xqNumber = xqNumber - sykfps;
                            mapLeve2.put("sc_number",sykfps);
                            //更新==================
                            String ispatchorderdetailIds = dgMomptdispatchorderdetails222.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
                            StringBuilder updatePgdFpsSql = PartSchedulingSql.updatePgdFpsSql(ispatchorderdetailIds);
                            int update = JDBCUtils.update(conn, updatePgdFpsSql.toString(), Double.parseDouble(dispatchnumber.intValue() + ""));
                            if(update==0){
                                throwException("更新派工单的下发数量异常!!!", -1);
                            }


                            DgMomptdispatchorderdetail dgMomptdispatchorderdetail_temp = new DgMomptdispatchorderdetail();
                            dgMomptdispatchorderdetail_temp.setID(ispatchorderdetailIds);
                            dgMomptdispatchorderdetail_temp.setQFBMOMNUMBER(sykfps+"");
                            dgMomptdispatchorderdetail_temp.setQFBID(s);
                            dgMomptdispatchorderdetailList_temp.add(dgMomptdispatchorderdetail_temp);


                        }


                        //循环task_order_list

                        mapLeve2.put("task_order",task_order_list);
                        taskDetailsList.add(mapLeve2);
                    }

                    if(flag){
                        throwException("管段的切割长度为："+dgMomLjwlglpljgqfb.getGDLENGTH()+"，管段的生产数量为"+dgMomLjwlglpljgqfb.getSCSL()+"的这种任务，匹配的派工单数量不一致", -1);
                    }

                    mapLeve1.put("task_details",taskDetailsList);
                }
                jkdata.add(mapLeve1);
            }

            System.out.println("============================================="+JSONUtils.list2Json(jkdata));

            if(dgMomptdispatchorderdetailList_temp != null && dgMomptdispatchorderdetailList_temp.size() > 0){
                for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetailList_temp) {
                    //保存到备料计划下发记录表中；
                    StringBuilder saveBljhSql = PartSchedulingSql.saveBljhSql(dgMomptdispatchorderdetail);
                    int update = JDBCUtils.update(conn, saveBljhSql.toString());
                    if(update == 0){
                        throwException("按照切法进行备料计划下发，保存操作记录失败！！！", -1);
                    }
                }
            }



            //保存排产
            String bjids = dgMomPartPlanInfo.getID();
            DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
            dgMombjpcglcz.setID(UUID.randomUUID().toString());
            dgMombjpcglcz.setMOMBY1(bjids);
            //dgMombjpcglcz.setMOMBY2();
            dgMombjpcglcz.setMOMBY3("自动备料线接口日志103");
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(dgMomPartPlanInfo.getUSERNAME());
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMombjpcglcz.setMOMDATASTATE("0");
            dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
            dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
            dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
            //保存
            StringBuilder sql1 =  PartSchedulingSql.saveDgMombjpcglcz();
            int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                    JSONUtils.list2Json(jkdata),
                    dgMombjpcglcz.getID(),dgMombjpcglcz.getMOMBY1(),dgMombjpcglcz.getMOMBY2(),dgMombjpcglcz.getMOMBY3(),
                    dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(),dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                    dgMombjpcglcz.getMOMDATASTATE(),dgMombjpcglcz.getMOMPROSCHEDULPER(),dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                    dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
            if(update111 == 0){
                throwException("保存排产时SQL失败!!!", -1);
            }



            //==========================================================================================================
            //已下发的备料计划（排料计划id）不能重复下发
            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.list2Json(jkdata));
            OkHttpClient client = new OkHttpClient.Builder()
                    .callTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .connectTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .readTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .writeTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .build();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.ESB_ZS +"/"+ConstantAllocation.POSTPRODUCTIONPLANBLX103)
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.mom")
                    .addHeader("OperationCode", ConstantAllocation.POSTPRODUCTIONPLANBLX103)
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("data");
                    if(!returnStaute){
                        throwException(map.get("mesg")+"", -1);
                    }
                }else{
                    throwException("集控系统接口异常", -1);
                }
            } catch (IOException e) {
                throwException("集控系统接口异常:"+e.getMessage(), -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            try {
                return AjaxResult.error(e.getAlterErrMessage(),JSONUtils.list2Json(jkdata));
            } catch (JsonProcessingException ex) {
                ex.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            try {
                return AjaxResult.error("系统未知异常，联系管理员！！！",JSONUtils.list2Json(jkdata));
            } catch (JsonProcessingException ex) {
                ex.printStackTrace();
            }
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return null;
    }





    /**
     * 组装数据 103  自动备料线:请求集控系统接口
     * @param dgMomPartPlanInfo
     * @return
     */
    public AjaxResult momToJKPostProductionPlanBLX103(DgMomPartPlanInfo dgMomPartPlanInfo) {
        Connection conn = null;
        List<Map<String,Object>> jkdata = new ArrayList<>();
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //操作的派工单
            List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList_temp  = new ArrayList<>();

            List<DgMomLjwlglpljgqfb> qfbInfoListTemp = new ArrayList<>();
            //查询排料记录主表；
            StringBuilder pljlSql = PartSchedulingSql.findPlJlZBSql(dgMomPartPlanInfo.getID());
            DgMomLjwlglpljgqfb instance = JDBCUtils.getInstance(conn, DgMomLjwlglpljgqfb.class, pljlSql.toString());
            if(instance == null || instance.getMOMPRODUCTIONORDERID() == null){
                throwException("查询异常，找不到部件计划!!!", -1);
            }
            //查询备料计划表；获取开始和结束时间；
            StringBuilder bljhListSql = PartSchedulingSql.findBljhList(instance);
            DgMomlljjjhglbljh instance1 = JDBCUtils.getInstance(conn, DgMomlljjjhglbljh.class, bljhListSql.toString());
            if(instance1 == null || instance1.getID() == null){
                throwException("备料计划未下发!!!", -1);
            }
            //查询该部件计划下所有的管段的派工单
            StringBuilder dispatchOrderDetailSql = PartSchedulingSql.findDispatchOrderListSql(instance);
            List<DgMomptdispatchorderdetail> dispatchOrderDetailList = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, dispatchOrderDetailSql.toString());
            if(dispatchOrderDetailList == null || dispatchOrderDetailList.size() == 0){
                throwException("查询异常，找不到管段的派工单!!!", -1);
            }
            //根据排料的ID查询切法表；
            StringBuilder qfbList = PartSchedulingSql.findQfbListSql(instance,dgMomPartPlanInfo.getQFIDS());
            List<DgMomLjwlglpljgqfb> qfbInfoList = JDBCUtils.getForList(conn, DgMomLjwlglpljgqfb.class, qfbList.toString());
            if(qfbInfoList == null || qfbInfoList.size() == 0){
                throwException("查询异常，找不到切法数据!!!", -1);
            }
            //切法数据拆分;
            for (DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb : qfbInfoList) {

                String mompipesection = dgMomLjwlglpljgqfb.getMOMPIPESECTION();
                String momstockdemand = dgMomLjwlglpljgqfb.getMOMSTOCKDEMAND();
                List<String> splitZs = null;
                String mompracticalpipesection = dgMomLjwlglpljgqfb.getMOMPRACTICALPIPESECTION();
                if(!StringUtils.isEmpty(mompracticalpipesection)){
                    splitZs = new ArrayList<>(Arrays.asList(mompracticalpipesection.split(",")));
                }

                List<String> split = new ArrayList<>(Arrays.asList(mompipesection.split(",")));


                for (int i = 0;i < split.size();i++) {
                    String s = split.get(i);
                    DgMomLjwlglpljgqfb dgmomljwlglpljgqfb = new DgMomLjwlglpljgqfb();
                    String gdlength = s;
                    String momnumber = dgMomLjwlglpljgqfb.getMOMNUMBER();
                    BeanUtils.copyProperties(dgMomLjwlglpljgqfb,dgmomljwlglpljgqfb);
                    dgmomljwlglpljgqfb.setMOMSTOCKDEMAND("0");
                    dgmomljwlglpljgqfb.setGDLENGTH(gdlength);
                    dgmomljwlglpljgqfb.setSCSL(Integer.parseInt(momnumber));
                    if(splitZs != null && splitZs.size() > 0){
                        dgmomljwlglpljgqfb.setREALLENGTH(splitZs.get(i));
                    }else{
                        dgmomljwlglpljgqfb.setREALLENGTH(gdlength);
                    }
                    if(i == split.size()-1){
                        if(momstockdemand != null && momstockdemand.equals("1")){
                            dgmomljwlglpljgqfb.setMOMSTOCKDEMAND("1");
                        }
                    }

                    if(StringUtils.isNotEmpty(dgMomLjwlglpljgqfb.getMOMPURPOSE())){
                        String[] qfyt = dgMomLjwlglpljgqfb.getMOMPURPOSE().split(",");
                        dgmomljwlglpljgqfb.setMOMPURPOSE(qfyt[i]);
                    }

                    qfbInfoListTemp.add(dgmomljwlglpljgqfb);
                }
            }
            //按照切法ID进行分组；
            Map<String, List<DgMomLjwlglpljgqfb>> collect = qfbInfoListTemp.stream().collect(Collectors.groupingBy(DgMomLjwlglpljgqfb::getID));
            for (String s : collect.keySet()) {
                List<DgMomLjwlglpljgqfb> dgMomLjwlglpljgqfbs = collect.get(s);
                Map<String,Object> mapLeve1 = new HashMap<>();
                //计划ID（唯一标识)
                mapLeve1.put("plan_id",s);
                //切法ID号
                mapLeve1.put("plan_task_id",s);


                String[] split111 = instance.getMOMCOMPONENTDRAWINGNO().split(",");
                String part_drawing_no = Arrays.stream(split111).distinct().collect(Collectors.joining(","));

                //部件图号（103多个用，分割）
                mapLeve1.put("part_drawing_no",part_drawing_no);
                //零件图号（103多个用，分割）
                mapLeve1.put("component_no",dgMomLjwlglpljgqfbs.get(0).getMOMCOMPONENTDRAWINGNO());


                //产线ID
                mapLeve1.put("line_id","");
                //产线名称
                mapLeve1.put("line_name","");

                //计划开始时间
                mapLeve1.put("plan_start_time",instance1.getMOMCREATEEDITCREATEDONSTR());
                //计划结束时间
                mapLeve1.put("plan_end_time",instance1.getMOMCOMPETETIMESTR());



                //班次
                mapLeve1.put("classes","");


                //计划生产顺序：1、2、3
                mapLeve1.put("sequence_no",dgMomLjwlglpljgqfbs.get(0).getMOMBY3());


                //零件所属工号（103订单多个用，分割）

                String[] split222 = instance.getMOMJOBNUMBER().split(",");
                String part_no = Arrays.stream(split222).distinct().collect(Collectors.joining(","));
                mapLeve1.put("part_no",part_no);
                //排料主表ID
                mapLeve1.put("discharge_id",instance.getID());
                //原材料材质
                mapLeve1.put("material_quality",dgMomLjwlglpljgqfbs.get(0).getMOMMATERIALQUALITY());
                //原材料外径mm
                mapLeve1.put("outside_diameter",dgMomLjwlglpljgqfbs.get(0).getMOMOUTSIDEDIAMETER());
                //原材料壁厚mm
                mapLeve1.put("wall_thickness",dgMomLjwlglpljgqfbs.get(0).getMOMWALLTHICKNESS());
                //原材料长度mm
                mapLeve1.put("material_length",dgMomLjwlglpljgqfbs.get(0).getMOMLENGTH());
                //原材料数量
                mapLeve1.put("material_number",dgMomLjwlglpljgqfbs.get(0).getMOMNUMBER());
                //是否等距（0否1是）
                mapLeve1.put("is_equidistant",0);
                //切割段数
                mapLeve1.put("cutting_segments_no",dgMomLjwlglpljgqfbs.get(0).getMOMPIPESECTION().split(",").length);
                //======================================================================================================
                List<Map<String,Object>> taskDetailsList = new ArrayList<>();
                int sequence_num = 0;
                //循环切法下不同长度的管段
                for (DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb : dgMomLjwlglpljgqfbs) {
                    sequence_num++;
                    //需求数；1m需要生产10根
                    Integer xqNumber = dgMomLjwlglpljgqfb.getSCSL();

                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList = new ArrayList<>();

                    //根据【材质，规格，长度】查找对应的派工单；//查找派工单;
                    //1、管子长度不为空  合并长度为空 取管子长度  优先级1
                    StringBuilder pgdInfoListSql111 = PartSchedulingSql.findPpDispatchOrderListSql111(dgMomLjwlglpljgqfb,instance);
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList111 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, pgdInfoListSql111.toString());
                    if(dgMomptdispatchorderdetailList111 != null && dgMomptdispatchorderdetailList111.size() > 0){
                        //throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                        dgMomptdispatchorderdetailList.addAll(dgMomptdispatchorderdetailList111);
                    }
                    //2、管子长度不为  合并长度不为空 但是管子长度=合并长度 取管子长度 优先级2
                    //根据【材质，规格，长度】查找对应的派工单；//查找派工单;
                    StringBuilder pgdInfoListSql222 = PartSchedulingSql.findPpDispatchOrderListSql222(dgMomLjwlglpljgqfb,instance,dgMomptdispatchorderdetailList111);
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList222 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, pgdInfoListSql222.toString());
                    if(dgMomptdispatchorderdetailList222 != null || dgMomptdispatchorderdetailList222.size() > 0){
                        //throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                        dgMomptdispatchorderdetailList.addAll(dgMomptdispatchorderdetailList222);
                    }
                    //3、管子长度不为  合并长度不为空 但是管子长度=合并长度 取管子长度 优先级2
                    //根据【材质，规格，长度】查找对应的派工单；//查找派工单;
                    StringBuilder pgdInfoListSql333 = PartSchedulingSql.findPpDispatchOrderListSql333(dgMomLjwlglpljgqfb,instance,dgMomptdispatchorderdetailList111,dgMomptdispatchorderdetailList222);
                    List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList333 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, pgdInfoListSql333.toString());
                    if(dgMomptdispatchorderdetailList333 != null || dgMomptdispatchorderdetailList333.size() > 0){
                        //throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                        dgMomptdispatchorderdetailList.addAll(dgMomptdispatchorderdetailList333);
                    }
                    if(dgMomptdispatchorderdetailList == null || dgMomptdispatchorderdetailList.size() == 0){
                        throwException("根据【材质，规格，长度】找不到对应的派工单!!!"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"=="+dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS()+"=="+dgMomLjwlglpljgqfb.getGDLENGTH(), -1);
                    }
                    boolean flag = true;
                    //根据生产订单ID分组；
                    Map<String, List<DgMomptdispatchorderdetail>> collect1 = dgMomptdispatchorderdetailList.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getBATCHCOMPONENTORDERID));
                    List<DgMomptdispatchorderdetailPlus> dgMomptdispatchorderdetailPlusList = new ArrayList<>();
                    for (String s1 : collect1.keySet()) {
                        DgMomptdispatchorderdetailPlus dgMomptdispatchorderdetailPlus = new DgMomptdispatchorderdetailPlus();
                        dgMomptdispatchorderdetailPlus.setId(s1);
                        dgMomptdispatchorderdetailPlus.setDispatchnumber(collect1.get(s1).get(0).getDISPATCHNUMBER());
                        dgMomptdispatchorderdetailPlus.setDgmomptdispatchorderdetaillist(collect1.get(s1));
                        dgMomptdispatchorderdetailPlusList.add(dgMomptdispatchorderdetailPlus);
                    }
                    Collections.sort(dgMomptdispatchorderdetailPlusList, new Comparator<DgMomptdispatchorderdetailPlus>() {
                        public int compare(DgMomptdispatchorderdetailPlus s1, DgMomptdispatchorderdetailPlus s2) {
                            /**
                             * 升序排的话就是第一个参数.compareTo(第二个参数);
                             * 降序排的话就是第二个参数.compareTo(第一个参数);
                             */
                            return s2.getDispatchnumber().compareTo(s1.getDispatchnumber());
                        }
                    });


                    for (DgMomptdispatchorderdetailPlus dgMomptdispatchorderdetailPlus : dgMomptdispatchorderdetailPlusList) {
                        if(!flag){
                            break;
                        }
                        List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetails222 = dgMomptdispatchorderdetailPlus.getDgmomptdispatchorderdetaillist();

                        Map<String,Object> mapLeve2 = new HashMap<>();
                        //生产订单分批ID
                        mapLeve2.put("task_id",dgMomptdispatchorderdetails222.get(0).getBATCHCOMPONENTORDERID());
                        //长度
                        mapLeve2.put("length",dgMomLjwlglpljgqfb.getGDLENGTH());



                        //用途
                        mapLeve2.put("pipe_property",dgMomLjwlglpljgqfb.getMOMPURPOSE());


                        //是否切换产线0代表否1代表是）
                        mapLeve2.put("is_change",0);
                        //计划开始时间
                        mapLeve2.put("start_time",instance1.getMOMCREATEEDITCREATEDONSTR());
                        //计划结束时间
                        mapLeve2.put("end_time",instance1.getMOMCOMPETETIMESTR());

//                        //计划开始时间
//                        mapLeve2.put("start_time","2024-04-20");
//                        //计划结束时间
//                        mapLeve2.put("end_time","2024-04-30");

                        //班次
                        mapLeve2.put("classes","");
                        //分组号
                        mapLeve2.put("sequence_num",sequence_num);
                        List<Map<String,Object>> task_order_list = new ArrayList<>();

                        //派工单的计划数;
                        BigDecimal dispatchnumber = dgMomptdispatchorderdetails222.get(0).getDISPATCHNUMBER();
                        //派工单已排产数;
                        BigDecimal momblxfs = dgMomptdispatchorderdetails222.get(0).getMOMBLXFS();
                        if(momblxfs==null){
                            momblxfs = new BigDecimal("0");
                        }
                        //剩余可分配数；
                        int sykfps = dispatchnumber.intValue() - momblxfs.intValue();
                        if(xqNumber <= sykfps){
                            mapLeve2.put("sc_number",xqNumber);
                            //一个生成订单就可以完成
                            for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetails222) {
                                //该派工单即可做完；
                                Map<String,Object> mapLeve3 = new HashMap<>();
                                mapLeve3.put("order_id",dgMomptdispatchorderdetail.getID());
                                mapLeve3.put("processes",dgMomptdispatchorderdetail.getPROCESSNAME());
                                //加工参数的封装；
                                toMachiningParameter103(mapLeve3, dgMomptdispatchorderdetail.getPROCESSNAME(),dgMomptdispatchorderdetail,dgMomLjwlglpljgqfb);
                                task_order_list.add(mapLeve3);
                            }


                            //匹配没有的工序;-------------切管，左右倒角
                            List<String> allGx = new ArrayList<>();
                            allGx.add("切管");
                            allGx.add("左倒角");
                            allGx.add("右倒角");
                            for (Map<String, Object> map : task_order_list) {
                                String processes = map.get("processes").toString();
                                for (String gx : allGx) {
                                    if(gx.equals(processes)){
                                        allGx.remove(gx);
                                        break;
                                    }
                                }
                            }
                            if(allGx != null && allGx.size() > 0){
                                for (String gx : allGx) {
                                    Map<String,Object> mapLeve3 = new HashMap<>();
                                    mapLeve3.put("order_id",null);
                                    mapLeve3.put("processes",gx);
                                    Map<String, Object> pgdMap = new HashMap<>();
                                    pgdMap.put("reallength",0);
                                    pgdMap.put("shortpipe",false);
                                    pgdMap.put("remainder",false);
                                    pgdMap.put("residues",false);
                                    pgdMap.put("length",new BigDecimal("0"));
                                    pgdMap.put("broove_1",0);
                                    pgdMap.put("DK_1","0");
                                    pgdMap.put("broove_2",0);
                                    pgdMap.put("DK_2","0");
                                    mapLeve3.put("machining",pgdMap);
                                    task_order_list.add(mapLeve3);
                                }
                            }


                            flag = false;
                            //更新==================
                            String ispatchorderdetailIds = dgMomptdispatchorderdetails222.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
                            int zxmomblxfs = momblxfs.intValue() + xqNumber.intValue();
                            StringBuilder updatePgdFpsSql = PartSchedulingSql.updatePgdFpsSql(ispatchorderdetailIds);
                            int update = JDBCUtils.update(conn, updatePgdFpsSql.toString(), Double.parseDouble(zxmomblxfs + ""));
                            if(update==0){
                                throwException("更新派工单的下发数量异常!!!", -1);
                            }

                            DgMomptdispatchorderdetail dgMomptdispatchorderdetail_temp = new DgMomptdispatchorderdetail();
                            dgMomptdispatchorderdetail_temp.setID(ispatchorderdetailIds);
                            dgMomptdispatchorderdetail_temp.setQFBMOMNUMBER(xqNumber.toString());
                            dgMomptdispatchorderdetail_temp.setQFBID(s);
                            dgMomptdispatchorderdetailList_temp.add(dgMomptdispatchorderdetail_temp);


                        }else{
                            //需要多个生成订单就可以完成
                            for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetails222) {
                                //该派工单即可做完；
                                Map<String,Object> mapLeve3 = new HashMap<>();
                                mapLeve3.put("order_id",dgMomptdispatchorderdetail.getID());
                                mapLeve3.put("processes",dgMomptdispatchorderdetail.getPROCESSNAME());
                                //加工参数的封装；
                                toMachiningParameter103(mapLeve3, dgMomptdispatchorderdetail.getPROCESSNAME(),dgMomptdispatchorderdetail,dgMomLjwlglpljgqfb);
                                task_order_list.add(mapLeve3);
                            }

                            //匹配没有的工序;-------------切管，左右倒角
                            List<String> allGx = new ArrayList<>();
                            allGx.add("切管");
                            allGx.add("左倒角");
                            allGx.add("右倒角");
                            for (Map<String, Object> map : task_order_list) {
                                String processes = map.get("processes").toString();
                                for (String gx : allGx) {
                                    if(gx.equals(processes)){
                                        allGx.remove(gx);
                                        break;
                                    }
                                }
                            }
                            if(allGx != null && allGx.size() > 0){
                                for (String gx : allGx) {
                                    Map<String,Object> mapLeve3 = new HashMap<>();
                                    mapLeve3.put("order_id",null);
                                    mapLeve3.put("processes",gx);
                                    Map<String, Object> pgdMap = new HashMap<>();
                                    pgdMap.put("reallength",0);
                                    pgdMap.put("shortpipe",false);
                                    pgdMap.put("remainder",false);
                                    pgdMap.put("residues",false);
                                    pgdMap.put("length",new BigDecimal("0"));
                                    pgdMap.put("broove_1",0);
                                    pgdMap.put("DK_1","0");
                                    pgdMap.put("broove_2",0);
                                    pgdMap.put("DK_2","0");
                                    mapLeve3.put("machining",pgdMap);
                                    task_order_list.add(mapLeve3);
                                }
                            }


                            xqNumber = xqNumber - sykfps;
                            mapLeve2.put("sc_number",sykfps);
                            //更新==================
                            String ispatchorderdetailIds = dgMomptdispatchorderdetails222.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
                            StringBuilder updatePgdFpsSql = PartSchedulingSql.updatePgdFpsSql(ispatchorderdetailIds);
                            int update = JDBCUtils.update(conn, updatePgdFpsSql.toString(), Double.parseDouble(dispatchnumber.intValue() + ""));
                            if(update==0){
                                throwException("更新派工单的下发数量异常!!!", -1);
                            }


                            DgMomptdispatchorderdetail dgMomptdispatchorderdetail_temp = new DgMomptdispatchorderdetail();
                            dgMomptdispatchorderdetail_temp.setID(ispatchorderdetailIds);
                            dgMomptdispatchorderdetail_temp.setQFBMOMNUMBER(sykfps+"");
                            dgMomptdispatchorderdetail_temp.setQFBID(s);
                            dgMomptdispatchorderdetailList_temp.add(dgMomptdispatchorderdetail_temp);


                        }


                        //循环task_order_list

                        mapLeve2.put("task_order",task_order_list);
                        taskDetailsList.add(mapLeve2);
                    }

                    if(flag){
                        throwException("管段的切割长度为："+dgMomLjwlglpljgqfb.getGDLENGTH()+"，管段的生产数量为"+dgMomLjwlglpljgqfb.getSCSL()+"的这种任务，匹配的派工单数量不一致", -1);
                    }

                    mapLeve1.put("task_details",taskDetailsList);
                }
                jkdata.add(mapLeve1);
            }


            System.out.println("============================================="+JSONUtils.list2Json(jkdata));

            if(dgMomptdispatchorderdetailList_temp != null && dgMomptdispatchorderdetailList_temp.size() > 0){
                for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetailList_temp) {
                    //保存到备料计划下发记录表中；
                    StringBuilder saveBljhSql = PartSchedulingSql.saveBljhSql(dgMomptdispatchorderdetail);
                    int update = JDBCUtils.update(conn, saveBljhSql.toString());
                    if(update == 0){
                        throwException("按照切法进行备料计划下发，保存操作记录失败！！！", -1);
                    }
                }
            }



            //保存排产
            String bjids = dgMomPartPlanInfo.getID();
            DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
            dgMombjpcglcz.setID(UUID.randomUUID().toString());
            dgMombjpcglcz.setMOMBY1(bjids);
            //dgMombjpcglcz.setMOMBY2();
            dgMombjpcglcz.setMOMBY3("自动备料线接口日志103");
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(dgMomPartPlanInfo.getUSERNAME());
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMombjpcglcz.setMOMDATASTATE("0");
            dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
            dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
            dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
            //保存
            StringBuilder sql1 =  PartSchedulingSql.saveDgMombjpcglcz();
            int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                    JSONUtils.list2Json(jkdata),
                    dgMombjpcglcz.getID(),dgMombjpcglcz.getMOMBY1(),dgMombjpcglcz.getMOMBY2(),dgMombjpcglcz.getMOMBY3(),
                    dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(),dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                    dgMombjpcglcz.getMOMDATASTATE(),dgMombjpcglcz.getMOMPROSCHEDULPER(),dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                    dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
            if(update111 == 0){
                throwException("保存排产时SQL失败!!!", -1);
            }


            //==========================================================================================================
            //已下发的备料计划（排料计划id）不能重复下发
            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.list2Json(jkdata));
            OkHttpClient client = new OkHttpClient.Builder()
                    .callTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .connectTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .readTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .writeTimeout(1000*60*3, TimeUnit.MILLISECONDS)
                    .build();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.ESB_ZS +"/"+ConstantAllocation.POSTPRODUCTIONPLANBLX103)
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.mom")
                    .addHeader("OperationCode", ConstantAllocation.POSTPRODUCTIONPLANBLX103)
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("data");
                    if(!returnStaute){
                        throwException(map.get("mesg")+"", -1);
                    }
                }else{
                    throwException("集控系统接口异常", -1);
                }
            } catch (IOException e) {
                throwException("集控系统接口异常:"+e.getMessage(), -1);
            }

            conn.commit();
            return AjaxResult.success("操作成功");

        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            try {
                return AjaxResult.error(e.getAlterErrMessage(),JSONUtils.list2Json(jkdata));
            } catch (JsonProcessingException ex) {
                ex.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            try {
                return AjaxResult.error("系统未知异常，联系管理员！！！",JSONUtils.list2Json(jkdata));
            } catch (JsonProcessingException ex) {
                ex.printStackTrace();
            }
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return null;
    }


    /**
     * 加工参数的封装；
     * @param pgdmap_p
     * @param processname
     */

    private void  toMachiningParameter103(Map<String, Object> pgdmap_p,
                                          String processname,
                                          DgMomptdispatchorderdetail momptdispatchorderdetail,DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb) {
        Map<String, Object> pgdMap = new HashMap<>();

        //reallength	int	    是	需要切割的实际长度,单位mm
        //shortpipe	    bool	是	是否短管
        //remainder	    bool	是	是否余料
        //residues	    bool	是	是否残料



        if(Double.parseDouble(dgMomLjwlglpljgqfb.getREALLENGTH()) > 1200.00){
            pgdMap.put("shortpipe",false);
        } else {
            pgdMap.put("shortpipe",true);
        }
        if(dgMomLjwlglpljgqfb.getMOMSTOCKDEMAND().equals("1")){
            pgdMap.put("remainder",true);
        }else{
            pgdMap.put("remainder",false);
        }

        pgdMap.put("residues",false);

        switch(processname){
            case "切管":
                pgdMap.put("reallength",Double.parseDouble(dgMomLjwlglpljgqfb.getREALLENGTH()));
                pgdMap.put("broove_1",0);
                pgdMap.put("DK_1","0");
                pgdMap.put("broove_2",0);
                pgdMap.put("DK_2","0");
                if(momptdispatchorderdetail==null){
                    pgdMap.put("length",new BigDecimal("0"));
                }else{
                    if(momptdispatchorderdetail.getMERGELENGTH() != null && !momptdispatchorderdetail.getMERGELENGTH().equals("")){
                        pgdMap.put("length",new BigDecimal(momptdispatchorderdetail.getMERGELENGTH()));
                    }else{
                        pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
                    }

                }
                break;
            case "左倒角":
                pgdMap.put("reallength",0);
                //pgdMap.put("length",new BigDecimal("0"));
                if(momptdispatchorderdetail==null){
                    pgdMap.put("length",new BigDecimal("0"));
                }else{
                    if(momptdispatchorderdetail.getMERGELENGTH() != null && !momptdispatchorderdetail.getMERGELENGTH().equals("")){
                        pgdMap.put("length",new BigDecimal(momptdispatchorderdetail.getMERGELENGTH()));
                    }else{
                        pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
                    }
                }


                pgdMap.put("broove_2",0);
                pgdMap.put("DK_2","0");

                if(momptdispatchorderdetail==null){
                    pgdMap.put("broove_1",0);
                    pgdMap.put("DK_1","0");
                }else{
                    //U,35°
                    //左倒角
                    String leftchamfer = momptdispatchorderdetail.getLEFTCHAMFER();
                    if(StringUtils.isNull(leftchamfer)){
                        leftchamfer = "null";
                        pgdMap.put("broove_1",0);
                    }
                    if(leftchamfer.contains("U")){
                        pgdMap.put("broove_1",1);
                    }else if(leftchamfer.contains("V")){
                        pgdMap.put("broove_1",2);
                    }
                    pgdMap.put("DK_1","0");
                }
                break;
            case "右倒角":
                pgdMap.put("reallength",0);
                //pgdMap.put("length",new BigDecimal("0"));
                if(momptdispatchorderdetail==null){
                    pgdMap.put("length",new BigDecimal("0"));
                }else{
                    if(momptdispatchorderdetail.getMERGELENGTH() != null && !momptdispatchorderdetail.getMERGELENGTH().equals("")){
                        pgdMap.put("length",new BigDecimal(momptdispatchorderdetail.getMERGELENGTH()));
                    }else{
                        pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
                    }

                }


                pgdMap.put("broove_1",0);
                pgdMap.put("DK_1","0");
                //右倒角
                if(momptdispatchorderdetail == null){
                    pgdMap.put("broove_2",0);
                    pgdMap.put("DK_2","0");
                }else{
                    String rightchamfer = momptdispatchorderdetail.getRIGHTCHAMFER();
                    if(StringUtils.isNull(rightchamfer)){
                        rightchamfer = "null";
                        pgdMap.put("broove_2",0);
                    }
                    if(rightchamfer.contains("U")){
                        pgdMap.put("broove_2",1);
                    }else if(rightchamfer.contains("V")){
                        pgdMap.put("broove_2",2);
                    }
                    pgdMap.put("DK_2","0");
                }
                break;
            case "左磨光":
                if(momptdispatchorderdetail == null){
                    pgdMap.put("polish_1",0);
                }else{
                    String leftpolish = momptdispatchorderdetail.getLEFTPOLISH();
                    if(StringUtils.isNull(leftpolish)){
                        leftpolish = "null";
                    }
                    if(leftpolish.equals("null")){
                        pgdMap.put("polish_1",0);
                    }else{
                        pgdMap.put("polish_1",1);
                    }
                }
                break;
            case "右磨光":
                if(momptdispatchorderdetail == null){
                    pgdMap.put("polish_2",0);
                }else{
                    String rightpolish = momptdispatchorderdetail.getRIGHTPOLISH();
                    if(StringUtils.isNull(rightpolish)){
                        rightpolish = "null";
                    }
                    if(rightpolish.equals("null")){
                        pgdMap.put("polish_2",0);
                    }else{
                        pgdMap.put("polish_2",1);
                    }
                }
                break;
            default:
                pgdMap = null;
                break;
        }
        pgdmap_p.put("machining",pgdMap);
    }




//    /**
//     * 加工参数的封装；
//     * @param pgdmap_p
//     * @param processname
//     */
//
//    private void  toMachiningParameter103(Map<String, Object> pgdmap_p,
//                                          String processname,
//                                          DgMomptdispatchorderdetail momptdispatchorderdetail,DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb) {
//        Map<String, Object> pgdMap = new HashMap<>();
//        //reallength	int	    是	需要切割的实际长度,单位mm
//        //shortpipe	    bool	是	是否短管
//        //remainder	    bool	是	是否余料
//        //residues	    bool	是	是否残料
//        pgdMap.put("reallength",Integer.parseInt(dgMomLjwlglpljgqfb.getREALLENGTH()));
//        if(Integer.parseInt(dgMomLjwlglpljgqfb.getREALLENGTH()) > 1200){
//            pgdMap.put("shortpipe",false);
//        } else {
//            pgdMap.put("shortpipe",true);
//        }
//        if(dgMomLjwlglpljgqfb.getMOMSTOCKDEMAND().equals("1")){
//            pgdMap.put("remainder",true);
//        }else{
//            pgdMap.put("remainder",false);
//        }
//
//        pgdMap.put("residues",false);
//
//        switch(processname){
//            case "切管":
//                pgdMap.put("broove_1",0);
//                pgdMap.put("DK_1","0");
//                pgdMap.put("broove_2",0);
//                pgdMap.put("DK_2","0");
//                if(momptdispatchorderdetail==null){
//                    pgdMap.put("length",new BigDecimal("0"));
//                }else{
//                    if(momptdispatchorderdetail.getMERGELENGTH() != null && !momptdispatchorderdetail.getMERGELENGTH().equals("")){
//                        pgdMap.put("length",new BigDecimal(momptdispatchorderdetail.getMERGELENGTH()));
//                    }else{
//                        pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
//                    }
//                }
//                break;
//            case "左倒角":
//
//                pgdMap.put("reallength",0);
//
//                pgdMap.put("length",new BigDecimal("0"));
//
//                if(momptdispatchorderdetail==null){
//                    pgdMap.put("length",new BigDecimal("0"));
//                }else{
//                    if(momptdispatchorderdetail.getMERGELENGTH() != null && !momptdispatchorderdetail.getMERGELENGTH().equals("")){
//                        pgdMap.put("length",new BigDecimal(momptdispatchorderdetail.getMERGELENGTH()));
//                    }else{
//                        pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
//                    }
//                }
//
//                pgdMap.put("broove_2",0);
//                pgdMap.put("DK_2","0");
//
//                if(momptdispatchorderdetail==null){
//                    pgdMap.put("broove_1",0);
//                    pgdMap.put("DK_1","0");
//                }else{
//                    //U,35°
//                    //左倒角
//                    String leftchamfer = momptdispatchorderdetail.getLEFTCHAMFER();
//                    if(StringUtils.isNull(leftchamfer)){
//                        leftchamfer = "null";
//                        pgdMap.put("broove_1",0);
//                    }
//                    if(leftchamfer.contains("U")){
//                        pgdMap.put("broove_1",1);
//                    }else if(leftchamfer.contains("V")){
//                        pgdMap.put("broove_1",2);
//                    }
//                    pgdMap.put("DK_1","0");
//                }
//                break;
//            case "右倒角":
//                pgdMap.put("reallength",0);
//
//
//                pgdMap.put("length",new BigDecimal("0"));
//                if(momptdispatchorderdetail==null){
//                    pgdMap.put("length",new BigDecimal("0"));
//                }else{
//                    if(momptdispatchorderdetail.getMERGELENGTH() != null && !momptdispatchorderdetail.getMERGELENGTH().equals("")){
//                        pgdMap.put("length",new BigDecimal(momptdispatchorderdetail.getMERGELENGTH()));
//                    }else{
//                        pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
//                    }
//                }
//                pgdMap.put("broove_1",0);
//                pgdMap.put("DK_1","0");
//                //右倒角
//                if(momptdispatchorderdetail == null){
//                    pgdMap.put("broove_2",0);
//                    pgdMap.put("DK_2","0");
//                }else{
//                    String rightchamfer = momptdispatchorderdetail.getRIGHTCHAMFER();
//                    if(StringUtils.isNull(rightchamfer)){
//                        rightchamfer = "null";
//                        pgdMap.put("broove_2",0);
//                    }
//                    if(rightchamfer.contains("U")){
//                        pgdMap.put("broove_2",1);
//                    }else if(rightchamfer.contains("V")){
//                        pgdMap.put("broove_2",2);
//                    }
//                    pgdMap.put("DK_2","0");
//                }
//                break;
//            case "左磨光":
//                if(momptdispatchorderdetail == null){
//                    pgdMap.put("polish_1",0);
//                }else{
//                    String leftpolish = momptdispatchorderdetail.getLEFTPOLISH();
//                    if(StringUtils.isNull(leftpolish)){
//                        leftpolish = "null";
//                    }
//                    if(leftpolish.equals("null")){
//                        pgdMap.put("polish_1",0);
//                    }else{
//                        pgdMap.put("polish_1",1);
//                    }
//                }
//                break;
//            case "右磨光":
//                if(momptdispatchorderdetail == null){
//                    pgdMap.put("polish_2",0);
//                }else{
//                    String rightpolish = momptdispatchorderdetail.getRIGHTPOLISH();
//                    if(StringUtils.isNull(rightpolish)){
//                        rightpolish = "null";
//                    }
//                    if(rightpolish.equals("null")){
//                        pgdMap.put("polish_2",0);
//                    }else{
//                        pgdMap.put("polish_2",1);
//                    }
//                }
//                break;
//            default:
//                pgdMap = null;
//                break;
//        }
//        pgdmap_p.put("machining",pgdMap);
//    }


    public AjaxResult findZDHParamterAndResult(DgMombjpcglcz dgMombjpcglcz) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Map<String,Object> resultValues = null;
            String id = dgMombjpcglcz.getID();
            /**
             * 参数类型
             * 1:查看请求参数
             * 2:查看返回结果
             */
            Integer paramtype = dgMombjpcglcz.getPARAMTYPE();
            if(paramtype==1){
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingParamter(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMREQUESTPARAMETER",sql.toString());
                if(instance != null && instance.getMOMREQUESTPARAMETER()!=null){
                    String blobValues = instance.getMOMREQUESTPARAMETER();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues, Map.class);
                    }
                }
            }else{
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingResult(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMRETURNRESULT",sql.toString());
                if(instance != null && instance.getMOMRETURNRESULT()!=null){
                    String blobValues = instance.getMOMRETURNRESULT();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues, Map.class);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功",resultValues);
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


    public AjaxResult momStockPreparationRevocation103(DgMomPartPlanInfo dgMomPartPlanInfo) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String qfids = dgMomPartPlanInfo.getQFIDS();
            StringBuilder sql = StockPlanSql.findStockPreparation(qfids);
            List<DgMomPartPlanInfo> forList = JDBCUtils.getForList(conn, DgMomPartPlanInfo.class, sql.toString());
            if(forList == null || forList.size() == 0){
                throwException("未下发该切法的备料计划或者已操作了撤回！！！", -1);
            }
            for (DgMomPartPlanInfo momPartPlanInfo : forList) {
                String pgdid = momPartPlanInfo.getPGDID();
                String xqs = momPartPlanInfo.getXQS();
                StringBuilder updatePGDmx = new StringBuilder(" update DGMOMPTDISPATCHORDERDETAIL set" +
                        "  MOMBLXFS  = MOMBLXFS - "+Integer.parseInt(xqs)+" where id in ("+StringUtils.conversionDataForIn(pgdid)+")  ");
                int update = JDBCUtils.update(conn, updatePGDmx.toString());
                if(update == 0){
                    throwException("更新派工单明细的备料下发数失败！！！", -1);
                }
            }
            //更新下发切法的备料计划记录
            StringBuilder updateSql = StockPlanSql.updateStockPreparationJL(qfids);
            int update = JDBCUtils.update(conn, updateSql.toString());
            if(update == 0){
                throwException("更新切法的备料计划记录失败！！！", -1);
            }


            String czr = LoginPersonInfo.getLoginPersonInfo();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String czsj = simpleDateFormat.format(new Date());
            //更新切法表；
            StringBuilder updateQfb = StockPlanSql.updateQfbSql(czr+","+czsj,qfids);
            int update1 = JDBCUtils.update(conn, updateQfb.toString());
            if(update1 == 0){
                throwException("更新切法表失败！！！", -1);
            }

            conn.commit();
            return AjaxResult.success("操作成功");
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
     *
     * 根据工号，部件号，查询部件计划，及部件焊口的详细信息
     */
    public AjaxResult queryPartHKData(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = StockPlanSql.queryPartHKData(layoutApprove);
            HkDtata instance = JDBCUtils.getInstance(conn, HkDtata.class, sql.toString());
            if(instance != null && instance.getMESSAGE() != null){
                if(!instance.getMESSAGE().contains("满足下发条件")){
                    throwException("焊缝校验异常:"+instance.getMESSAGE(), -1);
                }
            }else{
                throwException("焊缝校验查询异常", -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功");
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
