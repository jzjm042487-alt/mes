package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner.ApsResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner.ProductionPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.HttpClientUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description
 * @date 2023年06月19日 16:52
 */
public class ApsServiceImpl {
    private String CG = "长管";
    private String DUANGUAN = "短管";
    private String DG = "大管";
    private Logger logger = LoggerFactory.getLogger(ApsServiceImpl.class);
    private IBqlExecuter bqlExecuter;
    private static final ApsServiceImpl singleton = new ApsServiceImpl();
    private List<String> dispatchAndDispatchDetailConfigId = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "018220d8-3684-4e02-bc85-8b0043938394");
    private String DISPATCHORDERAPSQTY_BQL = "update dispatchOrder.dispatchOrder set momby7 = @apsNo,momby8 = @apsDate,apsCurrentNum = @apsCurrentNum,teamPlanFinishQty = teamPlanFinishQty - @dispatchDetailRemainNum + @apsCurrentNum,PLANSTATUS = (case when QTY = teamPlanFinishQty - @dispatchDetailRemainNum + @apsCurrentNum then '2' else '1' end ) where hasDeleted = 0 and batchComponentOrderId = @batchComponentOrderId";
    private String dispatchDetailmaxGroupNo_bql = "select max(GROUPNO) groupNo from dispatchOrder.dispatchOrder do,dispatchOrderDetail.dispatchOrderDetail dod where do.ID = dod.DISPATCHORDERID and do.HASDELETED = 0 and dod.HASDELETED = 0 and do.BATCHCOMPONENTORDERID = @cboId and dod.PLANDATE = @planDate and APSGENERATE = 0";
    private String SELECT_DISPATCH_DETAIL_REMAINING_BQL = "select dod.ID id from dispatchOrder.dispatchOrder do,dispatchOrderDetail.dispatchOrderDetail dod where do.hasDeleted = 0 and dod.hasDeleted = 0 and do.ID = dod.DISPATCHORDERID and dod.APSGENERATE = '1' and dod.CENTRALIZEDLOCKING = '1' and do.BATCHCOMPONENTORDERID in (@bcoIds)";
    private String DELETE_DISPATCH_DETAIL_REMAINING_BQL = "update dispatchOrderDetail.dispatchOrderDetail dodt set dodt.hasDeleted = 1 where dodt.id in (@dodIds)";

    private List<String> DISPATCHORDER_CONFIG_ID = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");

    private List<String> DELETE_DISPATCH_DETAIL_CONFIG_ID = Arrays.asList("018220d8-3684-4e02-bc85-8b0043938394");

    private List<String> SELECT_DISPATCHORDER_DETAIL_CONFIG_ID = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "018220d8-3684-4e02-bc85-8b0043938394");
    private String component_order_bql = "select distinct co.MOMWORKSHOPLD orgCode,co.PARTORDERPLANID orderNumber,co.JOBNUMBER productNumber,co.PARTSDRAWINGNUMBER componentNumber " +
            ",co.COMPONENTDRAWINGNUMBER partDrawingNumber,cbo.ID partsOrderCode " +
            ",bz.DIAMETER materialDiameter,bz.WALLTHICK materialWallThickness,bz.LJLB pipelineTypeStr,bz.MRL materialQuality " +
            ",plmx.MOMDEVELOPEDLENGTH length,plmx.MOMBENDRADIUS bendRadius,plmx.MOMBENDNUMBER bendNumber,plmx.MOMBLANKINGLENGTH blankingLength " +
            "from componentBatchOrder.componentBatchOrder cbo LEFT JOIN componentOrder.componentOrder co on cbo.COMPONENTORDERID = co.ID " +
            "  left join DgFgmComponent.DgFgmComponent bz on cbo.COMPONENTGID = bz.ID left join MOMGLLJWLGLPLMXB.MOMGLLJWLGLPLMXB plmx on cbo.id = plmx.MOMPRODUCTIONORDERID where cbo.hasDeleted = 0 AND co.hasDeleted = 0 AND (plmx.MOMDATASTATE = 0 or plmx.MOMDATASTATE is null) " +
            " and cbo.id in (@bcoIds)";

    private static List<String> component_order_config_id = Arrays.asList("508d2db0-5258-4479-8de4-8c50e7d5f330", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "92a86773-bfc3-403b-91c3-e15b83cb448f", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa");

    private String materials_bql = "select distinct qfb.id identificationCode,plzb.MomProductionOrderId partOrderIds " +
            " ,qfb.MomQDMaterialQuality materialQuality,qfb.MomQDSpecifications spec,qfb.MOMPIPESECTION paragraphStr,qfb.MOMNUMBER materialNumber,qfb.MOMLENGTH materialQualityLength " +
            "    from MOMGLLJWLGLPLJLB.MOMGLLJWLGLPLJLB plzb,MOMGLLJWLGLPLJGQFB.MOMGLLJWLGLPLJGQFB qfb,MOMGLLJWLGLPLMXB.MOMGLLJWLGLPLMXB mxb " +
            "         where mxb.MOMPLJLBID = plzb.ID and plzb.ID = qfb.MOMPLJLBID and mxb.MOMPLJLBID = plzb.ID and mxb.MOMPRODUCTIONORDERID in (@cboIds)  and qfb.MOMDATASTATE = '0' and plzb.MOMDATASTATE = '0' and mxb.MOMDATASTATE = '0' and qfb.MomQDMaterialQuality is not null and qfb.MomQDSpecifications is not null ";

    private static List<String> materials_config_id = Arrays.asList("508d2db0-5258-4479-8de4-8c50e7d5f330", "48367479-04d9-4167-9a37-9a595a0753c0", "d0680bb2-01f4-494a-9ab1-fa69e7a5fd63");

    private String line_bql = "select c.id lineId from DgYjylineManagement.DgYjylineManagement c,GCJMHQYGZZXGL.GCJMHQYGZZXGL g,GCJMSYMGCGL gc where c.MOMWORKCENTERNAME = g.ID and g.MOMASSOCIATEDFACTORY = gc.ID and g.MomMaterialPreparationCenter = '0' and gc.MOMFACTORYSHORTNAME = '101' and c.MOMLINENAME like @lineNames and c.MOMDATASTATE = 0 and g.MOMDATASTATE = 0";
    private static List<String> line_config_id = Arrays.asList("44ba1714-b5c2-4218-8f5c-c875f4ac0768", "a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab", "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");

    private String longPipelineAllocation_bql = "select CONFIGNUMBER numberI,CUTSNUMBER cutsNumber from ProductionApsConfig.ProductionApsConfig";

    private static List<String> longPipelineAllocation_config_id = Arrays.asList("621f8f4c-2a5b-4b51-a590-3d1c518b5262");

    private final static String dispatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";

    private String dispatchDetailBql = "select tmp.PLANENDDATE from (select do.PLANENDDATE from dispatchOrderDetail.dispatchOrderDetail do where do.hasDeleted = 0 and do.PRODUCTIONLINEID = @lineId and do.CENTRALIZEDLOCKING = 2 and do.PLANENDDATE is not null order by do.PLANENDDATE desc ) tmp where ROWNUM = 1";
    private final static List<String> dispatchDetailConfigId = Arrays.asList("018220d8-3684-4e02-bc85-8b0043938394");

    private String queryProcessIdBql = "select distinct p.id processId from DgYjyStandardProcess.DgYjyStandardProcess p,DgYjyStandardProcess.DgYjyProcessTime t,GCJMSYMGCGL.GCJMSYMGCGL g where p.id = t.PARENTID and p.MOMAFFILIATEDFACTORY = g.id and g.MOMFACTORYSHORTNAME = '101' and t.MOMDATASTATE = 0 and p.MOMDATASTATE = 0 and p.momProcessType = 0 and p.MOMPROCESSNAME in (select PROCESSNAME from dispatchOrder.dispatchOrder where BATCHCOMPONENTORDERID = @bcoId and HASDELETED = 0 and PROCESSNAME is not null)";

    private static List<String> processAndDispatchMetaId = Arrays.asList("1db7e42b-c6c4-4ea8-8c1d-120f11009e6e", "40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "c2744734-4955-46ce-b6fe-f3906d72bbb5");
    private String dispatchOrderDetailNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrderDetail";
    private String dispatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";

    private ApsServiceImpl() {
    }

    public static ApsServiceImpl getInstance() {
        return singleton;
    }

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    private ArrayList<FilterCondition> getFilterConditions(List<String> bcoids) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition bcoidsFilterCondition = new FilterCondition(0, "BATCHCOMPONENTORDERID", ExpressCompareType.In, bcoids, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition notNullFilterCondition = new FilterCondition(0, "APSCURRENTNUM", ExpressCompareType.IsNot, "null", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition hasDeletedFilterCondition = new FilterCondition(0, "HASDELETED", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition apsFilterCondition = new FilterCondition(0, "APSCURRENTNUM", ExpressCompareType.NotEqual, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(bcoidsFilterCondition);
        list.add(notNullFilterCondition);
        list.add(hasDeletedFilterCondition);
        list.add(apsFilterCondition);
        return list;
    }

    public void checkIfDoingAps(List<String> bcoids, Boolean aps) {
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getFilterConditions(bcoids));
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(dispatchOrderConfigId);
        List<IEntityData> query = lcp.query(filters);
        if (!query.isEmpty() && aps) {
            throw new RuntimeException("当前有正在排产的零件订单.");
        }
    }

    public List<BatchComponentOrder> getUseableQty(List<String> bcoIds, boolean aps) {
        //可排产数量
        String TEAM_PLAN_REMAIN_NUM_BQL = "select do.BATCHCOMPONENTORDERID bcoId, min(do.QTY - do.TEAMPLANFINISHQTY) qty from dispatchOrder.dispatchOrder do where do.BATCHCOMPONENTORDERID in (@bocIds) and do.HASDELETED = '0' group by do.BATCHCOMPONENTORDERID";
        List<String> dispatchMetaDataId = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
        List<BatchComponentOrder> batchComponentOrders = getBqlExecuter().executeSelectStatement(TEAM_PLAN_REMAIN_NUM_BQL, dispatchMetaDataId, new BaseConvertToList<BatchComponentOrder>() {
        }, new IDbParameter[]{bqlExecuter.makeInParam("bocIds", Arrays.asList(String.join(",", bcoIds).split(",")))});
        for (int i = 0; i < batchComponentOrders.size(); i++) {
            BatchComponentOrder batchComponentOrder = batchComponentOrders.get(i);
            int dispatchDetailRemainNum = aps ? getDispatchDetailRemainNum(batchComponentOrder.getBcoId()) : 0;
            batchComponentOrder.setQty(batchComponentOrder.getQty() + dispatchDetailRemainNum);
            batchComponentOrder.setDispatchDetailRemainNum(dispatchDetailRemainNum);
        }
        return batchComponentOrders;
    }

    public int getDispatchDetailRemainNum(String bcoId) {
        String DISPATCH_DETAIL_REMAIN_NUM_BQL = "select distinct sum(dod.DISPATCHNUMBER) qtys from dispatchOrder.dispatchOrder do,dispatchOrderDetail.dispatchOrderDetail dod where do.ID = dod.DISPATCHORDERID and dod.APSGENERATE = '1'  and dod.centralizedLocking = '1' and do.HASDELETED = '0' and dod.HASDELETED = '0' and do.BATCHCOMPONENTORDERID = @bocIds group by do.ID";
        List<String> dispatchAndDetailMetaDataId = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "018220d8-3684-4e02-bc85-8b0043938394");
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(DISPATCH_DETAIL_REMAIN_NUM_BQL, dispatchAndDetailMetaDataId, new IDbParameter[]{bqlExecuter.makeInParam("bocIds", bcoId)});
        if (!CollectionUtils.isEmpty(resultRows)) {
            if (resultRows.size() > 1) {
                logger.error("aps生成的派工单明细数据的派工数量对应不上,可能手动报工自动线任务,零件分批订单id:{}", bcoId);
                throw new RuntimeException("aps生成的派工单明细数据的派工数量对应不上,可能手动报工自动线任务,零件分批订单id:" + bcoId);
            }
            Integer qty = ((BigDecimal) resultRows.get(0).get("qtys")).intValue();
            return qty;
        }
        return 0;
    }

    /**
     * 提交排产数据到APS
     *
     * @param apsReq 排产数据
     */
    public void apsComponentOrder(ArrayList<Object> apsReq) {
        if (apsReq == null || apsReq.isEmpty()) {
            throw new RuntimeException("参数异常!");
        }
        List<ApsResult> apsResults = new ArrayList<>();
        List<String> bcoids = new ArrayList<>();
        Map<String, QtyAndInsertTicket> componentId2QtyAndLineId = new HashMap<>();
        Set<String> projectDateSet = new HashSet<>();
        String manualOrAps = "1";

        for (int i = 0; i < apsReq.size(); i++) {
            HashMap<String, Object> reqs = (HashMap<String, Object>) apsReq.get(i);
            ApsResult apsResult = new ApsResult();
            String bcoId = (String) reqs.get("bcoId");
            manualOrAps = (String) reqs.get("manualOrAps");
            String lineId = (String) reqs.get("lineId");
            String projectDate = (String) reqs.get("projectDate");
            String projectBeginDate = (String) reqs.get("projectBeginDate");
            String classes = (String) reqs.get("classes");
            String plqf = (String) reqs.get("plqf");
            Integer apsQty = (Integer) reqs.get("apsQty");
            Boolean insertTicket = (Boolean) reqs.get("insertTicket");
            bcoids.add(bcoId);
            componentId2QtyAndLineId.put(bcoId, new QtyAndInsertTicket(lineId, apsQty, insertTicket));
            projectDateSet.add(projectDate);
            //手动排产生成派工单明细的参数
            apsResult.setBatchComponentOrderId(bcoId);
            apsResult.setProductionLineId(lineId);
            apsResult.setPlanDate(projectBeginDate);
            apsResult.setPlanEndDate(projectDate);
            apsResult.setTeamClasses(classes);
            apsResult.setCuttingWayId(plqf);
            apsResult.setDispatchNumber(apsQty);
            apsResult.setRawMaterial(0);
            apsResult.setSequenceNo(i + 1);
            apsResults.add(apsResult);
        }

        Boolean aps = "1".equals(manualOrAps);
        checkIfDoingAps(bcoids, aps);
        checkUseableQty(componentId2QtyAndLineId, aps);
        //aps请求参数
        Request request = new Request();
        Date deliveryDate = getDeliveryDate(projectDateSet);
        if (aps) {
            IDbParameter[] params = getParameters("bcoIds", bcoids);
            List<ComponentOrder> componentOrders = getBqlExecuter().executeSelectStatement(component_order_bql, component_order_config_id, new BaseConvertToList<ComponentOrder>() {
            }, params);
            if (componentOrders.isEmpty()) {
                throw new RuntimeException("查询不到零件订单关联材质、排料数据!");
            }

            List<Materials> materials = new ArrayList<>();
            Set<String> cboIds = componentOrders.stream().map(ComponentOrder::getPartsOrderCode).collect(Collectors.toSet());
            List<Materials> tmp = getBqlExecuter().executeSelectStatement(materials_bql, materials_config_id, new BaseConvertToList<Materials>() {
            }, new IDbParameter[]{getBqlExecuter().makeInParam("cboIds", new ArrayList<>(cboIds))});
            materials.addAll(tmp);

            Set<String> lineNames = new HashSet<>();
            List<PartOrder> pos = buildPartOrders(componentOrders, componentId2QtyAndLineId, deliveryDate, lineNames);
            //
            setMaterialsParam(materials);

            Set<Integer> types = new HashSet<>();
            for (PartOrder po : pos) {
                List<ComponentOrder> partsRequired = po.getPartsRequired();
                types.addAll(partsRequired.stream().map(ComponentOrder::getPipelineType).collect(Collectors.toSet()));
            }

            if (types.size() == 1 && types.stream().findFirst().get() == 1) {
                materials = new ArrayList<>();
            } else {
                /*if (materials.isEmpty()) {
                    throw new RuntimeException("查询不到排料切法的材质、规格数据!");
                }*/
            }

            List<EarliestStartTime> allEarliestStartTimes = new ArrayList<>();
            String line_bql = "select c.id lineId from DgYjylineManagement.DgYjylineManagement c,GCJMHQYGZZXGL.GCJMHQYGZZXGL g,GCJMSYMGCGL.GCJMSYMGCGL gc where c.MOMWORKCENTERNAME = g.ID and g.MOMASSOCIATEDFACTORY = gc.ID and g.MomMaterialPreparationCenter = '0' and gc.MOMFACTORYSHORTNAME = '101' and c.MOMLINENAME like @lineNames and c.MOMDATASTATE = 0 and g.MOMDATASTATE = 0";
            for (String lineName : lineNames) {
                List<EarliestStartTime> earliestStartTimes = getBqlExecuter().executeSelectStatement(line_bql, line_config_id, new BaseConvertToList<EarliestStartTime>() {
                }, new IDbParameter[]{bqlExecuter.makeInParam("lineNames", "%" + lineName + "%")});
                allEarliestStartTimes.addAll(earliestStartTimes);
            }

            setEarliestStartTimes(allEarliestStartTimes, deliveryDate);

            List<LongPipelineAllocation> longPipelineAllocations = getBqlExecuter().executeSelectStatement(longPipelineAllocation_bql, longPipelineAllocation_config_id, new BaseConvertToList<LongPipelineAllocation>() {
            });

            if (CollectionUtils.isNotEmpty(longPipelineAllocations)) {
                LongPipelineAllocation longPipelineAllocation = longPipelineAllocations.get(0);
                longPipelineAllocation.setNumber(longPipelineAllocation.getNumberI());
                request.setLongPipelineAllocationConditions(longPipelineAllocation);
            }
            request.setDgOrderVoList(pos);
            request.setIncomingInventoryCapacity(new ArrayList<>());
            request.setProductionSituation(new ArrayList<>());
            request.setRequiredMaterials(materials);
            request.setEarliestStartTime(allEarliestStartTimes);
        } else {
            setApsResultsGroupNo(apsResults);
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            setDispatchOrderApsQty(componentId2QtyAndLineId);
            if (aps) {
                //重排： 删除可重排的派工单详情(未锁定(给集控发送后,会锁定),APS生成的派工单详情)
                deleteDispatchDetailByBcoids(bcoids);
                updatePartOrderApsStatus(bcoids.stream().distinct().collect(Collectors.toList()));
                //提交请求到aps
                HttpClientUtils.post(getUrlByCode("aps-componentOrders-add"), request);
                /*CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    //数字孪生统计
                    SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                    try {
                        List<ComponentFinish> componentLayoutReportData = buildComponentFinish(apsResults);
                        List<UnitStatistics> unitStatistics = buildUnitStatistics(apsResults);
                        LayoutReportStatisticsServiceImpl.getInstance().postPartStatistics(componentLayoutReportData);
                        LayoutReportStatisticsServiceImpl.getInstance().postUnitStatistics(unitStatistics);
                    } catch (Throwable e) {
                        throw e;
                    } finally {
                        SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info(v.toString());
                    } else {
                        logger.error("数字孪生请求异常: " + e.getMessage());
                    }
                });*/
            } else {
                if (!apsResults.isEmpty()) {
                    IStandardLcp dispatchOrderDetailLcp = LcpFactoryManagerUtils.createLcp(dispatchOrderDetailNameSpace);
                    IStandardLcp dispatchOrderLcp = LcpFactoryManagerUtils.createLcp(dispatchOrderNameSpace);
                    DispatchDetailServiceImpl.getInstance().generateDispatchDetail(apsResults, dispatchOrderDetailLcp, dispatchOrderLcp, false);
                    boolean pushJkSuccess = ProductionPlanServiceImpl.getInstance().pushProductionPlan(new ArrayList<>(bcoids));
                }
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        }
    }

    public void updatePartOrderApsStatus(List<String> bcoids) {
        String bql = "update DGMOMGLCLFSCGL.DGMOMGLCLFSCGL sc set sc.MomBy20 = '1' where sc.id in (select distinct cbo.PARTORDERPLANID ids from componentBatchOrder.componentBatchOrder cbo where cbo.id in (@bcoIds))";
        int i = getBqlExecuter().executeBqlStatement(bql,
                getMetaIdsByNameSpaceEnum(Arrays.asList(NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.componentBatchOrder)),
                getBqlExecuter().makeInParam("bcoIds", bcoids)
        );
        System.out.println("更新部件订单APS排产: " + i);
    }

    private List<String> getMetaIdsByNameSpaceEnum(List<NameSpaceEnum> nameSpaceEnums) {
        return new ArrayList<>(nameSpaceEnums.stream().map(NameSpaceEnum::getMetaId).collect(Collectors.toSet()));
    }

    public List<UnitStatistics> buildUnitStatistics(List<ApsResult> apsResults) {
        List<UnitStatistics> unitStatistics = new ArrayList<>();
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        String yearMonth = LocalDate.now().format(fmt);
        int partsOrderCount = getPartsOrderCount(apsResults);
        UnitStatistics us = new UnitStatistics();
        us.setYearmonth(yearMonth);
        us.setPlan(partsOrderCount);
        us.setReal(0);
        setLineTypeByLineId(apsResults.get(0).getProductionLineId(), us);
        unitStatistics.add(us);
        return unitStatistics;
    }

    public int getPartsOrderCount(List<ApsResult> apsResults) {
        Set<String> cboIds = apsResults.stream().map(ApsResult::getBatchComponentOrderId).collect(Collectors.toSet());
        String bql = "select count(distinct a.PARTORDERPLANID) as partsOrderCount from componentBatchOrder.componentBatchOrder a where a.id in (@cboIds)";
        Object o = getBqlExecuter().executeScalar(bql, Arrays.asList("e8fc0ae7-8956-48ef-9266-6d180350cdd5"), getBqlExecuter().makeInParam("cboIds", new ArrayList<>(cboIds)));
        int partsOrderCount = o == null ? 0 : Integer.parseInt(String.valueOf(o));
        return partsOrderCount;
    }

    public List<ComponentFinish> buildComponentFinish(List<ApsResult> apsResults) {
        List<ComponentFinish> componentFinishes = new ArrayList<>();
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        String yearMonth = LocalDate.now().format(fmt);
        Map<String, List<ApsResult>> lineIdGroup = apsResults.stream().collect(Collectors.groupingBy(ApsResult::getProductionLineId));
        lineIdGroup.forEach((k, v) -> {
            ComponentFinish componentFinish = new ComponentFinish();
            componentFinish.setYearmonth(yearMonth);
            componentFinish.setPlan(v.size());
            componentFinish.setReal(0);
            setLineTypeByLineId(k, componentFinish);
            componentFinishes.add(componentFinish);
        });
        return componentFinishes;
    }

    public void setLineTypeByLineId(String k, ComponentFinish componentFinish) {
        IStandardLcp lcp = getLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjgcxgl.dgmomglyjyzzjgcxgl.back.DgYjylineManagement");
        RespectiveRetrieveResult retrieve = lcp.retrieve(k);
        if (retrieve != null) {
            IEntityData data = retrieve.getData();
            if (data != null && data.getValue("MomLineName") != null) {
                String momLineName = (String) data.getValue("MomLineName");
                componentFinish.setLine_id(momLineName);
                componentFinish.setType(momLineName.contains(CG) ? CG : momLineName.contains(DUANGUAN) ? DUANGUAN : momLineName.contains(DG) ? DG : "");
            }
        }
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

    public IStandardLcp getLcp(String nameSpace) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
        return lcp;
    }

    public String getUrlByCode(String urlCode) {
        String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
        List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
        }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
        if (resultList.size() == 1) {
            InterfaceConfig interfaceConfig = resultList.get(0);
            return interfaceConfig.getHost() + interfaceConfig.getUri();
        } else {
            throw new RuntimeException("通过urlCode[" + urlCode + "],查询第三方接口配置出错!");
        }
    }

    public void setApsResultsGroupNo(List<ApsResult> apsResults) {
        for (ApsResult apsResult : apsResults) {
            Date pd = null;
            String planDate = apsResult.getPlanDate();
            try {
                pd = DateUtils.parseDate(planDate, "yyyy-MM-dd");
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
            Object gn = getBqlExecuter().executeScalar(dispatchDetailmaxGroupNo_bql, dispatchAndDispatchDetailConfigId, new IDbParameter[]{bqlExecuter.makeInParam("cboId", apsResult.getBatchComponentOrderId()), bqlExecuter.makeInParam("planDate", pd)});
            Integer sameDayMaxGroupNo = gn == null ? 1 : Integer.parseInt(String.valueOf(gn));
            apsResult.setGroupNo(sameDayMaxGroupNo + 1);
        }
    }

    public void deleteDispatchDetailByBcoids(List<String> bcoIds) {
        List<String> dodIds = new ArrayList<>();
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(SELECT_DISPATCH_DETAIL_REMAINING_BQL, SELECT_DISPATCHORDER_DETAIL_CONFIG_ID, new IDbParameter[]{getBqlExecuter().makeInParam("bcoIds", bcoIds)});
        if (CollectionUtils.isNotEmpty(resultRows)) {
            resultRows.forEach(dynamicResultRow -> dodIds.add((String) dynamicResultRow.get("id")));
        }
        if (!dodIds.isEmpty()) {
            getBqlExecuter().executeBqlStatement(DELETE_DISPATCH_DETAIL_REMAINING_BQL, DELETE_DISPATCH_DETAIL_CONFIG_ID, new IDbParameter[]{getBqlExecuter().makeInParam("dodIds", dodIds)});
        }
    }

    public void checkUseableQty(Map<String, QtyAndInsertTicket> componentId2QtyAndLineId, boolean aps) {
        Set<String> bcoids = componentId2QtyAndLineId.keySet();
        List<BatchComponentOrder> useableQty = getUseableQty(new ArrayList<>(bcoids), aps);
        Map<String, List<BatchComponentOrder>> batchComponentOrderIdMap = useableQty.stream().collect(Collectors.groupingBy(BatchComponentOrder::getBcoId));
        for (String bcoId : componentId2QtyAndLineId.keySet()) {
            List<BatchComponentOrder> batchComponentOrders = batchComponentOrderIdMap.get(bcoId);
            BatchComponentOrder batchComponentOrder = batchComponentOrders.get(0);
            int useAbleQty = batchComponentOrder.getQty();
            Integer dispatchDetailRemainNum = batchComponentOrder.getDispatchDetailRemainNum();
            QtyAndInsertTicket qtyAndInsertTicket = componentId2QtyAndLineId.get(bcoId);
            if ((useAbleQty + dispatchDetailRemainNum) < qtyAndInsertTicket.getQty()) {
                throw new RuntimeException("剩余可排产的数量(" + useAbleQty + dispatchDetailRemainNum + ") 不足,小于提交的需求数量(" + qtyAndInsertTicket.getQty() + ").零件分批订单ID[" + bcoId + "].");
            }
            qtyAndInsertTicket.setDispatchDetailRemainNum(dispatchDetailRemainNum);
        }
    }

    public void setDispatchOrderApsQty(Map<String, QtyAndInsertTicket> componentId2Qty) {
        LocalDateTime now = LocalDateTime.now();
        String apsDate = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String apsNo = now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        for (String batchOrderId : componentId2Qty.keySet()) {
            QtyAndInsertTicket qtyAndInsertTicket = componentId2Qty.get(batchOrderId);
            getBqlExecuter().executeBqlStatement(DISPATCHORDERAPSQTY_BQL, DISPATCHORDER_CONFIG_ID, new IDbParameter[]{getBqlExecuter().makeInParam("apsNo", apsNo), getBqlExecuter().makeInParam("apsDate", apsDate), getBqlExecuter().makeInParam("dispatchDetailRemainNum", qtyAndInsertTicket.getDispatchDetailRemainNum()), getBqlExecuter().makeInParam("apsCurrentNum", qtyAndInsertTicket.getQty()), getBqlExecuter().makeInParam("batchComponentOrderId", batchOrderId)});
        }
    }

    public Date getDate(int addDays) {
        LocalDate localDate = LocalDate.now().plusDays(addDays);
        LocalDateTime localDateTime = LocalDateTime.of(localDate.getYear(), localDate.getMonth(), localDate.getDayOfMonth(), 8, 31, 0);
        ZoneId zoneId = ZoneId.systemDefault();
        Date date = Date.from(localDateTime.atZone(zoneId).toInstant());
        return date;
    }

    private void setEarliestStartTimes(List<EarliestStartTime> earliestStartTimes, Date deliveryDate) {
        //todo
        if (CollectionUtils.isNotEmpty(earliestStartTimes)) {
            for (EarliestStartTime earliestStartTime : earliestStartTimes) {
                Date time = getDate(1);
                List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(dispatchDetailBql, dispatchDetailConfigId, new IDbParameter[]{bqlExecuter.makeInParam("lineId", earliestStartTime.getLineId())});
                if (CollectionUtils.isNotEmpty(resultRows)) {
                    DynamicResultRow dynamicResultRow = resultRows.get(0);
                    Date planenddate = (Date) dynamicResultRow.get("PLANENDDATE");
                    if (planenddate != null) {
                        String format = DateFormatUtils.format(planenddate, "yyyy-MM-dd");
                        try {
                            Date pdDate = DateUtils.addDays(DateUtils.parseDate(format, "yyyy-MM-dd"), 1);
                            Date pdDateTime = DateUtils.addMinutes(DateUtils.addHours(pdDate, 8), 31);
                            if (pdDateTime.compareTo(time) == 1) {
                                time = pdDateTime;
                            }
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                earliestStartTime.setTime(time);
            }
        }
    }

    /**
     * 拼接班次时间
     *
     * @param time
     */
    private Date getAddClassiesTime(Date time) {
        long longTime = time.getTime();
        //todo 查询班次 早班开始时间
        longTime += 31 * 60 + 8 * 60 * 60;
        return new Date(longTime);
    }

    private void setMaterialsParam(List<Materials> materials) {
        for (Materials material : materials) {
            String partOrderIds = material.getPartOrderIds();
            if (StringUtils.isNotEmpty(partOrderIds)) {
                material.setOrderIdList(Arrays.asList(partOrderIds.split(",")));
            }
            String spec = material.getSpec();
            if (spec.contains("×")) {
                spec = spec.replaceAll("×", "x");
            }

            if (spec.startsWith("φ")) {
                spec = spec.substring(1);
            }

            if (StringUtils.isNotEmpty(spec)) {
                String[] xes = spec.split("x");
                material.setMaterialDiameter(Double.parseDouble(xes[0]));
                material.setMaterialWallThickness(Double.parseDouble(xes[1]));
            }
            String paragraphStr = material.getParagraphStr();
            if (StringUtils.isNotEmpty(paragraphStr)) {
                material.setParagraphList(Arrays.asList(paragraphStr.split(",")));
            }
        }
    }

    private Date getDeliveryDate(Set<String> projectDateSet) {
        Date maxDate = projectDateSet.stream().map(s -> {
            try {
                return DateUtils.parseDate(s, "yyyy-MM-dd");
            } catch (ParseException e) {
                throw new RuntimeException("交付日期输入有误,请录入yyyy-MM-dd日期格式!");
            }
        }).max(Date::compareTo).get();
        return maxDate;
    }

    private List<PartOrder> buildPartOrders(List<ComponentOrder> componentOrders, Map<String, QtyAndInsertTicket> componentId2QtyAndLineId, Date deliveryDate, Set<String> lineNames) {
        List<PartOrder> pos = new ArrayList<>();
        Map<String, List<ComponentOrder>> part2componentOrders = componentOrders.stream()
                .collect(Collectors.groupingBy(co -> co.getOrgCode() + "," + co.getOrderNumber() + "," + co.getProductNumber() + "," + co.getComponentNumber()));
        for (String parts : part2componentOrders.keySet()) {
            PartOrder po = new PartOrder();
            generatePartOrder(parts, po);
            po.setDeliveryDate(deliveryDate);
            List<ComponentOrder> partsRequired = part2componentOrders.get(parts);
            setApsQtyAndPipelineType(partsRequired, componentId2QtyAndLineId, lineNames);
            setProcessIds(partsRequired);
            po.setPartsRequired(partsRequired);
            pos.add(po);
        }
        return pos;
    }

    public void setProcessIds(List<ComponentOrder> partsRequired) {
        for (ComponentOrder componentOrder : partsRequired) {
            List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryProcessIdBql, processAndDispatchMetaId, getBqlExecuter().makeInParam("bcoId", componentOrder.getPartsOrderCode()));
            if (CollectionUtils.isNotEmpty(resultRows)) {
                List<String> processIds = resultRows.stream().map(rr -> (String) rr.get("processId")).collect(Collectors.toList());
                componentOrder.setProcedureJsonList(processIds);
            } else {
                throw new RuntimeException("通过订单分批id[" + componentOrder.getPartsOrderCode() + "],查不到工序...");
            }
        }
    }

    private void setApsQtyAndPipelineType(List<ComponentOrder> partsRequired, Map<String, QtyAndInsertTicket> componentId2Qty, Set<String> lineNames) {
        for (ComponentOrder componentOrder : partsRequired) {
            QtyAndInsertTicket qtyAndInsertTicket = componentId2Qty.get(componentOrder.getPartsOrderCode());
            componentOrder.setQuantityRequired(qtyAndInsertTicket.getQty());
            componentOrder.setEmergencyOrderInsertion(qtyAndInsertTicket.getInsertTicket() == null || !qtyAndInsertTicket.getInsertTicket() ? 0 : 1);
            componentOrder.setLineId(qtyAndInsertTicket.getLineId());

            String pipelineTypeStr = componentOrder.getPipelineTypeStr();
            if (StringUtils.isNotEmpty(pipelineTypeStr)) {
                //0:长管 2：大管 1：短管
                if (pipelineTypeStr.contains(CG) || pipelineTypeStr.equals("油包管")) {
                    lineNames.add(CG);
                    componentOrder.setPipelineType(0);
                } else if (pipelineTypeStr.contains(DG)) {
                    lineNames.add("大管线");
                    componentOrder.setPipelineType(2);
                } else if (pipelineTypeStr.contains(DUANGUAN) || pipelineTypeStr.contains("工艺")) {
                    lineNames.add("短管线");
                    componentOrder.setPipelineType(1);
                }
            }
        }
    }

    private void generatePartOrder(String parts, PartOrder po) {
        String[] arr = parts.split(",");
        po.setOrgCode(arr[0]);
        po.setOrderNumber(arr[1]);
        po.setProductNumber(arr[2]);
        po.setComponentNumber(arr[3]);
        po.setCreateTime(new Date());
        po.setCreateBy(CAFContext.current.getUserId());
    }


    public IDbParameter[] getParameters(String field, List<String> ids) {
        Map<String, Object> bqlParams = new LinkedHashMap<>();
        bqlParams.put(field, ids);
        IDbParameter[] params = new DbParameter[bqlParams.size()];
        int paramCount = 0;
        for (Map.Entry<String, Object> bqlParam : bqlParams.entrySet()) {
            params[paramCount++] = getBqlExecuter().makeInParam(bqlParam.getKey(), bqlParam.getValue());
        }
        return params;
    }


}
