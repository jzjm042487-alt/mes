package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.DgMomPtLxwlglljpfbmx;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.DgMomPartPlanInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.PartSchedulingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RollingPlanServiceImpl implements RollingPlanService{


    /**
     *  查询部件计划
     * @param dgMomPartPlan
     * @return
     */
    public AjaxResult findPartPlanList(DgMomPartPlan dgMomPartPlan, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgMomPartPlan.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);


            StringBuilder sql = RollingPlanSql.findPartPlanList(dgMomPartPlan);
            List<DgMomPartPlan> forList = JDBCUtils.getForList(conn, DgMomPartPlan.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size() > 0){
                List<DgMomPartPlan> forListCount = JDBCUtils.getForList(conn, DgMomPartPlan.class, sql.toString());
                totality = forListCount.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功！",forList,totality);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 区域管理
     * @param dgMomQygl
     * @return
     */
    public AjaxResult findAreaList(DgMomQygl dgMomQygl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = RollingPlanSql.findAreaList(dgMomQygl);
            List<DgMomQygl> forList = JDBCUtils.getForList(conn, DgMomQygl.class, sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 提交部件计划数据,按照滚动计划的月度处理
     * @param dgMomPartPlanList
     * @return
     */
    public AjaxResult handlePartPlanList(List<DgMomPartPlan> dgMomPartPlanList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Map<String,Object> map = new HashMap<>();
            //参数校验；
            checkPartPlanInfo(dgMomPartPlanList);
            //按照月度汇总;
            for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList) {
                //yyyy-mm
                String rollingplandate = dgMomPartPlan.getSCROLLPLANDATESTR();
                dgMomPartPlan.setMOMBY1(rollingplandate.substring(0, 7));
                //===========================================================================================================================
                //查询排料主表
                StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                if(instance != null && instance.getID() != null){
                    String mompljlid = instance.getID();
                    //倒角头数 djnumber
                    int djnumber = 0;
                    //左倒角
                    StringBuilder zgjsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMLEFTCHAMFER");
                    DgMomPartPlanInfo instance1 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, zgjsSql.toString());
                    if(instance1 != null && instance1.getQTY() != null){
                        djnumber += instance1.getQTY().intValue();
                    }
                    //右倒角
                    StringBuilder ygjsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTCHAMFER");
                    DgMomPartPlanInfo instance2 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, ygjsSql.toString());
                    if(instance2 != null && instance2.getQTY() != null){
                        djnumber += instance2.getQTY().intValue();
                    }
                    dgMomPartPlan.setDJNUMBER(new BigDecimal(djnumber));

                    //磨光头数 mgnumber
                    int mgnumber = 0;
                    //左磨光
                    StringBuilder zmgsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMLEFTPOLISH");
                    DgMomPartPlanInfo instance3 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, zmgsSql.toString());
                    if(instance3 != null && instance3.getQTY() != null){
                        mgnumber += instance3.getQTY().intValue();
                    }
                    //右磨光
                    StringBuilder ymgsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTPOLISH");
                    DgMomPartPlanInfo instance4 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, ymgsSql.toString());
                    if(instance4 != null && instance4.getQTY() != null){
                        mgnumber += instance4.getQTY().intValue();
                    }
                    dgMomPartPlan.setMGNUMBER(new BigDecimal(mgnumber));


                    //内镗头数 ntnumber
                    int ntnumber = 0;
                    //左内镗
                    StringBuilder zntsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMLEFTINSIDEBORING");
                    DgMomPartPlanInfo instance33 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, zntsSql.toString());
                    if(instance33 != null && instance33.getQTY() != null){
                        ntnumber += instance33.getQTY().intValue();
                    }
                    //右内镗
                    StringBuilder yntsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTINSIDEBORING");
                    DgMomPartPlanInfo instance44 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, yntsSql.toString());
                    if(instance44 != null && instance44.getQTY() != null){
                        ntnumber += instance44.getQTY().intValue();
                    }
                    dgMomPartPlan.setNTNUMBER(new BigDecimal(ntnumber));


                    //焊接头数
                    int hjnumber = 0;
                    //右焊口
                    StringBuilder yjhsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTWELD");
                    DgMomPartPlanInfo instance6 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, yjhsSql.toString());
                    if(instance6 != null && instance6.getQTY() != null){
                        hjnumber += instance6.getQTY().intValue();
                    }
                    dgMomPartPlan.setHKNUMBER(new BigDecimal(hjnumber));


                    //机焊
                    int jhnumber = 0;
                    StringBuilder yjhsSql1 = PartSchedulingSql.findZdjOrderListSqlT(mompljlid,"MOMRIGHTWELD","机焊");
                    DgMomPartPlanInfo instance7 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, yjhsSql1.toString());
                    if(instance7 != null && instance7.getQTY() != null){
                        jhnumber += instance7.getQTY().intValue();
                    }
                    dgMomPartPlan.setJHNUMBER(new BigDecimal(jhnumber));

                    //手氩
                    int synumber = 0;
                    StringBuilder ysysSql = PartSchedulingSql.findZdjOrderListSqlT(mompljlid,"MOMRIGHTWELD","手氩");

                    DgMomPartPlanInfo instance8 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, ysysSql.toString());
                    if(instance8 != null && instance8.getQTY() != null){
                        synumber += instance8.getQTY().intValue();
                    }
                    dgMomPartPlan.setSYNUMBER(new BigDecimal(synumber));




                    //切管头数 qgnumber
                    int qgnumber = 0;
                    //StringBuilder qfbSql = PartSchedulingSql.findQfbSql(instance.getID());
                    StringBuilder qgsSql = PartSchedulingSql.findWgOrderListSql(mompljlid);
                    DgMomPartPlanInfo instance77 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, qgsSql.toString());
                    if(instance77 != null && instance77.getQTY() != null){
                        qgnumber += instance77.getQTY().intValue();
                    }
                    dgMomPartPlan.setQGNUMBER(new BigDecimal(qgnumber));

                    //弯管头数 wgnumber
                    int wgnumber = 0;
                    StringBuilder wgtsSql = PartSchedulingSql.findWgtsOrderListSql(mompljlid);
                    DgMomPartPlanInfo instance88 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, wgtsSql.toString());
                    if(instance88 != null && instance88.getQTY() != null){
                        wgnumber += instance88.getQTY().intValue();
                    }
                    dgMomPartPlan.setWGNUMBER(new BigDecimal(wgnumber));
                }
                //管屏数量 gpnumber
                //查询生产订单表，获取管屏的数量;
                StringBuilder gps = PartSchedulingSql.findGpOrderListSql(dgMomPartPlan.getID());
                DgMomPartPlanInfo instance8 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, gps.toString());
                if(instance8 != null && instance8.getQTY() != null){
                    dgMomPartPlan.setGPNUMBER(instance8.getQTY());
                    dgMomPartPlan.setRCLNUMBER(instance8.getQTY());
                    dgMomPartPlan.setSYSYNUMBER(instance8.getQTY());
                    dgMomPartPlan.setYBNUMBER(instance8.getQTY());
                }
                //===========================================================================================================================



            }

            //排序
            Collections.sort(dgMomPartPlanList, Comparator.comparing(DgMomPartPlan::getMOMBY1));

            //提交过来的部件计划
            map.put("partPlanList",dgMomPartPlanList);

            //数据分组
            Map<String, List<DgMomPartPlan>> collect = dgMomPartPlanList.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
            List<DgMomDwHz> dgMomDwHzList = new ArrayList<>();
            for (String s : collect.keySet()) {
                List<DgMomPartPlan> dgMomPartPlans = collect.get(s);
                Double totaltonnage = 0.0;
                Double totalhour = 0.0;
                Double heightclass = 0.0;
                Double lowclass = 0.0;
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlans) {
                    if(dgMomPartPlan.getMOMTOTALWEIGHT()==null){
                        dgMomPartPlan.setMOMTOTALWEIGHT("0.0");
                    }
                    if(dgMomPartPlan.getMOMTOTALWORKHOURS()==null){
                        dgMomPartPlan.setMOMTOTALWORKHOURS("0.0");
                    }
                    totaltonnage = MathUtil.addPlus(totaltonnage,dgMomPartPlan.getMOMTOTALWEIGHT(),2);
                    totalhour = MathUtil.addPlus(totalhour,dgMomPartPlan.getMOMTOTALWORKHOURS(),2);
                    if(dgMomPartPlan.getPARTPRODUCTIONTYPE().contains("高等级")){
                        heightclass = MathUtil.addPlus(heightclass,dgMomPartPlan.getMOMTOTALWEIGHT(),2);
                    }
                    if(dgMomPartPlan.getPARTPRODUCTIONTYPE().contains("低等级")){
                        lowclass = MathUtil.addPlus(lowclass,dgMomPartPlan.getMOMTOTALWEIGHT(),2);
                    }
                }
                DgMomDwHz dgMomDwHz = new DgMomDwHz();
                //月度
                dgMomDwHz.setMONTHLY(s);
                //总吨位
                dgMomDwHz.setTOTALTONNAGE(totaltonnage.toString());
                //合计工时
                dgMomDwHz.setTOTALHOUR(totalhour.toString());
                //高等级
                dgMomDwHz.setHEIGHTCLASS(heightclass.toString());
                //低等级
                dgMomDwHz.setLOWCLASS(lowclass.toString());
                dgMomDwHz.setDgMomPartPlanList(dgMomPartPlans);
                dgMomDwHzList.add(dgMomDwHz);
            }
            //排序
            Collections.sort(dgMomDwHzList, Comparator.comparing(DgMomDwHz::getMONTHLY));

            //处理好的吨位查看数据
            map.put("dwLook",dgMomDwHzList);

            conn.commit();
            return AjaxResult.success("查询成功！",map);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }



    private void checkPartPlanInfo(List<DgMomPartPlan> dgMomPartPlanList) throws BaseException {
         if(dgMomPartPlanList == null || dgMomPartPlanList.size() == 0){
             throwException("请求参数为空!!!", -1);
         }
        for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList) {
            String qyid = dgMomPartPlan.getMOMAREAID();
            if(StringUtils.isNull(qyid)){
                throwException("区域ID为空!!!", -1);
            }

            String momareaname = dgMomPartPlan.getMOMAREANAME();
            if(StringUtils.isNull(momareaname)){
                throwException("区域名称为空!!!", -1);
            }


            String rollingplandate = dgMomPartPlan.getSCROLLPLANDATESTR();
            if(StringUtils.isNull(rollingplandate)){
                throwException("滚动时间为空!!!", -1);
            }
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
     * 计划选择
     * 查询部件计划
     * @param dgMomPartPlan
     * @return
     */
    public AjaxResult findPartPlanListXZ(DgMomPartPlan dgMomPartPlan) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgMomPartPlan.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);


            StringBuilder sql = RollingPlanSql.findPartPlanListXZ(dgMomPartPlan);
            List<DgMomPartPlan> forList = JDBCUtils.getForList(conn, DgMomPartPlan.class,sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /**
     * 保存操作
     * 提交部件计划数据,按照滚动计划的月度处理
     * @param dgMomPartPlanList
     * @return
     */
    public AjaxResult handleSavePartPlanList(List<DgMomPartPlan> dgMomPartPlanList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
            //参数校验；
            checkPartPlanInfo(dgMomPartPlanList);
            for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList) {
                //滚动计划更新；
                StringBuilder updatePartPlanSql = RollingPlanSql.updatePartPlanInfo(dgMomPartPlan);
                Date scrollplandate = sdf1.parse(dgMomPartPlan.getSCROLLPLANDATESTR());
                int updateCount = JDBCUtils.update(conn, updatePartPlanSql.toString(), new java.sql.Date(scrollplandate.getTime()), dgMomPartPlan.getMOMAREAID(), dgMomPartPlan.getID());
                if(updateCount == 0){
                    throwException("滚动计划制定失败!!!", -1);
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }



    }

    /**
     *
     * 查询工号;
     *
     */
    public AjaxResult queryJobNumber(DgMomPartPlan dgMomPartPlan) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgMomPartPlan.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);


            //查询工号；
            StringBuilder findPartPlanSql = RollingPlanSql.findPardPlanSql(dgMomPartPlan);
            List<DgMomPartPlan> partPlanList = JDBCUtils.getForList(conn, DgMomPartPlan.class, findPartPlanSql.toString());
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
     * 查询部件号;
     */
    public AjaxResult queryPartNumber(DgMomPartPlan dgMomPartPlan) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgMomPartPlan.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);

            //根据工号,查询部件号;
            StringBuilder findPartPlanSql = RollingPlanSql.findPardPlanInfoSql(dgMomPartPlan);
            List<DgMomPartPlan> partPlanList = JDBCUtils.getForList(conn, DgMomPartPlan.class, findPartPlanSql.toString());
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
     * 校验产能
     * 计算各个任务的产能
     */
    public AjaxResult checkCapacity(List<DgMomPartPlan> dgMomPartPlanList) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Map<String,Object> gxfh = new HashMap<>();
            if (dgMomPartPlanList == null || dgMomPartPlanList.size() == 0) {
                throwException("请求参数为空!!!", -1);
            }
            List<Map<String,Object>> znList = new ArrayList<>();
            List<Map<String,Object>> fznList = new ArrayList<>();



            //将部件计划先按照智能备料线和非智能备料线进行分组
            List<DgMomPartPlan> dgMomPartPlanList_ZN = new ArrayList<>();
            List<DgMomPartPlan> dgMomPartPlanList_FZN = new ArrayList<>();

            for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList) {
                String rollingplandate = dgMomPartPlan.getSCROLLPLANDATESTR();
                dgMomPartPlan.setMOMBY1(rollingplandate.substring(0, 7));
                if (dgMomPartPlan.getMOMAREANAME().contains("5跨") || dgMomPartPlan.getMOMAREANAME().contains("7跨")) {
                    dgMomPartPlanList_ZN.add(dgMomPartPlan);
                } else {
                    dgMomPartPlanList_FZN.add(dgMomPartPlan);
                }
            }

            if (dgMomPartPlanList_FZN != null && dgMomPartPlanList_FZN.size() > 0) {
                Map<String,BigDecimal> qg_time = new HashMap<>();
                //=================================切管=================================
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_FZN) {
                    Double bjqgtime = 0.00;
                    Map<String, Integer> qgMap = new HashMap<>();
                    //切管
                    BigDecimal qgnumber = dgMomPartPlan.getQGNUMBER();
                    if (qgnumber != null && qgnumber.intValue() > 0) {
                        //切管头数存在；查询该部件的排料记录将切管头数
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        if(instance == null || instance.getID() == null){
                            throwException("部件信息：【"+dgMomPartPlan.getMOMJOBNUMBER()+"/"+dgMomPartPlan.getMOMPARTSDRAWINGNUMBER()+"】部件未排料!!!", -1);
                        }
                        //根据排料主表id，查询切法明细表，统计出不同材质，不同规格下的切管个数；
                        StringBuilder qfbSql = PartSchedulingSql.findQfbSql(instance.getID());
                        List<DgMomPljgQFB> dgMomPljgQFBList = JDBCUtils.getForList(conn, DgMomPljgQFB.class, qfbSql.toString());
                        if (dgMomPljgQFBList != null && dgMomPljgQFBList.size() > 0) {
                            for (DgMomPljgQFB dgMomPljgQFB : dgMomPljgQFBList) {
                                String mommaterialquality = dgMomPljgQFB.getMOMMATERIALQUALITY();
                                String momspecifications = dgMomPljgQFB.getMOMSPECIFICATIONS();
                                BigDecimal qty = dgMomPljgQFB.getQTY();
                                String key = momspecifications + "dg" + mommaterialquality;
                                if (qgMap.containsKey(key)) {
                                    Integer integer = qgMap.get(key);
                                    qgMap.put(key, integer + qty.intValue());
                                } else {
                                    qgMap.put(key, qty.intValue());
                                }
                            }
                        }
                        //========================================================查询备料产能;
                        if(qgMap != null && qgMap.size() > 0){
                            for (String s : qgMap.keySet()) {
                                Integer qgts = qgMap.get(s);
                                String momspecifications = s.split("dg")[0];
                                String mommaterialquality = s.split("dg")[1];
                                String bh = mommaterialquality.split("×")[0].replace("φ","");
                                //线别-0: 自动线,1: 手工线,
                                String momlinetype = "1";
                                String jglx = "切管";
                                StringBuilder blcnList = PartSchedulingSql.findBlcnList(momspecifications,momlinetype,jglx);
                                List<DgMomBlCn> forList = JDBCUtils.getForList(conn, DgMomBlCn.class, blcnList.toString());
                                for (DgMomBlCn dgMomBlCn : forList) {
                                    BigDecimal xxz = dgMomBlCn.getMOMLOWERLIMITWALLTHICKNESS();
                                    String xxzfh = dgMomBlCn.getMOMLOWERLIMITOPERATOR();
                                    BigDecimal sxz = dgMomBlCn.getMOMUPPERLIMITWALLTHICKNESS();
                                    String sxzfh = dgMomBlCn.getMOMUPPERLIMITOPERATOR();
                                    BigDecimal momsingleprocessingtime = dgMomBlCn.getMOMSINGLEPROCESSINGTIME();
                                    BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,Integer.parseInt(bh));
                                    if(time != null){
                                        Double multiply = MathUtil.multiply(time, qgts);
                                        bjqgtime = MathUtil.addPlus(bjqgtime, multiply,2);
                                        break;
                                    }

                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJQGTIME(bjqgtime+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect1 = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect1.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect1.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjqgtime = dgMomPartPlan.getBJQGTIME();
                        time11 = MathUtil.addPlus(time11,bjqgtime,2);
                    }
                    qg_time.put(s,new BigDecimal(time11));
                }

                Map<String,Object> qgMapData = new HashMap<>();
                qgMapData.put("process","切管");
                toClDate(qgMapData,qg_time);
                fznList.add(qgMapData);

                //=================================切管=================================


                //=================================倒角（左/右倒角）=================================
                Map<String,BigDecimal> dj_time = new HashMap<>();
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_FZN) {
                    Map<String, Integer> djMap = new HashMap<>();
                    Double bjdjtime = 0.00;
                    //倒角
                    BigDecimal djnumber = dgMomPartPlan.getDJNUMBER();
                    if (djnumber != null && djnumber.intValue() > 0) {
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        //根据排料主表id，查询拼法明细表，统计出不同材质，不同规格下的倒角个数；
                        StringBuilder qfbSql = PartSchedulingSql.findPfMxBSql(instance.getID());
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, qfbSql.toString());
                        if (dgMomPtLxwlglljpfbmxList != null && dgMomPtLxwlglljpfbmxList.size() > 0) {
                            for (DgMomPtLxwlglljpfbmx dgmomptlxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                                String mommaterial = dgmomptlxwlglljpfbmx.getMOMMATERIAL();
                                String momspecification = dgmomptlxwlglljpfbmx.getMOMSPECIFICATION();
                                BigDecimal qty = dgmomptlxwlglljpfbmx.getQTY();
                                String key = mommaterial + "dg" + momspecification;
                                if (djMap.containsKey(key)) {
                                    Integer integer = djMap.get(key);
                                    djMap.put(key, integer + qty.intValue());
                                } else {
                                    djMap.put(key, qty.intValue());
                                }
                            }
                        }
                        //========================================================查询备料产能;
                        if(djMap != null && djMap.size() > 0){
                            for (String s : djMap.keySet()) {
                                Integer djts = djMap.get(s);
                                String momspecifications = s.split("dg")[0];
                                String mommaterialquality = s.split("dg")[1];
                                String bh = mommaterialquality.split("×")[0].replace("φ","");
                                //线别-0: 自动线,1: 手工线,
                                String momlinetype = "1";
                                String jglx = "倒角";
                                StringBuilder blcnList = PartSchedulingSql.findBlcnList(momspecifications,momlinetype,jglx);
                                List<DgMomBlCn> forList = JDBCUtils.getForList(conn, DgMomBlCn.class, blcnList.toString());
                                for (DgMomBlCn dgMomBlCn : forList) {
                                    BigDecimal xxz = dgMomBlCn.getMOMLOWERLIMITWALLTHICKNESS();
                                    String xxzfh = dgMomBlCn.getMOMLOWERLIMITOPERATOR();
                                    BigDecimal sxz = dgMomBlCn.getMOMUPPERLIMITWALLTHICKNESS();
                                    String sxzfh = dgMomBlCn.getMOMUPPERLIMITOPERATOR();
                                    BigDecimal momsingleprocessingtime = dgMomBlCn.getMOMSINGLEPROCESSINGTIME();
                                    BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,Integer.parseInt(bh));
                                    if(time != null){
                                        Double multiply = MathUtil.multiply(time, djts);
                                        bjdjtime = MathUtil.addPlus(bjdjtime, multiply,2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJDJTIME(bjdjtime+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect2 = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect2.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect2.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjdjtime = dgMomPartPlan.getBJDJTIME();
                        time11 = MathUtil.addPlus(time11,bjdjtime,2);
                    }
                    dj_time.put(s,new BigDecimal(time11));
                }

                Map<String,Object> djMapData = new HashMap<>();
                djMapData.put("process","倒角");
                toClDate(djMapData,dj_time);
                fznList.add(djMapData);

                //=================================倒角（左/右倒角）=================================



                //=================================磨光（左/右磨光）=================================
                Map<String,BigDecimal> mg_time = new HashMap<>();
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_FZN) {
                    Map<String, Integer> mgMap = new HashMap<>();
                    Double bjmgtime = 0.00;
                    //磨光
                    BigDecimal mgnumber = dgMomPartPlan.getMGNUMBER();
                    if (mgnumber != null && mgnumber.intValue() > 0) {
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        //根据排料主表id，查询拼法明细表，统计出不同材质，不同规格下的磨光个数；
                        StringBuilder qfbSql = PartSchedulingSql.findPfMxMGSql(instance.getID());
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, qfbSql.toString());
                        if (dgMomPtLxwlglljpfbmxList != null && dgMomPtLxwlglljpfbmxList.size() > 0) {
                            for (DgMomPtLxwlglljpfbmx dgmomptlxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                                String mommaterial = dgmomptlxwlglljpfbmx.getMOMMATERIAL();
                                String momspecification = dgmomptlxwlglljpfbmx.getMOMSPECIFICATION();
                                BigDecimal qty = dgmomptlxwlglljpfbmx.getQTY();
                                String key = mommaterial + "dg" + momspecification;
                                if (mgMap.containsKey(key)) {
                                    Integer integer = mgMap.get(key);
                                    mgMap.put(key, integer + qty.intValue());
                                } else {
                                    mgMap.put(key, qty.intValue());
                                }
                            }
                        }
                    }
                    //========================================================查询备料产能;  材质：SA-213T91Type1,产线：自动线,壁厚：0,未维护备料产能
                    if(mgMap != null && mgMap.size() > 0){
                        for (String s : mgMap.keySet()) {
                            Integer mgts = mgMap.get(s);
                            String momspecifications = s.split("dg")[0];
                            String mommaterialquality = s.split("dg")[1];
                            String bh = mommaterialquality.split("×")[0].replace("φ","");
                            //线别-0: 自动线,1: 手工线,
                            String momlinetype = "1";
                            String jglx = "磨光";
                            StringBuilder blcnList = PartSchedulingSql.findBlcnList(momspecifications,momlinetype,jglx);
                            List<DgMomBlCn> forList = JDBCUtils.getForList(conn, DgMomBlCn.class, blcnList.toString());
                            for (DgMomBlCn dgMomBlCn : forList) {
                                BigDecimal xxz = dgMomBlCn.getMOMLOWERLIMITWALLTHICKNESS();
                                String xxzfh = dgMomBlCn.getMOMLOWERLIMITOPERATOR();
                                BigDecimal sxz = dgMomBlCn.getMOMUPPERLIMITWALLTHICKNESS();
                                String sxzfh = dgMomBlCn.getMOMUPPERLIMITOPERATOR();
                                BigDecimal momsingleprocessingtime = dgMomBlCn.getMOMSINGLEPROCESSINGTIME();
                                BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,Integer.parseInt(bh));
                                if(time != null){
                                    Double multiply = MathUtil.multiply(time, mgts);
                                    bjmgtime = MathUtil.addPlus(bjmgtime, multiply,2);
                                    break;
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJMGTIME(bjmgtime+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect3 = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect3.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect2.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjmgtime = dgMomPartPlan.getBJMGTIME();
                        time11 = MathUtil.addPlus(time11,bjmgtime,2);
                    }
                    mg_time.put(s,new BigDecimal(time11));
                }
                Map<String,Object> mgMapData = new HashMap<>();
                mgMapData.put("process","磨光");
                toClDate(mgMapData,mg_time);
                fznList.add(mgMapData);
                //=================================磨光（左/右磨光）=================================


                //=================================焊接（机焊/手氩）=================================
                //=================================焊接（机焊）=====================================
                Map<String,BigDecimal> jh_time = new HashMap<>();
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_FZN) {
                    Map<String, Integer> jhMap = new HashMap<>();
                    Double bjjhtime = 0.00;
                    //机焊
                    BigDecimal jhnumber = dgMomPartPlan.getJHNUMBER();
                    if (jhnumber != null && jhnumber.intValue() > 0) {
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        //根据排料主表id，查询拼法明细表，统计出不同壁厚的机焊个数；
                        StringBuilder qfbSql = PartSchedulingSql.findPfMxHJSql(instance.getID(), "机焊");
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, qfbSql.toString());
                        if (dgMomPtLxwlglljpfbmxList != null && dgMomPtLxwlglljpfbmxList.size() > 0) {
                            for (DgMomPtLxwlglljpfbmx dgmomptlxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                                //壁厚；
                                String momspecification = dgmomptlxwlglljpfbmx.getMOMSPECIFICATION();
                                BigDecimal qty = dgmomptlxwlglljpfbmx.getQTY();
                                String key = momspecification;
                                if (jhMap.containsKey(key)) {
                                    Integer integer = jhMap.get(key);
                                    jhMap.put(key, integer + qty.intValue());
                                } else {
                                    jhMap.put(key, qty.intValue());
                                }
                            }
                        }
                    }
                    //========================================================查询焊接产能;
                    if(jhMap != null && jhMap.size() > 0){
                        for (String s : jhMap.keySet()) {
                            Integer jhts = jhMap.get(s);
                            String bh = s;
                            //线别-0: 自动线,1: 手工线,
                            String momlinetype = "1";
                            StringBuilder hjCnList = PartSchedulingSql.findHjCnList(momlinetype);
                            List<DgMomJHCN> forList = JDBCUtils.getForList(conn, DgMomJHCN.class, hjCnList.toString());
                            for (DgMomJHCN dgMomJHCN : forList) {
                                BigDecimal xxz = dgMomJHCN.getMOMLOWERLIMITWALLTHICKNESS();
                                String xxzfh = dgMomJHCN.getMOMLOWERLIMITOPERATOR();
                                BigDecimal sxz = dgMomJHCN.getMOMUPPERLIMITWALLTHICKNESS();
                                String sxzfh = dgMomJHCN.getMOMUPPERLIMITOPERATOR();
                                BigDecimal momsingleprocessingtime = dgMomJHCN.getMOMSINGLEHEADWELDTIME();
                                BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,Integer.parseInt(bh));
                                if(time != null){
                                    Double multiply = MathUtil.multiply(time, jhts);
                                    bjjhtime = MathUtil.addPlus(bjjhtime, multiply,2);
                                    break;
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJJHTIME(bjjhtime+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect4 = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect4.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect4.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjjhtime = dgMomPartPlan.getBJJHTIME();
                        time11 = MathUtil.addPlus(time11,bjjhtime,2);
                    }
                    jh_time.put(s,new BigDecimal(time11));
                }

                Map<String,Object> jhMapData = new HashMap<>();
                jhMapData.put("process","机焊");
                toClDate(jhMapData,jh_time);
                fznList.add(jhMapData);

                //=================================焊接（机焊）=================================

                //=================================焊接（手氩）=================================
                Map<String,BigDecimal> sy_time = new HashMap<>();
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_FZN) {
                    Double bjsytime = 0.00;
                    Map<String, Integer> syMap = new HashMap<>();
                    //手氩
                    BigDecimal synumber = dgMomPartPlan.getSYNUMBER();
                    if (synumber != null && synumber.intValue() > 0) {
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        //根据排料主表id，查询拼法明细表，统计出不同壁厚的机焊个数；
                        StringBuilder qfbSql = PartSchedulingSql.findPfMxHJSql(instance.getID(), "手氩");
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, qfbSql.toString());
                        if (dgMomPtLxwlglljpfbmxList != null && dgMomPtLxwlglljpfbmxList.size() > 0) {
                            for (DgMomPtLxwlglljpfbmx dgmomptlxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                                //壁厚；
                                String momspecification = dgmomptlxwlglljpfbmx.getMOMSPECIFICATION();
                                BigDecimal qty = dgmomptlxwlglljpfbmx.getQTY();
                                String key = momspecification;
                                if (syMap.containsKey(key)) {
                                    Integer integer = syMap.get(key);
                                    syMap.put(key, integer + qty.intValue());
                                } else {
                                    syMap.put(key, qty.intValue());
                                }
                            }
                        }
                    }
                    //========================================================查询手氩产能;
                    if(syMap != null && syMap.size() > 0){
                        for (String s : syMap.keySet()) {
                            Integer syts = syMap.get(s);
                            String bh = s;
                            //线别-0: 自动线,1: 手工线,
                            String momlinetype = "1";
                            StringBuilder hjCnList = PartSchedulingSql.findHjCnList(momlinetype);
                            List<DgMomJHCN> forList = JDBCUtils.getForList(conn, DgMomJHCN.class, hjCnList.toString());
                            for (DgMomJHCN dgMomJHCN : forList) {
                                BigDecimal xxz = dgMomJHCN.getMOMLOWERLIMITWALLTHICKNESS();
                                String xxzfh = dgMomJHCN.getMOMLOWERLIMITOPERATOR();
                                BigDecimal sxz = dgMomJHCN.getMOMUPPERLIMITWALLTHICKNESS();
                                String sxzfh = dgMomJHCN.getMOMUPPERLIMITOPERATOR();
                                BigDecimal momsingleprocessingtime = dgMomJHCN.getMOMSINGLEHEADWELDTIME();
                                BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,Integer.parseInt(bh));
                                if(time != null){
                                    Double multiply = MathUtil.multiply(time, syts);
                                    bjsytime = MathUtil.addPlus(bjsytime, multiply,2);
                                    break;
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJSYTIME(bjsytime+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect5 = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect5.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect5.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjsytime = dgMomPartPlan.getBJSYTIME();
                        time11 = MathUtil.addPlus(time11,bjsytime,2);
                    }
                    sy_time.put(s,new BigDecimal(time11));
                }
                Map<String,Object> syMapData = new HashMap<>();
                syMapData.put("process","手氩");
                toClDate(syMapData,sy_time);
                fznList.add(syMapData);
                //=================================焊接（手氩）=================================



                //=================================弯管（手弯单R）==============================
                Map<String,BigDecimal> wgDRMap = new HashMap<>();
                //按照月度分组
                Map<String, List<DgMomPartPlan>> collect = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect.keySet()) {
                    BigDecimal wgdrnumber_sum = new BigDecimal(0);
                    List<DgMomPartPlan> dgMomPartPlansList = collect.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        BigDecimal wgdrnumber = dgMomPartPlan.getWGDRNUMBER();
                        if (wgdrnumber != null && wgdrnumber.intValue() > 0) {
                            wgdrnumber_sum = new BigDecimal(MathUtil.add(wgdrnumber_sum,wgdrnumber));
                        }
                    }
                    wgDRMap.put(s,wgdrnumber_sum);
                }
                //产能负荷统计；
                //线别-0: 自动线,1: 手工线,
                String cxtype1 = "1";
                //R数量-0: 单R,1: 双R,
                String wglx1 = "0";
                StringBuilder wgcnSql = PartSchedulingSql.findWgCn(cxtype1,wglx1);
                DgMomWGCN dgMomWGCN = JDBCUtils.getInstance(conn, DgMomWGCN.class, wgcnSql.toString());
                if(dgMomWGCN == null || dgMomWGCN.getMOMSINGLEPROCESSINGTIME() == null){
                    throwException("【单R】弯管产能没有维护！！！", -1);
                }
                BigDecimal momsingleprocessingtime = dgMomWGCN.getMOMSINGLEPROCESSINGTIME();
                for (String s : wgDRMap.keySet()) {
                    BigDecimal bigDecimal = wgDRMap.get(s);
                    Double aDouble = MathUtil.multiply_2(bigDecimal, momsingleprocessingtime, 2);
                    wgDRMap.put(s,new BigDecimal(aDouble));
                }

                Map<String,Object> wgdMapData = new HashMap<>();
                wgdMapData.put("process","手弯单R");
                toClDate(wgdMapData,wgDRMap);
                fznList.add(wgdMapData);

                //=================================弯管（手弯单R）==============================



                //=================================弯管（手弯双R）==============================
                Map<String,BigDecimal> wgSRMap = new HashMap<>();
                //按照月度分组
                for (String s : collect.keySet()) {
                    BigDecimal wgsrnumber_sum = new BigDecimal(0);
                    List<DgMomPartPlan> dgMomPartPlansList = collect.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        BigDecimal wgsrnumber = dgMomPartPlan.getWGSRNUMBER();
                        if (wgsrnumber != null && wgsrnumber.intValue() > 0) {
                            wgsrnumber_sum = new BigDecimal(MathUtil.add(wgsrnumber_sum,wgsrnumber));
                        }
                    }
                    wgSRMap.put(s,wgsrnumber_sum);
                }
                //产能负荷统计；
                //线别-0: 自动线,1: 手工线,
                String cxtype2 = "1";
                //R数量-0: 单R,1: 双R,
                String wglx2 = "1";
                StringBuilder wgcnSql2 = PartSchedulingSql.findWgCn(cxtype2,wglx2);
                DgMomWGCN dgMomWGCN2 = JDBCUtils.getInstance(conn, DgMomWGCN.class, wgcnSql2.toString());
                if(dgMomWGCN2 == null || dgMomWGCN2.getMOMSINGLEPROCESSINGTIME() == null){
                    throwException("【双R】弯管产能没有维护！！！", -1);
                }
                BigDecimal momsingleprocessingtime2 = dgMomWGCN2.getMOMSINGLEPROCESSINGTIME();
                for (String s : wgSRMap.keySet()) {
                    BigDecimal bigDecimal = wgSRMap.get(s);
                    Double aDouble = MathUtil.multiply_2(bigDecimal, momsingleprocessingtime2, 2);
                    wgSRMap.put(s,new BigDecimal(aDouble));
                }

                Map<String,Object> wgsMapData = new HashMap<>();
                wgsMapData.put("process","手弯双R");
                toClDate(wgsMapData,wgSRMap);
                fznList.add(wgsMapData);
                //=================================弯管（手弯双R）==============================


                //=================================装配=======================================
                Map<String,BigDecimal> zp_time = new HashMap<>();
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_FZN) {
                    Double gpzpsh = 0.00;
                    //查询该部件下的管屏，并且找到有多少管圈;
                    String ssbjid = dgMomPartPlan.getSSBJID();
                    //查询零件清单表；
                    StringBuilder ljqdListSql = PartSchedulingSql.findLjqdGPList(ssbjid);
                    List<DgFgmComponent> forList = JDBCUtils.getForList(conn, DgFgmComponent.class, ljqdListSql.toString());
                    if(forList!=null && forList.size()>0){
                        Map<String,Integer> gqMap = new HashMap<>();
                        for (DgFgmComponent dgFgmComponent : forList) {
                            String seqno = dgFgmComponent.getSEQNO();
                            String qty = dgFgmComponent.getQTY();
                            String key = seqno+"dg"+qty;
                            //获取该管屏下的管圈；
                            StringBuilder ljqdGQListSql = PartSchedulingSql.findLjqdGQList(dgFgmComponent);
                            List<DgFgmComponent> gqList = JDBCUtils.getForList(conn, DgFgmComponent.class, ljqdGQListSql.toString());
                            if(gqList != null && gqList.size() > 0){
                                int gqs = gqList.size();
                                gqMap.put(key,gqs);
                            }
                        }
                        //=========计算负荷时间===========================================================================
                        if(gqMap != null && gqMap.size() > 0){
                            for (String s : gqMap.keySet()) {
                                String qty1  = s.split("dg")[1];
                                //一个管屏下有多少管圈;
                                Integer nownumber = gqMap.get(s);
                                //线别-0: 自动线,1: 手工线,
                                String cxtype = "1";
                                StringBuilder findZPCN = PartSchedulingSql.findZpCn(cxtype);
                                List<DgMomZPCN> forList1 = JDBCUtils.getForList(conn, DgMomZPCN.class, findZPCN.toString());
                                for (DgMomZPCN dgMomZPCN : forList1) {
                                    BigDecimal xxz = dgMomZPCN.getMOMLOWERLIMITTURNS();
                                    String xxzfh = dgMomZPCN.getMOMLOWERLIMITOPERATOR();
                                    BigDecimal sxz = dgMomZPCN.getMOMUPPERLIMITTURNS();
                                    String sxzfh = dgMomZPCN.getMOMUPPERLIMITOPERATOR();
                                    BigDecimal momsinglescreentime = dgMomZPCN.getMOMSINGLESCREENTIME();
                                    BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsinglescreentime,nownumber);
                                    if(time != null){
                                        Double multiply = MathUtil.multiply(time, qty1);
                                        gpzpsh = MathUtil.addPlus(gpzpsh, multiply,2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJGPZPSH(gpzpsh+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect8 = dgMomPartPlanList_FZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect8.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect8.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjgpzpsh = dgMomPartPlan.getBJGPZPSH();
                        time11 = MathUtil.addPlus(time11,bjgpzpsh,2);
                    }
                    zp_time.put(s,new BigDecimal(time11));
                }
                Map<String,Object> zpMapData = new HashMap<>();
                zpMapData.put("process","装配");
                toClDate(zpMapData,zp_time);
                fznList.add(zpMapData);
                //=================================装配=============================================================装配=======================================
                gxfh.put("fznList",fznList);
            }
            //=================================================智能备料线=========================================智能备料线=========================================================智能备料线=================================================
            //=================================================智能备料线=========================================智能备料线=========================================================智能备料线=================================================
            if (dgMomPartPlanList_ZN != null && dgMomPartPlanList_ZN.size() > 0) {
                Map<String,BigDecimal> qg_time = new HashMap<>();
                //=================================切管=================================
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_ZN) {
                    Double bjqgtime = 0.00;
                    Map<String, Integer> qgMap = new HashMap<>();
                    //切管
                    BigDecimal qgnumber = dgMomPartPlan.getQGNUMBER();
                    if (qgnumber != null && qgnumber.intValue() > 0) {
                        //切管头数存在；查询该部件的排料记录将切管头数
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        if(instance == null || instance.getID() == null){
                            throwException("部件信息：【"+dgMomPartPlan.getMOMJOBNUMBER()+"/"+dgMomPartPlan.getMOMPARTSDRAWINGNUMBER()+"】部件未排料!!!", -1);
                        }
                        //根据排料主表id，查询切法明细表，统计出不同材质，不同规格下的切管个数；
                        StringBuilder qfbSql = PartSchedulingSql.findQfbSql(instance.getID());
                        List<DgMomPljgQFB> dgMomPljgQFBList = JDBCUtils.getForList(conn, DgMomPljgQFB.class, qfbSql.toString());
                        if (dgMomPljgQFBList != null && dgMomPljgQFBList.size() > 0) {
                            for (DgMomPljgQFB dgMomPljgQFB : dgMomPljgQFBList) {
                                String mommaterialquality = dgMomPljgQFB.getMOMMATERIALQUALITY(); //材质
                                String momspecifications = dgMomPljgQFB.getMOMSPECIFICATIONS();   //规格
                                BigDecimal qty = dgMomPljgQFB.getQTY();
                                String key = momspecifications + "dg" + mommaterialquality;
                                if (qgMap.containsKey(key)) {
                                    Integer integer = qgMap.get(key);
                                    qgMap.put(key, integer + qty.intValue());
                                } else {
                                    qgMap.put(key, qty.intValue());
                                }
                            }
                        }
                        //========================================================查询备料产能;
                        if(qgMap != null && qgMap.size() > 0){
                            for (String s : qgMap.keySet()) {
                                Integer qgts = qgMap.get(s);
                                String momspecifications = s.split("dg")[0];  //规格
                                String mommaterialquality = s.split("dg")[1]; //材质
                                if(mommaterialquality.equals("SA-213T91Type1")){
                                    mommaterialquality = "SA-213T91type1";
                                }
                                String bh = momspecifications.split("×")[0].replace("φ","");
                                Double floor = Math.floor(Double.parseDouble(bh));
                                //线别-0: 自动线,1: 手工线,
                                String momlinetype = "0";
                                String jglx = "0";
                                String jglxName = "切管";
                                StringBuilder blcnList = PartSchedulingSql.findBlcnList(mommaterialquality,momlinetype,jglx);
                                List<DgMomBlCn> forList = JDBCUtils.getForList(conn, DgMomBlCn.class, blcnList.toString());
                                if(forList == null || forList.size() == 0){
                                    throwException("产线：自动线," +
                                                   "加工类别:"+jglxName+"," +
                                                   "材质："+mommaterialquality+"," +
                                                   "壁厚："+bh+",未维护备料产能", -1);
                                }
                                for (DgMomBlCn dgMomBlCn : forList) {
                                    BigDecimal xxz = dgMomBlCn.getMOMLOWERLIMITWALLTHICKNESS();
                                    String xxzfh = dgMomBlCn.getMOMLOWERLIMITOPERATOR();
                                    BigDecimal sxz = dgMomBlCn.getMOMUPPERLIMITWALLTHICKNESS();
                                    String sxzfh = dgMomBlCn.getMOMUPPERLIMITOPERATOR();
                                    BigDecimal momsingleprocessingtime = dgMomBlCn.getMOMSINGLEPROCESSINGTIME();
                                    BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,floor.intValue());
                                    if(time != null){
                                        Double multiply = MathUtil.multiply(time, qgts);
                                        bjqgtime = MathUtil.addPlus(bjqgtime, multiply,2);
                                        break;
                                    }

                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJQGTIME(bjqgtime+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect1 = dgMomPartPlanList_ZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect1.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect1.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjqgtime = dgMomPartPlan.getBJQGTIME();
                        time11 = MathUtil.addPlus(time11,bjqgtime,2);
                    }
                    qg_time.put(s,new BigDecimal(time11));
                }
                //------------------------------------------
                Map<String,Object> qgMapData = new HashMap<>();
                qgMapData.put("process","备料");
                toClDate(qgMapData,qg_time);
                znList.add(qgMapData);
                //=================================切管=================================

                Map<String,BigDecimal> jh_time = new HashMap<>();
                //================焊接（仅机焊【扣除】）,机焊-外圈的焊口数 (整个管屏中管径最大的管圈为外圈)=================================
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_ZN) {
                    Map<String, Integer> jhMap = new HashMap<>();
                    Double bjjhtime = 0.00;
                    //机焊
                    BigDecimal jhnumber = dgMomPartPlan.getJHNUMBER();
                    if (jhnumber != null && jhnumber.intValue() > 0) {
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        //根据排料主表id，查询拼法明细表，统计出不同壁厚的机焊个数；
                        StringBuilder qfbSql = PartSchedulingSql.findPfMxHJSql(instance.getID(), "机焊");
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, qfbSql.toString());
                        if (dgMomPtLxwlglljpfbmxList != null && dgMomPtLxwlglljpfbmxList.size() > 0) {
                            for (DgMomPtLxwlglljpfbmx dgmomptlxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                                //壁厚；
                                String momspecification = dgmomptlxwlglljpfbmx.getMOMSPECIFICATION();
                                BigDecimal qty = dgmomptlxwlglljpfbmx.getQTY();
                                String key = momspecification;
                                if (jhMap.containsKey(key)) {
                                    Integer integer = jhMap.get(key);
                                    jhMap.put(key, integer + qty.intValue());
                                } else {
                                    jhMap.put(key, qty.intValue());
                                }
                            }
                        }
                    }
                    //计算产能负荷
                    //========================================================查询焊接产能;
                    if(jhMap != null && jhMap.size() > 0){
                        for (String s : jhMap.keySet()) {
                            Integer jhts = jhMap.get(s);
                            String bh = s;
                            Double floor = Math.floor(Double.parseDouble(bh));
                            //线别-0: 自动线,1: 手工线,
                            String momlinetype = "0";
//                          //0,机焊
//                          //1,手氩
//                          String hjlx = "0";
//                          String hjlxName = "机焊";
                            StringBuilder hjCnList = PartSchedulingSql.findHjCnList(momlinetype);
                            List<DgMomJHCN> forList = JDBCUtils.getForList(conn, DgMomJHCN.class, hjCnList.toString());
                            for (DgMomJHCN dgMomJHCN : forList) {
                                BigDecimal xxz = dgMomJHCN.getMOMLOWERLIMITWALLTHICKNESS();
                                String xxzfh = dgMomJHCN.getMOMLOWERLIMITOPERATOR();
                                BigDecimal sxz = dgMomJHCN.getMOMUPPERLIMITWALLTHICKNESS();
                                String sxzfh = dgMomJHCN.getMOMUPPERLIMITOPERATOR();
                                BigDecimal momsingleprocessingtime = dgMomJHCN.getMOMSINGLEHEADWELDTIME();
                                BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,floor.intValue());
                                if(time != null){
                                    Double multiply = MathUtil.multiply(time, jhts);
                                    bjjhtime = MathUtil.addPlus(bjjhtime, multiply,2);
                                    break;
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJJHTIME(bjjhtime+"");
                }
                //=================================焊接（机焊）=================================
                //机焊-外圈的焊口数 (整个管屏中管径最大的管圈为外圈)
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_ZN) {
                    Map<String, Integer> jhwqMap = new HashMap<>();
                    Double bjjhwtime = 0.00;
                    //机焊
                    BigDecimal jhnumber = dgMomPartPlan.getJHNUMBER();
                    if (jhnumber != null && jhnumber.intValue() > 0) {
                        //查询排料主表
                        StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(dgMomPartPlan.getID());
                        DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                        //根据排料主表id，查询拼法明细表，统计出不同壁厚的机焊个数；
                        StringBuilder qfbSql = PartSchedulingSql.findPfMxHJWSql(instance.getID(), "机焊");
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, qfbSql.toString());
                        if (dgMomPtLxwlglljpfbmxList != null && dgMomPtLxwlglljpfbmxList.size() > 0) {
                            if (dgMomPtLxwlglljpfbmxList.size() == 1) {
                                //无外圈
                                continue;
                            }
                            String momspecification0 = dgMomPtLxwlglljpfbmxList.get(0).getMOMSPECIFICATION();
                            String momspecification1 = dgMomPtLxwlglljpfbmxList.get(1).getMOMSPECIFICATION();
                            if (momspecification0.equals(momspecification1)) {
                                //无外圈
                                continue;
                            }
                            //壁厚；
                            String momspecification = dgMomPtLxwlglljpfbmxList.get(0).getMOMSPECIFICATION();
                            BigDecimal qty = dgMomPtLxwlglljpfbmxList.get(0).getQTY();
                            String key = momspecification;
                            if (jhwqMap.containsKey(key)) {
                                Integer integer = jhwqMap.get(key);
                                jhwqMap.put(key, integer + qty.intValue());
                            } else {
                                jhwqMap.put(key, qty.intValue());
                            }
                        }
                    }
                    //机焊外圈产能；
                    //========================================================查询焊接产能;
                    if(jhwqMap != null && jhwqMap.size() > 0){
                        for (String s : jhwqMap.keySet()) {
                            Integer jhts = jhwqMap.get(s);
                            String bh = s;
                            Double floor = Math.floor(Double.parseDouble(bh));
                            //线别-0: 自动线,1: 手工线,
                            String momlinetype = "0";
                            StringBuilder hjCnList = PartSchedulingSql.findHjCnList(momlinetype);
                            List<DgMomJHCN> forList = JDBCUtils.getForList(conn, DgMomJHCN.class, hjCnList.toString());
                            for (DgMomJHCN dgMomJHCN : forList) {
                                BigDecimal xxz = dgMomJHCN.getMOMLOWERLIMITWALLTHICKNESS();
                                String xxzfh = dgMomJHCN.getMOMLOWERLIMITOPERATOR();
                                BigDecimal sxz = dgMomJHCN.getMOMUPPERLIMITWALLTHICKNESS();
                                String sxzfh = dgMomJHCN.getMOMUPPERLIMITOPERATOR();
                                BigDecimal momsingleprocessingtime = dgMomJHCN.getMOMSINGLEHEADWELDTIME();
                                BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsingleprocessingtime,floor.intValue());
                                if(time != null){
                                    Double multiply = MathUtil.multiply(time, jhts);
                                    bjjhwtime = MathUtil.addPlus(bjjhwtime, multiply,2);
                                    break;
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJJHWTIME(bjjhwtime+"");
                }
                //智能制造中心的机焊= 所有机焊焊口-外圈机焊焊口
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_ZN) {
                    String bjjhtime = dgMomPartPlan.getBJJHTIME();
                    String bjjhwtime = dgMomPartPlan.getBJJHWTIME();
                    if(bjjhtime == null || Double.parseDouble(bjjhtime) == 0 ){
                        dgMomPartPlan.setBJJHTIME("0.00");
                    }else{
                        if(bjjhwtime == null || Double.parseDouble(bjjhwtime) == 0 ){
                            System.out.println("无外圈");
                        }else{
                            Double subtract = MathUtil.subtract(bjjhtime, bjjhwtime);
                            dgMomPartPlan.setBJJHTIME(subtract+"");
                        }
                    }
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect6 = dgMomPartPlanList_ZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect6.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect6.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjjhtime = dgMomPartPlan.getBJJHTIME();
                        time11 = MathUtil.addPlus(time11,bjjhtime,2);
                    }
                    jh_time.put(s,new BigDecimal(time11));
                }
                //------------------------------------------
                Map<String,Object> jhMapData = new HashMap<>();
                jhMapData.put("process","机焊");
                toClDate(jhMapData,jh_time);
                znList.add(jhMapData);
                //=================================焊接（机焊）================================
                //=================================弯管（手弯单R）==============================
                Map<String,BigDecimal> wgMap = new HashMap<>();
                Map<String,BigDecimal> wgDRMap = new HashMap<>();
                //按照月度分组
                Map<String, List<DgMomPartPlan>> collect = dgMomPartPlanList_ZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect.keySet()) {
                    BigDecimal wgdrnumber_sum = new BigDecimal(0);
                    List<DgMomPartPlan> dgMomPartPlansList = collect.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        BigDecimal wgdrnumber = dgMomPartPlan.getWGDRNUMBER();
                        if (wgdrnumber != null && wgdrnumber.intValue() > 0) {
                            wgdrnumber_sum = new BigDecimal(MathUtil.add(wgdrnumber_sum,wgdrnumber));
                        }
                    }
                    wgDRMap.put(s,wgdrnumber_sum);
                }
                //产能负荷统计；
                //线别-0: 自动线,1: 手工线,
                String cxtype1 = "0";
                //R数量-0: 单R,1: 双R,
                String wglx1 = "0";
                StringBuilder wgcnSql = PartSchedulingSql.findWgCn(cxtype1,wglx1);
                DgMomWGCN dgMomWGCN = JDBCUtils.getInstance(conn, DgMomWGCN.class, wgcnSql.toString());
                if(dgMomWGCN == null || dgMomWGCN.getMOMSINGLEPROCESSINGTIME() == null){
                    throwException("【单R】弯管产能没有维护！！！", -1);
                }
                BigDecimal momsingleprocessingtime = dgMomWGCN.getMOMSINGLEPROCESSINGTIME();
                for (String s : wgDRMap.keySet()) {
                    BigDecimal bigDecimal = wgDRMap.get(s);
                    Double aDouble = MathUtil.multiply_2(bigDecimal, momsingleprocessingtime, 2);
                    wgDRMap.put(s,new BigDecimal(aDouble));
                }
                //=================================弯管（手弯单R）==============================

                //=================================弯管（手弯双R）==============================
                Map<String,BigDecimal> wgSRMap = new HashMap<>();
                //按照月度分组
                for (String s : collect.keySet()) {
                    BigDecimal wgsrnumber_sum = new BigDecimal(0);
                    List<DgMomPartPlan> dgMomPartPlansList = collect.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        BigDecimal wgsrnumber = dgMomPartPlan.getWGSRNUMBER();
                        if (wgsrnumber != null && wgsrnumber.intValue() > 0) {
                            wgsrnumber_sum = new BigDecimal(MathUtil.add(wgsrnumber_sum,wgsrnumber));
                        }
                    }
                    wgSRMap.put(s,wgsrnumber_sum);
                }
                //产能负荷统计；
                //线别-0: 自动线,1: 手工线,
                String cxtype2 = "0";
                //R数量-0: 单R,1: 双R,
                String wglx2 = "1";
                StringBuilder wgcnSql2 = PartSchedulingSql.findWgCn(cxtype2,wglx2);
                DgMomWGCN dgMomWGCN2 = JDBCUtils.getInstance(conn, DgMomWGCN.class, wgcnSql2.toString());
                if(dgMomWGCN2 == null || dgMomWGCN2.getMOMSINGLEPROCESSINGTIME() == null){
                    throwException("【双R】弯管产能没有维护！！！", -1);
                }
                BigDecimal momsingleprocessingtime2 = dgMomWGCN2.getMOMSINGLEPROCESSINGTIME();
                for (String s : wgSRMap.keySet()) {
                    BigDecimal bigDecimal = wgSRMap.get(s);
                    Double aDouble = MathUtil.multiply_2(bigDecimal, momsingleprocessingtime2, 2);
                    wgSRMap.put(s,new BigDecimal(aDouble));
                }
                //=================================弯管（手弯双R）=======================================
                //单R+双R;
                for (String s : collect.keySet()) {
                    BigDecimal bigDecimal1 = wgDRMap.get(s);
                    BigDecimal bigDecimal2 = wgSRMap.get(s);
                    Double aDouble = MathUtil.addPlus(bigDecimal1, bigDecimal2, 2);
                    //月度；
                    wgMap.put(s,new BigDecimal(aDouble));
                }
                //------------------------------------------
                Map<String,Object> wgMapData = new HashMap<>();
                wgMapData.put("process","弯管");
                toClDate(wgMapData,wgMap);
                znList.add(wgMapData);
                //=================================装配=======================================
                Map<String,BigDecimal> zp_time = new HashMap<>();
                for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList_ZN) {
                    Double gpzpsh = 0.00;
                    //查询该部件下的管屏，并且找到有多少管圈;
                    String ssbjid = dgMomPartPlan.getSSBJID();
                    //查询零件清单表；
                    StringBuilder ljqdListSql = PartSchedulingSql.findLjqdGPList(ssbjid);
                    List<DgFgmComponent> forList = JDBCUtils.getForList(conn, DgFgmComponent.class, ljqdListSql.toString());
                    if(forList!=null && forList.size()>0){
                        Map<String,Integer> gqMap = new HashMap<>();
                        for (DgFgmComponent dgFgmComponent : forList) {
                            String seqno = dgFgmComponent.getSEQNO();
                            String qty = dgFgmComponent.getQTY();
                            String key = seqno+"dg"+qty;
                            //获取该管屏下的管圈；
                            StringBuilder ljqdGQListSql = PartSchedulingSql.findLjqdGQList(dgFgmComponent);
                            List<DgFgmComponent> gqList = JDBCUtils.getForList(conn, DgFgmComponent.class, ljqdGQListSql.toString());
                            if(gqList != null && gqList.size() > 0){
                                int gqs = gqList.size();
                                gqMap.put(key,gqs);
                            }
                        }
                        //=========计算负荷时间===========================================================================
                        if(gqMap != null && gqMap.size() > 0){
                            for (String s : gqMap.keySet()) {
                                String qty1  = s.split("dg")[1];
                                //一个管屏下有多少管圈;
                                Integer nownumber = gqMap.get(s);
                                String cxtype = "0";
                                StringBuilder findZPCN = PartSchedulingSql.findZpCn(cxtype);
                                List<DgMomZPCN> forList1 = JDBCUtils.getForList(conn, DgMomZPCN.class, findZPCN.toString());
                                for (DgMomZPCN dgMomZPCN : forList1) {
                                    BigDecimal xxz = dgMomZPCN.getMOMLOWERLIMITTURNS();
                                    String xxzfh = dgMomZPCN.getMOMLOWERLIMITOPERATOR();
                                    BigDecimal sxz = dgMomZPCN.getMOMUPPERLIMITTURNS();
                                    String sxzfh = dgMomZPCN.getMOMUPPERLIMITOPERATOR();
                                    BigDecimal momsinglescreentime = dgMomZPCN.getMOMSINGLESCREENTIME();
                                    BigDecimal time = toZhTime(xxz,xxzfh,sxz,sxzfh,momsinglescreentime,nownumber);
                                    if(time != null){
                                        Double multiply = MathUtil.multiply(time, qty1);
                                        gpzpsh = MathUtil.addPlus(gpzpsh, multiply,2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    dgMomPartPlan.setBJGPZPSH(gpzpsh+"");
                }
                //按照月度分组；
                Map<String, List<DgMomPartPlan>> collect111 = dgMomPartPlanList_ZN.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
                for (String s : collect111.keySet()) {
                    Double time11 = 0.00;
                    List<DgMomPartPlan> dgMomPartPlansList = collect111.get(s);
                    for (DgMomPartPlan dgMomPartPlan : dgMomPartPlansList) {
                        String bjgpzpsh = dgMomPartPlan.getBJGPZPSH();
                        time11 = MathUtil.addPlus(time11,bjgpzpsh,2);
                    }
                    zp_time.put(s,new BigDecimal(time11));
                }
                //------------------------------------------
                Map<String,Object> zpMapData = new HashMap<>();
                zpMapData.put("process","装配");
                toClDate(zpMapData,zp_time);
                znList.add(zpMapData);
                //=================================装配=============================================================装配=======================================
                gxfh.put("znList",znList);
            }
            conn.commit();
            return AjaxResult.success(gxfh);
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

    private void toClDate(Map<String, Object> qgMapData, Map<String, BigDecimal> qg_time) {
        Double hjfh = 0.00;
        for (String s : qg_time.keySet()) {
            BigDecimal bigDecimal = qg_time.get(s);
            hjfh = MathUtil.addPlus(hjfh,bigDecimal,2);
            qgMapData.put("month"+s,bigDecimal);
        }
        Double divide = MathUtil.divide(hjfh, qg_time.size());
        qgMapData.put("averageloadrate",divide);
    }

    private BigDecimal toZhTime(BigDecimal xxz, String xxzfh, BigDecimal sxz, String sxzfh, BigDecimal momsinglescreentime, Integer nownumber) {


        List<Integer> szlist = new ArrayList<>();
        //把上限，下限，符号转化成数组；
        if(xxz == null && sxz != null){
            //查看上限符号；
            if(sxzfh.equals("0")){
                //不包含自身；
                for (int i = 0;i < sxz.intValue();i++){
                    szlist.add(i);
                }
            }else{
                //包含自身；
                for (int i = 0;i <= sxz.intValue();i++){
                    szlist.add(i);
                }
            }
            //判断元素内，使用有匹配的元素；
            for (Integer d : szlist) {
                if(d==nownumber){
                    return momsinglescreentime;
                }
            }
        }else if(xxz != null && sxz == null){
            if(xxzfh.equals("0")){
                //不包含自身；
                for (int i = xxz.intValue() + 1; i < 200;i++){
                    szlist.add(i);
                }
            }else{
                //包含自身；
                for (int i = xxz.intValue(); i < 200;i++){
                    szlist.add(i);
                }
            }
            //判断元素内，使用有匹配的元素；
            for (Integer d : szlist) {
                if(d==nownumber){
                    return momsinglescreentime;
                }
            }
        }else if(xxz != null && sxz != null){
            for (int i = xxz.intValue(); i <= sxz.intValue();i++){
                szlist.add(i);
            }
            if(xxzfh.equals("1")){
                //去除第一个
                szlist.remove(0);
            }
            if(sxzfh.equals("1")){
                //去除最后一个
                szlist.remove(szlist.size()-1);
            }
            for (Integer d : szlist) {
                if(d==nownumber){
                    return momsinglescreentime;
                }
            }
        }
        return null;
    }

    public AjaxResult checkCapacityTableHander(List<DgMomPartPlan> dgMomPartPlanList) {
        List<Map<String, String>> tableHeardList = new ArrayList<>();
        Map<String, String> map1 = new HashMap<>();
        map1.put("lm", "工序");
        map1.put("zd", "process");
        tableHeardList.add(map1);
        for (DgMomPartPlan dgMomPartPlan : dgMomPartPlanList) {
            String rollingplandate = dgMomPartPlan.getSCROLLPLANDATESTR();
            dgMomPartPlan.setMOMBY1(rollingplandate.substring(0, 7));
        }
        Collections.sort(dgMomPartPlanList, Comparator.comparing(DgMomPartPlan::getMOMBY1));
        //按照月度分组；
        Map<String, List<DgMomPartPlan>> collect1 = dgMomPartPlanList.stream().collect(Collectors.groupingBy(DgMomPartPlan::getMOMBY1));
        for (String s : collect1.keySet()) {
            Map<String, String> map = new HashMap<>();
            map.put("lm", s);
            map.put("zd", "month"+s);
            tableHeardList.add(map);
        }
        Map<String, String> map2 = new HashMap<>();
        map2.put("lm", "平均负载率");
        map2.put("zd", "averageloadrate");
        tableHeardList.add(map2);
        return AjaxResult.success(tableHeardList);
    }
}
