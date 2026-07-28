package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.alibaba.fastjson.JSONObject;
import com.google.common.base.CharMatcher;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.dipatchOrder.entity.ProcessDispatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums.PartsLoadJcProcess;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums.PartsLoadWgProcess;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums.QcTaskType;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report.*;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion.*;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.utils.HttpClientResult;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.utils.HttpClientUtils;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.utils.UrlConstant;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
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
import java.util.stream.Stream;

/**
 * @author guozy
 * @title: AssemblyPlanServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:24
 */
public class AssemblyPlanServiceImpl extends BaseServiceImpl implements AssemblyPlanService {
    private Logger logger = LoggerFactory.getLogger(AssemblyPlanServiceImpl.class);
    private String FINISH_STATUS = "YWG";
    private List<String> assemblyMaterialForms = Arrays.asList("0", "1", "8", "7");
    private String getMonthlyPlanNum = "select ap.CURRENTDATE dateMonthly,sum(ap.DAILYDISCHARGENUM) planNum  from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.AssemblyPlan + "." + NameSpaceEnum.AssemblyPlan + " ap where co.id = ap.COMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = 0) and ap.CURRENTDATE between @beginDate and @endDate and ap.lineId = @lineId group by ap.CURRENTDATE";
    private String getDispatchOrderDetail = "select cbo.id batchComponentOrderId,cbo.batchNo batchNo,do.JOBNUMBER jobNumber,do.PARTSDRAWINGNUMBER partsDrawingNumber,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.id dispatchOrderId,do.processName processName,do.processNo processNo,do.PROCESSSERIALNUMBER processSerialNumber,do.QTY dispatchNumber,do.MOMWORKSHOPLD MomWorkshopld,do.MATERIALID materialSpecification from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gl,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX glmx,DgYjyStandardProcess.DgYjyStandardProcess pr where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and (to_number(do.PROCESSSERIALNUMBER) <= @processSerialNumber or do.PROCESSSERIALNUMBER in ('S822801200','S822801300')) and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId AND do.PROCESSNO = pr.MOMPROCESSCODE AND pr.id = glmx.MOMPROCESSID AND glmx.PARENTID = gl.ID AND gl.MOMPROCESSNAME in ('装点','正面焊','反面焊') AND cbo.BATCHNO in (@batchNos)  order by do.batchComponentOrderId ";
    private String getBatchNoDispatchOrderDetail = "select distinct cbo.BATCHNO batchNo from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gl,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX glmx,DgYjyStandardProcess.DgYjyStandardProcess pr where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and to_number(do.PROCESSSERIALNUMBER) <= @processSerialNumber and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId AND do.PROCESSNO = pr.MOMPROCESSCODE AND pr.id = glmx.MOMPROCESSID AND glmx.PARENTID = gl.ID AND gl.MOMPROCESSNAME  in ('装点','正面焊','反面焊') ";
    private String getDispatchOrderProcessXh = "select distinct do.PROCESSSERIALNUMBER processSerialNumber from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId and do.PROCESSNO = 'S511011300'";

    private String getProcessGroup = "select gx.MOMPROCESSNAME processGroupName,gx.MOMPROCESSCODE processGroupCode ,p.MOMPROCESSNAME processName,p.MOMPROCESSCODE processCode from DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL gx,DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXMX gxz,DgYjyStandardProcess.DgYjyStandardProcess p where gx.id = gxz.PARENTID and gxz.MOMPROCESSID = p.ID and (gx.MOMDATASTATE is null or gx.MOMDATASTATE = '0') and (gxz.MOMDATASTATE is null or gxz.MOMDATASTATE = '0') and p.MOMPROCESSCODE = @processNo and p.MOMPROCESSNAME = @processName";
    private String getAssemblyComponent = "select xh.MOMCOMPONENTID componentGid,xh.MOMTOTALNUMBER consumptionQty,comp.DRAWING componentDrawingNo from dispatchOrder.dispatchOrder do,DGMOMGLFGMJCSJWLXH.DGMOMGLFGMJCSJWLXH xh,DgFgmComponent.DgFgmComponent comp where do.id in (@dispatchOrderIds) and do.ROUTINGDETAILID = xh.MOMPROCESSROUTEDETAILID and xh.MOMCOMPONENTID = comp.ID and (do.HASDELETED is null or do.HASDELETED = '0') and (xh.MOMDATASTATE is null or xh.MOMDATASTATE = '0') and (comp.ISDELETE is null or comp.ISDELETE = 0)";
    private String getUnFinishCount = "select count(pro.id) as unFinishCount from AssemblyPlan.AssemblyPlan ap,AssemblyBatchNo.AssemblyBatchNo abo,AssemblyProcess.AssemblyProcess pro where ap.ID = abo.ASSEMBLYPLANID and abo.id = pro.ASSEMBLYBATCHNOID and pro.HASFINISHREPORT = '0' and ap.ID = @apId";
    private String getGpUnFinishCount = "select count(pro.id) as unFinishCount from AssemblyPlan.AssemblyPlan ap,AssemblyBatchNo.AssemblyBatchNo abo,AssemblyProcess.AssemblyProcess pro where ap.ID = abo.ASSEMBLYPLANID and abo.id = pro.ASSEMBLYBATCHNOID and pro.HASFINISHREPORT = '0' and ap.ID = @apId and abo.ID = @aboId";
    private String updateDo = "update " + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " set teamPlanFinishQty = teamPlanFinishQty + 1 ,planStatus = '2'  where id in (@ids) ";
    private String updateXbkUsedStatus = "update DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK a set a.momMaterialState = @materialState where a.id in (@ids) and a.momMaterialState = @preMaterialState and a.MOMMATERIALID = @momMaterialId";

    @Override
    public List<AssemblyPlanNumVo> getMonthlyPlanNum(AssemblyPlanQo assemblyPlan) {
        return beginBefSession(new CallBackReturn<List<AssemblyPlanNumVo>>() {
            @Override
            public List<AssemblyPlanNumVo> execute() {
                List<AssemblyPlanNumVo> assemblyPlanNumVos = null;
                String dateMonthly = assemblyPlan.getDateMonthly();
                String lineId = assemblyPlan.getLineId();
                if (StringUtils.isEmpty(dateMonthly)) {
                    throw new RuntimeException("dateMonthly参数为空!");
                }
                Date beginDate = null;
                Date endDate = null;
                try {
                    DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                            .appendPattern("yyyy-MM")
                            .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                            .toFormatter();
                    LocalDate begin = LocalDate.parse(dateMonthly, fmt);
                    LocalDate end = begin.plusMonths(1);
                    beginDate = Date.from(begin.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
                    endDate = Date.from(end.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());

                } catch (java.lang.Exception e) {
                    throw new RuntimeException("dateMonthly参数格式错误,应为：[yyyy-MM].");
                }
                assemblyPlanNumVos = bqlQuery(getMonthlyPlanNum, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.AssemblyPlan), new BaseConvertToList<AssemblyPlanNumVo>() {
                }, Arrays.asList("beginDate", "endDate", "lineId"), Arrays.asList(beginDate, endDate, lineId));
                return assemblyPlanNumVos.stream().sorted(Comparator.comparing(AssemblyPlanNumVo::getDateMonthly)).collect(Collectors.toList());
            }
        });
    }

    @Override
    public List<ComponentOrder> getComponentOrder(ComponentOrder componentOrder) {
        return beginBefSession(new CallBackReturn<List<ComponentOrder>>() {
            @Override
            public List<ComponentOrder> execute() {
                return getComponentOrderList(componentOrder);
            }
        });
    }

    public List<ComponentOrder> getComponentOrderList(ComponentOrder componentOrder) {
        String getComponentOrder = "select distinct co.id id,co.QTY qty,co.ASSEMBLYPLANNUM assemblyPlanNum,co.ASSEMBLYPLANSTATUS assemblyPlanStatus,co.PROJECTNAME projectName,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.PARTSDRAWINGNAME partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME componentDrawingName from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.GCJMSYMGCGL + "." + NameSpaceEnum.GCJMSYMGCGL + " gcgl,componentBatchOrder.componentBatchOrder cbo," + NameSpaceEnum.DGMOMGLCLFSCGL + "." + NameSpaceEnum.DGMOMGLCLFSCGL + " po where co.PARTORDERPLANID = po.ID and po.HASDELETED = '0' AND co.MOMWORKSHOPLD = gcgl.id and co.id = cbo.componentOrderId and gcgl.MOMFACTORYSHORTNAME = '102' and cbo.hasIssued = '1' and (co.HASDELETED is null or co.HASDELETED = 0) AND (co.ljlb in ('管屏') or (co.ljlb in ('管件') and co.COMPONENTDRAWINGNUMBER like '%-0'))  ";
        String jobNumber = componentOrder.getJobNumber();
        String partsDrawingNumber = componentOrder.getPartsDrawingNumber();
        String componentDrawingNumber = componentOrder.getComponentDrawingNumber();
        if (StringUtils.isNotEmpty(jobNumber)) {
            getComponentOrder += " AND co.JOBNUMBER like '" + jobNumber + "%'";
        }
        if (StringUtils.isNotEmpty(partsDrawingNumber)) {
            getComponentOrder += " AND co.PARTSDRAWINGNUMBER like '" + partsDrawingNumber + "%'";
        }
        if (StringUtils.isNotEmpty(componentDrawingNumber)) {
            getComponentOrder += " AND co.COMPONENTDRAWINGNUMBER like '" + componentDrawingNumber + "%'";
        }
        getComponentOrder += " order by co.JOBNUMBER,co.PARTSDRAWINGNUMBER,co.COMPONENTDRAWINGNUMBER ";
        List<ComponentOrder> componentOrders = bqlQuery(getComponentOrder, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.GCJMSYMGCGL, NameSpaceEnum.DGMOMGLCLFSCGL), new BaseConvertToList<ComponentOrder>() {
        });
        componentOrders = componentOrders.stream().filter(co -> {
            String processSerialNumber = getProcessSerialNumber(co.getId());
            return !StringUtils.isEmpty(processSerialNumber);
        }).collect(Collectors.toList());
        return componentOrders.stream().sorted(Comparator.comparing(x -> {
            String[] split = x.getComponentDrawingNumber().split("-");
            if (split.length == 3) {
                return Integer.parseInt(split[1]);
            } else {
                return Integer.MAX_VALUE;
            }
        })).collect(Collectors.toList());
    }

    @Override
    public void generateAssemblyPlan(GenerateApDto generateApDto) {

        AssemblyPlanOrderDto assemblyPlanOrderDto = beginBefSession(new CallBackReturn<AssemblyPlanOrderDto>() {
            @Override
            public AssemblyPlanOrderDto execute() {
                String jobNumber = generateApDto.getJobNumber();
                String partsDrawingNumber = generateApDto.getPartsDrawingNumber();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber)) {
                    throw new RuntimeException("工号、部件图号不能为空!");
                }
                ComponentOrder componentOrder = new ComponentOrder();
                componentOrder.setJobNumber(jobNumber);
                componentOrder.setPartsDrawingNumber(partsDrawingNumber);
                List<ComponentOrder> componentOrders = getComponentOrderList(componentOrder);
                if (CollectionUtils.isEmpty(componentOrders)) {
                    throw new RuntimeException("查无数据!");
                }
                List<ComponentOrder> cos = componentOrders.stream().filter(x -> x.getAssemblyPlanNum() < x.getQty()).collect(Collectors.toList());
                if (CollectionUtils.isEmpty(cos)) {
                    throw new RuntimeException("查无装配待计划的数据!");
                }
                AssemblyPlanOrderDto assemblyPlanOrderDto = new AssemblyPlanOrderDto();
                List<AssemblyPlanOrder> assemblyPlanOrders = new ArrayList<>();
                for (ComponentOrder co : cos) {
                    AssemblyPlanOrder ap = new AssemblyPlanOrder();
                    Integer qty = co.getQty();
                    Integer assemblyPlanNum = co.getAssemblyPlanNum();
                    ap.setComponentOrderId(co.getId());
                    ap.setDailyDischargeNum(qty - assemblyPlanNum);
                    assemblyPlanOrders.add(ap);
                }
                assemblyPlanOrderDto.setAssemblyPlanOrders(assemblyPlanOrders);
                LineAndDateParam productionLineAndDateRange = new LineAndDateParam();
                productionLineAndDateRange.setLineId(generateApDto.getLineId());
                productionLineAndDateRange.setBeginDate(generateApDto.getBeginDate());
                productionLineAndDateRange.setEndDate(generateApDto.getEndDate());
                productionLineAndDateRange.setLineName(generateApDto.getLineName());
                assemblyPlanOrderDto.setProductionLineAndDateRange(productionLineAndDateRange);
                return assemblyPlanOrderDto;
            }
        });
        save(assemblyPlanOrderDto);
    }

    @Override
    public Boolean laserLofting(LaserLofting laserLofting) {
        if (StringUtils.isAnyEmpty(laserLofting.getLine_id(), laserLofting.getMaterial_id())) {
            return false;
        }
        try {
            HttpClientUtils.post(getUrlByCode(UrlConstant.LASER_LOFTING), createHeaders(UrlConstant.ClientId, UrlConstant.LASER_LOFTING), laserLofting);
            return true;
        } catch (Exception e) {
            logger.error("请求激光放样平台失败{}.", e.getMessage());
        }
        return false;
    }

    @Override
    public List<PartsProcessLoadVo> partsProcessLoad(PartsProcessLoadQo partsProcessLoadQo) {
        return beginBefSession(new CallBackReturn<List<PartsProcessLoadVo>>() {
            @Override
            public List<PartsProcessLoadVo> execute() {
                if (Objects.isNull(partsProcessLoadQo) || Objects.isNull(partsProcessLoadQo.getBeginDate()) || Objects.isNull(partsProcessLoadQo.getEndDate())) {
                    throw new RuntimeException("参数有误,开始、结束日期为空!");
                }
                List<PartsProcessLoadVo> partsProcessLoadVos = new ArrayList<>();

                String processName = partsProcessLoadQo.getProcessName();

                if (StringUtils.isNotEmpty(processName)) {
                    String bql = "SELECT COMPONENTDRAWINGNUMBER componentDrawingNumber,CURRENTDATE currentDate,sum(LOADTIME) loadTime,sum(LOADCAPACITY) loadCapacity FROM PartsProcessLoad.PartsProcessLoad where PROCESSNAME = @processName and CURRENTDATE between @beginDate and @endDate group by PROCESSNAME,COMPONENTDRAWINGNUMBER,CURRENTDATE";
                    List<PartsProcessLoadDto> partsProcessLoadDtos = bqlQuery(bql, Arrays.asList(NameSpaceEnum.PartsProcessLoad), new BaseConvertToList<PartsProcessLoadDto>() {
                    }, Arrays.asList("processName", "beginDate", "endDate"), Arrays.asList(processName, partsProcessLoadQo.getBeginDate(), partsProcessLoadQo.getEndDate()));
                    if (!partsProcessLoadDtos.isEmpty()) {
                        Map<String, List<PartsProcessLoadDto>> groupByComponentDrawingNumber = partsProcessLoadDtos.stream().collect(Collectors.groupingBy(PartsProcessLoadDto::getComponentDrawingNumber));
                        groupByComponentDrawingNumber.forEach((k, v) -> {
                            PartsProcessLoadVo partsProcessLoadVo = new PartsProcessLoadVo();
                            partsProcessLoadVo.setComponentDrawingNumber(k);
                            partsProcessLoadVo.setPartsProcessLoadSubVos(getPartsProcessLoadSubVos(v));
                            partsProcessLoadVos.add(partsProcessLoadVo);
                        });
                    }
                } else {
                    String bql = "SELECT PROCESSNAME processName,CURRENTDATE currentDate,sum(LOADTIME) loadTime,sum(LOADCAPACITY) loadCapacity FROM PartsProcessLoad.PartsProcessLoad where CURRENTDATE between @beginDate and @endDate group by PROCESSNAME,CURRENTDATE";
                    List<PartsProcessLoadDto> partsProcessLoadDtos = bqlQuery(bql, Arrays.asList(NameSpaceEnum.PartsProcessLoad), new BaseConvertToList<PartsProcessLoadDto>() {
                    }, Arrays.asList("beginDate", "endDate"), Arrays.asList(partsProcessLoadQo.getBeginDate(), partsProcessLoadQo.getEndDate()));

                    if (!partsProcessLoadDtos.isEmpty()) {
                        Map<String, List<PartsProcessLoadDto>> groupByProcessName = partsProcessLoadDtos.stream().collect(Collectors.groupingBy(PartsProcessLoadDto::getProcessName));
                        groupByProcessName.forEach((k, v) -> {
                            PartsProcessLoadVo partsProcessLoadVo = new PartsProcessLoadVo();
                            partsProcessLoadVo.setProcessName(k);
                            partsProcessLoadVo.setPartsProcessLoadSubVos(getPartsProcessLoadSubVos(v));
                            partsProcessLoadVos.add(partsProcessLoadVo);
                        });
                    }
                }

                return partsProcessLoadVos;
            }
        });
    }

    @Override
    public UpGradedOrderVo upGradedOrder101(UpGradedOrderDto upGradedOrderDto) {
        return beginBefSession(new CallBackReturn<UpGradedOrderVo>() {
            @Override
            public UpGradedOrderVo execute() {
                UpGradedOrderVo upGradedOrderVo = new UpGradedOrderVo();
                String bql = "select orderId, jobNumber, partsDrawingNumber, projectPlanDate, curVersion, originalVersion, sourceData from (select distinct g.id orderId,g.MOMJOBNUMBER jobNumber, g.MOMPARTSDRAWINGNUMBER partsDrawingNumber, g.MOMPROJECTPLAN projectPlanDate,g.UPGRADEDLOG curVersion,comp.SSBJBB originalVersion,comp.CREATEID sourceData from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL g left join GCJMSYMGCGL.GCJMSYMGCGL gc on g.MOMWORKSHOPLD = gc.id and gc.MOMFACTORYSHORTNAME = '101' left join DgFgmComponent.DgFgmComponent comp on g.SSBJID = comp.SSBJGUID and g.MOMPARTSDRAWINGNUMBER = comp.DRAWING left join DgFgmComponent.DgFgmComponent cnew on g.MOMPARTSDRAWINGNUMBER = cnew.DRAWING and cnew.SEQNO = '0' and cnew.ISDELETE = '0' AND g.upgradedLog is not null and g.upgradedLog < cnew.Ssbjbb where g.HASDELETED = '0' and g.MOMORDERSTATUS='3'  and comp.ISDELETE = '0' and cnew.id is not null and cnew.UDA3N = '工时已处理' ";
                String jobNumber = upGradedOrderDto.getJobNumber();
                String partsDrawingNumber = upGradedOrderDto.getPartsDrawingNumber();
                if (StringUtils.isNotBlank(jobNumber)) {
                    bql += "  and g.MOMJOBNUMBER = '" + jobNumber + "' ";
                }
                if (StringUtils.isNotBlank(partsDrawingNumber)) {
                    bql += "  and g.MOMPARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' ";
                }
                bql += " order by g.MOMPARTSDRAWINGNUMBER,g.MOMJOBNUMBER desc ) as tmp";

                Pagination pagination = upGradedOrderDto.getPagination();
                List<UpGradedOrder> upGradedOrders = bqlQueryByPagination(bql
                        , Arrays.asList(NameSpaceEnum.GCJMSYMGCGL, NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.DgFgmComponent, NameSpaceEnum.DgFgmProcessRoute, NameSpaceEnum.DgFgmProcessFlowCard)
                        , new BaseConvertToList<UpGradedOrder>() {
                        }
                        , pagination
                );
                if (!CollectionUtils.isEmpty(upGradedOrders)) {
                    for (UpGradedOrder upGradedOrder : upGradedOrders) {
                        upGradedOrder.setVersionDetailsList(getVersionDetailsByDrawing(upGradedOrder.getCurVersion(), upGradedOrder.getPartsDrawingNumber()));
                    }
                }
                upGradedOrderVo.setPagination(pagination);
                upGradedOrderVo.setUpGradedOrderList(upGradedOrders);
                return upGradedOrderVo;
            }
        });
    }

    @Override
    public UpGradedOrderVo upGradedOrder104(UpGradedOrderDto upGradedOrderDto) {
        return beginBefSession(new CallBackReturn<UpGradedOrderVo>() {
            @Override
            public UpGradedOrderVo execute() {
                UpGradedOrderVo upGradedOrderVo = new UpGradedOrderVo();
                String bql = "select orderId, jobNumber, partsDrawingNumber, projectPlanDate, curVersion, originalVersion, sourceData from (select distinct g.id orderId,g.MOMJOBNUMBER jobNumber, g.MOMPARTSDRAWINGNUMBER partsDrawingNumber, g.MOMPROJECTPLAN projectPlanDate,g.UPGRADEDLOG curVersion,comp.SSBJBB originalVersion,comp.CREATEID sourceData from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL g left join GCJMSYMGCGL.GCJMSYMGCGL gc on g.MOMWORKSHOPLD = gc.id left join DgFgmComponent.DgFgmComponent comp on g.SSBJID = comp.SSBJGUID and g.MOMPARTSDRAWINGNUMBER = comp.DRAWING left join DgFgmComponent.DgFgmComponent cnew on g.MOMPARTSDRAWINGNUMBER = cnew.DRAWING and cnew.SEQNO = '0' and cnew.ISDELETE = '0' AND g.upgradedLog is not null and g.upgradedLog < cnew.Ssbjbb where g.HASDELETED = '0' and g.MOMORDERSTATUS='3'  and comp.ISDELETE = '0' and cnew.id is not null ";
                String jobNumber = upGradedOrderDto.getJobNumber();
                String partsDrawingNumber = upGradedOrderDto.getPartsDrawingNumber();
                if (StringUtils.isNotBlank(jobNumber)) {
                    bql += "  and g.MOMJOBNUMBER = '" + jobNumber + "' ";
                }
                if (StringUtils.isNotBlank(partsDrawingNumber)) {
                    bql += "  and g.MOMPARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' ";
                }
                bql += " order by g.MOMPARTSDRAWINGNUMBER,g.MOMJOBNUMBER desc ) as tmp";

                Pagination pagination = upGradedOrderDto.getPagination();
                List<UpGradedOrder> upGradedOrders = bqlQueryByPagination(bql
                        , Arrays.asList(NameSpaceEnum.GCJMSYMGCGL, NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.DgFgmComponent, NameSpaceEnum.DgFgmProcessRoute, NameSpaceEnum.DgFgmProcessFlowCard)
                        , new BaseConvertToList<UpGradedOrder>() {
                        }
                        , pagination
                );
                if (!CollectionUtils.isEmpty(upGradedOrders)) {
                    for (UpGradedOrder upGradedOrder : upGradedOrders) {
                        upGradedOrder.setVersionDetailsList(getVersionDetailsByDrawing(upGradedOrder.getCurVersion(), upGradedOrder.getPartsDrawingNumber()));
                    }
                }
                upGradedOrderVo.setPagination(pagination);
                upGradedOrderVo.setUpGradedOrderList(upGradedOrders);
                return upGradedOrderVo;
            }
        });
    }

    @Override
    public List<DispatchOrderBe> upGradedDispatchOrder101(UpGradedDispatchOrderDto upGradedDispatchOrderDto) {
        return beginBefSession(new CallBackReturn<List<DispatchOrderBe>>() {
            @Override
            public List<DispatchOrderBe> execute() {
                String orderId = upGradedDispatchOrderDto.getOrderId();
                String componentId = upGradedDispatchOrderDto.getComponentId();
                String curVersion = upGradedDispatchOrderDto.getCurVersion();
                if (StringUtils.isAnyBlank(orderId, componentId, curVersion)) {
                    throw new RuntimeException("参数为空!");
                }
                checkExistById(orderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                checkExistById(componentId, NameSpaceEnum.DgFgmComponent);
                IEntityData componentEd = getById(componentId, NameSpaceEnum.DgFgmComponent);
                Object ssbjGuidO = componentEd.getValue("SsbjGuid");
                if (Objects.isNull(ssbjGuidO)) {
                    throw new RuntimeException("零件清单SsbjGuid为空!");
                }
                String ssbjguid = (String) ssbjGuidO;

                String dispatchOrderBesSql = "select comp.COMPCODE componentDrawingCode,do.PRODUCTIONSTATUS productionStatus,do.MATERIALID materialId,do.qty qty,do.BATCHCOMPONENTORDERID batchComponentOrderId,do.MomWorkshopld MomWorkshopld,do.BATCHNO batchNo,do.id,do.PROJECTNAME projectName,do.JOBNUMBER jobNumber,do.PARTSDRAWINGNUMBER partsDrawingNumber,do.PARTSDRAWINGNAME partsDrawingName,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.COMPONENTDRAWINGNAME componentDrawingName,rmx.MOMFILENUMBERS craftFileNumbers,rmx.id routingDetailId,do.PARTORDERPLANID partOrderPlanId,do.PROCESSNO processNo,do.PROCESSNAME processName,do.PROCESSSERIALNUMBER processSerialNumber,do.PROCESSCONTENT processContent,do.QUASIMANHOUR quasiManHour,do.BASETOTALMANHOUR baseTotalManHour from DGMOMPTDISPATCHORDER do left join DGMOMPTDGFGMPROCESSROUTEMX rmx on do.ROUTINGDETAILID = rmx.id left join DGMOMPTDgFgmComponent comp on do.COMPONENTGID = comp.ID where PARTORDERPLANID = '" + orderId + "' and ROUTINGDETAILID is not null ";
                List<DispatchOrderBe> dispatchOrderBes = sqlQuery(dispatchOrderBesSql, new BaseConvertToList<DispatchOrderBe>() {
                });
                if (CollectionUtils.isEmpty(dispatchOrderBes)) {
                    return null;
                }
                dispatchOrderBes.forEach(x -> {
                    x.setCurVersion(curVersion);
                    x.setStatus("0");
                });

                String upGradedVersionSql = "select distinct comp.QTY,bom.MOMLOTQUANTITY lotQuantity,comp.id componentGid,comp.SSBJBB upGradedVersion,comp.DRAWING componentDrawingNumber,comp.COMPCODE componentDrawingCode,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,rmx.MOMFILENUMBERS    craftFileNumbers,rmx.ID   routingDetailId,pfc.DJGS singleManHour,pfc.HJGS baseTotalManHour,rmx.MOMQUALITYPOINT       qcPointType,pfc.ZJGS quasiManHour from DGMOMPTDGFGMCOMPONENT comp JOIN DGMOMPTDGFGMPROCESSROUTE route ON comp.id = route.MOMCOMPONENTGID JOIN DGMOMPTDGFGMPROCESSROUTEMX rmx ON route.ID = rmx.PARENTID JOIN DGMOMPTDGFGMPROCESSFLOWCARD pfc ON rmx.MOMPROCEDURELD = pfc.id JOIN DGMOMPTDGFGMBOM bom ON bom.MOMCOMPONENTGID = comp.id where comp.SSBJGUID = '" + ssbjguid + "'";
                List<RouteDispatchOrder> routeDispatchOrders = sqlQuery(upGradedVersionSql, new BaseConvertToList<RouteDispatchOrder>() {
                });
                if (CollectionUtils.isEmpty(routeDispatchOrders)) {
                    throw new RuntimeException("查无工艺数据,id[" + componentId + "]");
                }
                List<DispatchOrderBe> dispatchOrderBeResult = new ArrayList<>();

                Map<String, List<RouteDispatchOrder>> routeComponentNameCodeProcessNoGroup = routeDispatchOrders.stream().filter(x -> StringUtils.isNotBlank(x.getComponentDrawingNumber()) && StringUtils.isNotBlank(x.getProcessNo()))
                        .collect(Collectors.groupingBy(d -> d.getComponentDrawingNumber() + "," + d.getComponentDrawingCode() + "," + d.getProcessNo() + "," + d.getProcessSerialNumber()));

                Map<String, List<DispatchOrderBe>> dispatchOrderComponentNameCodeGroup = dispatchOrderBes.stream().filter(x -> StringUtils.isNotBlank(x.getComponentDrawingNumber()) && StringUtils.isNotBlank(x.getComponentDrawingCode()) && StringUtils.isNotBlank(x.getProcessNo()))
                        .collect(Collectors.groupingBy(d -> d.getComponentDrawingNumber() + "," + d.getComponentDrawingCode()));


                for (DispatchOrderBe dispatchOrderBe : dispatchOrderBes) {
                    String processNo = dispatchOrderBe.getProcessNo();
                    String processSerialNumber = dispatchOrderBe.getProcessSerialNumber();
                    String componentDrawingCode = dispatchOrderBe.getComponentDrawingCode();
                    if (StringUtils.isBlank(processNo) || StringUtils.isBlank(componentDrawingCode)) {
                        continue;
                    }
                    BigDecimal btmh = dispatchOrderBe.getBaseTotalManHour() == null ? BigDecimal.ZERO : dispatchOrderBe.getBaseTotalManHour();
                    String componentDrawingNumber = dispatchOrderBe.getComponentDrawingNumber();
                    List<RouteDispatchOrder> routeDispatchOrdersGroup = routeComponentNameCodeProcessNoGroup.get(componentDrawingNumber + "," + componentDrawingCode + "," + processNo  + "," + processSerialNumber);
                    if (!CollectionUtils.isEmpty(routeDispatchOrdersGroup)) {
                        RouteDispatchOrder routeDispatchOrder = routeDispatchOrdersGroup.get(0);
                        setRouteValue(routeDispatchOrder, dispatchOrderBe);
                        BigDecimal baseTotalManHour = routeDispatchOrder.getBaseTotalManHour() == null ? BigDecimal.ZERO : routeDispatchOrder.getBaseTotalManHour();
                        if (!btmh.equals(baseTotalManHour) && btmh.compareTo(baseTotalManHour) != 0) {
                            dispatchOrderBe.setStatus("1");
                        }
                    }
                }
                dispatchOrderBeResult.addAll(dispatchOrderBes);

                for (RouteDispatchOrder routeDispatchOrder : routeDispatchOrders) {
                    String processNo = routeDispatchOrder.getProcessNo();
                    String processSerialNumber = routeDispatchOrder.getProcessSerialNumber();
                    Integer qty = routeDispatchOrder.getQty();
                    Integer lotQuantity = routeDispatchOrder.getLotQuantity();
                    String componentDrawingNumber = routeDispatchOrder.getComponentDrawingNumber();
                    String componentDrawingCode = routeDispatchOrder.getComponentDrawingCode();
                    if (StringUtils.isBlank(processNo) || StringUtils.isBlank(componentDrawingNumber) || StringUtils.isBlank(componentDrawingCode)) {
                        continue;
                    }
                    List<DispatchOrderBe> dispatchOrderBesCodeName = dispatchOrderComponentNameCodeGroup.get(componentDrawingNumber + "," + componentDrawingCode);
                    if (!CollectionUtils.isEmpty(dispatchOrderBesCodeName)) {
                        if (dispatchOrderBesCodeName.stream().allMatch(x -> !processNo.equals(x.getProcessNo()) && !processSerialNumber.equals(x.getProcessSerialNumber()))) {
                            DispatchOrderBe dispatchOrderBe = dispatchOrderBesCodeName.get(0);

                            if (Objects.nonNull(lotQuantity) && lotQuantity > 0 && qty > lotQuantity) {
                                for (Integer i = 0; i < qty; i++) {
                                    DispatchOrderBe newDispatchOrderBe = new DispatchOrderBe();
                                    BeanUtils.copyProperties(routeDispatchOrder, newDispatchOrderBe, "baseTotalManHour", "quasiManHour", "singleManHour");
                                    BeanUtils.copyProperties(dispatchOrderBe, newDispatchOrderBe, "componentGid", "baseTotalManHour", "quasiManHour", "singleManHour", "processSerialNumber", "craftFileNumbers", "componentDrawingNumber", "upGradedVersion", "processName", "processNo", "processContent", "routingDetailId", "qcPointType");
                                    setRouteValue(routeDispatchOrder, newDispatchOrderBe);
                                    newDispatchOrderBe.setId("");
                                    newDispatchOrderBe.setStatus("2");
                                    newDispatchOrderBe.setQty(1);
                                    newDispatchOrderBe.setBatchNo((i + 1) + "#");
                                    newDispatchOrderBe.setBatchComponentOrderId(queryBatchComponentOrderId(newDispatchOrderBe.getBatchComponentOrderId(), newDispatchOrderBe.getBatchNo()));
                                    newDispatchOrderBe.setProductionStatus("0");
                                    dispatchOrderBeResult.add(newDispatchOrderBe);
                                }
                            } else {
                                DispatchOrderBe newDispatchOrderBe = new DispatchOrderBe();
                                BeanUtils.copyProperties(routeDispatchOrder, newDispatchOrderBe);
                                BeanUtils.copyProperties(dispatchOrderBe, newDispatchOrderBe, "componentGid", "baseTotalManHour", "quasiManHour", "singleManHour", "processSerialNumber", "craftFileNumbers", "componentDrawingNumber", "upGradedVersion", "processName", "processNo", "processContent", "routingDetailId", "qcPointType");
                                setRouteValue(routeDispatchOrder, newDispatchOrderBe);
                                newDispatchOrderBe.setProductionStatus("0");
                                newDispatchOrderBe.setId("");
                                newDispatchOrderBe.setStatus("2");
                                dispatchOrderBeResult.add(newDispatchOrderBe);
                            }
                        }
                    }
                }
                dispatchOrderBeResult = dispatchOrderBeResult.stream().filter(x -> StringUtils.isBlank(x.getProductionStatus()) || "0".equals(x.getProductionStatus())).collect(Collectors.toList());
                dispatchOrderBeResult.sort(Comparator.comparing(DispatchOrderBe::getStatus).reversed());
                return dispatchOrderBeResult;
            }
        });
    }


    @Override
    public List<DispatchOrderBe> upGradedDispatchOrder104(UpGradedDispatchOrderDto upGradedDispatchOrderDto) {
        return beginBefSession(new CallBackReturn<List<DispatchOrderBe>>() {
            @Override
            public List<DispatchOrderBe> execute() {
                String fileNumbers = upGradedDispatchOrderDto.getFileNumbers();
                String batchComponentOrderId = upGradedDispatchOrderDto.getBatchComponentOrderId();
                String orderId = upGradedDispatchOrderDto.getOrderId();
                String componentId = upGradedDispatchOrderDto.getComponentId();
                String curVersion = upGradedDispatchOrderDto.getCurVersion();
                if (StringUtils.isAnyBlank(orderId, componentId, curVersion)) {
                    throw new RuntimeException("参数为空!");
                }
                checkExistById(orderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                checkExistById(componentId, NameSpaceEnum.DgFgmComponent);
                IEntityData componentEd = getById(componentId, NameSpaceEnum.DgFgmComponent);
                Object ssbjGuidO = componentEd.getValue("SsbjGuid");
                if (Objects.isNull(ssbjGuidO)) {
                    throw new RuntimeException("零件清单SsbjGuid为空!");
                }
                String ssbjguid = (String) ssbjGuidO;

                String dispatchOrderBesSql = "select do.SINGLEMANHOUR singleManHour,do.qcPointType qcPointType,do.MOMGZ momGz, do.MOMGZTH momGzth, do.MOMSB momSb, do.MOMZCWJANDHC momZcwjandhc,comp.COMPCODE componentDrawingCode,do.PRODUCTIONSTATUS productionStatus,do.MATERIALID materialId,do.qty qty,do.BATCHCOMPONENTORDERID batchComponentOrderId,do.MomWorkshopld MomWorkshopld,do.BATCHNO batchNo,do.id,do.PROJECTNAME projectName,do.JOBNUMBER jobNumber,do.PARTSDRAWINGNUMBER partsDrawingNumber,do.PARTSDRAWINGNAME partsDrawingName,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.COMPONENTDRAWINGNAME componentDrawingName,rmx.MOMFILENUMBERS craftFileNumbers,rmx.id routingDetailId,do.PARTORDERPLANID partOrderPlanId,do.PROCESSNO processNo,do.PROCESSNAME processName,do.PROCESSSERIALNUMBER processSerialNumber,do.PROCESSCONTENT processContent,do.QUASIMANHOUR quasiManHour,do.BASETOTALMANHOUR baseTotalManHour from DGMOMPTDISPATCHORDER do left join DGMOMPTDGFGMPROCESSROUTEMX rmx on do.ROUTINGDETAILID = rmx.id left join DGMOMPTDgFgmComponent comp on do.COMPONENTGID = comp.ID where PARTORDERPLANID = '" + orderId + "' and ROUTINGDETAILID is not null ";

                if (StringUtils.isNotEmpty(batchComponentOrderId)) {
                    dispatchOrderBesSql += " and do.BATCHCOMPONENTORDERID = '" + batchComponentOrderId + "' ";
                }

                List<DispatchOrderBe> dispatchOrderBes = sqlQuery(dispatchOrderBesSql, new BaseConvertToList<DispatchOrderBe>() {
                });
                if (CollectionUtils.isEmpty(dispatchOrderBes)) {
                    return null;
                }
                dispatchOrderBes.forEach(x -> {
                    x.setCurVersion(curVersion);
                    x.setStatus("0");
                });

                String upGradedVersionSql = "select distinct rmx.MOMGZ momGz,rmx.MOMGZTH momGzth,rmx.MOMSB momSb,rmx.MOMZCWJANDHC momZcwjandhc,comp.QTY,bom.MOMLOTQUANTITY lotQuantity,comp.id componentGid,comp.SSBJBB upGradedVersion,comp.DRAWING componentDrawingNumber,comp.COMPCODE componentDrawingCode,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,rmx.MOMFILENUMBERS    craftFileNumbers,rmx.ID   routingDetailId,pfc.DJGS singleManHour,pfc.HJGS baseTotalManHour,rmx.MOMQUALITYPOINT       qcPointType,pfc.ZJGS quasiManHour from DGMOMPTDGFGMCOMPONENT comp JOIN DGMOMPTDGFGMPROCESSROUTE route ON comp.id = route.MOMCOMPONENTGID JOIN DGMOMPTDGFGMPROCESSROUTEMX rmx ON route.ID = rmx.PARENTID JOIN DGMOMPTDGFGMPROCESSFLOWCARD pfc ON rmx.MOMPROCEDURELD = pfc.id JOIN DGMOMPTDGFGMBOM bom ON bom.MOMCOMPONENTGID = comp.id where comp.SSBJGUID = '" + ssbjguid + "'";

                if (StringUtils.isNotEmpty(fileNumbers)) {
                    upGradedVersionSql += " and route.MOMFILENUMBERS = '" + fileNumbers + "' ";
                }

                List<RouteDispatchOrder> routeDispatchOrders = sqlQuery(upGradedVersionSql, new BaseConvertToList<RouteDispatchOrder>() {
                });
                if (CollectionUtils.isEmpty(routeDispatchOrders)) {
                    throw new RuntimeException("查无工艺数据,id[" + componentId + "]");
                }
                List<DispatchOrderBe> dispatchOrderBeResult = new ArrayList<>();

                Map<String, List<RouteDispatchOrder>> routeComponentNameCodeProcessNoGroup = routeDispatchOrders.stream().filter(x -> StringUtils.isNotBlank(x.getComponentDrawingNumber()) && StringUtils.isNotBlank(x.getProcessNo()))
                        .collect(Collectors.groupingBy(d -> d.getComponentDrawingNumber() + "," + d.getComponentDrawingCode() + "," + d.getProcessNo()));

                Map<String, List<DispatchOrderBe>> dispatchOrderComponentNameCodeGroup = dispatchOrderBes.stream().filter(x -> StringUtils.isNotBlank(x.getComponentDrawingNumber()) && StringUtils.isNotBlank(x.getComponentDrawingCode()) && StringUtils.isNotBlank(x.getProcessNo()))
                        .collect(Collectors.groupingBy(d -> d.getComponentDrawingNumber() + "," + d.getComponentDrawingCode()));


                for (DispatchOrderBe dispatchOrderBe : dispatchOrderBes) {
                    String processNo = dispatchOrderBe.getProcessNo();
                    String componentDrawingCode = dispatchOrderBe.getComponentDrawingCode();
                    if (StringUtils.isBlank(processNo) || StringUtils.isBlank(componentDrawingCode)) {
                        continue;
                    }
                    String componentDrawingNumber = dispatchOrderBe.getComponentDrawingNumber();
                    List<RouteDispatchOrder> routeDispatchOrdersGroup = routeComponentNameCodeProcessNoGroup.get(componentDrawingNumber + "," + componentDrawingCode + "," + processNo);
                    if (!CollectionUtils.isEmpty(routeDispatchOrdersGroup)) {
                        RouteDispatchOrder routeDispatchOrder = routeDispatchOrdersGroup.get(0);
                        setRouteValue104(routeDispatchOrder, dispatchOrderBe);
                        String momGz = StringUtils.isNotEmpty(dispatchOrderBe.getMomGz()) ? dispatchOrderBe.getMomGz() : "";
                        String momGzth = StringUtils.isNotEmpty(dispatchOrderBe.getMomGzth()) ? dispatchOrderBe.getMomGzth() : "";
                        String momZcwjandhc = StringUtils.isNotEmpty(dispatchOrderBe.getMomZcwjandhc()) ? dispatchOrderBe.getMomZcwjandhc() : "";
                        String momSb = StringUtils.isNotEmpty(dispatchOrderBe.getMomSb()) ? dispatchOrderBe.getMomSb() : "";
                        BigDecimal singleManHour = dispatchOrderBe.getSingleManHour() == null || BigDecimal.ZERO.equals(dispatchOrderBe.getSingleManHour()) ? BigDecimal.ZERO : dispatchOrderBe.getSingleManHour();
                        BigDecimal baseTotalManHour = dispatchOrderBe.getBaseTotalManHour() == null || BigDecimal.ZERO.equals(dispatchOrderBe.getBaseTotalManHour()) ? BigDecimal.ZERO : dispatchOrderBe.getBaseTotalManHour();
                        BigDecimal quasiManHour = dispatchOrderBe.getQuasiManHour() == null || BigDecimal.ZERO.equals(dispatchOrderBe.getQuasiManHour()) ? BigDecimal.ZERO : dispatchOrderBe.getQuasiManHour();
                        String qcPointType = StringUtils.isNotEmpty(dispatchOrderBe.getQcPointType()) && !"9".equals(dispatchOrderBe.getQcPointType()) ? dispatchOrderBe.getQcPointType() : "9";
                        boolean statusB = momGz.equals(StringUtils.isNotEmpty(dispatchOrderBe.getUpGradedMomGz()) ? dispatchOrderBe.getUpGradedMomGz() : "")
                                && momGzth.equals(StringUtils.isNotEmpty(dispatchOrderBe.getUpGradedMomGzth()) ? dispatchOrderBe.getUpGradedMomGzth() : "")
                                && momZcwjandhc.equals(StringUtils.isNotEmpty(dispatchOrderBe.getUpGradedMomZcwjandhc()) ? dispatchOrderBe.getUpGradedMomZcwjandhc() : "")
                                && momSb.equals(StringUtils.isNotEmpty(dispatchOrderBe.getMomSb()) ? dispatchOrderBe.getMomSb() : "")
                                && singleManHour.compareTo(dispatchOrderBe.getUpGradedSingleManHour() == null || BigDecimal.ZERO.equals(dispatchOrderBe.getUpGradedSingleManHour()) ? BigDecimal.ZERO : dispatchOrderBe.getUpGradedSingleManHour()) == 0
                                && baseTotalManHour.compareTo(dispatchOrderBe.getUpGradedBaseTotalManHour() == null || BigDecimal.ZERO.equals(dispatchOrderBe.getUpGradedBaseTotalManHour()) ? BigDecimal.ZERO : dispatchOrderBe.getUpGradedBaseTotalManHour()) == 0
                                && quasiManHour.compareTo(dispatchOrderBe.getUpGradedQuasiManHour() == null || BigDecimal.ZERO.equals(dispatchOrderBe.getUpGradedQuasiManHour()) ? BigDecimal.ZERO : dispatchOrderBe.getUpGradedQuasiManHour()) == 0
                                && qcPointType.equals(dispatchOrderBe.getUpGradedQcPointType());
                        dispatchOrderBe.setStatus(
                                statusB ? "0" : "1"
                        );

                    }
                }
                dispatchOrderBeResult.addAll(dispatchOrderBes);

                for (RouteDispatchOrder routeDispatchOrder : routeDispatchOrders) {
                    String processNo = routeDispatchOrder.getProcessNo();
                    Integer qty = routeDispatchOrder.getQty();
                    Integer lotQuantity = routeDispatchOrder.getLotQuantity();
                    String componentDrawingNumber = routeDispatchOrder.getComponentDrawingNumber();
                    String componentDrawingCode = routeDispatchOrder.getComponentDrawingCode();
                    if (StringUtils.isBlank(processNo) || StringUtils.isBlank(componentDrawingNumber) || StringUtils.isBlank(componentDrawingCode)) {
                        continue;
                    }
                    List<DispatchOrderBe> dispatchOrderBesCodeName = dispatchOrderComponentNameCodeGroup.get(componentDrawingNumber + "," + componentDrawingCode);
                    if (!CollectionUtils.isEmpty(dispatchOrderBesCodeName)) {
                        if (dispatchOrderBesCodeName.stream().allMatch(x -> !processNo.equals(x.getProcessNo()))) {
                            DispatchOrderBe dispatchOrderBe = dispatchOrderBesCodeName.get(0);

                            if (Objects.nonNull(lotQuantity) && lotQuantity > 0 && qty > lotQuantity) {
                                for (Integer i = 0; i < qty; i++) {
                                    DispatchOrderBe newDispatchOrderBe = new DispatchOrderBe();
                                    BeanUtils.copyProperties(routeDispatchOrder, newDispatchOrderBe, "qcPointType", "momGz", "momGzth", "momSb", "momZcwjandhc", "baseTotalManHour", "quasiManHour", "singleManHour");
                                    BeanUtils.copyProperties(dispatchOrderBe, newDispatchOrderBe, "componentGid", "baseTotalManHour", "quasiManHour", "singleManHour", "processSerialNumber", "craftFileNumbers", "componentDrawingNumber", "upGradedVersion", "processName", "processNo", "processContent", "routingDetailId", "qcPointType", "momGz", "momGzth", "momSb", "momZcwjandhc");
                                    setRouteValue104(routeDispatchOrder, newDispatchOrderBe);
                                    newDispatchOrderBe.setId("");
                                    newDispatchOrderBe.setStatus("2");
                                    newDispatchOrderBe.setQty(1);
                                    newDispatchOrderBe.setBatchNo((i + 1) + "#");
                                    newDispatchOrderBe.setBatchComponentOrderId(queryBatchComponentOrderId(newDispatchOrderBe.getBatchComponentOrderId(), newDispatchOrderBe.getBatchNo()));
                                    dispatchOrderBeResult.add(newDispatchOrderBe);
                                }
                            } else {
                                DispatchOrderBe newDispatchOrderBe = new DispatchOrderBe();
                                BeanUtils.copyProperties(routeDispatchOrder, newDispatchOrderBe, "qcPointType", "momGz", "momGzth", "momSb", "momZcwjandhc", "baseTotalManHour", "quasiManHour", "singleManHour");
                                BeanUtils.copyProperties(dispatchOrderBe, newDispatchOrderBe, "componentGid", "baseTotalManHour", "quasiManHour", "singleManHour", "processSerialNumber", "craftFileNumbers", "componentDrawingNumber", "upGradedVersion", "processName", "processNo", "processContent", "routingDetailId", "qcPointType", "momGz", "momGzth", "momSb", "momZcwjandhc");
                                setRouteValue104(routeDispatchOrder, newDispatchOrderBe);
                                newDispatchOrderBe.setId("");
                                newDispatchOrderBe.setStatus("2");
                                dispatchOrderBeResult.add(newDispatchOrderBe);
                            }
                        }
                    }
                }
//                dispatchOrderBeResult = dispatchOrderBeResult.stream().filter(x -> StringUtils.isBlank(x.getProductionStatus()) || "0".equals(x.getProductionStatus())).collect(Collectors.toList());
                dispatchOrderBeResult.sort(Comparator.comparing(DispatchOrderBe::getStatus).reversed().thenComparing(x -> Integer.parseInt(StringUtils.isBlank(x.getUpGradedProcessSerialNumber()) ? "9999" : x.getUpGradedProcessSerialNumber())));
                return dispatchOrderBeResult;

            }
        });
    }

    public String queryBatchComponentOrderId(String batchComponentOrderId, String batchNo) {
        ComponentBatchOrder componentBatchOrder = getById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder, new BaseConverter<ComponentBatchOrder>() {
        });
        ComponentBatchOrder cboByBatchNo = getOneByEntityFilter(NameSpaceEnum.componentBatchOrder, getEntityFilter(Arrays.asList("componentOrderId", "hasDeleted", "batchNo"), Arrays.asList(componentBatchOrder.getComponentOrderId(), "0", batchNo)), new BaseConverter<ComponentBatchOrder>() {
        });
        if (Objects.isNull(cboByBatchNo)) {
            throw new RuntimeException("通过零件订单id[" + componentBatchOrder.getComponentOrderId() + "],批次号[" + batchNo + "],查无分批订单.");
        }
        return cboByBatchNo.getId();
    }

    @Override
    public void submitUpGradedDispatchOrder101(List<DispatchOrderBe> dispatchOrderBes) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<DispatchOrderBe> datas = dispatchOrderBes.stream().filter(x -> "1".equals(x.getStatus()) || "2".equals(x.getStatus())).collect(Collectors.toList());
                if (CollectionUtils.isEmpty(datas)) {
                    return;
                }
                datas.forEach(x -> {
                    x.setQuasiManHour(x.getUpGradedQuasiManHour());
                    x.setBaseTotalManHour(x.getUpGradedBaseTotalManHour());
                    String upGradedLog101 = x.getUpGradedLog101();
                    x.setUpGradedLog101(StringUtils.isNotEmpty(upGradedLog101) ? x.getUpGradedVersion() : upGradedLog101 + "-" + x.getUpGradedVersion());
                });
                batchSave(datas, NameSpaceEnum.dispatchOrder);
                DispatchOrderBe dispatchOrderBe = datas.get(0);

                String partOrderPlanId = dispatchOrderBe.getPartOrderPlanId();
                String upGradedVersion = dispatchOrderBe.getUpGradedVersion();
                String curVersion = dispatchOrderBe.getCurVersion();
                saveUpGradedVersionLog(partOrderPlanId, upGradedVersion, curVersion);

                PartsOrder partsOrder = getById(partOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                });
                partsOrder.setUpGradedLog(upGradedVersion);
                save(partsOrder, NameSpaceEnum.DGMOMGLCLFSCGL);
            }
        });
    }

    @Override
    public void submitUpGradedDispatchOrder104(List<DispatchOrderBe> dispatchOrderBes) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<DispatchOrderBe> datas = dispatchOrderBes.stream().filter(x -> "1".equals(x.getStatus()) || "2".equals(x.getStatus())).collect(Collectors.toList());
                if (CollectionUtils.isEmpty(datas)) {
                    return;
                }
                datas.forEach(x -> {
                    x.setQuasiManHour(x.getUpGradedQuasiManHour());
                    x.setBaseTotalManHour(x.getUpGradedBaseTotalManHour());
                    x.setQcPointType(x.getUpGradedQcPointType());
                    x.setMomGz(x.getUpGradedMomGz());
                    x.setMomGzth(x.getUpGradedMomGzth());
                    x.setMomZcwjandhc(x.getUpGradedMomZcwjandhc());
                    x.setMomSb(x.getMomSb());
                    x.setSingleManHour(x.getUpGradedSingleManHour());

                    String upGradedLog101 = x.getUpGradedLog101();
                    x.setUpGradedLog101(StringUtils.isNotEmpty(upGradedLog101) ? x.getUpGradedVersion() : upGradedLog101 + "-" + x.getUpGradedVersion());
                });
                batchSave(datas, NameSpaceEnum.dispatchOrder);
                DispatchOrderBe dispatchOrderBe = datas.get(0);

                String partOrderPlanId = dispatchOrderBe.getPartOrderPlanId();
                String upGradedVersion = dispatchOrderBe.getUpGradedVersion();
                String curVersion = dispatchOrderBe.getCurVersion();
                saveUpGradedVersionLog(partOrderPlanId, upGradedVersion, curVersion);

                PartsOrder partsOrder = getById(partOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
                });
                partsOrder.setUpGradedLog(upGradedVersion);
                save(partsOrder, NameSpaceEnum.DGMOMGLCLFSCGL);
            }
        });
    }

    public void saveUpGradedVersionLog(String partOrderPlanId, String upGradedVersion, String curVersion) {
        UpGradedVersionLog upGradedVersionLog = new UpGradedVersionLog();
        upGradedVersionLog.setPartsOrderId(partOrderPlanId);
        upGradedVersionLog.setUpGradedVersion(upGradedVersion);
        upGradedVersionLog.setSourceVersion(curVersion);
        save(upGradedVersionLog, NameSpaceEnum.UpGradedVersionLog);
    }

    private void setRouteValue(RouteDispatchOrder routeDispatchOrder, DispatchOrderBe x) {
        x.setQcPointType(routeDispatchOrder.getQcPointType());
//        x.setRoutingDetailId(routeDispatchOrder.getRoutingDetailId());
//        x.setComponentGid(routeDispatchOrder.getComponentGid());
        x.setSingleManHour(routeDispatchOrder.getSingleManHour());
        x.setUpGradedCraftFileNumbers(routeDispatchOrder.getCraftFileNumbers());
        x.setUpGradedVersion(routeDispatchOrder.getUpGradedVersion());
        x.setUpGradedQuasiManHour(routeDispatchOrder.getQuasiManHour());
        x.setUpGradedBaseTotalManHour(routeDispatchOrder.getBaseTotalManHour());
    }

    private void setRouteValue104(RouteDispatchOrder routeDispatchOrder, DispatchOrderBe x) {
        x.setUpGradedQcPointType(routeDispatchOrder.getQcPointType());
        x.setUpGradedMomGz(routeDispatchOrder.getMomGz());
        x.setUpGradedMomGzth(routeDispatchOrder.getMomGzth());
        x.setUpGradedMomSb(routeDispatchOrder.getMomSb());
        x.setUpGradedMomZcwjandhc(routeDispatchOrder.getMomZcwjandhc());
        x.setUpGradedProcessSerialNumber(routeDispatchOrder.getProcessSerialNumber());

        x.setUpGradedCraftFileNumbers(routeDispatchOrder.getCraftFileNumbers());
        x.setUpGradedVersion(routeDispatchOrder.getUpGradedVersion());
        x.setUpGradedQuasiManHour(routeDispatchOrder.getQuasiManHour());
        x.setUpGradedBaseTotalManHour(routeDispatchOrder.getBaseTotalManHour());
        x.setUpGradedSingleManHour(routeDispatchOrder.getSingleManHour());
    }

    public List<VersionDetails> getVersionDetailsByDrawing(String curVersion, String partsDrawingNumber) {
        String sql = "select distinct comp.id componentId,comp.SSBJBB version,comp.SSBJGUID ssbjguid from DGMOMPTDGFGMCOMPONENT comp  where  comp.DRAWING = '" + partsDrawingNumber + "' and comp.SEQNO = '0' and comp.ISDELETE = '0' and comp.SSBJBB > '" + curVersion + "' order by comp.SSBJBB desc";
        return sqlQuery(sql, new BaseConvertToList<VersionDetails>() {
        });
    }

    @Override
    public void partsProcessLoadBalance() {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                // bql返回 别名可以不区分大小写  ； getManyByEntityFilter不传参数,lcp.query是否报错
                String bql = "select id,bendradius1,bendradius2,bendsnum1,bendsnum2,componentdrawingnumber,currentdate,externaldiameter,loadcapacity,loadtime,material,partsplanorderid,pipecoilsnum,processname,wallthickness,workshopid from PartsProcessLoad.PartsProcessLoad where loadtime > 0 and CURRENTDATE >= @today";
                Date today = Date.from(LocalDate.now().minusDays(15).atStartOfDay(ZoneId.systemDefault()).toInstant());
                List<PartsProcessLoad> afterTodayPartsProcessLoad = bqlQuery(bql, Arrays.asList(NameSpaceEnum.PartsProcessLoad), new BaseConvertToList<PartsProcessLoad>() {
                }, Arrays.asList("today"), Arrays.asList(today));
                if (afterTodayPartsProcessLoad.isEmpty()) {
                    logger.error("查无" + DateFormatUtils.format(today, "yyyy-MM-dd") + "及之后的部件工序负荷.");
                    return;
                }
                Map<String, List<PartsProcessLoad>> processNameGroup = afterTodayPartsProcessLoad.stream().collect(Collectors.groupingBy(PartsProcessLoad::getProcessName));
                List<PartsProcessLoadConfig> allPartsProcessLoadConfig = getManyByEntityFilter(NameSpaceEnum.DGMOMGLHQYGXKYSJ, new EntityFilter(), new BaseConverter<PartsProcessLoadConfig>() {
                });
                Map<String, BigDecimal> processName2LoadTime = getProcessName2LoadTime(allPartsProcessLoadConfig);
                List<PartsProcessLoad> balancePartsProcessLoad = new ArrayList<>();
                for (String processName : processNameGroup.keySet()) {
                    List<PartsProcessLoad> partsProcessLoads = processNameGroup.get(processName);
                    BigDecimal baseNum = processName2LoadTime.get(processName);
                    if (Objects.isNull(baseNum)) {
                        logger.error("工序可用时间维护:工序{" + processName + "}为空.");
                        continue;
                    }
                    baseNum = baseNum.multiply(new BigDecimal("3600"));
                    Map<Date, List<PartsProcessLoad>> currentDateGroup = partsProcessLoads.stream().collect(Collectors.groupingBy(PartsProcessLoad::getCurrentDate, TreeMap::new, Collectors.collectingAndThen(
                            Collectors.toList(), list -> list.stream().sorted(Comparator.comparing(PartsProcessLoad::getLoadTime)).collect(Collectors.toList())
                    )));
                    if (currentDateGroup.size() <= 1) {
                        continue;
                    }
                    logger.error("工序可用时间维护:工序{" + processName + "},时间{" + baseNum + "}秒.");

                    int balanceTo100PercentNumber = 0;
                    Date preDate = null;
                    for (Date curDate : currentDateGroup.keySet()) {
                        List<PartsProcessLoad> datePartsProcessLoad = currentDateGroup.get(curDate);
                        if (balanceTo100PercentNumber > 0 && Objects.nonNull(curDate)) {
                            //上平衡
                            for (int i = 0; i < datePartsProcessLoad.size(); i++) {
                                int tmp = balanceTo100PercentNumber;
                                PartsProcessLoad partsProcessLoad = datePartsProcessLoad.get(i);
                                Integer loadTime = partsProcessLoad.getLoadTime();
                                loadTime = Objects.isNull(loadTime) ? 0 : loadTime;
                                balanceTo100PercentNumber = balanceTo100PercentNumber - loadTime;
                                if (balanceTo100PercentNumber >= 0) {
                                    partsProcessLoad.setCurrentDate(preDate);
                                    partsProcessLoad.setBalanceInsert("1");
                                    balancePartsProcessLoad.add(partsProcessLoad);
                                } else {
                                    PartsProcessLoad newPartsProcessLoad = newBalancePartProcessLoad(partsProcessLoad, tmp);
                                    newPartsProcessLoad.setCurrentDate(preDate);
                                    balancePartsProcessLoad.add(newPartsProcessLoad);
                                    partsProcessLoad.setLoadTime(loadTime - tmp);
                                    datePartsProcessLoad = datePartsProcessLoad.subList(i, datePartsProcessLoad.size());
                                    break;
                                }
                            }
                            if (balanceTo100PercentNumber > 0) {
                                continue;
                            }
                        }

                        int datePartsProcessLoadLoadTimeTotal = datePartsProcessLoad.stream().mapToInt(PartsProcessLoad::getLoadTime).sum();
                        logger.error(DateFormatUtils.format(curDate, "yyyy-MM-dd") + "工序总负荷{" + datePartsProcessLoadLoadTimeTotal + "}.");
                        balanceTo100PercentNumber = baseNum.intValue() - datePartsProcessLoadLoadTimeTotal;
                        if (balanceTo100PercentNumber <= 0) {
                            //不用向下平衡
                            continue;
                        }
                        preDate = curDate;
                    }
                }
                logger.error("balance:" + balancePartsProcessLoad.size());
                if (!balancePartsProcessLoad.isEmpty()) {
                    batchSave(balancePartsProcessLoad, NameSpaceEnum.PartsProcessLoad);
                }
            }
        });
    }

    private PartsProcessLoad newBalancePartProcessLoad(PartsProcessLoad source, int loadTime) {
        PartsProcessLoad balanceInsert = new PartsProcessLoad();
        BeanUtils.copyProperties(source, balanceInsert);
        balanceInsert.setId(null);
        balanceInsert.setLoadTime(loadTime);
        balanceInsert.setBalanceInsert("2");
        return balanceInsert;

    }

    private Map<String, BigDecimal> getProcessName2LoadTime(List<PartsProcessLoadConfig> allPartsProcessLoadConfig) {
        Map<String, BigDecimal> processName2LoadTime = new HashMap<>();
        Map<String, List<PartsProcessLoadConfig>> processNameConfigGroup = allPartsProcessLoadConfig.stream().collect(Collectors.groupingBy(PartsProcessLoadConfig::getLocalProcessName));
        processNameConfigGroup.forEach((k, v) -> {
            PartsProcessLoadConfig partsProcessLoadConfig = v.get(0);
            processName2LoadTime.put(k, partsProcessLoadConfig.getLoadTime());
        });
        return processName2LoadTime;
    }

    private List<PartsProcessLoadSubVo> getPartsProcessLoadSubVos(List<PartsProcessLoadDto> v) {
        List<PartsProcessLoadSubVo> vos = new ArrayList<>();
        v.forEach(x -> {
            PartsProcessLoadSubVo partsProcessLoadSubVo = new PartsProcessLoadSubVo();
            partsProcessLoadSubVo.setLoadTime(x.getLoadTime());
            partsProcessLoadSubVo.setLoadCapacity(x.getLoadCapacity());
            partsProcessLoadSubVo.setCurrentDate(x.getCurrentDate());
            vos.add(partsProcessLoadSubVo);
        });
        return vos.stream().sorted(Comparator.comparing(PartsProcessLoadSubVo::getCurrentDate)).collect(Collectors.toList());
    }

    @Override
    public void save(AssemblyPlanOrderDto assemblyPlanOrderDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                NameSpaceEnum COMPONENT_ORDER = NameSpaceEnum.componentOrder;
                LineAndDateParam productionLineAndDateRange = assemblyPlanOrderDto.getProductionLineAndDateRange();
                List<AssemblyPlanOrder> assemblyPlanOrders = assemblyPlanOrderDto.getAssemblyPlanOrders();
                checkParam(productionLineAndDateRange, assemblyPlanOrders);
                Map<String, Set<String>> batchNo2DispatchOrderIds = new HashMap<>();
                List<BallDiameterQc> ballDiameterQcs = new ArrayList<>();
                String partOrderPlanId = "";
                List<AssemblyProcessToJk> assemblyProcessToJks = new ArrayList<>();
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
                        throw new RuntimeException("未查询出工序名称为热处理(S511011300,S511011301,S511011200)、水压(S821101300,S822011300)的派工单,请检查该派工单是否生成;componentOrderId:" + componentOrderId);
                    }
                    updateComponentOrder(co, dailyDischargeNum, dateInterValDay);
                    partOrderPlanId = co.getPartOrderPlanId();

                    List<BdQcDetail> bdQcDetails = new ArrayList<>();

                    for (int i = 0; i < dateInterValDay; i++) {
                        LocalDate ld = localBeginDate.plusDays(i);
                        String assemblyPlanId = saveAssemblyPlan(productionLineAndDateRange, componentOrderId, dailyDischargeNum, ld, co, i);
                        handleAssemblyRelated(assemblyProcessToJks, bdQcDetails, batchNo2DispatchOrderIds, assemblyPlanId, partOrderPlanId, componentOrderId, processSerialNumber, dailyDischargeNum, productionLineAndDateRange);
                    }
                    //线别-0: 自动线,1: 手工线
                    String handMadeAutomaticLine = getHandMadeAutomaticLine(co);
                    //产能校验
                    List<PartsProcessLoad> partsProcessLoads = buildPartsProcessLoad(localBeginDate, co, handMadeAutomaticLine, dateInterValDay, dailyDischargeNum);
                    if (!partsProcessLoads.isEmpty()) {
                        logger.error(partsProcessLoads.toString());
                        batchSave(partsProcessLoads, NameSpaceEnum.PartsProcessLoad);
                    }

                    BallDiameterQc ballDiameterQc = buildBallDiameterQc(co);
                    ballDiameterQc.setBdQcDetails(bdQcDetails);
                    ballDiameterQc.setTotal(bdQcDetails.size());
                    ballDiameterQcs.add(ballDiameterQc);
                }
                if (StringUtils.isNotBlank(partOrderPlanId)) {
                    updateAssemblyPlanStatus(partOrderPlanId);
                }
                if (!batchNo2DispatchOrderIds.isEmpty()) {
                    for (String batchNo2 : batchNo2DispatchOrderIds.keySet()) {
                        Set<String> doIds = batchNo2DispatchOrderIds.get(batchNo2);
                        batchNo2DispatchOrderIds.put(batchNo2, getALLSameBatchNoDispatchOrderIds(doIds));
                    }
                    qcTaskUpdate(batchNo2DispatchOrderIds, Arrays.asList(QcTaskType.SELF.status, QcTaskType.FIRST.status, QcTaskType.NORMAL.status, QcTaskType.MUTUAL.status));
                }

                CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    try {
                        syncTransaction(new CallBack() {
                            @Override
                            public void execute() {
                                for (BallDiameterQc ballDiameterQc : ballDiameterQcs) {
                                    String ballDiameterQcId = save(ballDiameterQc, NameSpaceEnum.BallDiameterQc);
                                    List<BdQcDetail> bdQcDetails = ballDiameterQc.getBdQcDetails();
                                    if (!bdQcDetails.isEmpty()) {
                                        bdQcDetails.forEach(x -> x.setBallDiameterId(ballDiameterQcId));
                                        batchSave(bdQcDetails, NameSpaceEnum.BdQcDetail);
                                    }
                                }
                            }
                        });

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info(v.toString());
                    } else {
                        logger.error("保存通球直径检查异常: " + e.getMessage());
                    }
                });

                CompletableFuture futureToJk = CompletableFuture.supplyAsync(() -> {
                    try {
                        syncTransaction(new CallBack() {
                            @Override
                            public void execute() {
                                logger.error("下发装配计划到集控开始");
                                Date beginDate = productionLineAndDateRange.getBeginDate();
                                Date endDate = productionLineAndDateRange.getEndDate();

                                // 1. 定义时间格式
                                SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm");
                                Calendar cal = Calendar.getInstance();
                                cal.setTime(beginDate);
                                cal.set(Calendar.SECOND, 0);
                                cal.set(Calendar.MILLISECOND, 0);
                                String lastBatch = "";
                                for (int i = 0; i < assemblyProcessToJks.size(); i++) {
                                    AssemblyProcessToJk current = assemblyProcessToJks.get(i);
                                    String currentBatch = current.getBatchNumber();
                                    if (i > 0 && !currentBatch.equals(lastBatch)) {
                                        cal.add(Calendar.HOUR_OF_DAY, 2);
                                    }
                                    current.setPlanStartTime(sdf.format(cal.getTime()));
                                    Calendar endCal = (Calendar) cal.clone();
                                    endCal.add(Calendar.HOUR_OF_DAY, 2);
                                    current.setPlanEndTime(sdf.format(endCal.getTime()));
                                    lastBatch = currentBatch;
                                }

                                InterfaceConfig interfaceConfig = getIfcByCode("ASSEMBLY_PLAN_ISSUED");
                                String host = interfaceConfig.getHost();
                                String uri = interfaceConfig.getUri();
                                AssemblyProcessToJkDto assemblyProcessToJkDto = new AssemblyProcessToJkDto();
                                assemblyProcessToJkDto.setData(assemblyProcessToJks);
                                HttpClientResult httpClientResult = null;
                                try {
                                    httpClientResult = HttpClientUtils.doPost(host + uri, createHeaders("com.dec.mfg.mom", uri), assemblyProcessToJkDto);
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                                logger.error(host + uri + ": 响应结果：" + httpClientResult);

                                logger.error("下发装配计划到集控结束");
                            }
                        });

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info(v.toString());
                    } else {
                        logger.error("下发装配计划到集控失败: " + e.getMessage());
                    }
                });
            }
        });
    }

    public void updateAssemblyPlanStatus(String partOrderPlanId) {
        PartsOrder partsOrder = getById(partOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PartsOrder>() {
        });
        partsOrder.setAssemblyPlanStatus("2");
        save(partsOrder, NameSpaceEnum.DGMOMGLCLFSCGL);
    }

    private BallDiameterQc buildBallDiameterQc(ComponentOrder co) {
        BallDiameterQc ballDiameterQc = new BallDiameterQc();
        ballDiameterQc.setComponentDrawingNumber(co.getComponentDrawingNumber());
        ballDiameterQc.setJobNumber(co.getJobNumber());
        ballDiameterQc.setPartsDrawingNumber(co.getPartsDrawingNumber());
        return ballDiameterQc;
    }

    public Set<String> getALLSameBatchNoDispatchOrderIds(Set<String> doIds) {
        String oneDispatchOrderId = doIds.stream().findAny().get();
        String sql = "select distinct dot.id dispatchOrderId from DGMOMPTDISPATCHORDER do,DGMOMPTDISPATCHORDER dot where do.id = '" + oneDispatchOrderId + "' and do.JOBNUMBER = dot.JOBNUMBER and do.PARTSDRAWINGNUMBER = dot.PARTSDRAWINGNUMBER and do.COMPONENTDRAWINGNUMBER = dot.COMPONENTDRAWINGNUMBER and do.BATCHNO = dot.BATCHNO";
        List<DispatchOrderId> dispatchOrderIds = sqlQuery(sql, new BaseConvertToList<DispatchOrderId>() {
        });
        if (!CollectionUtils.isEmpty(dispatchOrderIds)) {
            doIds.addAll(dispatchOrderIds.stream().map(DispatchOrderId::getDispatchOrderId).collect(Collectors.toSet()));
        }
        return doIds;
    }

    public List<PartsProcessLoad> buildPartsProcessLoad(LocalDate localBeginDate, ComponentOrder co
            , String handMadeAutomaticLine, int dateInterValDay, Integer dailyDischargeNum) {
        List<PartsProcessLoad> processLoads = new ArrayList<>();
        PartsProcessLoad ppl = new PartsProcessLoad();
        setAssemblyCommonData(co, ppl);

        List<ComponentOrder> gqComponentOrders = getGqComponentOrders(co);

        //弯管提前期
        List<WgTqq> wgTqqs = getManyByEntityFilter(NameSpaceEnum.DGMOMGLSYMWGGXTQQ, getEntityFilter(Arrays.asList("MomLineType"), Arrays.asList(handMadeAutomaticLine)), new BaseConverter<WgTqq>() {
        });
        //机焊提前期
        List<JcTqq> jcTqqs = getManyByEntityFilter(NameSpaceEnum.DGMOMGLHQYJCGXTQQ, getEntityFilter(Arrays.asList("MomLineType"), Arrays.asList(handMadeAutomaticLine)), new BaseConverter<JcTqq>() {
        });
        //弯管产能
        List<WgCn> wgCns = getManyByEntityFilter(NameSpaceEnum.DGMOMGLHQYWGCN, getEntityFilter(Arrays.asList("MomLineType"), Arrays.asList(handMadeAutomaticLine)), new BaseConverter<WgCn>() {
        });
        //机焊产能
        List<JcCn> jcCns = getManyByEntityFilter(NameSpaceEnum.DGMOMGLHQYJHCN, getEntityFilter(Arrays.asList("MomLineType"), Arrays.asList(handMadeAutomaticLine)), new BaseConverter<JcCn>() {
        });
        Map<String, List<WgTqq>> wgTqqProcessNameGroup = new HashMap<>();
        Map<String, List<JcTqq>> jcTqqProcessNameGroup = new HashMap<>();
        Map<String, List<WgCn>> wgCnProcessNameGroup = new HashMap<>();
        Map<String, List<JcCn>> jcCnProcessNameGroup = new HashMap<>();

        if (!wgTqqs.isEmpty()) {
            wgTqqProcessNameGroup = wgTqqs.stream().filter(x -> StringUtils.isNotEmpty(x.getProcessName())).collect(Collectors.groupingBy(x -> x.getProcessName()));
        }
        if (!jcTqqs.isEmpty()) {
            jcTqqProcessNameGroup = jcTqqs.stream().filter(x -> StringUtils.isNotEmpty(x.getProcessCate())).collect(Collectors.groupingBy(x -> x.getProcessCate()));
        }

        if (!wgCns.isEmpty()) {
            wgCnProcessNameGroup = wgCns.stream().filter(x -> StringUtils.isNotEmpty(x.getProcessName())).collect(Collectors.groupingBy(x -> x.getProcessName()));
        }

        if (!jcCns.isEmpty()) {
            jcCnProcessNameGroup = jcCns.stream().filter(x -> StringUtils.isNotEmpty(x.getProcessingType())).collect(Collectors.groupingBy(x -> x.getProcessingType()));
        }

        //装配
        PartsProcessLoad assemblyPartsProcessLoad = buildAssemblyPartsProcessLoad(co, handMadeAutomaticLine, ppl, gqComponentOrders);
        //查拼法明细
        List<Pfmx> pfmxes = getPfmx(co.getId());
        for (int i = 0; i < dateInterValDay; i++) {
            LocalDate ld = localBeginDate.plusDays(i);
            //装配
            processLoads.add(getAssemblyPartsProcessLoad(dailyDischargeNum, assemblyPartsProcessLoad, ld));
            if (!CollectionUtils.isEmpty(pfmxes)) {
                Map<String, List<Pfmx>> componentDrawingNumberGroup = pfmxes.stream().collect(Collectors.groupingBy(Pfmx::getComponentDrawingNumber));
                for (String k : componentDrawingNumberGroup.keySet()) {
                    logger.error("零件图号:" + k);
                    List<Pfmx> v = componentDrawingNumberGroup.get(k);
                    //挤压 挤压数
                    List<Pfmx> extrusions = v.stream().filter(x -> !Objects.isNull(x.getExtrusionNumber())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(extrusions)) {
                        logger.error("挤压->开始");
                        PartsProcessLoad extrusionPartsProcessLoad = new PartsProcessLoad();
                        extrusionPartsProcessLoad.setBendsNum1(new BigDecimal(String.valueOf(new BigDecimal(String.valueOf(extrusions.stream().mapToDouble(x -> x.getExtrusionNumber().doubleValue()).sum())).intValue() * dailyDischargeNum)));
                        extrusionPartsProcessLoad.setBendRadius1(extrusions.get(0).getBendRadius());
                        extrusionPartsProcessLoad.setLoadCapacity(extrusionPartsProcessLoad.getBendsNum1());
                        extrusionPartsProcessLoad.setPipeCoilsNum(gqComponentOrders.size());
                        setCommonDate(co, extrusionPartsProcessLoad, PartsLoadWgProcess.JY.desc, k, ppl);
                        //负荷时间、提前期设置
                        setWgCurrentDateAndLoadTime(extrusionPartsProcessLoad, wgTqqProcessNameGroup, wgCnProcessNameGroup, ld, PartsLoadWgProcess.JY);
                        //挤压
                        processLoads.add(extrusionPartsProcessLoad);
                        logger.error("挤压产能...");
                        logger.error("挤压->结束");
                    }

                    //弯管
                    List<Pfmx> elbows = v.stream().filter(x -> StringUtils.isNotEmpty(x.getBendRadius()) || Objects.nonNull(x.getBendNumber())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(elbows)) {
                        logger.error("弯管->开始");
                        PartsProcessLoad elbowsPartsProcessLoad = new PartsProcessLoad();
                        Map<String, List<Pfmx>> bendRadiusGroup = elbows.stream()
                                .filter(x -> StringUtils.isNotEmpty(x.getBendRadius()))
                                .collect(Collectors.groupingBy(x -> x.getBendRadius()));
                        if (!bendRadiusGroup.isEmpty()) {
                            ArrayList<String> bendRadiusDesc = new ArrayList<>(bendRadiusGroup.keySet());
                            int bendRadiusSize = bendRadiusDesc.size();
                            boolean wgwr = bendRadiusSize > 1 && bendRadiusGroup.values().size() >= 2;
                            PartsLoadWgProcess pwp = wgwr ? PartsLoadWgProcess.SR : PartsLoadWgProcess.DR;
                            String s1 = bendRadiusDesc.get(0);
                            elbowsPartsProcessLoad.setBendRadius1(s1);
                            elbowsPartsProcessLoad.setBendsNum1(new BigDecimal(String.valueOf(new BigDecimal(String.valueOf(bendRadiusGroup.get(s1).stream().filter(x -> Objects.nonNull(x.getBendNumber())).mapToDouble(x -> x.getBendNumber().doubleValue()).sum())).intValue() * dailyDischargeNum)));
                            if (wgwr) {
                                logger.error("弯管:机弯双R");
                                String s2 = bendRadiusDesc.get(1);
                                elbowsPartsProcessLoad.setBendRadius2(s2);
                                elbowsPartsProcessLoad.setBendsNum2(new BigDecimal(String.valueOf(new BigDecimal(String.valueOf(bendRadiusGroup.get(s2).stream().filter(x -> Objects.nonNull(x.getBendNumber())).mapToDouble(x -> x.getBendNumber().doubleValue()).sum())).intValue() * dailyDischargeNum)));
                            }
                            setCommonDate(co, elbowsPartsProcessLoad, pwp.desc, k, ppl);
                            elbowsPartsProcessLoad.setLoadCapacity(elbowsPartsProcessLoad.getBendsNum1().add(Objects.isNull(elbowsPartsProcessLoad.getBendsNum2()) ? BigDecimal.ZERO : elbowsPartsProcessLoad.getBendsNum2()));
                            setWgCurrentDateAndLoadTime(elbowsPartsProcessLoad, wgTqqProcessNameGroup, wgCnProcessNameGroup, ld, pwp);
                            logger.error("弯管产能...");
                        } else {
                            setCommonDate(co, elbowsPartsProcessLoad, PartsLoadWgProcess.SW.desc, k, ppl);
                            elbowsPartsProcessLoad.setBendsNum1(new BigDecimal(String.valueOf(new BigDecimal(String.valueOf(elbows.stream().mapToDouble(x -> x.getBendNumber().doubleValue()).sum())).intValue() * dailyDischargeNum)));
                            elbowsPartsProcessLoad.setBendRadius1(elbows.get(0).getBendRadius());
                            elbowsPartsProcessLoad.setLoadCapacity(elbowsPartsProcessLoad.getBendsNum1());
                            setWgCurrentDateAndLoadTime(elbowsPartsProcessLoad, wgTqqProcessNameGroup, wgCnProcessNameGroup, ld, PartsLoadWgProcess.SW);
                            logger.error("弯管:手弯");
                            logger.error("弯管产能...");
                        }
                        elbowsPartsProcessLoad.setPipeCoilsNum(gqComponentOrders.size());
                        //弯管
                        processLoads.add(elbowsPartsProcessLoad);
                        logger.error("弯管->结束");
                    }

                    //机焊 手氩
                    List<Pfmx> jhsys = v.stream().filter(x -> StringUtils.isNotEmpty(x.getRightWeld()) || StringUtils.isNotEmpty(x.getLeftWeld())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(jhsys)) {
                        logger.error("机焊/手氩->开始");
                        List<Pfmx> jhPfmx = jhsys.stream().filter(x -> "机焊".equals(x.getLeftWeld()) || "机焊".equals(x.getRightWeld())).collect(Collectors.toList());
                        List<Pfmx> syPfmx = jhsys.stream().filter(x -> "手氩".equals(x.getLeftWeld()) || "手氩".equals(x.getRightWeld())).collect(Collectors.toList());
                        if (!CollectionUtils.isEmpty(jhPfmx)) {
                            Map<String, List<Pfmx>> specGroup = jhPfmx.stream().collect(Collectors.groupingBy(Pfmx::getSpec));

                            for (String spec : specGroup.keySet()) {
                                List<Pfmx> specPfmxs = specGroup.get(spec);
                                PartsProcessLoad jhPartsProcessLoad = getSyJhPartsProcessLoad(gqComponentOrders.size(), co, k, ppl, specPfmxs, dailyDischargeNum, jcTqqProcessNameGroup, jcCnProcessNameGroup, ld, PartsLoadJcProcess.JH);
                                logger.error("机焊产能...");
                                processLoads.add(jhPartsProcessLoad);
                            }
                        }
                        if (!CollectionUtils.isEmpty(syPfmx)) {
                            PartsLoadJcProcess pp = PartsLoadJcProcess.SY;
                            Map<String, List<Pfmx>> specGroup = jhPfmx.stream().collect(Collectors.groupingBy(Pfmx::getSpec));
                            for (String spec : specGroup.keySet()) {
                                List<Pfmx> specPfmxs = specGroup.get(spec);
                                PartsProcessLoad syPartsProcessLoad = getSyJhPartsProcessLoad(gqComponentOrders.size(), co, k, ppl, specPfmxs, dailyDischargeNum, jcTqqProcessNameGroup, jcCnProcessNameGroup, ld, PartsLoadJcProcess.SY);
                                logger.error("手氩产能...");
                                processLoads.add(syPartsProcessLoad);
                            }

                        }
                        logger.error("机焊/手氩->结束");
                    }
                }
            }

        }
        return processLoads;
    }

    @NotNull
    private PartsProcessLoad getSyJhPartsProcessLoad(int gpSize
            , ComponentOrder co
            , String k
            , PartsProcessLoad ppl
            , List<Pfmx> specPfmxs
            , Integer dailyDischargeNum
            , Map<String, List<JcTqq>> jcTqqProcessNameGroup, Map<String, List<JcCn>> jcCnProcessNameGroup
            , LocalDate ld, PartsLoadJcProcess pp) {
        PartsProcessLoad syPartsProcessLoad = new PartsProcessLoad();
        syPartsProcessLoad.setPipeCoilsNum(gpSize);
        setCommonDate(co, syPartsProcessLoad, pp.desc, k, ppl);
        Pfmx specPfmx = specPfmxs.get(0);
        setJcParamBySpec(syPartsProcessLoad, specPfmx);
        syPartsProcessLoad.setLoadCapacity(new BigDecimal(specPfmxs.size()).divide(new BigDecimal(gpSize), 2, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(dailyDischargeNum)).setScale(2, RoundingMode.DOWN));
        setJcCurrentDateAndLoadTime(syPartsProcessLoad
                , jcTqqProcessNameGroup
                , jcCnProcessNameGroup
                , ld
                , pp);
        return syPartsProcessLoad;
    }

    private void setJcParamBySpec(PartsProcessLoad jhPartsProcessLoad, Pfmx specPfmx) {
        String specOne = specPfmx.getSpec();

        logger.error("规格：" + specOne);
        String specT = specOne.replaceAll("φ", "").replaceAll("Φ", "");
        String[] split = specT.replaceAll("×", "x").split("x");
        if (split.length == 2) {
            jhPartsProcessLoad.setMaterial(specPfmx.getMrl());
            jhPartsProcessLoad.setExternalDiameter(new BigDecimal(split[0]));
            jhPartsProcessLoad.setWallThickness(new BigDecimal(split[1]));
        }
    }

    private void setWgCurrentDateAndLoadTime(PartsProcessLoad extrusionPartsProcessLoad
            , Map<String, List<WgTqq>> wgTqqProcessNameGroup, Map<String
            , List<WgCn>> wgCnProcessNameGroup, LocalDate ld
            , PartsLoadWgProcess partsLoadWgProcess) {
        List<WgTqq> wts = wgTqqProcessNameGroup.get(partsLoadWgProcess.status);
        List<WgCn> wgCns = wgCnProcessNameGroup.get(partsLoadWgProcess.status);
        if (!CollectionUtils.isEmpty(wts)) {
            WgTqq wt = wts.get(0);
            Date wgTqqDate = Date.from(ld.minusDays(Objects.isNull(wt.getLeadTime()) ? 0 : wt.getLeadTime().longValue()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
            extrusionPartsProcessLoad.setCurrentDate(wgTqqDate);
        }
        if (!CollectionUtils.isEmpty(wgCns)) {
            WgCn wc = wgCns.get(0);
            extrusionPartsProcessLoad.setLoadTime(extrusionPartsProcessLoad.getLoadCapacity().intValue() * (Objects.isNull(wc.getSingleProcessingTime()) ? 1 : wc.getSingleProcessingTime().intValue()));
        }
    }

    private void setJcCurrentDateAndLoadTime(PartsProcessLoad extrusionPartsProcessLoad
            , Map<String, List<JcTqq>> jcTqqProcessNameGroup, Map<String
            , List<JcCn>> jcCnProcessNameGroup, LocalDate ld
            , PartsLoadJcProcess partsLoadJcProcess) {
        List<JcTqq> jcTqqs = jcTqqProcessNameGroup.get(partsLoadJcProcess.status);
        List<JcCn> jcCns = jcCnProcessNameGroup.get(partsLoadJcProcess.status);
        if (!CollectionUtils.isEmpty(jcTqqs)) {
            List<JcTqq> jts = jcTqqs.stream().filter(x ->
                    (x.getUpperLimitWallThickness() == null ? BigDecimal.ZERO : x.getUpperLimitWallThickness()).compareTo(extrusionPartsProcessLoad.getWallThickness() == null ? BigDecimal.ZERO : extrusionPartsProcessLoad.getWallThickness()) >= 0
                            && (x.getLowerLimitWallThickness() == null ? BigDecimal.ZERO : x.getLowerLimitWallThickness()).compareTo(extrusionPartsProcessLoad.getWallThickness() == null ? BigDecimal.ZERO : extrusionPartsProcessLoad.getWallThickness()) <= 0
            ).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(jts)) {
                JcTqq jt = jts.get(0);
                Date wgTqqDate = Date.from(ld.minusDays(Objects.isNull(jt.getLeadTime()) ? 0 : jt.getLeadTime().longValue()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
                extrusionPartsProcessLoad.setCurrentDate(wgTqqDate);
            }
        }
        if (!CollectionUtils.isEmpty(jcCns)) {
            List<JcCn> jcs = jcCns.stream().filter(x ->
                    (x.getUpperLimitWallThickness() == null ? BigDecimal.ZERO : x.getUpperLimitWallThickness()).compareTo(extrusionPartsProcessLoad.getWallThickness() == null ? BigDecimal.ZERO : extrusionPartsProcessLoad.getWallThickness()) >= 0
                            && (x.getLowerLimitWallThickness() == null ? BigDecimal.ZERO : x.getLowerLimitWallThickness()).compareTo(extrusionPartsProcessLoad.getWallThickness() == null ? BigDecimal.ZERO : extrusionPartsProcessLoad.getWallThickness()) <= 0
            ).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(jcs)) {
                JcCn jcCn = jcs.get(0);
                int i = extrusionPartsProcessLoad.getLoadCapacity().intValue();
                extrusionPartsProcessLoad.setLoadTime((i == 0 ? 1 : i) * (Objects.isNull(jcCn.getSingleHeadWeldTime()) ? 1 : jcCn.getSingleHeadWeldTime().intValue()));
            }
        }
    }

    public PartsProcessLoad buildAssemblyPartsProcessLoad(ComponentOrder co, String handMadeAutomaticLine, PartsProcessLoad ppl, List<ComponentOrder> gqComponentOrders) {
        PartsProcessLoad assemblyPartsProcessLoad = new PartsProcessLoad();
        assemblyPartsProcessLoad.setPipeCoilsNum(gqComponentOrders.size());
        assemblyPartsProcessLoad.setLoadTime(getAssemblyLoadTime(assemblyPartsProcessLoad.getPipeCoilsNum(), handMadeAutomaticLine));
        setCommonDate(co, assemblyPartsProcessLoad, "装配", co.getComponentDrawingNumber(), ppl);
        return assemblyPartsProcessLoad;
    }

    public List<Pfmx> getPfmx(String componentOrderId) {
        String sql = "select distinct pf.MOMCOMPONENTDRAWINGNO componentDrawingNumber,pf.MOMBENDRADIUS         bendRadius,pfmx.MOMMATERIAL         mrl,pfmx.MOMSPECIFICATION    spec,pfmx.MOMEXTRUSIONNUMBER  extrusionNumber,pfmx.MOMBENDNUMBER       bendNumber,pfmx.ID                  pfmxId,pfmx.MOMRIGHTWELD        rightWeld,pfmx.MOMLEFTWELD         leftWeld from DGMOMPTCOMPONENTORDER co,DGMOMPTMOMGLLJWLGLPLJLB pl,DGMOMPTDGMOMGLLXWLGLLJPFB pf,DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx where co.JOBNUMBER = pl.MOMJOBNUMBER and pl.id = pf.MOMPLJLBID and pf.MOMJOBNUMBER = co.JOBNUMBER and pf.MOMPARTDRAWINGNO = co.PARTSDRAWINGNUMBER and pf.MOMROOTNUMBER != pf.MOMSCHEDULEDPRODUCTION and co.PARTSDRAWINGNUMBER = pl.MOMCOMPONENTDRAWINGNO and pf.ID = pfmx.PARENTID and (co.HASDELETED is null or co.HASDELETED != 1) and (pf.MOMDATASTATE is null or pf.MOMDATASTATE = '0') and (pfmx.MOMDATASTATE is null or pfmx.MOMDATASTATE = '0') and (pl.MOMDATASTATE is null or pl.MOMDATASTATE = '0') and co.LJLB = '管圈' and pf.MOMCOMPONENTDRAWINGNO is not null and pl.MOMISGENERATEDISPATCHORDER = '1' and pl.MOMISGENERATEORDERBATCH = '1' and pl.MOMISGENERATEORDER = '1' and co.ID in (select co.ID from DGMOMPTCOMPONENTORDER co where co.COMPONENTORDERPID = '" + componentOrderId + "' and co.LJLB = '管圈') order by pf.MOMCOMPONENTDRAWINGNO";
        List<Pfmx> pfmxes = sqlQuery(sql, new BaseConvertToList<Pfmx>() {
        });
        return pfmxes;
    }

    private PartsProcessLoad getAssemblyPartsProcessLoad(Integer dailyDischargeNum, PartsProcessLoad baseAssemblyPartsProcessLoad, LocalDate ld) {
        PartsProcessLoad assemblyPartsProcessLoad = new PartsProcessLoad();
        BeanUtils.copyProperties(baseAssemblyPartsProcessLoad, assemblyPartsProcessLoad);
        assemblyPartsProcessLoad.setCurrentDate(Date.from(ld.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant()));
        assemblyPartsProcessLoad.setLoadCapacity(new BigDecimal(String.valueOf(dailyDischargeNum)));
        return assemblyPartsProcessLoad;
    }

    public String getHandMadeAutomaticLine(ComponentOrder co) {
        String partOrderPlanId = co.getPartOrderPlanId();
        IEntityData scgl = getById(partOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL);
        AssociationInfo associationInfo = (AssociationInfo) scgl.getValue("operationGroup");
        if (Objects.nonNull(associationInfo)) {
            String om = (String) associationInfo.getValue("operationGroup_MomWorkCenterName");
            if (StringUtils.isNotEmpty(om) && om.contains("自动")) {
                return "0";
            }
        }
        return "1";
    }

    public List<ComponentOrder> getGqComponentOrders(ComponentOrder co) {
        String pid = co.getId();
        List<ComponentOrder> gqComponentOrders = getManyByEntityFilter(NameSpaceEnum.componentOrder, getEntityFilter(Arrays.asList("componentOrderPid", "ljlb"), Arrays.asList(pid, "管圈")), new BaseConverter<ComponentOrder>() {
        });
        return gqComponentOrders;
    }

    public void setCommonDate(ComponentOrder co, PartsProcessLoad partsProcessLoad
            , String processName, String componentDrawingNumber, PartsProcessLoad ppl) {
        partsProcessLoad.setProcessName(processName);
        partsProcessLoad.setPartsPlanOrderId(co.getPartOrderPlanId());
        partsProcessLoad.setWorkShopId(co.getMomWorkshopLd());
        partsProcessLoad.setComponentDrawingNumber(componentDrawingNumber);
        partsProcessLoad.setWallThickness(ppl.getWallThickness());
        partsProcessLoad.setExternalDiameter(ppl.getExternalDiameter());
        partsProcessLoad.setMaterial(ppl.getMaterial());
    }

    public void setAssemblyCommonData(ComponentOrder co, PartsProcessLoad partsProcessLoad) {
        /*String id = co.getId();
        List<IEntityData> componentBatchOrders = getManyByEntityFilter(NameSpaceEnum.componentBatchOrder, getEntityFilter(Arrays.asList("componentOrderId"), Arrays.asList(id)));
        if (!CollectionUtils.isEmpty(componentBatchOrders)) {
            Optional<IEntityData> first = componentBatchOrders.stream().filter(x -> !Objects.isNull(x.getValue("material")) && !Objects.isNull(x.getValue("wallThickness")) && !Objects.isNull(x.getValue("outDiameter"))).findFirst();
            if (first.isPresent()) {
                IEntityData entityData = first.get();
                partsProcessLoad.setWallThickness((BigDecimal) entityData.getValue("wallThickness"));
                partsProcessLoad.setExternalDiameter((BigDecimal) entityData.getValue("outDiameter"));
                partsProcessLoad.setMaterial((String) entityData.getValue("material"));
            }
        }*/
    }

    public Integer getAssemblyLoadTime(Integer pipeCoilsNum, String handMadeAutomaticLine) {
        List<IEntityData> manyByEntityFilter = getManyByEntityFilter(NameSpaceEnum.DGMOMGLHQYZPCN, getEntityFilter(
                Arrays.asList("momLineType", "momLowerLimitTurns", "momUpperLimitTurns")
                , Arrays.asList(handMadeAutomaticLine, String.valueOf(pipeCoilsNum), String.valueOf(pipeCoilsNum))
                , Arrays.asList(ExpressCompareType.Equal, ExpressCompareType.GreaterOrEqual, ExpressCompareType.LessOrEqual))
        );
        if (!CollectionUtils.isEmpty(manyByEntityFilter)) {
            IEntityData entityData = manyByEntityFilter.get(0);
            BigDecimal momSingleScreenTime = (BigDecimal) entityData.getValue("momSingleScreenTime");
            return momSingleScreenTime == null ? 1 : momSingleScreenTime.intValue() * pipeCoilsNum;
        }
        return 1;
    }

    @Override
    public LineEdgeLibrary scanCode(String assemblyPlanId, String qrCode) {
        return beginBefSession(new CallBackReturn<LineEdgeLibrary>() {
            @Override
            public LineEdgeLibrary execute() {

                checkExistById(assemblyPlanId, NameSpaceEnum.AssemblyPlan);
                AssemblyPlan assemblyPlan = getById(assemblyPlanId, NameSpaceEnum.AssemblyPlan, new BaseConverter<AssemblyPlan>() {
                });
                String componentOrderId = assemblyPlan.getComponentOrderId();
                ComponentOrder componentOrder = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
                });
                if (componentOrder == null) {
                    throw new RuntimeException("通过装配计划[" + assemblyPlanId + "],查询出零件订单为空!");
                }
                String jobNumber = componentOrder.getJobNumber();
                String partsDrawingNumber = componentOrder.getPartsDrawingNumber();
                String componentDrawingNumber = componentOrder.getComponentDrawingNumber();
                LineEdgeLibrary library = getLineEdgeLibrary(qrCode, jobNumber, partsDrawingNumber);
                /*if (!jobNumber.equals(library.getMomJobNumber()) || !partsDrawingNumber.equals(library.getMomComponentDrawingNo()) *//*|| !componentDrawingNumber.equals(library.getMomPartDrawingNumber())*//*) {
//                    throw new RuntimeException("通过二维码[" + qrCode + "],查出该库存的工号[" + library.getMomJobNumber() + "]、部件图号[" + library.getMomComponentDrawingNo() + "]、零件图号[" + library.getMomPartDrawingNumber() + "],与当前报工单的工号、部件图号、零件图号不匹配.");
                    throw new RuntimeException("通过二维码[" + qrCode + "],查出该库存的工号[" + library.getMomJobNumber() + "]、部件图号[" + library.getMomComponentDrawingNo() + "],与当前装配计划的工号、部件图号不匹配.");
                }*/
                return library;
            }
        });
    }

    @Override
    public List<LineEdgeLibrary> getScanCodes(LineEdgeLibrary lineEdgeLibrary) {
        return beginBefSession(new CallBackReturn<List<LineEdgeLibrary>>() {
            @Override
            public List<LineEdgeLibrary> execute() {
                List<String> fields = new ArrayList<>();
                List<Object> values = new ArrayList<>();
                List<ExpressCompareType> expressCompareTypes = new ArrayList<>();
                setCondition(fields, values, expressCompareTypes, lineEdgeLibrary);
                List<LineEdgeLibrary> jhLineEdgeLibraries = getManyByEntityFilter(NameSpaceEnum.DGMOMGLLJEJKGLXBK, getEntityFilterExpress(fields, values, expressCompareTypes), new BaseConverter<LineEdgeLibrary>() {
                });
                Map<String, List<LineEdgeLibrary>> codeGroup = jhLineEdgeLibraries.stream().collect(Collectors.groupingBy(l -> l.getMomTubeCoilTopCode() + "," + l.getMomTubeCoilTailCode()));
                List<LineEdgeLibrary> result = new ArrayList<>();
                codeGroup.forEach((k, v) -> {
                    LineEdgeLibrary library = new LineEdgeLibrary();
                    LineEdgeLibrary s = v.get(0);
                    BeanUtils.copyProperties(s, library);
                    result.add(library);
                });
                return result;
            }
        });
    }

    private void setCondition(List<String> fields, List<Object> values, List<ExpressCompareType> expressCompareTypes, LineEdgeLibrary lineEdgeLibrary) {
        fields.add("momMaterialForm");
        fields.add("momMaterialState");
        values.add(Arrays.asList("0", "1", "8", "7"));
        values.add("0");
        expressCompareTypes.add(ExpressCompareType.In);
        expressCompareTypes.add(ExpressCompareType.Equal);

        String momJobNumber = lineEdgeLibrary.getMomJobNumber();
        String momPartDrawingNumber = lineEdgeLibrary.getMomPartDrawingNumber();
        String momComponentDrawingNo = lineEdgeLibrary.getMomComponentDrawingNo();
        if (StringUtils.isNotEmpty(momJobNumber)) {
            fields.add("MomJobNumber");
            values.add(momJobNumber);
            expressCompareTypes.add(ExpressCompareType.Equal);
        }
        if (StringUtils.isNotEmpty(momPartDrawingNumber)) {
            fields.add("MomComponentDrawingNo");
            values.add(momPartDrawingNumber);
            expressCompareTypes.add(ExpressCompareType.Equal);
        }
        if (StringUtils.isNotEmpty(momComponentDrawingNo)) {
            fields.add("MomPartDrawingNumber");
            values.add(momComponentDrawingNo);
            expressCompareTypes.add(ExpressCompareType.Equal);
        }
    }

    @Override
    public void confirmed(AssemblyXbk assemblyXbk) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = assemblyXbk.getXbkIds();
                if (StringUtils.isAnyEmpty(assemblyXbk.getAssemblyComponentId(), assemblyXbk.getComponentGid(), assemblyXbk.getXbkIds(), assemblyXbk.getQrCode())) {
                    throw new RuntimeException("参数错误,部分参数为空!");
                }

                String[] split = id.split(",");
                int ids = bqlExecute(updateXbkUsedStatus, Arrays.asList(NameSpaceEnum.DGMOMGLLJEJKGLXBK), Arrays.asList("materialState", "ids", "preMaterialState", "momMaterialId"), Arrays.asList("1", Arrays.asList(split), "0", assemblyXbk.getComponentGid()));
                if (ids != split.length) {
                    logger.error("更新线边库为使用中,xbkId[" + id + "],数量:" + ids);
                    throw new RuntimeException("参数xbkIds[" + id + "],momMaterialId[" + assemblyXbk.getComponentGid() + "],更新库存有误!");
                }
                updateAssemblyComponent(assemblyXbk, false);
            }
        });
    }

    @Override
    public void withdraw(AssemblyXbk assemblyXbk) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = assemblyXbk.getXbkIds();
                if (StringUtils.isAnyEmpty(assemblyXbk.getAssemblyComponentId(), assemblyXbk.getComponentGid(), assemblyXbk.getXbkIds(), assemblyXbk.getQrCode())) {
                    throw new RuntimeException("参数错误,部分参数为空!");
                }
                String[] split = id.split(",");
                int ids = bqlExecute(updateXbkUsedStatus, Arrays.asList(NameSpaceEnum.DGMOMGLLJEJKGLXBK), Arrays.asList("materialState", "ids", "preMaterialState", "momMaterialId"), Arrays.asList("0", Arrays.asList(split), "1", assemblyXbk.getComponentGid()));
                if (ids != split.length) {
                    logger.error("更新线边库为使用中,xbkId[" + id + "],数量:" + ids);
                    throw new RuntimeException("参数xbkIds[" + id + "],momMaterialId[" + assemblyXbk.getComponentGid() + "],更新库存有误!");
                }
                updateAssemblyComponent(assemblyXbk, true);
            }
        });
    }

    @Override
    public void report(AssemblyPlanReport assemblyPlanReport) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                int reportNum = 1;
                String id = assemblyPlanReport.getId();
                if (StringUtils.isEmpty(id)) {
                    throw new RuntimeException("id为空.");
                }
                List<AssemblyBatchNoReport> assemblyBatchNo = assemblyPlanReport.getAssemblyBatchNo();
                List<ReportWorker> reportWorkers = assemblyPlanReport.getReportWorkers();
                if (CollectionUtils.isEmpty(assemblyBatchNo) || CollectionUtils.isEmpty(reportWorkers)) {
                    throw new RuntimeException("参数异常,assemblyBatchNo或reportWorkers为空.");
                }

                checkExistById(id, NameSpaceEnum.AssemblyPlan);
                AssemblyPlan assemblyPlan = getById(id, NameSpaceEnum.AssemblyPlan, new BaseConverter<AssemblyPlan>() {
                });
                if ("2".equals(assemblyPlan.getProductionStatus())) {
                    throw new RuntimeException("通过id[" + id + "],查询出该装配计划已完工.");
                }
                Boolean batchReport = assemblyPlanReport.getBatchReport();
                if (batchReport) {
                    buildParamIfBatchReport(assemblyBatchNo);
                }

                String lineId = assemblyPlan.getLineId();
                Map<String, Set<String>> batchNo2DispatchOrderIds = new HashMap<>();
                for (AssemblyBatchNoReport assemblyBatchNoReport : assemblyBatchNo) {
                    String batchNoReportId = assemblyBatchNoReport.getId();
                    Set<String> qcTaskDispatchId = new HashSet<>();
                    checkAssemblyBatchNoReport(assemblyBatchNoReport);
                    List<AssemblyProcessReport> assemblyProcess = assemblyBatchNoReport.getAssemblyProcess();
                    if (!CollectionUtils.isEmpty(assemblyProcess)) {
                        qcTaskDispatchId.addAll(assemblyProcess.stream().flatMap(x -> Stream.of(x.getDispatchOrderId().split(","))).collect(Collectors.toSet()));
                        AssemblyBatchNo assemblyBatchNoFromDb = getById(batchNoReportId, NameSpaceEnum.AssemblyBatchNo, new BaseConverter<AssemblyBatchNo>() {
                        });
                        batchNo2DispatchOrderIds.put(assemblyBatchNoFromDb.getBatchNo(), qcTaskDispatchId);
                    }
                    for (AssemblyProcessReport process : assemblyProcess) {
                        List<AssemblyComponentReport> assemblyComponent = process.getAssemblyComponent();
                        //更新装配工序表报工状态
                        handleAssemblyProcess(process, reportWorkers.stream().map(ReportWorker::getReportWorkerId).collect(Collectors.joining(",")));
                        String apDispatchOrderId = process.getDispatchOrderId();
                        if (StringUtils.isEmpty(apDispatchOrderId)) {
                            throw new RuntimeException("参数异常,dispatchOrderId为空.");
                        }
                        //1.更新派工单明细表、派工单表、零件订单、零件分批订单
                        //2.更新报工记录表、报工记录明细表
                        handleDispatchOrderAndReportRecord(reportNum, reportWorkers, lineId, apDispatchOrderId, id, batchNoReportId);
                        //3.更新在制品表
                        if (!CollectionUtils.isEmpty(assemblyComponent)) {
                            handleXbk(assemblyComponent);
                        }
                        //4.新增在制品消耗记录表
                    }

                    //生成管屏库存
                    int gpUnFinishCount = getGpUnFinishCount(id, batchNoReportId);
                    if (gpUnFinishCount == 0) {
                        boolean added = addGpXbk(assemblyBatchNo, assemblyPlan.getMomWorkshopId());
                        //零件分批id，
                        String componentOrderId = assemblyPlan.getComponentOrderId();
                        ComponentOrder componentOrder = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
                        });
                        AssemblyBatchNo assemblyBatchNoFromDb = getById(batchNoReportId, NameSpaceEnum.AssemblyBatchNo, new BaseConverter<AssemblyBatchNo>() {
                        });
                        if (assemblyBatchNoFromDb == null || componentOrder == null) {
                            throw new RuntimeException("新增库存时查询不到零件订单或装配计划管屏批次号.零件订单ID[" + componentOrderId + "],装配计划管屏批次号ID[" + batchNoReportId + "]");
                        }
                        if (!added) {
                            String realBatchNo = assemblyBatchNoFromDb.getRealBatchNo();
                            String batchNo = StringUtils.isBlank(realBatchNo) ? assemblyBatchNoFromDb.getBatchNo() : realBatchNo;
                            ComponentBatchOrder componentBatchOrder = getOneByEntityFilter(NameSpaceEnum.componentBatchOrder, getEntityFilter(Arrays.asList("componentOrderId", "batchNo"), Arrays.asList(componentOrderId, batchNo)), new BaseConverter<ComponentBatchOrder>() {
                            });
                            if (componentBatchOrder == null) {
                                throw new RuntimeException("新增库存时查询不到零件分批订单.零件订单ID[" + componentOrderId + "],批次号[" + batchNo + "]");
                            }
                        }
                        assemblyBatchNoFromDb.setHasFinishReport("1");
                        assemblyBatchNoFromDb.setDecorationFinish("1");
                        assemblyBatchNoFromDb.setWeldingFinish("1");
                        save(assemblyBatchNoFromDb, NameSpaceEnum.AssemblyBatchNo);

                        updateAssemblyReportStatus(reportNum, assemblyPlan);
                    } else {
                        //单独更新管屏 装点、正面焊 反面焊完工状态
                        String gpZdAdnHjWg = "update DGMOMPTASSEMBLYBATCHNO set decorationFinish = case when (select count(*) from DGMOMPTASSEMBLYPROCESS where ASSEMBLYBATCHNOID = '" + batchNoReportId + "' and HASFINISHREPORT = '1' and PROCESSGROUPCODE in ('S05')) = 1 then '1' else decorationFinish end,weldingFinish = case when (select count(*) from DGMOMPTASSEMBLYPROCESS where ASSEMBLYBATCHNOID = '" + batchNoReportId + "' and HASFINISHREPORT = '1' and PROCESSGROUPCODE in ('S32','S33')) = 2 then '1' else weldingFinish end where id = '" + batchNoReportId + "'";
                        sqlExecute(gpZdAdnHjWg);
                    }
                }
//                qcTaskUpdate(batchNo2DispatchOrderIds, Arrays.asList(QcTaskType.SELF.status, QcTaskType.FIRST.status, QcTaskType.NORMAL.status, QcTaskType.MUTUAL.status));
                //5.根据装配计划状态、报工数量更新
                /*int unFinishCount = bqlExecuteScalar(getUnFinishCount, Arrays.asList(NameSpaceEnum.AssemblyPlan, NameSpaceEnum.AssemblyBatchNo, NameSpaceEnum.AssemblyProcess), Arrays.asList("apId"), Arrays.asList(id));
                if (unFinishCount == 0) {

                }*/
            }
        });
    }

    @Override
    public JSONObject externalReport(List<AssemblyPlanExternalReport> assemblyPlanExternalReports) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                logger.error("装配externalReport:{}",assemblyPlanExternalReports);
                JSONObject result = new JSONObject();
                result.put("code", 200);
                result.put("msg", "操作成功!");
                try {
                    List<AssemblyPlanExternalReportDetail> externalReportDetails = new ArrayList<>();
                    for (AssemblyPlanExternalReport assemblyPlanExternalReport : assemblyPlanExternalReports) {
                        String planId = assemblyPlanExternalReport.getPlanId();
                        String reportWorker = assemblyPlanExternalReport.getReportWorker();

                        int reportNum = 1;
                        AssemblyProcess apFromDb = getById(planId, NameSpaceEnum.AssemblyProcess, new BaseConverter<AssemblyProcess>() {
                        });
                        if (apFromDb == null) {
                            throw new RuntimeException("通过planId[" + planId + "],查询不到装配工序.");
                        }

                        AssemblyBatchNo assemblyBatchNo = getById(apFromDb.getAssemblyBatchNoId(), NameSpaceEnum.AssemblyBatchNo, new BaseConverter<AssemblyBatchNo>() {
                        });
                        if (assemblyBatchNo == null) {
                            throw new RuntimeException("通过planId[" + planId + "],查询不到装配批次.");
                        }

                        AssemblyPlan assemblyPlan = getById(assemblyBatchNo.getAssemblyPlanId(), NameSpaceEnum.AssemblyPlan, new BaseConverter<AssemblyPlan>() {
                        });
                        if (assemblyPlan == null) {
                            throw new RuntimeException("通过planId[" + planId + "],查询不到装配计划.");
                        }

                        if ("2".equals(assemblyPlan.getProductionStatus())) {
                            throw new RuntimeException("通过id[" + planId + "],查询出此装配计划已完工.");
                        }

                        if ("1".equals(assemblyBatchNo.getHasFinishReport())) {
                            throw new RuntimeException("通过id[" + planId + "],查询出此装配批次已完工.");
                        }

                        if ("1".equals(apFromDb.getHasFinishReport())) {
                            throw new RuntimeException("通过id[" + planId + "],查询出此装配工序已完工.");
                        }

                        String apDispatchOrderId = apFromDb.getDispatchOrderId();
                        if (StringUtils.isEmpty(apDispatchOrderId)) {
                            throw new RuntimeException("参数异常,dispatchOrderId为空.");
                        }

                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm");
                        String reportTime = assemblyPlanExternalReport.getReportTime();
                        if (StringUtils.isNotBlank(reportTime)) {
                            apFromDb.setReportTime(sdf.parse(reportTime));
                        }

                        String batchOrderId = getBatchOrderId(apFromDb);
                        apFromDb.setReportTime(new Date());
                        apFromDb.setBatchOrderId(batchOrderId);
                        apFromDb.setReporterName(reportWorker);
                        apFromDb.setHasFinishReport("1");
                        save(apFromDb, NameSpaceEnum.AssemblyProcess);

                        String assemblyPlanId = assemblyPlan.getId();
                        String assemblyBatchNoId = assemblyBatchNo.getId();

                        handleDispatchOrderAndReportRecord(reportNum, null, "", apDispatchOrderId, assemblyPlanId, assemblyBatchNoId);

                        //生成管屏库存
                        int gpUnFinishCount = getGpUnFinishCount(assemblyPlanId, assemblyBatchNoId);
                        if (gpUnFinishCount == 0) {
                            assemblyBatchNo.setHasFinishReport("1");
                            assemblyBatchNo.setDecorationFinish("1");
                            assemblyBatchNo.setWeldingFinish("1");
                            save(assemblyBatchNo, NameSpaceEnum.AssemblyBatchNo);
                            updateAssemblyReportStatus(reportNum, assemblyPlan);
                        } else {
                            //单独更新管屏 装点、正面焊 反面焊完工状态
                            String gpZdAdnHjWg = "update DGMOMPTASSEMBLYBATCHNO set decorationFinish = case when (select count(*) from DGMOMPTASSEMBLYPROCESS where ASSEMBLYBATCHNOID = '" + assemblyBatchNoId + "' and HASFINISHREPORT = '1' and PROCESSGROUPCODE in ('S05')) = 1 then '1' else decorationFinish end,weldingFinish = case when (select count(*) from DGMOMPTASSEMBLYPROCESS where ASSEMBLYBATCHNOID = '" + assemblyBatchNoId + "' and HASFINISHREPORT = '1' and PROCESSGROUPCODE in ('S32','S33')) = 2 then '1' else weldingFinish end where id = '" + assemblyBatchNoId + "'";
                            sqlExecute(gpZdAdnHjWg);
                        }
                        externalReportDetails.addAll(assemblyPlanExternalReport.getReportParameters());
                    }
                    batchSave(externalReportDetails,NameSpaceEnum.AssemblyProcessLog);
                } catch (Exception e) {
                    result.put("code", 500);
                    result.put("msg", e.getMessage());
                    return result;
                }
                return result;
            }
        });
    }

    public void buildParamIfBatchReport(List<AssemblyBatchNoReport> assemblyBatchNo) {
        Optional<AssemblyBatchNoReport> abnr = assemblyBatchNo.stream().filter(x -> !CollectionUtils.isEmpty(x.getAssemblyProcess())).findAny();
        if (!abnr.isPresent()) {
            throw new RuntimeException("参数异常,未传大工序信息.");
        }
        AssemblyBatchNoReport assemblyBatchNoReport = abnr.get();
        List<AssemblyProcessReport> assemblyProcess = assemblyBatchNoReport.getAssemblyProcess();
        List<String> assemblyProcessIds = assemblyProcess.stream().map(AssemblyProcessReport::getId).collect(Collectors.toList());

        List<String> apProcessCodes = new ArrayList<>();
        for (String assemblyProcessId : assemblyProcessIds) {
            AssemblyProcess ap = getById(assemblyProcessId, NameSpaceEnum.AssemblyProcess, new BaseConverter<AssemblyProcess>() {
            });
            String apProcessCode = ap.getProcessCode();
            apProcessCodes.add(apProcessCode);

        }
        assemblyBatchNo.stream().filter(x -> CollectionUtils.isEmpty(x.getAssemblyProcess())).forEach(x -> {
            List<AssemblyProcessReport> assemblyProcessNew = getAssemblyProcessReports(x, apProcessCodes);
            x.setAssemblyProcess(assemblyProcessNew);
        });
    }

    public List<AssemblyProcessReport> getAssemblyProcessReports(AssemblyBatchNoReport assemblyBatchNoReport, List<String> apProcessCodes) {
        List<AssemblyProcess> aps = getManyByEntityFilter(NameSpaceEnum.AssemblyProcess, getEntityFilterExpress(Arrays.asList("assemblyBatchNoId", "processCode"), Arrays.asList(assemblyBatchNoReport.getId(), apProcessCodes), Arrays.asList(ExpressCompareType.Equal, ExpressCompareType.In)), new BaseConverter<AssemblyProcess>() {
        });
        if (CollectionUtils.isEmpty(aps)) {
            throw new RuntimeException("通过装配计划管屏ID[" + assemblyBatchNoReport.getId() + "],大工序编码[" + apProcessCodes.stream().collect(Collectors.joining(",")) + "],查无该管屏大工序数据!");
        }
        List<AssemblyProcessReport> assemblyProcessNew = new ArrayList<>();
        for (AssemblyProcess ap : aps) {
            AssemblyProcessReport apr = new AssemblyProcessReport();
            apr.setId(ap.getId());
            apr.setDispatchOrderId(ap.getDispatchOrderId());
            assemblyProcessNew.add(apr);
        }
        return assemblyProcessNew;
    }

    public void updateAssemblyReportStatus(int reportNum, AssemblyPlan assemblyPlan) {
        int dailyDischargeNum = assemblyPlan.getDailyDischargeNum().intValue();
        assemblyPlan.setReportNum(assemblyPlan.getReportNum() == null ? 0 : assemblyPlan.getReportNum() + reportNum);
        if (dailyDischargeNum < assemblyPlan.getReportNum().intValue()) {
            throw new RuntimeException("计划量[" + dailyDischargeNum + "]不足,小于当前已报工量[" + assemblyPlan.getReportNum().intValue() + "]");
        }
        assemblyPlan.setProductionStatus(dailyDischargeNum == assemblyPlan.getReportNum().intValue() ? "2" : "1");
        save(assemblyPlan, NameSpaceEnum.AssemblyPlan);
    }

    public int getGpUnFinishCount(String id, String batchNoReportId) {
        int gpUnFinishCount = bqlExecuteScalar(getGpUnFinishCount, Arrays.asList(NameSpaceEnum.AssemblyPlan, NameSpaceEnum.AssemblyBatchNo, NameSpaceEnum.AssemblyProcess), Arrays.asList("apId", "aboId"), Arrays.asList(id, batchNoReportId));
        return gpUnFinishCount;
    }

    public void qcTaskUpdate(Map<String, Set<String>> batchNo2DispatchOrderIds, List<String> qcTaskTypes) {
        if (!batchNo2DispatchOrderIds.isEmpty()) {
            String userId = CAFContext.current.getUserId();
            String userName = getUserNamesByIds(Arrays.asList(userId));
            for (String batchNo : batchNo2DispatchOrderIds.keySet()) {
                String updateQcTaskStatusBql = "update WeldQcTask.WeldQcTask set assemblyBatchNo = '" + batchNo + "',declaranter = '" + userName + "', declaranterId  = '" + userId + "', declarantTime = sysdate, dispatchWorker = '" + userName + "', dispatchWorkerId = '" + userId + "', dispatchTime = sysdate, TASKSTATUS = '2' where DISPATCHORDERID in (@doIds) and QCTASKTYPE in (@qcTaskTypes) and (TASKSTATUS = '11' or TASKSTATUS = '2')";
                int updateQcTaskStatusCount = bqlExecute(updateQcTaskStatusBql, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("doIds", "qcTaskTypes"), Arrays.asList(new ArrayList(batchNo2DispatchOrderIds.get(batchNo)), qcTaskTypes));
                logger.error("更新质检任务数量：" + updateQcTaskStatusCount);
            }

        }
    }

    public String getUserNamesByIds(List<String> userIds) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.GspUser.getNameSpace());
        List<IEntityData> iEntityDataList = lcp.query(getEntityFilterIn("ID", userIds));
        BaseConverter<User> userBaseConverter = new BaseConverter<User>() {
        };
        List<User> users = userBaseConverter.convertList(iEntityDataList);
        return users.isEmpty() ? "" : users.stream().map(User::getName).distinct().collect(Collectors.joining(","));
    }

    public void saveAssemblyLineEdgeLibrary(List<BdQcDetail> bdQcDetails, String workshopId, String jobNumber, String partsDrawingNumber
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
        String xbkId = save(lineEdgeLibraryGp, NameSpaceEnum.DGMOMGLLJEJKGLXBK);


        BdQcDetail bdQcDetail = new BdQcDetail();
        bdQcDetail.setBatchNo(batchNo);
        bdQcDetail.setBatchOrderId(batchOrderId);
        bdQcDetail.setXbkId(xbkId);
        bdQcDetails.add(bdQcDetail);
    }

    public Boolean addGpXbk(List<AssemblyBatchNoReport> assemblyBatchNo, String workShopId) {
        /*AssemblyProcessReport assemblyProcessReport = assemblyBatchNo.get(0).getAssemblyProcess().get(0);
        if (Objects.nonNull(assemblyProcessReport)) {
            List<AssemblyComponentReport> assemblyComponent = assemblyProcessReport.getAssemblyComponent();
            if (!CollectionUtils.isEmpty(assemblyComponent)) {
                AssemblyComponentReport assemblyComponentReport = assemblyComponent.get(0);
                String xbkIds = assemblyComponentReport.getXbkIds();
                if (!StringUtils.isEmpty(xbkIds)) {
                    *//*String xbkId = xbkIds.split(",")[0];
                    LineEdgeLibrary lineEdgeLibrary = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
                    });
                    LineEdgeLibrary lineEdgeLibraryGp = new LineEdgeLibrary();
                    BeanUtils.copyProperties(lineEdgeLibrary, lineEdgeLibraryGp);
                    lineEdgeLibraryGp.setMomMaterialState("0");
                    lineEdgeLibraryGp.setMomNumber(1);
                    lineEdgeLibraryGp.setId(null);
                    lineEdgeLibraryGp.setMomMaterialForm("2");
                    lineEdgeLibraryGp.setMomRelatedProcesses("装配");
                    lineEdgeLibraryGp.setWorkshopld(workShopId);
                    save(lineEdgeLibraryGp, NameSpaceEnum.DGMOMGLLJEJKGLXBK);*//*
                    return true;
                }
            }
        }*/
        return false;
    }

    @Override
    public List<ReportRecordVo2> reportRecord(String assemblyPlanId) {

        return beginBefSession(new CallBackReturn<List<ReportRecordVo2>>() {
            @Override
            public List<ReportRecordVo2> execute() {
                String sql = "select distinct do.BATCHNO batchNo,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,rr.MOMENDTIME reportDate,rrd.MOMCOMPLETEDQUANTNO reportQty,u.NAME_CHS userName from DGMOMPTASSEMBLYPLAN ap,DGMOMPTASSEMBLYBATCHNO bn,DGMOMPTASSEMBLYPROCESS pro,DGMOMPTDISPATCHORDER do, DGMOMPTDISPATCHORDERDETAIL dod,DGMOMPTDGMOMGLSCZXBZBG rr,DGMOMPTDGMOMHQYBZBGDMX rrd,GSPUSER u where ap.ID = bn.ASSEMBLYPLANID and bn.ID = pro.ASSEMBLYBATCHNOID and do.id = dod.DISPATCHORDERID and dod.ID = rr.MOMDISPATCHORDERDETAIL and do.id = rr.MOMDISPATCHORDER and rr.id = rrd.PARENTID and rrd.MOMEMPLOYEEID = u.ID and instr(pro.DISPATCHORDERID,do.id) > 0 ";
                sql += " and ap.id = '" + assemblyPlanId + "'";
                List<ReportRecordVo> reportRecordVos = sqlQuery(sql, new BaseConvertToList<ReportRecordVo>() {
                });
                List<ReportRecordVo2> result = new ArrayList<>();
                Map<String, List<ReportRecordVo>> batchNoMap = reportRecordVos.stream().collect(Collectors.groupingBy(r -> r.getBatchNo()));
                batchNoMap.forEach((k, v) -> {
                    ReportRecordVo2 build = new ReportRecordVo2();
                    build.setBatchNo(k);
                    build.setReportDate(DateFormatUtils.format(v.get(0).getReportDate(), "yyyy-MM-dd HH:mm:ss"));
                    build.setReportQty((int) v.stream().mapToDouble(r -> new BigDecimal(r.getReportQty()).doubleValue()).sum());

                    Map<String, List<ReportRecordVo>> collect = v.stream().collect(Collectors.groupingBy(x -> StringUtils.isEmpty(x.getUserName()) ? "" : x.getUserName()));
                    Map<String, String> map = toUserReportNumMap(collect);
                    build.setDetail(getDetail(map));
                    result.add(build);
                });
                return result;
            }
        });
    }

    @Override
    public void updateMaterialConsumption(String assemblyProcessId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (!checkExistByEntityFilter(getEntityFilter(Arrays.asList("assemblyProcessId"), Arrays.asList(assemblyProcessId)), NameSpaceEnum.AssemblyComponent)) {
                    checkExistById(assemblyProcessId, NameSpaceEnum.AssemblyProcess);
                    AssemblyProcess assemblyProcess = getById(assemblyProcessId, NameSpaceEnum.AssemblyProcess, new BaseConverter<AssemblyProcess>() {
                    });
                    String dispatchOrderId = assemblyProcess.getDispatchOrderId();
                    if (StringUtils.isNotBlank(dispatchOrderId)) {
                        saveMaterialConsumption(assemblyProcess.getId(), Arrays.asList(dispatchOrderId.split(",")));
                    }
                }
            }
        });
    }

    @Override
    public List<PartsReportStatus> partsReportStatus(String jobNumber, String partsDrawingNumber, String productionStatus) {
        return beginBefSession(new CallBackReturn<List<PartsReportStatus>>() {
            @Override
            public List<PartsReportStatus> execute() {
//                String sql = "select co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber, co.COMPONENTDRAWINGNUMBER componentDrawingNumber, co.COMPONENTDRAWINGNAME componentDrawingName, comp.ROUTELINE routeLine, comp.MRL mrl, comp.PLMGUIGE spec, comp.LEN len, cbo.BATCHNO batchNo, cbo.QTY qty, count(do.id) dispatchOrderQty, count(case when do.PRODUCTIONSTATUS = '2' then do.id else null end) dispatchOrderFinishQty from DGMOMPTCOMPONENTORDER co left join DGMOMPTCOMPONENTBATCHORDER cbo on co.id = cbo.COMPONENTORDERID left join DGMOMPTDGFGMCOMPONENT comp on co.COMPONENTGID = comp.ID left join DGMOMPTDISPATCHORDER do on cbo.id = do.BATCHCOMPONENTORDERID where 1=1 and (co.HASDELETED is null or co.HASDELETED = '0') and (cbo.HASDELETED is null or cbo.HASDELETED = '0') and (do.HASDELETED is null or do.HASDELETED = '0') and (comp.ISDELETE is null or comp.ISDELETE = '0') and comp.id is not null and cbo.id is not null and co.COMPONENTDRAWINGNUMBER != '无图' and co.JOBNUMBER = '"+ jobNumber +"' and co.PARTSDRAWINGNUMBER = '"+ partsDrawingNumber +"' group by co.JOBNUMBER, co.PARTSDRAWINGNUMBER, co.COMPONENTDRAWINGNUMBER, co.COMPONENTDRAWINGNAME, comp.ROUTELINE, comp.MRL, comp.PLMGUIGE, comp.LEN, cbo.QTY, cbo.BATCHNO";
                String sql = "select * from (select co.JOBNUMBER jobNumber, co.PARTSDRAWINGNUMBER partsDrawingNumber, co.COMPONENTDRAWINGNUMBER componentDrawingNumber, co.COMPONENTDRAWINGNAME componentDrawingName, comp.ZJLXH jlxh, comp.ROUTELINE routeLine, comp.MRL mrl, comp.PLMGUIGE spec, comp.LEN len, case when xbk.MOMBATCHNO is null and bhmx.MOMCODENUMBER is null then cbo.BATCHNO when xbk.MOMBATCHNO is not null then xbk.MOMBATCHNO else bhmx.MOMCODENUMBER end as  batchNo, cbo.QTY qty, count(do.id)                        dispatchOrderQty, count(case when do.PRODUCTIONSTATUS = '2' then do.id else null end) dispatchOrderFinishQty from DGMOMPTCOMPONENTORDER co left join DGMOMPTCOMPONENTBATCHORDER cbo on co.id = cbo.COMPONENTORDERID left join DGMOMPTDGMOMGLLJEJKGLXBK xbk on cbo.ID = xbk.MOMBATCHPRODUCTIONORDERID and xbk.MOMMATERIALFORM = '2' left join DGMOMPTDGMOMGLHQYSCZXBHBZMX bhmx on cbo.ID = bhmx.MOMCOMPONENTBATCHID left join DGMOMPTDGFGMCOMPONENT comp on co.COMPONENTGID = comp.ID left join DGMOMPTDISPATCHORDER do on cbo.id = do.BATCHCOMPONENTORDERID where 1 = 1 and (co.HASDELETED is null or co.HASDELETED = '0') and (cbo.HASDELETED is null or cbo.HASDELETED = '0') and (do.HASDELETED is null or do.HASDELETED = '0') and (comp.ISDELETE is null or comp.ISDELETE = '0') and comp.id is not null and cbo.id is not null and co.COMPONENTDRAWINGNUMBER != '无图' and co.JOBNUMBER = '" + jobNumber + "' and co.PARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' group by co.JOBNUMBER, co.PARTSDRAWINGNUMBER, co.COMPONENTDRAWINGNUMBER, co.COMPONENTDRAWINGNAME, comp.ROUTELINE, comp.MRL, comp.PLMGUIGE, comp.LEN, cbo.QTY, cbo.BATCHNO, xbk.MOMBATCHNO, bhmx.MOMCODENUMBER, comp.ZJLXH) where dispatchOrderQty != 0 order by jobNumber, partsDrawingNumber, jlxh, to_number(substr(batchNo, 0, instr(batchNo, '#') - 1))";
                List<PartsReportStatus> partsReportStatuses = sqlQuery(sql, new BaseConvertToList<PartsReportStatus>() {
                });
                for (PartsReportStatus partsReportStatus : partsReportStatuses) {
                    String processSql = "select PROCESSSERIALNUMBER processSerialNumber,PROCESSNAME processName,PROCESSNO processNo from (select do.JOBNUMBER, do.PARTSDRAWINGNUMBER, do.COMPONENTDRAWINGNUMBER, do.BATCHNO, do.PROCESSSERIALNUMBER, do.PROCESSNAME, do.PROCESSNO from DGMOMPTDISPATCHORDER do where do.JOBNUMBER = '" + jobNumber + "' and do.PARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' and do.COMPONENTDRAWINGNUMBER = '" + partsReportStatus.getComponentDrawingNumber() + "' and do.BATCHNO = '" + partsReportStatus.getBatchNo() + "' and do.PRODUCTIONSTATUS = '2' and do.PROCESSNO is not null and do.PROCESSSERIALNUMBER is not null order by to_number(do.PROCESSSERIALNUMBER) desc) where ROWNUM = 1";
                    List<ProcessDispatchOrder> processDispatchOrders = sqlQuery(processSql, new BaseConvertToList<ProcessDispatchOrder>() {
                    });
                    if (processDispatchOrders.isEmpty()) {
                        partsReportStatus.setCurrentProcess("派工单未生成");
                    } else {
                        ProcessDispatchOrder processDispatchOrder = processDispatchOrders.get(0);
                        partsReportStatus.setCurrentProcess(processDispatchOrder.getProcessSerialNumber() + "/" + processDispatchOrder.getProcessNo() + "/" + processDispatchOrder.getProcessName());
                    }
                }
                return partsReportStatuses.stream().sorted(Comparator.comparing(PartsReportStatus::getComponentDrawingNumber)).collect(Collectors.toList());
            }
        });
    }

    private Map<String, String> toUserReportNumMap(Map<String, List<ReportRecordVo>> collect) {
        Map<String, String> m = new HashMap<>();
        collect.forEach((k, v) -> {
            m.put(k, String.valueOf(v.stream().mapToDouble(x -> new BigDecimal(x.getReportQty()).setScale(2, RoundingMode.HALF_DOWN).doubleValue()).sum()));
        });
        return m;
    }

    private String getDetail(Map<String, String> map) {
        List<String> r = new ArrayList<>();
        map.forEach((k, v) -> {
            r.add(k + ":" + v);
        });
        return r.stream().collect(Collectors.joining(" ; "));
    }

    public void checkAssemblyBatchNoReport(AssemblyBatchNoReport assemblyBatchNoReport) {
        List<AssemblyProcessReport> assemblyProcess = assemblyBatchNoReport.getAssemblyProcess();
        if (CollectionUtils.isEmpty(assemblyProcess)) {
            throw new RuntimeException("参数异常,assemblyProcess为空.");
        }
        String assemblyBatchNoId = assemblyBatchNoReport.getId();
        checkExistById(assemblyBatchNoId, NameSpaceEnum.AssemblyBatchNo);
    }

    public void handleAssemblyProcess(AssemblyProcessReport process, String reportWorkers) {
        String assemblyProcessId = process.getId();
        AssemblyProcess apFromDb = getById(assemblyProcessId, NameSpaceEnum.AssemblyProcess, new BaseConverter<AssemblyProcess>() {
        });
        if (apFromDb == null) {
            throw new RuntimeException("通过assemblyProcessId[" + assemblyProcessId + "],查询不到装配工序.");
        }
        String batchOrderId = getBatchOrderId(apFromDb);
        apFromDb.setReportTime(new Date());
        apFromDb.setBatchOrderId(batchOrderId);
        apFromDb.setReporterName(reportWorkers);
        apFromDb.setHasFinishReport("1");
        save(apFromDb, NameSpaceEnum.AssemblyProcess);

        List<AssemblyComponentReport> assemblyComponent = process.getAssemblyComponent();
        if (!CollectionUtils.isEmpty(assemblyComponent)) {
            boolean anyNoneFeeding = assemblyComponent.stream().anyMatch(ac -> "0".equals(ac.getHasMatch()) || StringUtils.isEmpty(ac.getXbkIds()) || StringUtils.isEmpty(ac.getXbkQrCode()));
            if (anyNoneFeeding) {
//                throw new RuntimeException("请确认工序[" + apFromDb.getProcessGroupName() + "]是否都已完成上料.");
                logger.error("请确认工序[" + apFromDb.getProcessGroupName() + "]是否都已完成上料.");
            }
        }
    }

    public String getBatchOrderId(AssemblyProcess apFromDb) {
        String dispatchOrderIds = apFromDb.getDispatchOrderId();
        String dispatchOrderId = Optional.ofNullable(dispatchOrderIds).orElse("x").split(",")[0];
        DispatchOrder dispatchOrder = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>() {
        });
        String batchOrderId = Optional.ofNullable(dispatchOrder).map(DispatchOrder::getBatchComponentOrderId).orElse("");
        return batchOrderId;
    }

    public void handleXbk(List<AssemblyComponentReport> assemblyComponent) {
        for (AssemblyComponentReport assemblyComponentReport : assemblyComponent) {
            String xbkIds = assemblyComponentReport.getXbkIds();
            if (!StringUtils.isEmpty(xbkIds)) {
                Integer consumptionQty = assemblyComponentReport.getConsumptionQty();
                String hasMatch = assemblyComponentReport.getHasMatch();
                updateAndSaveXbk(Arrays.asList(xbkIds.split(",")), Arrays.asList("0", "1", "8", "7"));
            }
        }
    }

    public void handleDispatchOrderAndReportRecord(int reportNum, List<ReportWorker> reportWorkers
            , String lineId, String apDispatchOrderId
            , String id, String batchNoReportId
    ) {
        String[] splitDispatchOrderIds = apDispatchOrderId.split(",");
        List<String> dids = Arrays.stream(splitDispatchOrderIds).distinct().collect(Collectors.toList());
        DispatchOrder dispatchOrder = null;
        List<ReportRecord> reportRecords = new ArrayList<>();
        for (String dispatchOrderId : dids) {
            dispatchOrder = updateDispatchOrderForReport(reportNum, dispatchOrderId);
            if (Objects.nonNull(dispatchOrder)) {
                String dispatchOrderDetailId = updateDispatchOrderDetailForReport(reportNum, dispatchOrderId);
                ReportRecord reportRecord = new ReportRecord();
                reportRecord.setMomClassesId("");
                reportRecord.setMomCompletedQuantNo(String.valueOf(reportNum));
                reportRecord.setMomDispatchOrder(dispatchOrderId);
                reportRecord.setMomDispatchOrderDetail(dispatchOrderDetailId);
                reportRecord.setMomEndTime(new Date());
                reportRecord.setMomProductionLine(lineId);
                reportRecords.add(reportRecord);
            }
        }

        if (dispatchOrder != null) {
            boolean unGpFinishCount = getGpUnFinishCount(id, batchNoReportId) == 0;
            if (unGpFinishCount) {
                String batchComponentOrderId = dispatchOrder.getBatchComponentOrderId();
                ComponentBatchOrder componentBatchOrder = updateComponentBatchOrderForReport(reportNum, batchComponentOrderId);
                String componentOrderId = componentBatchOrder.getComponentOrderId();
                updateComponentOrderForReport(reportNum, componentOrderId);
            }
            ComponentBatchOrder componentBatchOrder = getById(dispatchOrder.getBatchComponentOrderId(), NameSpaceEnum.componentBatchOrder, new BaseConverter<ComponentBatchOrder>() {
            });
            for (ReportRecord reportRecord : reportRecords) {
                reportRecord.setMomComponentOrderId(componentBatchOrder.getComponentOrderId());
                String reportRecordId = save(reportRecord, NameSpaceEnum.DGMOMGLHQYSYMSCZXBZBG);
                reportRecordDetail(reportRecordId, reportWorkers);
            }
        }
    }

    public DispatchOrder updateDispatchOrderForReport(int reportNum, String dispatchOrderId) {
//        checkExistById(dispatchOrderId, NameSpaceEnum.dispatchOrder);
        DispatchOrder dispatchOrder = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>() {
        });
        if (Objects.nonNull(dispatchOrder)) {
            if (FINISH_STATUS.equals(dispatchOrder.getPlanStatus())) {
                throw new RuntimeException("通过id[" + dispatchOrderId + "],查询出该派工单已完工.");
            }

            dispatchOrder.setFinishedNum(dispatchOrder.getFinishedNum() == null ? new BigDecimal(reportNum) : dispatchOrder.getFinishedNum().add(new BigDecimal(reportNum)).setScale(2, BigDecimal.ROUND_HALF_DOWN));
            dispatchOrder.setProductionStatus(dispatchOrder.getFinishedNum().intValue() == dispatchOrder.getQty() ? "2" : "1");
            save(dispatchOrder, NameSpaceEnum.dispatchOrder);
            return dispatchOrder;
        }
        return null;
    }

    public ComponentBatchOrder updateComponentBatchOrderForReport(int reportNum, String batchComponentOrderId) {
        checkExistById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder);
        ComponentBatchOrder componentBatchOrder = getById(batchComponentOrderId, NameSpaceEnum.componentBatchOrder, new BaseConverter<ComponentBatchOrder>() {
        });
        if (FINISH_STATUS.equals(componentBatchOrder.getOrderStatus())) {
            throw new RuntimeException("通过id[" + batchComponentOrderId + "],查询出该分批订单已完工.");
        }
        componentBatchOrder.setFinishQty(componentBatchOrder.getFinishQty() == 0 ? reportNum : componentBatchOrder.getFinishQty() + reportNum);
        componentBatchOrder.setOrderStatus(componentBatchOrder.getQty().intValue() == componentBatchOrder.getFinishQty().intValue() ? "2" : "1");
        save(componentBatchOrder, NameSpaceEnum.componentBatchOrder);
        return componentBatchOrder;
    }

    public void updateComponentOrderForReport(int reportNum, String componentOrderId) {
        checkExistById(componentOrderId, NameSpaceEnum.componentOrder);
        ComponentOrder componentOrder = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
        });
        if (FINISH_STATUS.equals(componentOrder.getOrderStatus())) {
            throw new RuntimeException("通过id[" + componentOrderId + "],查询出该零件订单已完工.");
        }
        componentOrder.setFinishQty(componentOrder.getFinishQty() == null ? reportNum : componentOrder.getFinishQty() + reportNum);
        componentOrder.setOrderStatus(componentOrder.getQty().intValue() == componentOrder.getFinishQty().intValue() ? "2" : "1");
        save(componentOrder, NameSpaceEnum.componentOrder);
    }

    public String updateDispatchOrderDetailForReport(int reportNum, String dispatchOrderId) {
        DispatchDetail dispatchDetail = getOneByEntityFilter(NameSpaceEnum.dispatchOrderDetail, getEntityFilter(Arrays.asList("dispatchOrderId"), Arrays.asList(dispatchOrderId)), new BaseConverter<DispatchDetail>() {
        });
        if (FINISH_STATUS.equals(dispatchDetail.getReportStatus())) {
            throw new RuntimeException("通过派工单id[" + dispatchOrderId + "],查询出该派工单详情已完工.");
        }
        dispatchDetail.setReportQty(dispatchDetail.getReportQty() == null ? new BigDecimal(reportNum) : new BigDecimal(dispatchDetail.getReportQty().intValue() + reportNum));
        dispatchDetail.setReportStatus(dispatchDetail.getReportQty().intValue() == dispatchDetail.getDispatchNumber().intValue() ? "2" : "1");
        return save(dispatchDetail, NameSpaceEnum.dispatchOrderDetail);
    }

    public String reportRecord(int reportNum, String classesId, String lineId, String dispatchOrderDetailId, String dispatchOrderId, String componentOrderId/*, String xbkId*/) {
//        checkExistById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
//        LineEdgeLibrary lineEdgeLibrary = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
//        });
        ReportRecord reportRecord = new ReportRecord();
        reportRecord.setMomClassesId(classesId);
        reportRecord.setMomCompletedQuantNo(String.valueOf(reportNum));
        reportRecord.setMomDispatchOrder(dispatchOrderId);
        reportRecord.setMomDispatchOrderDetail(dispatchOrderDetailId);
        reportRecord.setMomComponentOrderId(componentOrderId);
        reportRecord.setMomEndTime(new Date());
        reportRecord.setMomProductionLine(lineId);
//        reportRecord.setMomTailCode(lineEdgeLibrary.getMomTubeCoilTailCode());
//        reportRecord.setMomHeaderCode(lineEdgeLibrary.getMomTubeCoilTopCode());
        String reportRecordId = save(reportRecord, NameSpaceEnum.DGMOMGLHQYSYMSCZXBZBG);
        return reportRecordId;
    }

    public void reportRecordDetail(String reportRecordId, List<ReportWorker> reportWorkers) {
        if (!CollectionUtils.isEmpty(reportWorkers)) {
            for (ReportWorker reportWorker : reportWorkers) {
                BigDecimal workerReportNum = reportWorker.getReportNum();
                String teamId = reportWorker.getTeamId();
                String reportWorkerId = reportWorker.getReportWorkerId();
                String insertReportRecordDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id, momcompletedquantno, momteamgroup, parentid, momemployeeid) values ('" + UUID.randomUUID() + "','" + workerReportNum.toString() + "','" + teamId + "','" + reportRecordId + "','" + reportWorkerId + "')";
                sqlExecute(insertReportRecordDetailSql);
            }
        }
    }

    public void updateAndSaveXbk(List<String> xbkIds, List<String> sourceMaterialForms) {
        for (String xbkId : xbkIds) {
            checkExistById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
            LineEdgeLibrary lineEdgeLibrary = getById(xbkId, NameSpaceEnum.DGMOMGLLJEJKGLXBK, new BaseConverter<LineEdgeLibrary>() {
            });
            if ("2".equals(lineEdgeLibrary.getMomMaterialState())) {
                logger.error("通过id[" + xbkId + "],查询出该库存已使用!");
            }
            Integer momNumber = lineEdgeLibrary.getMomNumber();
            if (momNumber == null || momNumber.intValue() != 1) {
                throw new RuntimeException("通过id[" + xbkId + "],查询出该库存数量[" + momNumber + "]异常!");
            }
            String momMaterialForm = lineEdgeLibrary.getMomMaterialForm();
            if (!sourceMaterialForms.contains(momMaterialForm)) {
                throw new RuntimeException("通过id[" + xbkId + "],查询出该库存类别不匹配!");
            }
            lineEdgeLibrary.setMomMaterialState("2");
            lineEdgeLibrary.setMomMaterialType(lineEdgeLibrary.getMomMaterialType());
            save(lineEdgeLibrary, NameSpaceEnum.DGMOMGLLJEJKGLXBK);
        }
    }

    public void updateAssemblyComponent(AssemblyXbk assemblyXbk, boolean withdraw) {
        String assemblyComponentId = assemblyXbk.getAssemblyComponentId();
        checkExistById(assemblyComponentId, NameSpaceEnum.AssemblyComponent);
        AssemblyComponent assemblyComponent = getById(assemblyComponentId, NameSpaceEnum.AssemblyComponent, new BaseConverter<AssemblyComponent>() {
        });
        if (withdraw) {
            assemblyComponent.setXbkIds("");
            assemblyComponent.setXbkQrCode("");
            assemblyComponent.setHasMatch("0");
        } else {
            assemblyComponent.setXbkIds(assemblyXbk.getXbkIds());
            assemblyComponent.setXbkQrCode(assemblyXbk.getQrCode());
            assemblyComponent.setHasMatch("1");
        }
        save(assemblyComponent, NameSpaceEnum.AssemblyComponent);
    }

    public LineEdgeLibrary getLineEdgeLibrary(String qrCode) {

        List<LineEdgeLibrary> librarys = getManyByEntityFilter(NameSpaceEnum.DGMOMGLLJEJKGLXBK, getEntityFilterWithOr(Arrays.asList("momTubeCoilTopCode", "momTubeCoilTailCode"), Arrays.asList(qrCode, qrCode), Arrays.asList(ExpressCompareType.Equal, ExpressCompareType.Equal)), new BaseConverter<LineEdgeLibrary>() {
        });
        if (librarys.isEmpty()) {
            throw new RuntimeException("通过二维码[" + qrCode + "],查无库存.");
        }
        List<LineEdgeLibrary> wgJhLibrary = librarys.stream().filter(l -> "0".equals(l.getMomMaterialState()) && assemblyMaterialForms.contains(l.getMomMaterialForm())).collect(Collectors.toList());
        if (wgJhLibrary.isEmpty()) {
            throw new RuntimeException("通过二维码[" + qrCode + "],未查出还未使用的机焊或弯管库存.");
        }
        if (wgJhLibrary.size() > 2) {
            throw new RuntimeException("通过二维码[" + qrCode + "],查出" + wgJhLibrary.size() + "个还未使用的机焊或弯管库存.");
        }
        LineEdgeLibrary result = new LineEdgeLibrary();
        LineEdgeLibrary wgLibrary = wgJhLibrary.stream().filter(l -> "1".equals(l.getMomMaterialForm())).findAny().orElse(null);
        Optional<LineEdgeLibrary> lineEdgeLibraryOptional = wgJhLibrary.stream().filter(l -> "0".equals(l.getMomMaterialForm())).findAny();
        if (!lineEdgeLibraryOptional.isPresent() && wgLibrary == null) {
            throw new RuntimeException("通过二维码[" + qrCode + "],未查出还未使用的机焊库存.");
        }
        LineEdgeLibrary jhLibrary = lineEdgeLibraryOptional.orElse(null);

        if (wgLibrary != null) {
            result.setMomJobNumber(wgLibrary.getMomJobNumber());
            result.setMomPartDrawingNumber(wgLibrary.getMomPartDrawingNumber());
            result.setMomComponentDrawingNo(wgLibrary.getMomComponentDrawingNo());
            result.setJhTime(wgLibrary.getMomCreateEditCreatedOn());
            result.setWgTime(wgLibrary.getMomCreateEditCreatedOn());
            result.setId(wgLibrary.getId());
            result.setMomTubeCoilTopCode(qrCode);
            result.setMomTubeCoilTailCode(qrCode);
            result.setComponentGid(wgLibrary.getComponentGid());
        } else if (jhLibrary != null) {
            result.setMomJobNumber(jhLibrary.getMomJobNumber());
            result.setMomPartDrawingNumber(jhLibrary.getMomPartDrawingNumber());
            result.setMomComponentDrawingNo(jhLibrary.getMomComponentDrawingNo());
            result.setJhTime(jhLibrary.getMomCreateEditCreatedOn());
            result.setWgTime(jhLibrary.getMomCreateEditCreatedOn());
            result.setId(jhLibrary.getId());
            result.setMomTubeCoilTopCode(qrCode);
            result.setMomTubeCoilTailCode(qrCode);
            result.setComponentGid(jhLibrary.getComponentGid());
        }
        return result;
    }

    public LineEdgeLibrary getLineEdgeLibrary(String qrCode, String jobNumber, String partsDrawingNumber) {

        List<LineEdgeLibrary> librarys = getManyByEntityFilter(NameSpaceEnum.DGMOMGLLJEJKGLXBK, getEntityFilter(Arrays.asList("MomBy3", "MomJobNumber", "MomComponentDrawingNo", "MomNumber"), Arrays.asList(qrCode, jobNumber, partsDrawingNumber, "0"), Arrays.asList(ExpressCompareType.Like, ExpressCompareType.Equal, ExpressCompareType.Equal, ExpressCompareType.NotEqual)), new BaseConverter<LineEdgeLibrary>() {
        });
        if (librarys.isEmpty()) {
            throw new RuntimeException("通过二维码[" + qrCode + "],查无库存.");
        }
        List<LineEdgeLibrary> wgJhLibrary = librarys.stream().filter(l -> "0".equals(l.getMomMaterialState()) && assemblyMaterialForms.contains(l.getMomMaterialForm())).collect(Collectors.toList());
        if (wgJhLibrary.isEmpty()) {
            throw new RuntimeException("通过二维码[" + qrCode + "],未查出还未使用的机焊或弯管库存.");
        }
        if (wgJhLibrary.size() > 2) {
            throw new RuntimeException("通过二维码[" + qrCode + "],查出" + wgJhLibrary.size() + "个还未使用的机焊或弯管库存.");
        }
        LineEdgeLibrary result = new LineEdgeLibrary();
        LineEdgeLibrary wgLibrary = wgJhLibrary.stream().filter(l -> "1".equals(l.getMomMaterialForm())).findAny().orElse(null);
        Optional<LineEdgeLibrary> lineEdgeLibraryOptional = wgJhLibrary.stream().filter(l -> "0".equals(l.getMomMaterialForm())).findAny();
        if (!lineEdgeLibraryOptional.isPresent() && wgLibrary == null) {
            throw new RuntimeException("通过二维码[" + qrCode + "],未查出还未使用的机焊库存.");
        }
        LineEdgeLibrary jhLibrary = lineEdgeLibraryOptional.orElse(null);

        if (wgLibrary != null) {
            result.setMomJobNumber(wgLibrary.getMomJobNumber());
            result.setMomPartDrawingNumber(wgLibrary.getMomPartDrawingNumber());
            result.setMomComponentDrawingNo(wgLibrary.getMomComponentDrawingNo());
            result.setJhTime(wgLibrary.getMomCreateEditCreatedOn());
            result.setWgTime(wgLibrary.getMomCreateEditCreatedOn());
            result.setId(wgLibrary.getId());
            result.setMomTubeCoilTopCode(qrCode);
            result.setMomTubeCoilTailCode(qrCode);
            result.setComponentGid(wgLibrary.getComponentGid());
        } else if (jhLibrary != null) {
            result.setMomJobNumber(jhLibrary.getMomJobNumber());
            result.setMomPartDrawingNumber(jhLibrary.getMomPartDrawingNumber());
            result.setMomComponentDrawingNo(jhLibrary.getMomComponentDrawingNo());
            result.setJhTime(jhLibrary.getMomCreateEditCreatedOn());
            result.setWgTime(jhLibrary.getMomCreateEditCreatedOn());
            result.setId(jhLibrary.getId());
            result.setMomTubeCoilTopCode(qrCode);
            result.setMomTubeCoilTailCode(qrCode);
            result.setComponentGid(jhLibrary.getComponentGid());
        }
        return result;
    }

    public String saveAssemblyPlan(LineAndDateParam productionLineAndDateRange
            , String componentOrderId, Integer dailyDischargeNum
            , LocalDate ld, ComponentOrder co, int i) {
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

    public void handleAssemblyRelated(List<AssemblyProcessToJk> assemblyProcessToJks, List<BdQcDetail> bdQcDetails
            , Map<String, Set<String>> batchNo2DispatchOrderIds
            , String assemblyPlanId, String partsPlanOrderId
            , String componentOrderId, String processSerialNumber
            , Integer dailyDischargeNum, LineAndDateParam productionLineAndDateRange) {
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
            String batchNo = assemblyBatchNo.getBatchNo();
            saveAssemblyLineEdgeLibrary(bdQcDetails, dispatchDetailForReport.getMomWorkshopld(), dispatchDetailForReport.getJobNumber(), dispatchDetailForReport.getPartsDrawingNumber()
                    , dispatchDetailForReport.getComponentDrawingNumber(), batchNo, dispatchDetailForReport.getBatchComponentOrderId()
            );
            List<AssemblyProcess> assemblyProcessesToDb = handleAssemblyProcess(v, assemblyBatchNo.getId());
            saveAssemblyComponents(assemblyProcessesToDb);

            for (AssemblyProcess assemblyProcess : assemblyProcessesToDb) {
                String processName = assemblyProcess.getProcessGroupName();
                String planId = assemblyProcess.getId();
                String jobNumber = dispatchDetailForReport.getJobNumber();
                String partsDrawingNumber = dispatchDetailForReport.getPartsDrawingNumber();
                String componentDrawingNumber = dispatchDetailForReport.getComponentDrawingNumber();
                assemblyProcessToJks.add(buildAssemblyProcessToJk(processName, planId, batchNo, jobNumber, partsDrawingNumber, componentDrawingNumber));
            }

            batchNo2DispatchOrderIds.put(batchNo, assemblyProcessesToDb.stream().flatMap(x -> Stream.of(x.getDispatchOrderId().split(","))).collect(Collectors.toSet()));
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

    private AssemblyProcessToJk buildAssemblyProcessToJk(String processName, String planId, String batchNo, String jobNumber, String partsDrawingNumber, String componentDrawingNumber) {
        AssemblyProcessToJk assemblyProcessToJk = new AssemblyProcessToJk();
        assemblyProcessToJk.setProcessName(processName);
        assemblyProcessToJk.setPlanId(planId);
        assemblyProcessToJk.setJobNumber(jobNumber);
        assemblyProcessToJk.setPartDrawingNumber(partsDrawingNumber);
        assemblyProcessToJk.setComponentDrawingNumber(componentDrawingNumber);
        assemblyProcessToJk.setBatchNumber(batchNo);
        return assemblyProcessToJk;
    }

    public List<String> getBatchNos(String componentOrderId, String processSerialNumber, Integer dailyDischargeNum) {
        List<Integer> batchNos = new ArrayList<>();
        List<DynamicResultRow> resultRows = bqlQuery(getBatchNoDispatchOrderDetail, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder, NameSpaceEnum.DgYjyStandardProcess, NameSpaceEnum.DGMOMGLLJJCSJGXGL)
                , Arrays.asList("componentOrderId", "processSerialNumber"), Arrays.asList(componentOrderId, Integer.parseInt(processSerialNumber)));
        if (CollectionUtils.isEmpty(resultRows)) {
            throw new RuntimeException("未找到还没计划的批次号,零件订单ID:[" + componentOrderId + "],热处理、水压工序序号[" + processSerialNumber + "].");
        }
        for (DynamicResultRow resultRow : resultRows) {
            batchNos.add(Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom((String) resultRow.get("batchNo"))));
        }
        Collections.sort(batchNos);
        batchNos = batchNos.subList(0, dailyDischargeNum);
        return batchNos.stream().map(i -> i + "#").collect(Collectors.toList());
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

    public String getAssemblyBatchNo(String partsPlanOrderId, String batchNo, String componentOrderId) {
        String sql = "select max(to_number(REGEXP_REPLACE(BATCHNO,'#',''))) curBatchNo from DGMOMPTASSEMBLYBATCHNO where partsPlanOrderId = '" + partsPlanOrderId + "'";
        Object o = sqlQuery(sql);
        int i = Objects.isNull(o) ? 0 : new BigDecimal(o.toString()).intValue();
        if (i > 0) {
            return (i + 1) + "#";
        }
        return batchNo + "#";
    }

    public int handleStartSequence(String componentOrderId) {
        ComponentOrder co = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
        });
        String componentDrawingNumber = co.getComponentDrawingNumber();
        String partOrderPlanId = co.getPartOrderPlanId();
        int componentOriginalStartSequence = 0;
        String componentOriginalSeqSql = "select ccl.drawing componentDrawingNumber, to_number(ccl.QTY) qty from DGMOMPTDGMOMGLCLFSCGL scgl, DGMOMPTDGFGMCOMPONENT ccl where scgl.SSBJID = ccl.SSBJGUID and (ccl.LJLB in ('管屏') or (ccl.LJLB in ('管件') and ccl.DRAWING like '%-0')) and scgl.ID = '" + partOrderPlanId + "' order by ccl.ZJLXH";
        List<ComponentOrder> componentOrders = sqlQuery(componentOriginalSeqSql, new BaseConvertToList<ComponentOrder>() {
        });
        for (ComponentOrder componentOrder : componentOrders) {
            if (componentOrder.getComponentDrawingNumber().equals(componentDrawingNumber)) {
                break;
            }
            componentOriginalStartSequence += componentOrder.getQty();
        }
        return componentOriginalStartSequence;
    }

    public void saveAssemblyComponents(List<AssemblyProcess> assemblyProcessesToDb) {
        for (AssemblyProcess assemblyProcess : assemblyProcessesToDb) {
            String assemblyProcessId = save(assemblyProcess, NameSpaceEnum.AssemblyProcess);
            String dispatchOrderId = assemblyProcess.getDispatchOrderId();
            String processGroupReport = assemblyProcess.getProcessGroupReport();
            List<String> dispatchIds = Arrays.asList(dispatchOrderId.split(","));
            saveMaterialConsumption(assemblyProcessId, dispatchIds);
        }
    }

    public void saveMaterialConsumption(String assemblyProcessId, List<String> dispatchIds) {
        String getAssemblyComponent = "select xh.MOMCOMPONENTID componentGid,xh.MOMSINGLENUMBER consumptionQty,comp.MOMCOMPONENTDRAWING componentDrawingNo from dispatchOrder.dispatchOrder do,DGMOMGLFGMJCSJWLXH.DGMOMGLFGMJCSJWLXH xh,DgFgmBzComponent.DgFgmBzComponent comp where do.id in (@dispatchOrderIds) and do.ROUTINGDETAILID = xh.MOMPROCESSROUTEDETAILID and xh.MOMCOMPONENTID = comp.ID and (do.HASDELETED is null or do.HASDELETED = '0') and (xh.MOMDATASTATE is null or xh.MOMDATASTATE = '0') and (comp.MOMDATASTATE is null or comp.MOMDATASTATE = 0)";
        List<AssemblyComponent> as = bqlQuery(getAssemblyComponent, Arrays.asList(NameSpaceEnum.dispatchOrder, NameSpaceEnum.DgFgmBzComponent, NameSpaceEnum.DGMOMGLFGMJCSJWLXH), new BaseConvertToList<AssemblyComponent>() {
        }, Arrays.asList("dispatchOrderIds"), Arrays.asList(dispatchIds));
        if (!as.isEmpty()) {
            as.stream().forEach(assemblyComponent -> assemblyComponent.setAssemblyProcessId(assemblyProcessId));
            batchSave(as, NameSpaceEnum.AssemblyComponent);
        } else {
            logger.error("通过派工单ID[" + dispatchIds + "],未查询出物料消耗!");
        }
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

    public String getProcessSerialNumber(String componentOrderId) {
        List<String> processNos = Arrays.asList("S511011300", "S511011301", "S511011200");
        String processSerialNumber = doGetProcessSerialNumber(componentOrderId, processNos);
        if (StringUtils.isBlank(processSerialNumber)) {
            processNos = Arrays.asList("S821101300", "S822011300", "S811051200", "S211011200");
            processSerialNumber = doGetProcessSerialNumber(componentOrderId, processNos);
        }
        return processSerialNumber;
    }

    public String doGetProcessSerialNumber(String componentOrderId, List<String> processNos) {
        String getDispatchOrderProcessXh = "select distinct do.PROCESSSERIALNUMBER processSerialNumber from " + NameSpaceEnum.componentOrder + "." + NameSpaceEnum.componentOrder + " co," + NameSpaceEnum.componentBatchOrder + "." + NameSpaceEnum.componentBatchOrder + " cbo," + NameSpaceEnum.dispatchOrder + "." + NameSpaceEnum.dispatchOrder + " do where co.id = cbo.COMPONENTORDERID and cbo.id = do.BATCHCOMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and (do.HASDELETED is null or do.HASDELETED = 0) and (do.PLANSTATUS is null or do.PLANSTATUS != 2) and do.qty = 1 and co.id = @componentOrderId and do.PROCESSNO in (@processNos) ";
        List<DynamicResultRow> resultRows = bqlQuery(getDispatchOrderProcessXh, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.dispatchOrder), Arrays.asList("componentOrderId", "processNos"), Arrays.asList(componentOrderId, processNos));
        String processSerialNumber = CollectionUtils.isEmpty(resultRows) ? "" : (String) resultRows.get(0).get("processSerialNumber");
        return processSerialNumber;
    }

    public void updateComponentOrder(ComponentOrder co, Integer dailyDischargeNum, int dateInterValDay) {
        Integer qty = co.getQty();
        Integer assemblyPlanNum = co.getAssemblyPlanNum() == null ? 0 : co.getAssemblyPlanNum();
        int cn = dailyDischargeNum * dateInterValDay + assemblyPlanNum;
        if (qty.intValue() < cn) {
            throw new RuntimeException("已排产量[" + assemblyPlanNum + "] 加上 日排产量[" + dailyDischargeNum + "] * 天数[" + dateInterValDay + "],已超过需求量[" + qty + "]!");
        }
        co.setAssemblyPlanNum(cn);
        co.setAssemblyPlanStatus(qty.intValue() == cn ? "2" : "1");
        save(co, NameSpaceEnum.componentOrder);
    }

    public void checkParam(LineAndDateParam productionLineAndDateRange, List<AssemblyPlanOrder> assemblyPlanOrders) {
        if (productionLineAndDateRange == null || CollectionUtils.isEmpty(assemblyPlanOrders)) {
            throw new RuntimeException("参数错误!");
        }

        String componentOrderId = assemblyPlanOrders.get(0).getComponentOrderId();
        ComponentOrder co = getById(componentOrderId, NameSpaceEnum.componentOrder, new BaseConverter<ComponentOrder>() {
        });
        IEntityData order = getById(co.getPartOrderPlanId(), NameSpaceEnum.DGMOMGLCLFSCGL);
        String hasModelRelation = (String) order.getValue("hasModelRelation");
        if ("0".equals(hasModelRelation)) {
            throw new RuntimeException("请先联系质检项目建模后再做装配计划!");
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

    public InterfaceConfig getIfcByCode(String urlCode) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
            List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
            }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
            if (resultList.size() == 1) {
                return resultList.get(0);
            } else {
                throw new RuntimeException("通过urlCode[" + urlCode + "],查询第三方接口配置出错!");
            }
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
}
