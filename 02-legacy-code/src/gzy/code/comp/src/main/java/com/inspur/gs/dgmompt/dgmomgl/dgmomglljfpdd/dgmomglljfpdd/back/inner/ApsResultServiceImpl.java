package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.alibaba.fastjson.JSON;
import com.google.common.base.CharMatcher;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.DispatchDetailServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.LayoutReportStatisticsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.HttpClientResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.HttpClientUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.UrlConstant;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ApsResultServiceImpl extends BaseServiceImpl implements ApsResultService {
    private Logger logger = LoggerFactory.getLogger(ApsResultServiceImpl.class);

    private String QG = "切管";
    private String ZNBLDG = "智能备料二线短管加工站";
    private String lineMetaDataId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjgcxgl.dgmomglyjyzzjgcxgl.back.DgYjylineManagement";
    private String djhProcessNo = "S20231101001";
    private String wgProcessName = "弯管";
    private String dispatchOrderDetailNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrderDetail";
    private String dispatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";

    private String DISPATCHORDERAPSQTY_BQL = "update dispatchOrder.dispatchOrder set apsCurrentNum = 0,teamPlanFinishQty = teamPlanFinishQty - apsCurrentNum,PLANSTATUS = (case when QTY = teamPlanFinishQty - apsCurrentNum then '2' else '1' end ) where apsCurrentNum is not null and apsCurrentNum != 0";
    private List<String> DISPATCHORDER_CONFIG_ID = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
    private String getDispatchOrderDetail = "select cbo.id batchComponentOrderId,cbo.batchNo batchNo,do.JOBNUMBER jobNumber,do.PARTSDRAWINGNUMBER partsDrawingNumber,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.id dispatchOrderId,do.processName processName,do.processNo processNo,do.PROCESSSERIALNUMBER processSerialNumber,do.QTY dispatchNumber,do.MOMWORKSHOPLD MomWorkshopld,do.MATERIALID materialSpecification from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gl,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX glmx,DgYjyStandardProcess.DgYjyStandardProcess pr where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and to_number(do.PROCESSSERIALNUMBER) <= @processSerialNumber and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId AND do.PROCESSNO = pr.MOMPROCESSCODE AND pr.id = glmx.MOMPROCESSID AND glmx.PARENTID = gl.ID AND gl.MOMPROCESSNAME = '装配' AND cbo.BATCHNO in (@batchNos)  order by do.batchComponentOrderId ";
    private String getBatchNoDispatchOrderDetail = "select distinct cbo.BATCHNO batchNo from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gl,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX glmx,DgYjyStandardProcess.DgYjyStandardProcess pr where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and to_number(do.PROCESSSERIALNUMBER) <= @processSerialNumber and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId AND do.PROCESSNO = pr.MOMPROCESSCODE AND pr.id = glmx.MOMPROCESSID AND glmx.PARENTID = gl.ID AND gl.MOMPROCESSNAME = '装配' ";

    private String getProcessGroup = "select gx.MOMPROCESSNAME processGroupName,gx.MOMPROCESSCODE processGroupCode ,p.MOMPROCESSNAME processName,p.MOMPROCESSCODE processCode from DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gx,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX gxz,DgYjyStandardProcess.DgYjyStandardProcess p where gx.id = gxz.PARENTID and gxz.MOMPROCESSID = p.ID and (gx.MOMDATASTATE is null or gx.MOMDATASTATE = '0') and (gxz.MOMDATASTATE is null or gxz.MOMDATASTATE = '0') and p.MOMPROCESSCODE = @processNo and p.MOMPROCESSNAME = @processName";
    private String getAssemblyComponent = "select xh.MOMCOMPONENTID componentGid,xh.MOMTOTALNUMBER consumptionQty,comp.DRAWING componentDrawingNo from dispatchOrder.dispatchOrder do,DGMOMGLFGMJCSJWLXH.DGMOMGLFGMJCSJWLXH xh,DgFgmComponent.DgFgmComponent comp where do.id in (@dispatchOrderIds) and do.ROUTINGDETAILID = xh.MOMPROCESSROUTEDETAILID and xh.MOMCOMPONENTID = comp.ID and (do.HASDELETED is null or do.HASDELETED = '0') and (xh.MOMDATASTATE is null or xh.MOMDATASTATE = '0') and (comp.ISDELETE is null or comp.ISDELETE = 0)";
    private String updateDo = "update " + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " set teamPlanFinishQty = teamPlanFinishQty + 1 ,planStatus = '2'  where id in (@ids) ";
    private String getDispatchOrderProcessXh = "select distinct do.PROCESSSERIALNUMBER processSerialNumber from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId and do.PROCESSNAME like '%管屏整体热处理%'";

    @Override
    public synchronized Result createNewOrder(List<ApsResult> apsResults) {
        logger.error("APS排产结果请求参数: " + JSON.toJSONString(apsResults));
        boolean inValid = checkApsResult(apsResults);
        if (!inValid) {
            return new Result(500, "参数异常!");
        }
        Map<String, List<ApsResult>> batchComponentOrderIdGroup = apsResults.stream().collect(Collectors.groupingBy(ApsResult::getBatchComponentOrderId));
        Map<String, Integer> batchComponentOrderId2apsQty = new HashMap<>();
        batchComponentOrderIdGroup.forEach((k, v) -> {
            batchComponentOrderId2apsQty.put(k, v.stream().mapToInt(ApsResult::getDispatchNumber).sum());
        });
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        Result r = null;
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IStandardLcp dispatchOrderDetailLcp = LcpFactoryManagerUtils.createLcp(dispatchOrderDetailNameSpace);
            IStandardLcp dispatchOrderLcp = LcpFactoryManagerUtils.createLcp(dispatchOrderNameSpace);

            for (String batchComponentOrderId : batchComponentOrderId2apsQty.keySet()) {
                EntityFilter filters = new EntityFilter();
                filters.addFilterConditions(DispatchDetailServiceImpl.getInstance().getFilterConditions(batchComponentOrderId));
                List<IEntityData> dispatchOrdersEntityData = dispatchOrderLcp.query(filters);
                if (dispatchOrdersEntityData.isEmpty()) {
                    r = new Result(500, "通过零件id：" + batchComponentOrderId + ",查询不到派工单数据!");
                    break;
                }
                if (!validDispatchApsNum(batchComponentOrderId2apsQty, batchComponentOrderId, dispatchOrdersEntityData)) {
                    r = new Result(500, "通过零件id：" + batchComponentOrderId + ",查询到派工单提交aps排产数量,与aps排产结果数量不相等!");
                    break;
                }
            }
            //生成派工单明细
            DispatchDetailServiceImpl.getInstance().generateDispatchDetail(apsResults, dispatchOrderDetailLcp, dispatchOrderLcp, true);

            if (r != null && r.getCode() == 500) {
                tran.rollback();
                logger.error(r.toString());
                return r;
            } else {
                //集控
                /*CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    return ProductionPlanServiceImpl.getInstance().pushProductionPlan(new ArrayList<>(batchComponentOrderIdGroup.keySet()));
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info(v.toString());
                    } else {
                        logger.error("集控请求异常: " + e.getMessage());
                    }
                });
                System.out.println("createNewOrder:" + Thread.currentThread().getName());*/
                boolean pushJkSuccess = ProductionPlanServiceImpl.getInstance().pushProductionPlan(new ArrayList<>(batchComponentOrderIdGroup.keySet()));
                CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    //数字孪生统计
                    SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                    try {
                        List<ComponentFinish> componentLayoutReportData = buildComponentFinish(apsResults);
                        List<ApsReport> apsReports = buildApsReports(apsResults);
                        List<UnitStatistics> unitStatistics = buildUnitStatistics(apsResults);
                        LayoutReportStatisticsServiceImpl.getInstance().postPartStatistics(componentLayoutReportData);
                        LayoutReportStatisticsServiceImpl.getInstance().apsReportStatistics(apsReports);
                        LayoutReportStatisticsServiceImpl.getInstance().postUnitStatistics(unitStatistics);
                    } catch (Throwable e) {
                        throw e;
                    } finally {
                        SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info("数字孪生请求：" + v.toString());
                    } else {
                        logger.error("数字孪生请求异常: " + e.getMessage());
                    }
                });
                tran.commit();
                logger.error("APS排产结果处理: 成功");
                return new Result(200, "success");
            }
        } catch (Throwable e) {
            tran.rollback();
            r = new Result(500, e.getMessage());
            logger.error(r.toString());
            logger.error("APS排产结果处理: 失败.");
            return r;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }

    }

    public List<UnitStatistics> buildUnitStatistics(List<ApsResult> apsResults) {
        List<UnitStatistics> unitStatistics = new ArrayList<>();
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        String yearMonth = LocalDate.now().format(fmt);
        int partsOrderCount = getPartsOrderCount(apsResults);
        if (partsOrderCount > 0) {
            UnitStatistics us = new UnitStatistics();
            us.setYearmonth(yearMonth);
            us.setPlan(partsOrderCount);
            us.setReal(0);
            setLineTypeByLineId(apsResults.get(0).getProductionLineId(), us);
            unitStatistics.add(us);
        }
        return unitStatistics;
    }

    public int getPartsOrderCount(List<ApsResult> apsResults) {
        logger.error("getPartsOrderCount begin");
        Set<String> cboIds = apsResults.stream().map(ApsResult::getBatchComponentOrderId).collect(Collectors.toSet());
        ArrayList<String> ids = new ArrayList<>(cboIds);
        logger.error("getPartsOrderCount: " + ids);
        String bql = "select count(distinct sc.id) as partsOrderCount from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL sc,componentBatchOrder.componentBatchOrder cbo where sc.id = cbo.PARTORDERPLANID and sc.MOMBY20 is null and cbo.id in (@cboIds);";
        Object o = getBqlExecuter().executeScalar(bql, Arrays.asList("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b", "e8fc0ae7-8956-48ef-9266-6d180350cdd5"), getBqlExecuter().makeInParam("cboIds", ids));
        int partsOrderCount = o == null ? 0 : Integer.parseInt(String.valueOf(o));
        logger.error("getPartsOrderCount end, partsOrderCount:" + partsOrderCount);
        return partsOrderCount;
    }

    public void setLineTypeByLineId(String k, UnitStatistics componentFinish) {
        IStandardLcp lcp = getLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjgcxgl.dgmomglyjyzzjgcxgl.back.DgYjylineManagement");
        RespectiveRetrieveResult retrieve = lcp.retrieve(k);
        if (retrieve != null) {
            IEntityData data = retrieve.getData();
            if (data != null && data.getValue("MomLineName") != null) {
                String momLineName = (String) data.getValue("MomLineName");
                componentFinish.setLine_id(momLineName);
            }
        }
    }

    public List<ApsReport> buildApsReports(List<ApsResult> apsResults) {
        List<ApsReport> apsReports = new ArrayList<>();
        Map<String, Integer> groupToSumDispatchNumber = apsResults.stream().collect(Collectors.groupingBy(apsResult -> apsResult.getProductionLineId() + " " + apsResult.getTeamClasses(), Collectors.summingInt(ApsResult::getDispatchNumber)));
        groupToSumDispatchNumber.forEach((k, v) -> {
            String[] s = k.split(" ");
            String lineId = s[0];
            String classes = s[1];
            ApsReport apsReport = new ApsReport();
            IEntityData cxEd = getById(lineId, NameSpaceEnum.DgYjylineManagement);
            IEntityData bcEd = getById(classes, NameSpaceEnum.DgYjyClassesManage);
            if (cxEd != null && bcEd != null) {
                String momLineName = (String) cxEd.getValue("MomLineName");
                apsReport.setLine_id(momLineName);
                apsReport.setPlan(new BigDecimal(String.valueOf(v)));
                apsReport.setClasses_id((String) bcEd.getValue("MomClassesName"));
                try {
                    apsReport.setDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                apsReports.add(apsReport);
            }
        });
        return apsReports;
    }

    public List<ComponentFinish> buildComponentFinish(List<ApsResult> apsResults) {
        List<ComponentFinish> componentFinishes = new ArrayList<>();
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        apsResults.stream().forEach(apsResult -> apsResult.setPd(LocalDate.now().format(fmt)));
        Map<String, List<ApsResult>> groupToSumDispatchNumber = apsResults.stream().collect(Collectors.groupingBy(apsResult -> apsResult.getPd() + " " + apsResult.getProductionLineId() + " " + apsResult.getBatchComponentOrderId()));
        groupToSumDispatchNumber.forEach((k, v) -> {
            String[] s = k.split(" ");
            String pd = s[0];
            String lineId = s[1];
            ComponentFinish componentFinish = new ComponentFinish();
            IEntityData ed = getById(lineId, NameSpaceEnum.DgYjylineManagement);
            if (ed != null) {
                String momLineName = (String) ed.getValue("MomLineName");
                componentFinish.setLine_id(momLineName);
                componentFinish.setPlan((int) v.stream().map(ApsResult::getBatchComponentOrderId).distinct().count());
                componentFinish.setYearmonth(pd);
                componentFinish.setType(momLineName.contains("长管") ? "长管" : momLineName.contains("短管") ? "短管" : momLineName.contains("大管") ? "大管" : momLineName);
                componentFinishes.add(componentFinish);
            }
        });
        return componentFinishes;
    }


    @Override
    public synchronized Result createNewOrder102(ApsResult102Plan apsResult102Plan) {
        long startTime = System.currentTimeMillis();
        String jsonString = JSON.toJSONString(apsResult102Plan);
        logger.error("APS排产结果102请求参数: " + jsonString);
        List<ApsResult102> apsResults = apsResult102Plan.getShiftPlan();
        List<ApsResult102NeedPlan> needPlan = apsResult102Plan.getNeedPlan();
        boolean inValid = checkApsResult102(apsResults);
        if (!inValid) {
            return new Result(500, "参数异常!");
        }

        if (apsResults.stream().anyMatch(ar -> ar.getPlanType() == null)) {
            return new Result(500, "planType参数为空.");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> lineIds = apsResults.stream().map(ApsResult102::getProductionLineId).distinct().collect(Collectors.toList());
        checkExistByIds(lineIds, NameSpaceEnum.DgYjylineManagement);
        /**
         * 计划类型(计划类型0:备料计划,1:机焊计划,2:弯管计划,3:组装焊计划)
         * 备料计划：有切法ID、切法明细ID、分组号、是否换产字段
         * 机焊计划：有NO号字段
         */
        Map<Integer, List<ApsResult102>> planTypeGroup = apsResults.stream().collect(Collectors.groupingBy(ApsResult102::getPlanType));
        int apsSubmitCount = 0;
        //是否已提交  一个部件只排产一次
        String anyBatchComponentOrderId = apsResults.stream().filter(x -> 0 == x.getPlanType()).map(ApsResult102::getBatchComponentOrderId).findAny().orElse("");
        if (StringUtils.isNotBlank(anyBatchComponentOrderId)) {
            apsSubmitCount = bqlExecuteScalar("select count(distinct scgl.id) as apsSubmitCount from componentBatchOrder.componentBatchOrder cbo,DGMOMGLCLFSCGL.DGMOMGLCLFSCGL scgl,componentOrder.componentOrder co where cbo.COMPONENTORDERID = co.id and co.PARTORDERPLANID = scgl.ID and cbo.id = @cboId and scgl.apsSubmit is not null and scgl.apsSubmit = '1'", Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.componentOrder), Arrays.asList("cboId"), Arrays.asList(anyBatchComponentOrderId));
            if (apsSubmitCount > 0) {
                return new Result(500, "已提交排产结果,请勿重复提交!");
            }
        }

        //是否已提交  一个部件只排产一次
        String componentOrderId = apsResults.stream().filter(x -> 0 != x.getPlanType()).map(ApsResult102::getBatchComponentOrderId).findAny().orElse("");
        if (StringUtils.isNotBlank(componentOrderId)) {
            apsSubmitCount = bqlExecuteScalar("select count(distinct scgl.id) as apsSubmitCount from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL scgl,componentOrder.componentOrder co where co.PARTORDERPLANID = scgl.ID and co.id = @coId and scgl.apsSubmit is not null and scgl.apsSubmit = '1'", Arrays.asList(NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.componentOrder), Arrays.asList("coId"), Arrays.asList(componentOrderId));
            if (apsSubmitCount > 0) {
                return new Result(500, "已提交排产结果,请勿重复提交!");
            }
        }

        JpaTransaction tran = JpaTransaction.getTransaction();
        Result r = null;
        try {
            tran.begin(TransactionPropagation.REQUIRED);

            checkParam(planTypeGroup);
            Set<String> jobNumbers = new HashSet<>();
            Set<String> partsDrawingNumbers = new HashSet<>();
            IStandardLcp lcpLine = LcpFactoryManagerUtils.createLcp(lineMetaDataId);
            String znbldgLineId = getZnbldgLineId(lcpLine);
            for (ApsResult102 apsResult : apsResults) {
                List<DispatchOrderDetail> dods = new ArrayList<>();
                //手动线不生成派工单明细
                String batchComponentOrderId = apsResult.getBatchComponentOrderId();
                Integer planType = apsResult.getPlanType();
                EntityFilter entityFilter = null;
                JhTeamPlan jhTeamPlan = null;
                List<ElbowClassPlan> elbowClassPlans = new ArrayList<>();
                switch (planType) {
                    case 0:
                        EntityFilter blEntityFilter = getEntityFilter(Arrays.asList("batchComponentOrderId"), Arrays.asList(batchComponentOrderId));
                        entityFilter = blEntityFilter;
                        break;
                    case 1:
                        jhTeamPlan = buildJhTeamPlan(apsResult);
                        String jhBatchComponentOrderId = getJhBatchComponentOrderId(batchComponentOrderId, jhTeamPlan, apsResult.getNo());
                        EntityFilter jhEntityFilter = getEntityFilter(Arrays.asList("batchComponentOrderId", "processNo"), Arrays.asList(jhBatchComponentOrderId, djhProcessNo));
                        entityFilter = jhEntityFilter;
                        break;
                    case 2:
                        ElbowClassPlan elbowClassPlan = buildElbowClassPlan(apsResult);
                        List<String> wgBatchComponentOrderIds = getWgBatchComponentOrderId(batchComponentOrderId, elbowClassPlan, elbowClassPlans, apsResult.getNo());
                        EntityFilter wgEntityFilter = getEntityFilterIn(Arrays.asList("batchComponentOrderId", "processName"), Arrays.asList(wgBatchComponentOrderIds, Arrays.asList(wgProcessName)));
                        entityFilter = wgEntityFilter;
                        break;
                    case 3:
                        handleAssemblyPlan(apsResult);
                        break;
                    default:
                        throw new RuntimeException("参数planType错误,值:!" + planType);
                }
                if (entityFilter != null) {
                    List<DispatchOrder102> dispatchOrder102s = getManyByEntityFilter(NameSpaceEnum.dispatchOrder, entityFilter, new BaseConverter<DispatchOrder102>() {
                    });
                    if (dispatchOrder102s.isEmpty()) {
                        throw new RuntimeException("查询不到派工单.");
                    }
                    setDods(dods, apsResult, dispatchOrder102s, znbldgLineId, jobNumbers, partsDrawingNumbers);
                    batchSave(dods, NameSpaceEnum.dispatchOrderDetail);
                    saveJhTeamPlans(dods, jhTeamPlan, dispatchOrder102s);
                    saveElbowPlans(dods, elbowClassPlans, dispatchOrder102s);
                }
            }

            String updateApsSubmit = "update DGMOMGLCLFSCGL.DGMOMGLCLFSCGL set APSSUBMIT = '1' where MOMJOBNUMBER in (@jobNumbers) and MOMPARTSDRAWINGNUMBER in (@partsDrawingNumbers)";
            int updateApsSubmitCount = bqlExecute(updateApsSubmit, Arrays.asList(NameSpaceEnum.DGMOMGLCLFSCGL), Arrays.asList("jobNumbers", "partsDrawingNumbers"), Arrays.asList(new ArrayList(jobNumbers), new ArrayList(partsDrawingNumbers)));
            logger.error("updateApsSubmitCount: " + updateApsSubmitCount);
            //保存上料计划
            if (!CollectionUtils.isEmpty(needPlan)) {
                needPlan.stream().forEach(n -> n.setQty(n.getNumber()));
                batchSave(needPlan, NameSpaceEnum.FeedingPlan);

                CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    try {
                        HttpClientResult httpClientResult = HttpClientUtils.doPost(getUrlByCode(UrlConstant.Post_Transportation_Plan), createHeaders(UrlConstant.ClientId, UrlConstant.Post_Transportation_Plan), needPlan);
                        int code = httpClientResult.getCode();
                        logger.error("组屏需求计划请求响应码:{}", code);
                        updateApsReqAndRespParamLog102(jsonString, jobNumbers, partsDrawingNumbers);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info(v.toString());
                    } else {
                        logger.error("组屏需求计划请求异常: " + e.getMessage());
                    }
                });
            }
            if (r != null && r.getCode() == 500) {
                tran.rollback();
                logger.error(r.toString());
                return r;
            }
            long endTime = System.currentTimeMillis();
            logger.error("APS-102排产结果处理成功,耗时：{}秒.", (endTime - startTime) / 1000);
            tran.commit();
            return new Result(200, "success");
        } catch (Throwable e) {
            tran.rollback();
            r = new Result(500, e.getMessage());
            logger.error(r.toString());
            return r;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private Map<String, String> createHeaders(String clientId, String operationCode) {
        Map<String, String> headers = new HashMap<>();
        headers.put("ClientId", clientId);
        headers.put("OperationCode", operationCode);
        return headers;
    }

    public String getUrlByCode(String urlCode) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
            List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
            }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
            if (resultList.size() == 1) {
                InterfaceConfig interfaceConfig = resultList.get(0);
                return interfaceConfig.getHost() + interfaceConfig.getUri();
            } else {
                throw new RuntimeException("通过urlCode[" + urlCode + "],查询第三方接口配置出错!");
            }
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }
    /*public Result batchCreateOrder102(ApsResult102Plan apsResult102Plan) {
        String jsonString = JSON.toJSONString(apsResult102Plan);
        logger.error("APS排产结果102请求参数: " + jsonString);
        List<ApsResult102> apsResults = apsResult102Plan.getShiftPlan();
        List<ApsResult102NeedPlan> needPlan = apsResult102Plan.getNeedPlan();
        boolean inValid = checkApsResult102(apsResults);
        if (!inValid) {
            return new Result(500, "参数异常!");
        }

        if (apsResults.stream().anyMatch(ar -> ar.getPlanType() == null)) {
            return new Result(500, "planType参数为空.");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> lineIds = apsResults.stream().map(ApsResult102::getProductionLineId).distinct().collect(Collectors.toList());
        checkExistByIds(lineIds, NameSpaceEnum.DgYjylineManagement);
        */

    /**
     * 计划类型(计划类型0:备料计划,1:机焊计划,2:弯管计划,3:组装焊计划)
     * 备料计划：有切法ID、切法明细ID、分组号、是否换产字段
     * 机焊计划：有NO号字段
     *//*
        Map<Integer, List<ApsResult102>> planTypeGroup = apsResults.stream().collect(Collectors.groupingBy(ApsResult102::getPlanType));

        JpaTransaction tran = JpaTransaction.getTransaction();
        Result r = null;
        try {
            tran.begin(TransactionPropagation.REQUIRED);

            checkParam(planTypeGroup);
            Set<String> jobNumbers = new HashSet<>();
            Set<String> partsDrawingNumbers = new HashSet<>();
            IStandardLcp lcpLine = LcpFactoryManagerUtils.createLcp(lineMetaDataId);
            String znbldgLineId = getZnbldgLineId(lcpLine);
            EntityFilter entityFilter = null;
            List<DispatchOrderDetail> dods = new ArrayList<>();
            List<JhTeamPlan> jhTeamPlans = new ArrayList<>();
            List<ElbowClassPlan> elbowClassPlans = new ArrayList<>();
            for (Integer planType : planTypeGroup.keySet()) {
                List<ApsResult102> apsResult102s = planTypeGroup.get(planType);
                switch (planType) {
                    case 0:
                        entityFilter = getEntityFilterIn(Arrays.asList("batchComponentOrderId"), Arrays.asList(apsResult102s.stream().map(ApsResult102::getBatchComponentOrderId).distinct().collect(Collectors.toList())));
                        break;
                    case 1:
                        jhTeamPlans = buildJhTeamPlans(apsResult102s);
                        String jhBatchComponentOrderId = getJhBatchComponentOrderId(batchComponentOrderId, jhTeamPlan, apsResult.getNo());
                        EntityFilter jhEntityFilter = getEntityFilter(Arrays.asList("batchComponentOrderId", "processNo"), Arrays.asList(jhBatchComponentOrderId, djhProcessNo));
                        entityFilter = jhEntityFilter;
                        break;
                    case 2:
                        ElbowClassPlan elbowClassPlan = buildElbowClassPlan(apsResult);
                        List<String> wgBatchComponentOrderIds = getWgBatchComponentOrderId(batchComponentOrderId, elbowClassPlan, elbowClassPlans, apsResult.getNo());
                        EntityFilter wgEntityFilter = getEntityFilterIn(Arrays.asList("batchComponentOrderId", "processName"), Arrays.asList(wgBatchComponentOrderIds, Arrays.asList(wgProcessName)));
                        entityFilter = wgEntityFilter;
                        break;
                    case 3:
                        handleAssemblyPlan(apsResult);
                        break;
                    default:
                        throw new RuntimeException("参数planType错误,值:!" + planType);
                }
                List<DispatchOrder102> dispatchOrder102s = getManyByEntityFilter(NameSpaceEnum.dispatchOrder, entityFilter, new BaseConverter<DispatchOrder102>() {
                });
                if (dispatchOrder102s.isEmpty()) {
                    throw new RuntimeException("查询不到派工单.");
                }
                setDodsBatch(dods, apsResult102s, dispatchOrder102s, znbldgLineId, jobNumbers, partsDrawingNumbers);
                batchSave(dods, NameSpaceEnum.dispatchOrderDetail);


                saveJhTeamPlans(dods, jhTeamPlan, dispatchOrder102s);
                saveElbowPlans(dods, elbowClassPlans, dispatchOrder102s);

            }


            *//*for (ApsResult102 apsResult : apsResults) {
                List<DispatchOrderDetail> dods = new ArrayList<>();
                //手动线不生成派工单明细
                String batchComponentOrderId = apsResult.getBatchComponentOrderId();
                Integer planType = apsResult.getPlanType();
                EntityFilter entityFilter = null;
                JhTeamPlan jhTeamPlan = null;
                List<ElbowClassPlan> elbowClassPlans = new ArrayList<>();
                switch (planType) {
                    case 0:
                        EntityFilter blEntityFilter = getEntityFilter(Arrays.asList("batchComponentOrderId"), Arrays.asList(batchComponentOrderId));
                        entityFilter = blEntityFilter;
                        break;
                    case 1:
                        jhTeamPlan = buildJhTeamPlan(apsResult);
                        String jhBatchComponentOrderId = getJhBatchComponentOrderId(batchComponentOrderId, jhTeamPlan, apsResult.getNo());
                        EntityFilter jhEntityFilter = getEntityFilter(Arrays.asList("batchComponentOrderId", "processNo"), Arrays.asList(jhBatchComponentOrderId, djhProcessNo));
                        entityFilter = jhEntityFilter;
                        break;
                    case 2:
                        ElbowClassPlan elbowClassPlan = buildElbowClassPlan(apsResult);
                        List<String> wgBatchComponentOrderIds = getWgBatchComponentOrderId(batchComponentOrderId, elbowClassPlan, elbowClassPlans, apsResult.getNo());
                        EntityFilter wgEntityFilter = getEntityFilterIn(Arrays.asList("batchComponentOrderId", "processName"), Arrays.asList(wgBatchComponentOrderIds, Arrays.asList(wgProcessName)));
                        entityFilter = wgEntityFilter;
                        break;
                    case 3:
                        handleAssemblyPlan(apsResult);
                        break;
                    default:
                        throw new RuntimeException("参数planType错误,值:!" + planType);
                }
                if (entityFilter != null) {
                    List<DispatchOrder102> dispatchOrder102s = getManyByEntityFilter(NameSpaceEnum.dispatchOrder, entityFilter, new BaseConverter<DispatchOrder102>() {
                    });
                    if (dispatchOrder102s.isEmpty()) {
                        throw new RuntimeException("查询不到派工单.");
                    }
                    setDods(dods, apsResult, dispatchOrder102s, znbldgLineId, jobNumbers, partsDrawingNumbers);
                    batchSave(dods, NameSpaceEnum.dispatchOrderDetail);
                    saveJhTeamPlans(dods, jhTeamPlan, dispatchOrder102s);
                    saveElbowPlans(dods, elbowClassPlans, dispatchOrder102s);
                }
            }
            updateApsReqAndRespParamLog102(jsonString, jobNumbers, partsDrawingNumbers);
            //保存上料计划
            if (!CollectionUtils.isEmpty(needPlan)) {
                needPlan.stream().forEach(n -> n.setQty(n.getNumber()));
                batchSave(needPlan, NameSpaceEnum.FeedingPlan);
            }
            if (r != null && r.getCode() == 500) {
                tran.rollback();
                logger.error(r.toString());
                return r;
            }
            tran.commit();*//*

     *//*CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                HttpClientUtils.doPost("", null, apsResults);
                return true;
            }).whenComplete((v, e) -> {
                if (e == null) {
                    logger.info(v.toString());
                } else {
                    logger.error("数字孪生请求异常: " + e.getMessage());
                }
            });*//*

            return new Result(200, "success");
        } catch (Throwable e) {
            tran.rollback();
            r = new Result(500, e.getMessage());
            logger.error(r.toString());
            return r;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }*/
    public void checkParam(LineAndDateParam productionLineAndDateRange, List<AssemblyPlanOrder> assemblyPlanOrders) {
        if (productionLineAndDateRange == null || org.springframework.util.CollectionUtils.isEmpty(assemblyPlanOrders)) {
            throw new RuntimeException("参数错误!");
        }
        String lineId = productionLineAndDateRange.getLineId();
        checkExistById(lineId, NameSpaceEnum.DgYjylineManagement);
        Date beginDate = productionLineAndDateRange.getBeginDate();
        Date endDate = productionLineAndDateRange.getEndDate();
        if (beginDate == null || endDate == null) {
            throw new RuntimeException("日期范围(beginDate、endDate)有误,不能为空!");
        }
        if (endDate.compareTo(beginDate) == -1) {
            throw new RuntimeException("日期范围有误,结束日期小于开始日期!");
        }
    }

    public void handleAssemblyPlan(ApsResult102 apsResult) {
        AssemblyPlanOrderDto assemblyPlanOrderDto = buildAssemblyPlanOrderDto(apsResult);

        NameSpaceEnum COMPONENT_ORDER = NameSpaceEnum.componentOrder;
        LineAndDateParam productionLineAndDateRange = assemblyPlanOrderDto.getProductionLineAndDateRange();
        List<AssemblyPlanOrder> assemblyPlanOrders = assemblyPlanOrderDto.getAssemblyPlanOrders();
        checkParam(productionLineAndDateRange, assemblyPlanOrders);
        for (AssemblyPlanOrder assemblyPlanOrder : assemblyPlanOrders) {
            String componentOrderId = assemblyPlanOrder.getComponentOrderId();
            Integer dailyDischargeNum = assemblyPlanOrder.getDailyDischargeNum();
            if (dailyDischargeNum == null || dailyDischargeNum < 1) {
                throw new RuntimeException("装配计划数量[dailyDischargeNum]参数错误,应为正整数!");
            }
            checkExistById(componentOrderId, COMPONENT_ORDER);
            Date beginDate = productionLineAndDateRange.getBeginDate();
            Date endDate = productionLineAndDateRange.getEndDate();
            LocalDate localBeginDate = beginDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate localEndDate = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            int dateInterValDay = (int) Period.between(localBeginDate, localEndDate).get(ChronoUnit.DAYS) + 1;
            ComponentOrder co = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
            });
            String processSerialNumber = getProcessSerialNumber(componentOrderId);
            if (StringUtils.isEmpty(processSerialNumber)) {
                throw new RuntimeException("未查询出工序名称为热处理的派工单,请检查该派工单是否生成;componentOrderId:" + componentOrderId);
            }
            updateComponentOrder(co, dailyDischargeNum, dateInterValDay);
            if (dailyDischargeNum < dateInterValDay) {
                dateInterValDay = dailyDischargeNum;
            }
            int dayDailyDischargeNum = dailyDischargeNum / dateInterValDay;
            int remainder = dailyDischargeNum % dateInterValDay;
            String partsPlanOrderId = co.getPartOrderPlanId();
            for (int i = 0; i < dateInterValDay; i++) {
                if (i == dateInterValDay - 1) {
                    if (remainder > 0) {
                        dayDailyDischargeNum = dayDailyDischargeNum + remainder;
                    }
                }
                LocalDate ld = localBeginDate.plusDays(i);
                String assemblyPlanId = saveAssemblyPlan(productionLineAndDateRange, componentOrderId, dayDailyDischargeNum, ld, co, i);
                //批次号 工序组 零件图号消耗 生成派工单明细
                handleAssemblyRelated(ld.toString(), partsPlanOrderId, assemblyPlanId, componentOrderId, processSerialNumber, dayDailyDischargeNum, productionLineAndDateRange);
            }
        }
    }

    public List<String> getBatchNos(String componentOrderId, String processSerialNumber, Integer dailyDischargeNum) {
        List<Integer> batchNos = new ArrayList<>();
        List<DynamicResultRow> resultRows = bqlQuery(getBatchNoDispatchOrderDetail, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder, NameSpaceEnum.DgYjyStandardProcess, NameSpaceEnum.DGMOMGLLJJCSJGXGL)
                , Arrays.asList("componentOrderId", "processSerialNumber"), Arrays.asList(componentOrderId, Integer.parseInt(processSerialNumber)));
        if (org.springframework.util.CollectionUtils.isEmpty(resultRows)) {
            throw new RuntimeException("未找到还没计划的批次号,零件订单ID:[" + componentOrderId + "],热处理工序序号[" + processSerialNumber + "].");
        }
        for (DynamicResultRow resultRow : resultRows) {
            batchNos.add(Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom((String) resultRow.get("batchNo"))));
        }
        Collections.sort(batchNos);
        batchNos = batchNos.subList(0, dailyDischargeNum);
        return batchNos.stream().map(i -> i + "#").collect(Collectors.toList());
    }

    public void handleAssemblyRelated(String day, String partsPlanOrderId, String assemblyPlanId, String componentOrderId, String processSerialNumber, Integer dailyDischargeNum, LineAndDateParam productionLineAndDateRange) {
        List<String> batchNos = getBatchNos(componentOrderId, processSerialNumber, dailyDischargeNum);
        List<DispatchDetailForReport> dispatchDetailForReports = bqlQuery(getDispatchOrderDetail, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder, NameSpaceEnum.DgYjyStandardProcess, NameSpaceEnum.DGMOMGLLJJCSJGXGL), new BaseConvertToList<DispatchDetailForReport>() {
        }, Arrays.asList("componentOrderId", "processSerialNumber", "batchNos"), Arrays.asList(componentOrderId, Integer.parseInt(processSerialNumber), batchNos));
        dispatchDetailForReports = dispatchDetailForReports.stream().filter(d -> !d.getProcessSerialNumber().equals(processSerialNumber)).collect(Collectors.toList());
        if (dispatchDetailForReports.isEmpty()) {
            throw new RuntimeException("查询不到派工单,零件订单ID:[" + componentOrderId + "],热处理工序序号[" + processSerialNumber + "].");
        }
        for (DispatchDetailForReport dispatchDetailForReport : dispatchDetailForReports) {
            dispatchDetailForReport.setBatchNo(CharMatcher.inRange('0', '9').retainFrom(dispatchDetailForReport.getBatchNo()));
        }
        Map<Integer, List<DispatchDetailForReport>> batchNoGroup = dispatchDetailForReports.stream().collect(Collectors.groupingBy(x -> Integer.parseInt(x.getBatchNo())));
        batchNoGroup.forEach((k, v) -> {
            AssemblyBatchNo assemblyBatchNo = saveAssemblyBatchNo(assemblyPlanId, k, partsPlanOrderId, componentOrderId);
            DispatchDetailForReport dispatchDetailForReport = v.get(0);
            saveAssemblyLineEdgeLibrary(dispatchDetailForReport.getMomWorkshopld(), dispatchDetailForReport.getJobNumber(), dispatchDetailForReport.getPartsDrawingNumber()
                    , dispatchDetailForReport.getComponentDrawingNumber(), assemblyBatchNo.getBatchNo(), dispatchDetailForReport.getBatchComponentOrderId()
            );
            List<AssemblyProcess> assemblyProcessesToDb = handleAssemblyProcess(v, assemblyBatchNo.getId());
            saveAssemblyComponents(assemblyProcessesToDb);
        });

        Map<String, List<DispatchDetailForReport>> batchComponentOrder2List = dispatchDetailForReports.stream().collect(Collectors.groupingBy(DispatchDetailForReport::getBatchComponentOrderId));
        /*if (batchComponentOrder2List.size() < dailyDischargeNum) {
            throw new RuntimeException("查询到派工单计划总量[" + batchComponentOrder2List.size() + "]不满足[" + day + "]日的当前排产量[" + dailyDischargeNum + "],零件订单ID:" + componentOrderId);
        }*/
        List<DispatchDetail> dailyDischargeDispatchDetails = new ArrayList<>();
        for (String batchComponentOrderId : batchComponentOrder2List.keySet()) {
            dailyDischargeDispatchDetails.addAll(convertToDispatchDetail(batchComponentOrder2List.get(batchComponentOrderId)));
        }
        //更新派工单班计划状态、数量
        updateDispatchOrderTeamPlan(dailyDischargeDispatchDetails);
        saveDispatchOrderDetail(productionLineAndDateRange, dailyDischargeDispatchDetails);
    }


    public void saveDispatchOrderDetail(LineAndDateParam productionLineAndDateRange, List<DispatchDetail> dispatchDetails) {
        String lineId = productionLineAndDateRange.getLineId();
        String userId = CAFContext.current.getUserId();
        IEntityData bz = getOneByEntityFilter(NameSpaceEnum.DGMOMGLHQYBZGL, getEntityFilter(Arrays.asList("MOMPRODUCTIONLINE"), Arrays.asList(lineId)));
        if (bz == null) {
            throw new RuntimeException("未查询出产线[" + productionLineAndDateRange.getLineName() + "],关联的班组.");
        }
        String teamId = bz.getID();
        for (DispatchDetail dispatchDetail : dispatchDetails) {
            dispatchDetail.setDispatchWorkerId(userId);
            dispatchDetail.setPlanDate(productionLineAndDateRange.getBeginDate());
            dispatchDetail.setPlanEndDate(productionLineAndDateRange.getEndDate());
            dispatchDetail.setProductionLineId(lineId);
            dispatchDetail.setTeamId(teamId);
        }
        batchSave(dispatchDetails, NameSpaceEnum.dispatchOrderDetail);
    }

    public void updateDispatchOrderTeamPlan(List<DispatchDetail> dispatchDetails) {
        List<String> dispatchOrderIds = dispatchDetails.stream().map(DispatchDetail::getDispatchOrderId).distinct().collect(Collectors.toList());
        int size = dispatchOrderIds.size();
        int b = 0;
        while (size > 1000) {
            List<String> subIds = dispatchOrderIds.subList(b, b + 1000);
            size = size - 1000;
            b += 1000;
            bqlExecute(updateDo, Arrays.asList(NameSpaceEnum.dispatchOrder), Arrays.asList("ids"), Arrays.asList(subIds));
        }
        if (size > 0) {
            bqlExecute(updateDo, Arrays.asList(NameSpaceEnum.dispatchOrder), Arrays.asList("ids"), Arrays.asList(dispatchOrderIds.subList(b, b + size)));
        }
    }

    private Collection<? extends DispatchDetail> convertToDispatchDetail(List<DispatchDetailForReport> dispatchDetailForReports) {
        List<DispatchDetail> result = new ArrayList<>();
        for (DispatchDetailForReport dispatchDetailForReport : dispatchDetailForReports) {
            DispatchDetail dispatchDetail = new DispatchDetail();
            BeanUtils.copyProperties(dispatchDetailForReport, dispatchDetail);
            result.add(dispatchDetail);
        }
        return result;
    }

    public void saveAssemblyComponents(List<AssemblyProcess> assemblyProcessesToDb) {
        String getAssemblyComponent = "select xh.MOMCOMPONENTID componentGid,xh.MOMSINGLENUMBER consumptionQty,comp.DRAWING componentDrawingNo from dispatchOrder.dispatchOrder do,DGMOMGLFGMJCSJWLXH.DGMOMGLFGMJCSJWLXH xh,DgFgmComponent.DgFgmComponent comp where do.id in (@dispatchOrderIds) and do.ROUTINGDETAILID = xh.MOMPROCESSROUTEDETAILID and xh.MOMCOMPONENTID = comp.ID and (do.HASDELETED is null or do.HASDELETED = '0') and (xh.MOMDATASTATE is null or xh.MOMDATASTATE = '0') and (comp.ISDELETE is null or comp.ISDELETE = 0)";
        for (AssemblyProcess assemblyProcess : assemblyProcessesToDb) {
            String assemblyProcessId = save(assemblyProcess, NameSpaceEnum.AssemblyProcess);
            String dispatchOrderId = assemblyProcess.getDispatchOrderId();
            String processGroupReport = assemblyProcess.getProcessGroupReport();
            List<String> dispatchIds = Arrays.asList(dispatchOrderId.split(","));
            List<AssemblyComponent> as = bqlQuery(getAssemblyComponent, Arrays.asList(NameSpaceEnum.dispatchOrder, NameSpaceEnum.DgFgmComponent, NameSpaceEnum.DGMOMGLFGMJCSJWLXH), new BaseConvertToList<AssemblyComponent>() {
            }, Arrays.asList("dispatchOrderIds"), Arrays.asList(dispatchIds));
            if (!as.isEmpty()) {
                as.stream().forEach(assemblyComponent -> assemblyComponent.setAssemblyProcessId(assemblyProcessId));
                batchSave(as, NameSpaceEnum.AssemblyComponent);
            } else {
                logger.error("通过派工单ID[" + dispatchOrderId + "],未查询出物料消耗!");
            }
        }
    }

    public List<AssemblyProcess> handleAssemblyProcess(List<DispatchDetailForReport> v, String assemblyBatchNoId) {
        String getProcessGroup = "select gx.MOMPROCESSNAME processGroupName,gx.MOMPROCESSCODE processGroupCode ,p.MOMPROCESSNAME processName,p.MOMPROCESSCODE processCode from DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gx,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX gxz,DgYjyStandardProcess.DgYjyStandardProcess p where gx.id = gxz.PARENTID and gxz.MOMPROCESSID = p.ID and (gx.MOMDATASTATE is null or gx.MOMDATASTATE = '0') and (gxz.MOMDATASTATE is null or gxz.MOMDATASTATE = '0') and p.MOMPROCESSCODE = @processNo ";
        Map<String, AssemblyProcess> process2processGroup = new HashMap<>();
        List<AssemblyProcess> assemblyProcessesToDb = new ArrayList<>();
        for (DispatchDetailForReport dispatchDetailForReport : v) {
            String processName = dispatchDetailForReport.getProcessName();
            String processNo = dispatchDetailForReport.getProcessNo();
            int psnInt = 0;
            try {
                String processSerialNumber = dispatchDetailForReport.getProcessSerialNumber();
                psnInt = StringUtils.isEmpty(processSerialNumber) ? 0 : Integer.parseInt(processSerialNumber);
            } catch (Exception e) {
                logger.error("排序号异常:{}", dispatchDetailForReport.getProcessSerialNumber());
            }
            String doId = dispatchDetailForReport.getDispatchOrderId();
            List<AssemblyProcess> assemblyProcesses = bqlQuery(getProcessGroup, Arrays.asList(NameSpaceEnum.DGMOMGLLJJCSJGXGL, NameSpaceEnum.DgYjyStandardProcess), new BaseConvertToList<AssemblyProcess>() {
            }, Arrays.asList("processNo"), Arrays.asList(processNo));

            if (assemblyProcesses.isEmpty()) {
                logger.error("通过工序编码[" + processNo + "],工序名称[" + processName + "],未查询出工序关联组.");
                AssemblyProcess assemblyProcess = new AssemblyProcess();
                assemblyProcess.setProcessGroupCode(processNo);
                assemblyProcess.setProcessSerialNumber(psnInt);
                assemblyProcess.setProcessGroupName(processName);
                assemblyProcess.setProcessCode(processNo);
                assemblyProcess.setProcessName(processName);
                assemblyProcess.setDispatchOrderId(doId);
                assemblyProcess.setAssemblyBatchNoId(assemblyBatchNoId);
                assemblyProcess.setProcessGroupReport("0");
                assemblyProcessesToDb.add(assemblyProcess);
            } else {
                if (assemblyProcesses.size() != 1) {
                    logger.error("装配计划:通过工序编码[" + processNo + "],工序名称[" + processName + "]查询出" + assemblyProcesses.size() + "个工序组.");
                }
                AssemblyProcess assemblyProcess = assemblyProcesses.get(0);
                String pc = assemblyProcess.getProcessGroupCode();
                String pn = assemblyProcess.getProcessGroupName();
                String cn = pc + "," + pn;
                AssemblyProcess ap = process2processGroup.get(cn);
                if (Objects.isNull(ap)) {
                    ap = new AssemblyProcess();
                    BeanUtils.copyProperties(assemblyProcess, ap);
                    ap.setDispatchOrderId(doId);
                    ap.setAssemblyBatchNoId(assemblyBatchNoId);
                    ap.setProcessSerialNumber(psnInt);
                    ap.setProcessGroupReport("0");
                    process2processGroup.put(cn, ap);
                } else {
                    String dispatchOrderId = ap.getDispatchOrderId();
                    String apProcessCode = ap.getProcessCode();
                    String apProcessName = ap.getProcessName();
                    ap.setProcessSerialNumber(ap.getProcessSerialNumber() > psnInt ? psnInt : ap.getProcessSerialNumber());
                    if (!doId.equals(ap.getDispatchOrderId())) {
                        ap.setDispatchOrderId(dispatchOrderId + "," + doId);
                    }
                    if (!apProcessCode.contains(assemblyProcess.getProcessCode())) {
                        ap.setProcessCode(ap.getProcessCode() + "," + assemblyProcess.getProcessCode());
                    }
                    if (!apProcessName.contains(assemblyProcess.getProcessName())) {
                        ap.setProcessName(ap.getProcessName() + "," + assemblyProcess.getProcessName());
                    }
                }
            }
        }
        process2processGroup.forEach((cn, process) -> {
            assemblyProcessesToDb.add(process);
        });
        return assemblyProcessesToDb;
    }

    public AssemblyBatchNo saveAssemblyBatchNo(String assemblyPlanId, int curSeq, String partsPlanOrderId, String componentOrderId) {
        AssemblyBatchNo assemblyBatchNo = new AssemblyBatchNo();
        int startSequence = handleStartSequence(componentOrderId);
        assemblyBatchNo.setBatchNo((curSeq + startSequence) + "#");
        assemblyBatchNo.setAssemblyPlanId(assemblyPlanId);
        assemblyBatchNo.setHasFinishReport("0");
        assemblyBatchNo.setPartsPlanOrderId(partsPlanOrderId);
        assemblyBatchNo.setRealBatchNo(curSeq + "#");
        String assemblyBatchNoId = save(assemblyBatchNo, NameSpaceEnum.AssemblyBatchNo);
        return assemblyBatchNo;
    }

    public int handleStartSequence(String componentOrderId) {
        int componentOriginalStartSequence = 0;
        String componentOriginalSeqSql = "select distinct co.id ,co.COMPONENTDRAWINGNUMBER,co.QTY from DGMOMPTCOMPONENTORDER co, DGMOMPTCOMPONENTORDER curco, DGMOMPTCOMPONENTBATCHORDER cbo, DGMOMPTDISPATCHORDER do where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and co.JOBNUMBER = curco.JOBNUMBER and co.PARTSDRAWINGNUMBER = curco.PARTSDRAWINGNUMBER AND co.ljlb in ('管屏', '管件') and do.qty = 1 and do.PROCESSNO in ('S511011300', 'S511011301', 'S511011200') and (co.HASDELETED is null or co.HASDELETED = 0) and curco.id = '" + componentOrderId + "' order by co.COMPONENTDRAWINGNUMBER";
        List<ComponentOrder> componentOrders = sqlQuery(componentOriginalSeqSql, new BaseConvertToList<ComponentOrder>() {
        });
        for (ComponentOrder componentOrder : componentOrders) {
            if (componentOrder.getId().equals(componentOrderId)) {
                break;
            }
            componentOriginalStartSequence += componentOrder.getQty();
        }
        return componentOriginalStartSequence;
    }

    public String getAssemblyBatchNo(String partsPlanOrderId, String batchNo) {
        String sql = "select max(to_number(REGEXP_REPLACE(BATCHNO,'#',''))) curBatchNo from DGMOMPTASSEMBLYBATCHNO where partsPlanOrderId = '" + partsPlanOrderId + "'";
        Object o = sqlQuery(sql);
        int i = Objects.isNull(o) ? 0 : new BigDecimal(o.toString()).intValue();
        if (i > 0) {
            return (i + 1) + "#";
        }
        return batchNo + "#";
    }

    private void saveAssemblyLineEdgeLibrary(String workshopId, String jobNumber, String partsDrawingNumber
            , String componentDrawingNumber, String batchNo, String batchOrderId) {
        LineEdgeLibrary lineEdgeLibraryGp = new LineEdgeLibrary();
        lineEdgeLibraryGp.setMomJobNumber(jobNumber);
        lineEdgeLibraryGp.setMomPartDrawingNumber(componentDrawingNumber);
        lineEdgeLibraryGp.setMomComponentDrawingNo(partsDrawingNumber);
        lineEdgeLibraryGp.setMomBatchNo(batchNo);
        lineEdgeLibraryGp.setMomMaterialForm("2");
        lineEdgeLibraryGp.setMomRelatedProcesses("装配");
        lineEdgeLibraryGp.setMomNumber(1);
        lineEdgeLibraryGp.setMomMaterialType("1");
        lineEdgeLibraryGp.setWorkshopld(workshopId);
        lineEdgeLibraryGp.setMomBatchProductionOrderId(batchOrderId);
        save(lineEdgeLibraryGp, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
    }

    public String saveAssemblyPlan(LineAndDateParam productionLineAndDateRange, String componentOrderId, Integer dailyDischargeNum, LocalDate ld, ComponentOrder co, int i) {
        AssemblyPlan assemblyPlan = new AssemblyPlan();
        Date curDate = Date.from(ld.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
        assemblyPlan.setComponentOrderId(componentOrderId);
        assemblyPlan.setDailyDischargeNum(dailyDischargeNum);
        assemblyPlan.setBeginDate(curDate);
        assemblyPlan.setEndDate(curDate);
        assemblyPlan.setCurrentDate(curDate);
        assemblyPlan.setLineId(productionLineAndDateRange.getLineId());
        assemblyPlan.setLineName(productionLineAndDateRange.getLineName());
        assemblyPlan.setMomWorkshopId(co.getMomWorkshopLd());
        String assemblyPlanId = save(assemblyPlan, NameSpaceEnum.AssemblyPlan);
        return assemblyPlanId;
    }

    public void updateComponentOrder(ComponentOrder co, Integer dailyDischargeNum, int dateInterValDay) {
        Integer qty = co.getQty();
        Integer assemblyPlanNum = co.getAssemblyPlanNum() == null ? 0 : co.getAssemblyPlanNum();
        int cn = dailyDischargeNum + assemblyPlanNum;
        if (qty.intValue() < cn) {
            throw new RuntimeException("已排产量[" + assemblyPlanNum + "] 加上 当前排产量[" + dailyDischargeNum + "] ,已超过需求量[" + qty + "]!");
        }
        co.setAssemblyPlanNum(cn);
        co.setAssemblyPlanStatus(qty.intValue() == cn ? "2" : "1");
        save(co, NameSpaceEnum.componentOrder);
    }

    public String getProcessSerialNumber(String componentOrderId) {
        String getDispatchOrderProcessXh = "select distinct do.PROCESSSERIALNUMBER processSerialNumber from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId and do.PROCESSNO in ('S511011300','S511011301','S511011200')";
        List<DynamicResultRow> resultRows = bqlQuery(getDispatchOrderProcessXh, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder), Arrays.asList("componentOrderId"), Arrays.asList(componentOrderId));
        String processSerialNumber = org.springframework.util.CollectionUtils.isEmpty(resultRows) ? "" : (String) resultRows.get(0).get("processSerialNumber");
        return processSerialNumber;
    }

    private AssemblyPlanOrderDto buildAssemblyPlanOrderDto(ApsResult102 apsResult) {
        AssemblyPlanOrderDto apo = new AssemblyPlanOrderDto();
        apo.setAssemblyPlanOrders(buildAssemblyPlanOrder(apsResult));
        apo.setProductionLineAndDateRange(buildProductionLineAndDateRange(apsResult));
        return apo;
    }

    private LineAndDateParam buildProductionLineAndDateRange(ApsResult102 apsResult) {
        LineAndDateParam lineAndDateParam = new LineAndDateParam();
        lineAndDateParam.setLineId(apsResult.getProductionLineId());
        String planDate = apsResult.getPlanDate();
        String planEndDate = apsResult.getPlanEndDate();
        try {
            lineAndDateParam.setBeginDate(DateUtils.parseDate(planDate, "yyyy-MM-dd"));
            lineAndDateParam.setEndDate(DateUtils.parseDate(planEndDate, "yyyy-MM-dd"));
        } catch (ParseException e) {
            try {
                lineAndDateParam.setBeginDate(DateUtils.parseDate(planDate, "yyyy-MM-dd HH:mm:ss"));
                lineAndDateParam.setEndDate(DateUtils.parseDate(planEndDate, "yyyy-MM-dd HH:mm:ss"));
            } catch (ParseException ex) {
                logger.error("aps日期参数planDate[" + planDate + "],planEndDate[" + planEndDate + "]解析有误,mom自动设置为当前时间.");
                lineAndDateParam.setBeginDate(new Date());
                lineAndDateParam.setEndDate(new Date());
            }
        }
        return lineAndDateParam;
    }

    private List<AssemblyPlanOrder> buildAssemblyPlanOrder(ApsResult102 apsResult) {
        List<AssemblyPlanOrder> assemblyPlanOrders = new ArrayList<>();
        AssemblyPlanOrder assemblyPlanOrder = new AssemblyPlanOrder();
        assemblyPlanOrder.setComponentOrderId(apsResult.getBatchComponentOrderId());
        assemblyPlanOrder.setDailyDischargeNum(apsResult.getDispatchNumber());
        assemblyPlanOrders.add(assemblyPlanOrder);
        return assemblyPlanOrders;
    }

    public void checkParam(Map<Integer, List<ApsResult102>> planTypeGroup) {
        for (Integer planType : planTypeGroup.keySet()) {
            List<ApsResult102> apsResult102s = planTypeGroup.get(planType);
            List<String> ids = apsResult102s.stream().map(ApsResult102::getBatchComponentOrderId).distinct().collect(Collectors.toList());
            switch (planType) {
                case 0:
                    if (!checkExistByEntityFilter(getEntityFilterIn("batchComponentOrderId", ids), NameSpaceEnum.dispatchOrder)) {
                        throw new RuntimeException("通过零件分批id：" + String.join(",", ids) + ",查询不到派工单数据!");
                    }
                    break;
                case 1:
                    /*if (checkDispatchNotExist(ids)) {
                        throw new RuntimeException("通过零件id：" + String.join(",", ids) + ",查询不到工序编码为["+ djhProcessNo +"],工序名称[对接焊接长]的派工单数据!");
                    }*/
                    break;
                case 2:
                   /* if (checkWgDispatchNotExist(ids)) {
                        throw new RuntimeException("通过零件id：" + String.join(",", ids) + ",,查询不到工序名称为["+ wgProcessName +"]的派工单数据!");
                    }*/
                    break;
                case 3:
                    break;
                default:
                    throw new RuntimeException("参数planType错误,值:!" + planType);
            }
        }
    }

    public void saveJhTeamPlans(List<DispatchOrderDetail> dods, JhTeamPlan jhTeamPlan, List<DispatchOrder102> dispatchOrder102s) {
        if (jhTeamPlan != null) {
            jhTeamPlan.setMomDispatchListId(dispatchOrder102s.get(0).getId());
            jhTeamPlan.setMomDispatchingDetailOrderId(dods.get(0).getId());
            jhTeamPlan.setMomDispatchListDetailId(dods.get(0).getId());
            save(jhTeamPlan, NameSpaceEnum.DGMOMGLLJSCZXJCBJH);
        }
    }

    public void saveElbowPlans(List<DispatchOrderDetail> dods, List<ElbowClassPlan> elbowClassPlans, List<DispatchOrder102> dispatchOrder102s) {
        if (!elbowClassPlans.isEmpty()) {
            Map<String, List<DispatchOrder102>> componentDrawingNumberGroup = dispatchOrder102s.stream().collect(Collectors.groupingBy(DispatchOrder102::getComponentDrawingNumber));
            Map<String, List<DispatchOrderDetail>> dispatchOrderIdGroup = dods.stream().collect(Collectors.groupingBy(DispatchOrderDetail::getDispatchOrderId));
            for (ElbowClassPlan elbowClassPlan : elbowClassPlans) {
                List<DispatchOrder102> componentDrawingNumberList = componentDrawingNumberGroup.get(elbowClassPlan.getComponentDrawingNumber());
                if (CollectionUtils.isEmpty(componentDrawingNumberList) || componentDrawingNumberList.size() != 1) {
                    throw new RuntimeException("工号[" + elbowClassPlan.getJobNumber() + "],部件图号[" + elbowClassPlan.getPartsDrawingNumber() + "],零件图号[" + elbowClassPlan.getComponentDrawingNumber() + "],弯管派工单数据有误.{" + componentDrawingNumberList + "}");
                }
                String dispatchOrderId = componentDrawingNumberList.get(0).getId();
                elbowClassPlan.setDispatchOrderId(dispatchOrderId);
                List<DispatchOrderDetail> dispatchOrderDetailsValue = dispatchOrderIdGroup.get(dispatchOrderId);
                if (CollectionUtils.isEmpty(dispatchOrderDetailsValue) || dispatchOrderDetailsValue.size() != 1) {
                    throw new RuntimeException("工号[" + elbowClassPlan.getJobNumber() + "],部件图号[" + elbowClassPlan.getPartsDrawingNumber() + "],零件图号[" + elbowClassPlan.getComponentDrawingNumber() + "],弯管派工单明细数据有误.{" + dispatchOrderDetailsValue + "}");
                }
                elbowClassPlan.setDispatchOrderDetailId(dispatchOrderDetailsValue.get(0).getId());
            }
            batchSave(elbowClassPlans, NameSpaceEnum.ElbowClassPlan);
        }
    }

    public ElbowClassPlan buildElbowClassPlan(ApsResult102 apsResult) {
        ElbowClassPlan elbowClassPlan = new ElbowClassPlan();
        setPlanDate(elbowClassPlan, apsResult);
        elbowClassPlan.setQty(apsResult.getDispatchNumber());
        elbowClassPlan.setPaneDrawing(apsResult.getPanedrawing());
        elbowClassPlan.setIsoutRing(apsResult.getIsoutRing());
        elbowClassPlan.setCoilSort(apsResult.getCoilSort());

        String teamClasses = apsResult.getTeamClasses();
        if (StringUtils.isNotEmpty(teamClasses)) {
            elbowClassPlan.setClassesId(teamClasses);
            checkExistById(teamClasses, NameSpaceEnum.DgYjyClassesManage);
            IEntityData teamClassesEntityData = getById(teamClasses, NameSpaceEnum.DgYjyClassesManage);
            elbowClassPlan.setClassesName((String) teamClassesEntityData.getValue("MomClassesName"));
        }

        elbowClassPlan.setLineId(apsResult.getProductionLineId());
        IEntityData lineEntityData = getById(apsResult.getProductionLineId(), NameSpaceEnum.DgYjylineManagement);
        elbowClassPlan.setLineName((String) lineEntityData.getValue("MomLineName"));
        return elbowClassPlan;
    }

    private JhTeamPlan buildJhTeamPlan(ApsResult102 apsResult) {
        JhTeamPlan jhTeamPlan = new JhTeamPlan();
        setPlanDate(jhTeamPlan, apsResult);
        jhTeamPlan.setMomPlanQuantity(apsResult.getDispatchNumber());
        jhTeamPlan.setMomUnitId(apsResult.getTeamClasses());
        jhTeamPlan.setMomProductionLinesId(apsResult.getProductionLineId());
        jhTeamPlan.setMomWaveNumber(apsResult.getWaveNumber());
        return jhTeamPlan;
    }

    private List<JhTeamPlan> buildJhTeamPlans(List<ApsResult102> apsResults) {
        List<JhTeamPlan> jhTeamPlans = new ArrayList<>();
        for (ApsResult102 apsResult : apsResults) {
            JhTeamPlan jhTeamPlan = new JhTeamPlan();
            setPlanDate(jhTeamPlan, apsResult);
            jhTeamPlan.setMomPlanQuantity(apsResult.getDispatchNumber());
            jhTeamPlan.setMomUnitId(apsResult.getTeamClasses());
            jhTeamPlan.setMomProductionLinesId(apsResult.getProductionLineId());
            jhTeamPlan.setMomWaveNumber(apsResult.getWaveNumber());
            jhTeamPlans.add(jhTeamPlan);
        }
        return jhTeamPlans;
    }

    public String getJhBatchComponentOrderId(String componentOrderId, JhTeamPlan jhTeamPlan, String drawNo) {
        String bql = "select distinct pl.id plId,co.COMPONENTDRAWINGNUMBER componentDrawingNumber from componentOrder.componentOrder co,MOMGLLJWLGLPLJLB.MOMGLLJWLGLPLJLB pl where (co.HASDELETED is null or co.HASDELETED = '0') and (pl.MOMDATASTATE is null or pl.MOMDATASTATE = '0') and co.id = @componentOrderId and co.LJLB = '管圈' and co.PARTORDERPLANID = pl.MomProductionOrderId  and pl.MOMISGENERATEORDER = '1' and pl.MOMISGENERATEORDERBATCH = '1' and  pl.MOMISGENERATEDISPATCHORDER = '1'";
        List<DynamicResultRow> resultRows = bqlQuery(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder, NameSpaceEnum.MOMGLLJWLGLPLJLB), Arrays.asList("componentOrderId"), Arrays.asList(componentOrderId));
        if (CollectionUtils.isEmpty(resultRows) || resultRows.size() != 1) {
            throw new RuntimeException("[机焊]通过零件订单componentOrderId[" + componentOrderId + "],关联查询排料记录有误,查询出" + (CollectionUtils.isEmpty(resultRows) ? 0 : resultRows.size()) + "条数据.(" + translateBql(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder, NameSpaceEnum.MOMGLLJWLGLPLJLB)) + ")");
        }

        DynamicResultRow resultRow = resultRows.get(0);
        String plId = (String) resultRow.get("plId");
        String componentDrawingNumber = (String) resultRow.get("componentDrawingNumber");

        bql = "select cbo.id cboId,co.PARTORDERPLANID partsOrderPlanId,co.MOMWORKSHOPLD workShopId from componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co where (co.HASDELETED is null or co.HASDELETED = '0') and (cbo.HASDELETED is null or cbo.HASDELETED = '0')  and cbo.COMPONENTORDERID = co.ID and cbo.LJLB = '管圈' and co.COMPONENTDRAWINGNUMBER = @componentDrawingNumber and cbo.MOMDISCHARGEID = @plId";
        resultRows = bqlQuery(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder), Arrays.asList("componentDrawingNumber", "plId"), Arrays.asList(componentDrawingNumber, plId));
        if (CollectionUtils.isEmpty(resultRows) || resultRows.size() != 1) {
            throw new RuntimeException("[机焊]通过排料记录ID[" + plId + "],零件图号[" + componentDrawingNumber + "],关联查询出" + (CollectionUtils.isEmpty(resultRows) ? 0 : resultRows.size()) + "条分批订单数据.(" + translateBql(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder)) + ")");
        }
        String cboId = (String) resultRows.get(0).get("cboId");

        String partsOrderPlanId = (String) resultRows.get(0).get("partsOrderPlanId");
        String workShopId = (String) resultRows.get(0).get("workShopId");
        jhTeamPlan.setMomBlankingListId(plId);
        jhTeamPlan.setMomBatchProductionOrderId(cboId);
        jhTeamPlan.setMomPartId(partsOrderPlanId);
        jhTeamPlan.setWorkshopld(workShopId);

        bql = "select pf.id id,pfmx.MOMLEFTCHAMFER leftChamfer,pfmx.MOMLENGTH len,pfmx.MOMRIGHTCHAMFER rightChamfer from DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFB pf,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFBMX pfmx where pf.id = pfmx.PARENTID and (pfmx.MOMDATASTATE is null or pfmx.MOMDATASTATE = '0') and (pf.MOMDATASTATE is null or pf.MOMDATASTATE = '0') and MOMPLJLBID = @pfId and MOMCOMPONENTDRAWINGNO = @componentDrawingNumber and MOMNONUMBER = @drawNo";
        resultRows = bqlQuery(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLXWLGLLJPFB), Arrays.asList("pfId", "componentDrawingNumber", "drawNo"), Arrays.asList(plId, componentDrawingNumber, drawNo));
        if (CollectionUtils.isEmpty(resultRows)) {
            throw new RuntimeException("[机焊]通过排料记录ID[" + plId + "],零件图号[" + componentDrawingNumber + "],NO号[" + drawNo + "],关联查询不到拼法数据!(" + translateBql(bql, Arrays.asList(NameSpaceEnum.DGMOMGLLXWLGLLJPFB)) + ")");
        }
        String pfId = (String) resultRows.get(0).get("id");

        String xhBql = "select pfmx.MOMSERIALNUMBER xh from DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFB pf,DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFBMX pfmx where (pf.MOMDATASTATE is null or pf.MOMDATASTATE = '0') and (pfmx.MOMDATASTATE is null or pfmx.MOMDATASTATE = '0') and pf.id = @pfId and pf.ID = pfmx.PARENTID  order by pfmx.MOMSERIALNUMBER";
        List<DynamicResultRow> xhRw = bqlQuery(xhBql, Arrays.asList(NameSpaceEnum.DGMOMGLLXWLGLLJPFB), Arrays.asList("pfId"), Arrays.asList(plId));
        if (CollectionUtils.isNotEmpty(xhRw)) {
            jhTeamPlan.setMomOneWeldJunction(xhRw.size());
            jhTeamPlan.setMomNos(xhRw.stream().map(x -> (String) x.get("xh")).collect(Collectors.joining("+")));
        }
        jhTeamPlan.setMomTotalWeldJunction((resultRows.size() - 1) * jhTeamPlan.getMomPlanQuantity());
        jhTeamPlan.setMomSpellingId(pfId);
        jhTeamPlan.setMomSpellingDetail(toSpecllingDetail(resultRows));
        return cboId;
    }

    public List<String> getWgBatchComponentOrderId(String componentOrderId, ElbowClassPlan elbowClassPlan
            , List<ElbowClassPlan> elbowClassPlans, String drawNo) {
        List<String> wgBatchComponentOrderIds = new ArrayList<>();
        checkExistById(componentOrderId, NameSpaceEnum.componentOrder);
        IEntityData byId = getById(componentOrderId, NameSpaceEnum.componentOrder);
        String ljlb = (String) byId.getValue("ljlb");
        /*if ("管屏".equals(ljlb)) {
            List<IEntityData> manyGqOrders = getManyByEntityFilter(NameSpaceEnum.componentOrder, getEntityFilter(Arrays.asList("componentOrderPid", "ljlb"), Arrays.asList(componentOrderId, "管圈")));
            if (CollectionUtils.isEmpty(manyGqOrders)) {
                throw new RuntimeException("零件订单ID[" + componentOrderId + "],零件类别[" + ljlb + "],查询不到下级管圈零件订单!");
            }
            for (IEntityData manyGqOrder : manyGqOrders) {
                setComponentForElbowClassPlan(elbowClassPlan, (String) manyGqOrder.getValue("componentGid"));
                handleElbowPlanByComponentOrderId(manyGqOrder.getID(), elbowClassPlan, elbowClassPlans, wgBatchComponentOrderIds);
            }
        } else if ("管圈".equals(ljlb)) {
            setComponentForElbowClassPlan(elbowClassPlan, (String) byId.getValue("componentGid"));
            handleElbowPlanByComponentOrderId(componentOrderId, elbowClassPlan, elbowClassPlans, wgBatchComponentOrderIds);
        } else {
            throw new RuntimeException("零件订单ID[" + componentOrderId + "],的零件类别[" + ljlb + "],有误!");
        }*/
        setComponentForElbowClassPlan(elbowClassPlan, (String) byId.getValue("componentGid"));
        handleElbowPlanByComponentOrderId(componentOrderId, elbowClassPlan, elbowClassPlans, wgBatchComponentOrderIds);
        return wgBatchComponentOrderIds;
    }

    public void handleElbowPlanByComponentOrderId(String componentOrderId, ElbowClassPlan ecp, List<ElbowClassPlan> elbowClassPlans
            , List<String> wgBatchComponentOrderId) {
        ElbowClassPlan elbowClassPlan = new ElbowClassPlan();
        BeanUtils.copyProperties(ecp, elbowClassPlan);
        String bql = "select distinct pl.id plId,co.COMPONENTDRAWINGNUMBER componentDrawingNumber from componentOrder.componentOrder co,MOMGLLJWLGLPLJLB.MOMGLLJWLGLPLJLB pl where (co.HASDELETED is null or co.HASDELETED = '0') and (pl.MOMDATASTATE is null or pl.MOMDATASTATE = '0') and co.id = @componentOrderId and co.LJLB = '管圈' and co.PARTORDERPLANID = pl.MomProductionOrderId and pl.MOMISGENERATEORDER = '1' and pl.MOMISGENERATEORDERBATCH = '1' and  pl.MOMISGENERATEDISPATCHORDER = '1'";
        List<DynamicResultRow> resultRows = bqlQuery(bql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.MOMGLLJWLGLPLJLB), Arrays.asList("componentOrderId"), Arrays.asList(componentOrderId));
        if (CollectionUtils.isEmpty(resultRows) || resultRows.size() != 1) {
            throw new RuntimeException("[弯管]通过零件订单componentOrderId[" + componentOrderId + "],关联查询排料记录有误,查询出" + (CollectionUtils.isEmpty(resultRows) ? 0 : resultRows.size()) + "条数据.(" + translateBql(bql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.MOMGLLJWLGLPLJLB)) + ")");
        }

        DynamicResultRow resultRow = resultRows.get(0);
        String plId = (String) resultRow.get("plId");
        String componentDrawingNumber = (String) resultRow.get("componentDrawingNumber");
        elbowClassPlan.setBlankingNo(plId);

        bql = "select co.COMPONENTGID componentGid,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.PARTSDRAWINGNAME partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.componentDrawingName componentDrawingName,co.PROJECTNAME projectName,cbo.id cboId,co.PARTORDERPLANID partsOrderPlanId,co.MOMWORKSHOPLD workShopId from componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co where  (cbo.HASDELETED is null or cbo.HASDELETED = '0') and (co.HASDELETED is null or co.HASDELETED = '0') and cbo.COMPONENTORDERID = co.ID and co.LJLB = '管圈'  and co.COMPONENTDRAWINGNUMBER = @componentDrawingNumber and cbo.MOMDISCHARGEID = @plId";
        resultRows = bqlQuery(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder), Arrays.asList("componentDrawingNumber", "plId"), Arrays.asList(componentDrawingNumber, plId));
        if (CollectionUtils.isEmpty(resultRows) || resultRows.size() != 1) {
            throw new RuntimeException("[弯管]通过排料记录ID[" + plId + "],零件图号[" + componentDrawingNumber + "],关联查询出" + (CollectionUtils.isEmpty(resultRows) ? 0 : resultRows.size()) + "条分批订单数据.(" + translateBql(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder)) + ")");
        }
        DynamicResultRow rd = resultRows.get(0);
        String cboId = (String) rd.get("cboId");
        elbowClassPlan.setJobNumber((String) rd.get("jobNumber"));
        elbowClassPlan.setPartsDrawingNumber((String) rd.get("partsDrawingNumber"));
        elbowClassPlan.setPartsDrawingName((String) rd.get("partsDrawingName"));
        elbowClassPlan.setComponentDrawingNumber((String) rd.get("componentDrawingNumber"));
        elbowClassPlan.setComponentDrawingName((String) rd.get("componentDrawingName"));
        elbowClassPlan.setProjectName((String) rd.get("projectName"));
        elbowClassPlan.setMomWorkshopId((String) rd.get("workShopId"));

        IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DGMOMGLLXWLGLLJPFB, getEntityFilter(Arrays.asList("MomPLJLBId", "MomComponentDrawingNo"), Arrays.asList(plId, componentDrawingNumber)));
        elbowClassPlan.setLength(oneByEntityFilter == null ? "0" : ((BigDecimal) oneByEntityFilter.getValue("MomBlankingLength")).toString());
        wgBatchComponentOrderId.add(cboId);
        elbowClassPlans.add(elbowClassPlan);
    }

    public void setComponentForElbowClassPlan(ElbowClassPlan elbowClassPlan, String componentGId) {
        String sql = "SELECT ccl.BENDREGION elbowContent,ccl.REBENDREGION reverseElbowContent FROM DGMOMPTDGFGMCOMPONENT ccl WHERE ccl.ID = '"+ componentGId +"'";
        List<ElbowClassPlan> elbowClassPlans = sqlQuery(sql, new BaseConvertToList<ElbowClassPlan>() {
        });
        if (elbowClassPlans.isEmpty()) {
            throw new RuntimeException("查询不到零件清单弯管信息.sql[" + sql + "]");
        }
        elbowClassPlan.setElbowContent(elbowClassPlans.get(0).getElbowContent());
        elbowClassPlan.setReverseElbowContent(elbowClassPlans.get(0).getReverseElbowContent());
//        splicingElbowContent(elbowClassPlan, elbowClassPlans);
    }

    private void splicingElbowContent(ElbowClassPlan elbowClassPlan, List<ElbowClassPlan> elbowClassPlans) {
        double len = 0;
        StringBuilder ec = new StringBuilder();
        ec.append("[");
        for (int i = 0; i < elbowClassPlans.size(); i++) {
            ElbowClassPlan ecp = elbowClassPlans.get(i);
            String elbowContentStr = ecp.getElbowContent();
            String length = ecp.getLength();
            len += Double.parseDouble(StringUtils.isNotEmpty(length) ? length : "0");
            if (StringUtils.isNotEmpty(elbowContentStr)) {
                if (i != 0) {
                    elbowContentStr = "[" + elbowContentStr + "]";
                    List<ElbowContent> elbowContents = JSON.parseArray(elbowContentStr, ElbowContent.class);
                    for (ElbowContent elbowContent : elbowContents) {
                        String bending_point = elbowContent.getBending_point();
                        double bp = Double.parseDouble(StringUtils.isNotEmpty(bending_point) ? bending_point : "0");
                        elbowContent.setBending_point(String.valueOf(bp + len));
                    }
                    String s = JSON.toJSONString(elbowContents);
                    elbowContentStr = s.substring(1, s.length() - 1);
                }
                ec.append(elbowContentStr).append(",");
            }
        }
//        elbowClassPlan.setLength(String.valueOf(len));
        if (ec.length() > 1) {
            elbowClassPlan.setElbowContent(ec.substring(0, ec.length() - 1) + "]");
        }
    }

    private String toSpecllingDetail(List<DynamicResultRow> resultRows) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < resultRows.size(); i++) {
            DynamicResultRow resultRow = resultRows.get(i);
            String leftChamfer = (String) resultRow.get("leftChamfer");
            BigDecimal len = (BigDecimal) resultRow.get("len");
            String rightChamfer = (String) resultRow.get("rightChamfer");
            stringBuilder.append(StringUtils.isEmpty(leftChamfer) ? "" : leftChamfer);
            stringBuilder.append(len);
            stringBuilder.append(StringUtils.isEmpty(rightChamfer) ? "" : rightChamfer);
            if (i != resultRows.size() - 1) {
                stringBuilder.append("+");
            }
        }
        return stringBuilder.toString();
    }


    public void setDodsBatch(List<DispatchOrderDetail> dods, List<ApsResult102> apsResult102s, List<DispatchOrder102> dispatchOrder102s
            , String znbldgLineId, Set<String> jobNumbers, Set<String> partsDrawingNumbers) {
        for (DispatchOrder102 dispatchOrder102 : dispatchOrder102s) {
            Map<String, List<ApsResult102>> batchComponentOrderIdGroup = apsResult102s.stream().collect(Collectors.groupingBy(ApsResult102::getBatchComponentOrderId));
            String batchComponentOrderId = dispatchOrder102.getBatchComponentOrderId();
            List<ApsResult102> apsResult102s1 = batchComponentOrderIdGroup.get(batchComponentOrderId);
            if (CollectionUtils.isNotEmpty(apsResult102s1)) {
                for (ApsResult102 apsResult102 : apsResult102s1) {
                    DispatchOrderDetail dod = buildDispatchOrderDetail(apsResult102);
                    dod.setDispatchOrderId(dispatchOrder102.getId());
                    dod.setMaterialSpecification(dispatchOrder102.getMaterialId());
                    String processName = dispatchOrder102.getProcessName();
                    dod.setProductionLineId(apsResult102.getProductionLineId());
                    dod.setMomWorkshopld(dispatchOrder102.getMomWorkshopld());
                    if (dod.getIsChange() != null && "1".equals(dod.getIsChange()) && !QG.equals(processName)) {
                        dod.setProductionLineId(znbldgLineId);
                    }
                    jobNumbers.add(dispatchOrder102.getJobNumber());
                    partsDrawingNumbers.add(dispatchOrder102.getPartsDrawingNumber());
                    dods.add(dod);
                }
            }
        }
    }

    public void setDods(List<DispatchOrderDetail> dods, ApsResult102 apsResult102, List<DispatchOrder102> dispatchOrder102s
            , String znbldgLineId, Set<String> jobNumbers, Set<String> partsDrawingNumbers) {
        for (DispatchOrder102 dispatchOrder102 : dispatchOrder102s) {
            DispatchOrderDetail dod = buildDispatchOrderDetail(apsResult102);
            dod.setDispatchOrderId(dispatchOrder102.getId());
            dod.setMaterialSpecification(dispatchOrder102.getMaterialId());
            String processName = dispatchOrder102.getProcessName();
            dod.setProductionLineId(apsResult102.getProductionLineId());
            dod.setMomWorkshopld(dispatchOrder102.getMomWorkshopld());
            if (dod.getIsPartChange() != null && "1".equals(dod.getIsPartChange()) && !QG.equals(processName)) {
                dod.setProductionLineId(znbldgLineId);
            }
            jobNumbers.add(dispatchOrder102.getJobNumber());
            partsDrawingNumbers.add(dispatchOrder102.getPartsDrawingNumber());
            dods.add(dod);
        }
    }

    private DispatchOrderDetail buildDispatchOrderDetail(ApsResult102 apsResult) {
        DispatchOrderDetail dod = new DispatchOrderDetail();
        dod.setCuttingWayId(apsResult.getCuttingWayId());
        dod.setCuttingWayDetailId(apsResult.getCuttingWayDetailId());
        dod.setTeamClasses(apsResult.getTeamClasses());
        dod.setSequenceNo(String.valueOf(apsResult.getSequenceNo()));
        dod.setGroupNo(apsResult.getGroupNo());
        dod.setDispatchNumber(apsResult.getDispatchNumber());
        dod.setPartQuantity(apsResult.getPartQuantity());
        dod.setJhNo(apsResult.getNo());
        dod.setApsGenerate("1");
        if (apsResult.getIsPartChange() != null) {
            dod.setIsPartChange(apsResult.getIsPartChange());
        }
        if (apsResult.getPlanType() != null) {
            dod.setPlanType(String.valueOf(apsResult.getPlanType()));
        }
        setPlanDate(apsResult, dod);
        return dod;
    }

    public boolean checkDispatchNotExist(List<String> componentOrderIds) {
        String bql = "select count(do.ID) countNum from componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co,dispatchOrder.dispatchOrder do where cbo.COMPONENTORDERID = co.ID and cbo.id = do.BATCHCOMPONENTORDERID and do.PROCESSNO = '" + djhProcessNo + "' and co.id in (@coIds)";
        int countNum = bqlExecuteScalar(bql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder), Arrays.asList("coIds"), Arrays.asList(componentOrderIds));
        return countNum == 0;
    }

    public boolean checkWgDispatchNotExist(List<String> componentOrderIds) {
        String bql = "select count(do.ID) countNum from componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co,dispatchOrder.dispatchOrder do where cbo.COMPONENTORDERID = co.ID and cbo.id = do.BATCHCOMPONENTORDERID and do.PROCESSNAME = '" + wgProcessName + "' and co.id in (@coIds)";
        int countNum = bqlExecuteScalar(bql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder), Arrays.asList("coIds"), Arrays.asList(componentOrderIds));
        return countNum == 0;
    }

    private void setPlanDate(ApsResult102 apsResult, DispatchOrderDetail dod) {
        String planDate = apsResult.getPlanDate();
        String planEndDate = apsResult.getPlanEndDate();
        try {
            dod.setPlanDate(DateUtils.parseDate(planDate, "yyyy-MM-dd"));
            dod.setPlanEndDate(DateUtils.parseDate(planEndDate, "yyyy-MM-dd"));
        } catch (ParseException e) {
            try {
                dod.setPlanDate(DateUtils.parseDate(planDate, "yyyy-MM-dd HH:mm:ss"));
                dod.setPlanEndDate(DateUtils.parseDate(planEndDate, "yyyy-MM-dd HH:mm:ss"));
            } catch (ParseException ex) {
                logger.error("aps日期参数planDate[" + planDate + "],planEndDate[" + planEndDate + "]解析有误,mom自动设置为当前时间.");
                dod.setPlanDate(new Date());
                dod.setPlanEndDate(new Date());
            }
        }
    }

    private void setPlanDate(JhTeamPlan jhTeamPlan, ApsResult102 apsResult) {
        String planDate = apsResult.getPlanDate();
        String planEndDate = apsResult.getPlanEndDate();
        try {
            jhTeamPlan.setMomPlanStartTime(DateUtils.parseDate(planDate, "yyyy-MM-dd"));
            jhTeamPlan.setMomPlanEndTime(DateUtils.parseDate(planEndDate, "yyyy-MM-dd"));
        } catch (ParseException e) {
            try {
                jhTeamPlan.setMomPlanStartTime(DateUtils.parseDate(planDate, "yyyy-MM-dd HH:mm:ss"));
                jhTeamPlan.setMomPlanEndTime(DateUtils.parseDate(planEndDate, "yyyy-MM-dd HH:mm:ss"));
            } catch (ParseException ex) {
                logger.error("aps日期参数planDate[" + planDate + "],planEndDate[" + planEndDate + "]解析有误,mom自动设置为当前时间.");
                jhTeamPlan.setMomPlanStartTime(new Date());
                jhTeamPlan.setMomPlanEndTime(new Date());
            }
        }
    }

    private void setPlanDate(ElbowClassPlan elbowClassPlan, ApsResult102 apsResult) {
        String planDate = apsResult.getPlanDate();
        String planEndDate = apsResult.getPlanEndDate();
        try {
            elbowClassPlan.setPlanBeginDate(DateUtils.parseDate(planDate, "yyyy-MM-dd"));
            elbowClassPlan.setPlanEndDate(DateUtils.parseDate(planEndDate, "yyyy-MM-dd"));
        } catch (ParseException e) {
            try {
                elbowClassPlan.setPlanBeginDate(DateUtils.parseDate(planDate, "yyyy-MM-dd HH:mm:ss"));
                elbowClassPlan.setPlanEndDate(DateUtils.parseDate(planEndDate, "yyyy-MM-dd HH:mm:ss"));
            } catch (ParseException ex) {
                logger.error("aps日期参数planDate[" + planDate + "],planEndDate[" + planEndDate + "]解析有误,mom自动设置为当前时间.");
                elbowClassPlan.setPlanBeginDate(new Date());
                elbowClassPlan.setPlanEndDate(new Date());
            }
        }
    }

    private EntityFilter getEntity() {
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition();
        condition.setFilterField("MomLineName");
        condition.setValue(ZNBLDG);
        entityFilter.addFilterCondition(condition);
        return entityFilter;
    }

    public String getZnbldgLineId(IStandardLcp lcp) {
        List<IEntityData> query = lcp.query(getEntity());
        if (!org.springframework.util.CollectionUtils.isEmpty(query)) {
            return query.get(0).getID();
        }
        return "";
    }

    public void updateApsReqAndRespParamLog102(String apsResults, Set<String> jobNumbers, Set<String> partsDrawingNumbers) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> fields = new ArrayList<>();
            fields.add("MomBy3");
            List<String> values = new ArrayList<>();
            values.add("部件排产接口日志");
            List<ExpressCompareType> expressCompareTypes = new ArrayList<>();
            expressCompareTypes.add(ExpressCompareType.Equal);
            int fieldsSize = jobNumbers.size() + partsDrawingNumbers.size();
            for (int i = 0; i < fieldsSize; i++) {
                fields.add("MomBy2");
                expressCompareTypes.add(ExpressCompareType.Like);
            }
            values.addAll(jobNumbers);
            values.addAll(partsDrawingNumbers);
            DischargeLog dischargeLog = getOneByEntityFilter(NameSpaceEnum.DGMOMGLBJPCGLCZ, getEntityFilter(fields, values, expressCompareTypes), new BaseConverter<DischargeLog>() {
            });
            if (Objects.nonNull(dischargeLog)) {
                dischargeLog.setMomReturnResult(apsResults.getBytes(StandardCharsets.UTF_8));
                dischargeLog.setMomProSchedulStatue("1");
                dischargeLog.setMomProSchedulReturn(new Date());
                save(dischargeLog, NameSpaceEnum.DGMOMGLBJPCGLCZ);
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            logger.error(e.getMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public void generateComponentOrder(String json) {
        logger.error("xxxx: " + json);
    }

    @Override
    public Result rollback() {
        int i = getBqlExecuter().executeBqlStatement(DISPATCHORDERAPSQTY_BQL, DISPATCHORDER_CONFIG_ID);
        String s = "APS撤回数：" + i;
        logger.error(s);
        return new Result(200, s);
    }

    @Override
    public void apsRollBack101(List<String> doIds) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            String baseDelSql = "select distinct d2.id from DGMOMPTDISPATCHORDER d1 , DGMOMPTDISPATCHORDER d2 where d1.id in (%s) and d1.PARTORDERPLANID = d2.PARTORDERPLANID and d1.momby7 = d2.momby7 and d1.momby7 is not null and d2.momby7 is not null";
            baseDelSql = String.format(baseDelSql, doIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(",")));
            tran.begin(TransactionPropagation.REQUIRED);
            String updateDoSql = "update DGMOMPTDISPATCHORDER do set do.APSCURRENTNUM = 0,do.PLANSTATUS = '0',do.TEAMPLANFINISHQTY = 0,do.MOMBY7 = null,do.MOMBY8 = null where do.id in (%s)";
            String delDodSql = "delete from DGMOMPTDISPATCHORDERDETAIL dod where dod.DISPATCHORDERID in (%s) and dod.APSGENERATE = '1'";
            int delDodSqlCount = sqlExecute(String.format(delDodSql, baseDelSql));
            int updateDoSqlCount = sqlExecute(String.format(updateDoSql, baseDelSql));
            logger.error("updateDoSqlCount:{},delDodSqlConnt:{}", updateDoSqlCount, delDodSqlCount);
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            logger.error("apsRollBack101: " + e.getMessage());
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public List<PartOrderAps> queryApsLog(String jobNumber, String partsDrawingNumber) {
        return beginBefSession(new CallBackReturn<List<PartOrderAps>>() {
            @Override
            public List<PartOrderAps> execute() {
                String sql = "select id,jobNumber,partsDrawingNumber,partsDrawingName,apsNo,apsDate,lineName from ( select do.id id, do.JOBNUMBER jobNumber, do.PARTSDRAWINGNUMBER partsDrawingNumber, do.PARTSDRAWINGNAME partsDrawingName, do.momby7 apsNo, do.MOMBY8 apsDate, t.MOMLINENAME lineName, row_number() over (partition by do.MOMBY7 order by do.id) as rn from DGMOMPTDISPATCHORDER do left join DGMOMPTDISPATCHORDERDETAIL dod on do.id = dod.DISPATCHORDERID left join DGMOMPTDGYJYLINEMANAGEMENT t on dod.PRODUCTIONLINEID = t.id where do.JOBNUMBER = '" + jobNumber + "' and do.PARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' and do.MOMBY7 in (select distinct do.MOMBY7 apsNo from DGMOMPTDISPATCHORDER do where do.JOBNUMBER = '" + jobNumber + "' and do.PARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' and do.MOMBY7 is not null and do.HASDELETED = '0') ) tmp where rn = 1";
                return sqlQuery(sql, new BaseConvertToList<PartOrderAps>() {
                });
            }
        });
    }

    private boolean validDispatchApsNum(Map<String, Integer> batchComponentOrderId2apsQty, String batchComponentOrderId, List<IEntityData> dispatchOrdersEntityData) {
        for (IEntityData dispatchOrdersEntityDatum : dispatchOrdersEntityData) {
            Integer apsCurrentNum = (Integer) dispatchOrdersEntityDatum.getValue("apsCurrentNum");
            Integer apsResultNum = batchComponentOrderId2apsQty.get(batchComponentOrderId);
            if (!apsResultNum.equals(apsCurrentNum)) {
                return false;
            }
        }
        return true;
    }

    private boolean checkApsResult(List<ApsResult> apsResults) {
        if (CollectionUtils.isNotEmpty(apsResults)) {
            for (ApsResult apsResult : apsResults) {
                if (StringUtils.isEmpty(apsResult.getBatchComponentOrderId())
//                        || StringUtils.isEmpty(apsResult.getPlanDate())
//                        || StringUtils.isEmpty(apsResult.getPlanEndDate())
//                        || StringUtils.isEmpty(apsResult.getTeamClasses())
                        || StringUtils.isEmpty(apsResult.getProductionLineId())
//                        || apsResult.getGroupNo() == null
//                        || apsResult.getRawMaterial() == null
//                        || (apsResult.getRawMaterial() != 0 && apsResult.getRawMaterial() != 1)
//                        || apsResult.getSequenceNo() == null
                        || apsResult.getDispatchNumber() == null
                ) {
                    return false;
                }
            }
        } else {
            return false;
        }
        return true;
    }

    private boolean checkApsResult102(List<ApsResult102> apsResults) {
        if (CollectionUtils.isNotEmpty(apsResults)) {
            for (ApsResult102 apsResult : apsResults) {
                if (StringUtils.isEmpty(apsResult.getBatchComponentOrderId())
//                        || StringUtils.isEmpty(apsResult.getPlanDate())
//                        || StringUtils.isEmpty(apsResult.getPlanEndDate())
//                        || StringUtils.isEmpty(apsResult.getTeamClasses())
                        || StringUtils.isEmpty(apsResult.getProductionLineId())
//                        || apsResult.getGroupNo() == null
//                        || apsResult.getRawMaterial() == null
//                        || (apsResult.getRawMaterial() != 0 && apsResult.getRawMaterial() != 1)
//                        || apsResult.getSequenceNo() == null
                        || apsResult.getDispatchNumber() == null
                ) {
                    return false;
                }
            }
        } else {
            return false;
        }
        return true;
    }

}
