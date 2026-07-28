package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveResult;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity.Process;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * @author guozy
 * @title: ComponentOrderService
 * @projectName code
 * @Description TODO
 * @date 2023年10月10日 13:57
 */
public class ComponentOrderService extends BaseServiceImpl {
    private Logger logger = LoggerFactory.getLogger(ComponentOrderService.class);
    private String GP = "管屏";
    private String componentOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";

    private String partOrderPlanNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL";
    private String componentBatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder";

    private String dispatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";
    private String dgYjyStandardProcessNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess";

    private String processTemplateStandardBql = "select distinct mbmx.MOMPROCESSID processId,mbmx.MOMNEEDDISTRIBUTECONTROL xfjk,gycs.MOMPROCESSPARAMETERNAME processParameterName,mbmx.MOMSERIALNUMBER serialNumber " +
            " from DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMB gxmb left join DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMXB mbmx on gxmb.id = mbmx.PARENTID left join DGMOMGLLJBZGXMB.DGMOMGLLJGXGYCSB gycs  on mbmx.id = gycs.PARENTID left join DgYjyStandardProcess.DgYjyStandardProcess p  on mbmx.MOMPROCESSID = p.ID " +
            " where 1=1 and (gxmb.MOMDATASTATE is null or gxmb.MOMDATASTATE = '0') and (mbmx.MOMDATASTATE is null or mbmx.MOMDATASTATE = '0') and (gycs.MOMDATASTATE is null or gycs.MOMDATASTATE = '0') and gxmb.MOMTEMPLATETYPE = '1' and (gxmb.MOMLSABANDON = '0' or gxmb.MOMLSABANDON is null) and p.MOMAFFILIATEDFACTORY = @workShopId and gxmb.MOMPARTCATEGORY = @partTypeId and gxmb.MOMCOMPONENTCATEGORY = @componentTypeName ";

    private List<String> processTemplateStandardMetaId = Arrays.asList("9717922d-aec3-403d-a899-f395728bb066", "c2744734-4955-46ce-b6fe-f3906d72bbb5");

//    private List<String> processAndStandardMetaId = Arrays.asList("9717922d-aec3-403d-a899-f395728bb066","c2744734-4955-46ce-b6fe-f3906d72bbb5");

    public void generateComponentOrderAndDispatchOrder(List<ComponentOrderParam> componentOrderParams) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (!CollectionUtils.isEmpty(componentOrderParams)) {

                    for (ComponentOrderParam componentOrderParam : componentOrderParams) {
                        logger.error("排料生成订单、派工单参数：" + componentOrderParam);
                        String workShopId = componentOrderParam.getWorkShopId();
                        String jobNumber = componentOrderParam.getJobNumber();
                        String partsDrawingNumber = componentOrderParam.getPartsDrawingNumber();
                        String ljlb = componentOrderParam.getComponentType();
                        Integer qty = componentOrderParam.getQty();
                        Double momlength = componentOrderParam.getMomlength();
                        if (!StringUtils.hasText(workShopId) || !StringUtils.hasText(jobNumber) || !StringUtils.hasText(componentOrderParam.getPartsTypeId()) || !StringUtils.hasText(componentOrderParam.getMompljlbid()) || !StringUtils.hasText(componentOrderParam.getComponentType()) || !StringUtils.hasText(partsDrawingNumber) || qty == null || qty.intValue() < 0 || momlength == null || momlength < 0) {
                            throw new RuntimeException("参数错误.");
                        }

                        List<String> projectNames = new ArrayList<>();
                        List<String> partDrawingNames = new ArrayList<>();
                        setProjectNameAndPartDrawing(componentOrderParam, projectNames, partDrawingNames);

                        //零件订单  分批订单
                        ComponentOrderBe componentOrderBe = buildComponentOrder(componentOrderParam);
                        componentOrderBe.setProjectName(projectNames.isEmpty() ? "" : String.join(",", projectNames));
                        componentOrderBe.setPartsDrawingName(partDrawingNames.isEmpty() ? "" : String.join(",", partDrawingNames));

                        String componentOrderId = saveComponentOrder(componentOrderBe);
                        ComponentBatchOrderBe componentBatchOrderBe = buildComponentBatchOrder(componentOrderId, componentOrderParam, workShopId);
                        saveComponentBatchOrder(componentBatchOrderBe);
                        //派工单
                        generateDispatchOrder(componentBatchOrderBe, componentOrderParam, projectNames, partDrawingNames);
                    }
                }
            }
        });
    }

    public void setProjectNameAndPartDrawing(ComponentOrderParam componentOrderParam, List<String> projectNames, List<String> partDrawingNames) {
        String partOrderIds = componentOrderParam.getPartOrderIds();
        if (StringUtils.hasText(partOrderIds)) {
            IStandardLcp lcp = getLcp(partOrderPlanNameSpace);
            RetrieveResult retrieve = lcp.retrieve(Arrays.asList(partOrderIds.split(",")));
            HashMap<String, IEntityData> datas = retrieve.getDatas();
            if (!CollectionUtils.isEmpty(datas)) {
                for (String k : datas.keySet()) {
                    IEntityData entityData = datas.get(k);
                    String projectName = (String) entityData.getValue("momProjectName");
                    projectNames.add(projectName);
                    String partDrawingName = (String) entityData.getValue("momPartsDrawingName");
                    partDrawingNames.add(partDrawingName);
                }
            }
        }
    }

    public void generateDispatchOrder(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam, List<String> projectNames, List<String> partDrawingNames) {
        String workShopId = componentOrderParam.getWorkShopId();
        List<DynamicResultRow> resultRows = queryProcessTemplateStandardProcessIds(componentOrderParam.getPartsTypeId(), componentOrderParam.getComponentType(), workShopId);
        if (CollectionUtils.isEmpty(resultRows)) {
            logger.error("通过部件质量类型ID:{},零件类别{},工厂车间ID{},查询工序模板和工序为空!", componentOrderParam.getPartsTypeId(), componentOrderParam.getComponentType(), workShopId);
            throw new RuntimeException("通过部件质量类型ID:" + componentOrderParam.getPartsTypeId() + ",零件类别:" +
                    componentOrderParam.getComponentType() + ",工厂车间ID:" + workShopId + ",查询工序模板和工序为空!" );
        }

        Class<? extends ComponentOrderParam> aClass = componentOrderParam.getClass();
        for (DynamicResultRow resultRow : resultRows) {
            String processId = (String) resultRow.get("processId");
            String processParameterName = (String) resultRow.get("processParameterName");
            String serialNumber = (String) resultRow.get("serialNumber");
            String xfjk = (String) resultRow.get("xfjk");
            componentOrderParam.setSerialNumber(serialNumber);
            if (StringUtils.hasText(processParameterName)) {
                try {
                    logger.error("工艺参数名称: " + processParameterName);
                    String otherCode = Wg.getOtherCodeByDesc(processParameterName);
                    if (org.apache.commons.lang3.StringUtils.isEmpty(otherCode)) {
                        logger.error("工艺参数枚举对应为空: " + processParameterName);
                        continue;
                    }
                    Method declaredMethod = aClass.getDeclaredMethod("get" + otherCode.substring(0, 1).toUpperCase() + otherCode.substring(1));
                    String wgValue = (String) declaredMethod.invoke(componentOrderParam);
                    if (StringUtils.hasText(wgValue)) {
                        logger.error("工艺参数名称: " + processParameterName + ",值： " + wgValue);
                        saveDispatchByProcessId(componentBatchOrderBe, componentOrderParam, processId, projectNames, partDrawingNames,xfjk);
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } else {
                saveDispatchByProcessId(componentBatchOrderBe, componentOrderParam, processId, projectNames, partDrawingNames,xfjk);
            }
        }
    }

    public void saveDispatchByProcessId(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam, String processId, List<String> projectNames, List<String> partDrawingNames,String xfjk) {

        if (StringUtils.hasText(processId)) {
            Process process = getProcess(processId);
            if (process == null) {
                throw new RuntimeException("通过工序ID[" + processId + "],查询不到标准工序数据,请检查工序模板明细绑定的工序是否存在.");
            }
            DispatchOrderBe dispatchOrderBe = new DispatchOrderBe();
            dispatchOrderBe.setBatchNo(componentBatchOrderBe.getBatchNo());
            dispatchOrderBe.setXfjk(xfjk);
            dispatchOrderBe.setMomStockDemand(componentOrderParam.getMomStockDemand());
            dispatchOrderBe.setPartOrderPlanId(componentOrderParam.getPartOrderIds());
            dispatchOrderBe.setJobNumber(componentOrderParam.getJobNumber());
            dispatchOrderBe.setPartsDrawingNumber(componentOrderParam.getPartsDrawingNumber());
            dispatchOrderBe.setProcessSerialNumber(componentOrderParam.getSerialNumber());
            dispatchOrderBe.setMrl(componentOrderParam.getMommaterial());
            dispatchOrderBe.setComponentDrawingNumber(componentOrderParam.getComponentDrawingNumber());
            dispatchOrderBe.setComponentDrawingName(componentOrderParam.getComponentDrawingName());
            dispatchOrderBe.setProjectName(projectNames.isEmpty() ? "" : String.join(",", projectNames));
            dispatchOrderBe.setPartsDrawingName(partDrawingNames.isEmpty() ? "" : String.join(",", partDrawingNames));

            dispatchOrderBe.setMomWorkshopld(componentBatchOrderBe.getMomWorkshopld());
            dispatchOrderBe.setQty(componentBatchOrderBe.getQty());
            dispatchOrderBe.setBatchComponentOrderId(componentBatchOrderBe.getId());
            dispatchOrderBe.setProcessName(process.getMomProcessName());
            dispatchOrderBe.setProcessNo(process.getMomProcessCode());
            dispatchOrderBe.setProcessContent(process.getMomProcessContent());
            dispatchOrderBe.setQcPointType(StringUtils.isEmpty(process.getMomControlPoint()) ? "9" : process.getMomControlPoint());
            //材质 壁厚 外径比较
            setWorkHour(componentBatchOrderBe, componentOrderParam, process, dispatchOrderBe);

            saveDispatchOrder(dispatchOrderBe);
        }
    }

    public void saveDispatchOrder(DispatchOrderBe dispatchOrderBe) {
        IStandardLcp lcp = getLcp(dispatchOrderNameSpace);
        IEntityData iEntityData = lcp.retrieveDefault();
        dispatchOrderBe.setId(iEntityData.getID());
        LcpEntityDataUtils.generateByBe(iEntityData, dispatchOrderBe);
        lcp.save();
        logger.error("生成派工单完成...");
    }

    public Process getProcess(String processId) {
        IStandardLcp lcp = getLcp(dgYjyStandardProcessNameSpace);
        RespectiveRetrieveResult retrieve = lcp.retrieve(processId);
        if (retrieve == null || retrieve.getData() == null) {
            throw new RuntimeException("通过标准工序模板查询出的工序ID[" + processId + "],查询不到标准工序基础数据.");
        }
        IEntityData data = retrieve.getData();
        BaseConverter<Process> processBaseConverter = new BaseConverter<Process>() {
        };
        Process process = processBaseConverter.convert(data);
        return process;
    }

    private void setWorkHour(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam, Process process, DispatchOrderBe dispatchOrderBe) {
        List<ProcessTime> processTimes = process.getProcessTimes();
        if (!CollectionUtils.isEmpty(processTimes)) {
            String mommaterial = componentOrderParam.getMommaterial();
            BigDecimal wallThickness = componentBatchOrderBe.getWallThickness();
            BigDecimal outDiameter = componentBatchOrderBe.getOutDiameter();
            for (ProcessTime processTime : processTimes) {
                BigDecimal momod = processTime.getMomod();
                BigDecimal momsch = processTime.getMomsch();
                String mommaterialquality = processTime.getMommaterialquality();
                logger.error("外径壁厚材质比较: 工序配置:{},{},{};参数:{},{},{}", mommaterial, wallThickness, outDiameter
                        , mommaterialquality, momsch, momod);
                if (mommaterial.equalsIgnoreCase(mommaterialquality)
                        && (wallThickness.compareTo(momsch == null ? BigDecimal.ZERO : momsch) == 0)
                        && (outDiameter.compareTo(momod == null ? BigDecimal.ZERO : momod) == 0)
                ) {
                    dispatchOrderBe.setDiameter(outDiameter.toString());
                    dispatchOrderBe.setWallthick(wallThickness.toString());
                    dispatchOrderBe.setSingleManHour(!StringUtils.hasText(processTime.getMomtakttime()) ? BigDecimal.ZERO : new BigDecimal(processTime.getMomtakttime()));
                    dispatchOrderBe.setQuasiManHour(!StringUtils.hasText(processTime.getMomzjtime()) ? BigDecimal.ZERO : new BigDecimal(processTime.getMomzjtime()));
                    break;
                }
            }
        }
    }

    public List<DynamicResultRow> queryProcessTemplateStandardProcessIds(String partsTypeId, String componentType, String workShopId) {
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(processTemplateStandardBql, processTemplateStandardMetaId
                , new IDbParameter[]{
                        getBqlExecuter().makeInParam("partTypeId", partsTypeId),
                        getBqlExecuter().makeInParam("componentTypeName", componentType),
                        getBqlExecuter().makeInParam("workShopId", workShopId)
                });
        return resultRows;
    }

    public String saveComponentBatchOrder(ComponentBatchOrderBe componentBatchOrderBe) {
        IStandardLcp lcp = getLcp(componentBatchOrderNameSpace);
        IEntityData iEntityData = lcp.retrieveDefault();
        componentBatchOrderBe.setId(iEntityData.getID());
        LcpEntityDataUtils.generateByBe(iEntityData, componentBatchOrderBe);
        lcp.save();
        return componentBatchOrderBe.getId();
    }

    public String saveComponentOrder(ComponentOrderBe componentOrderBe) {
        IStandardLcp lcp = getLcp(componentOrderNameSpace);
        IEntityData iEntityData = lcp.retrieveDefault();
        componentOrderBe.setId(iEntityData.getID());
        LcpEntityDataUtils.generateByBe(iEntityData, componentOrderBe);
        lcp.save();
        return componentOrderBe.getId();
    }

    public String getWorkShopId(String shortCode) {
        EntityFilter filters = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition momWorkshopfilterCondition = new FilterCondition(0, "MomFactoryShortName", ExpressCompareType.Equal, shortCode, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(momWorkshopfilterCondition);
        filters.addFilterConditions(list);
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL");
        List<IEntityData> uniqueDataList = lcp.query(filters);
        if (uniqueDataList.isEmpty()) {
            return "";
        }
        return uniqueDataList.get(0).getID();
    }


    private ComponentOrderBe buildComponentOrder(ComponentOrderParam componentOrderParam) {
        ComponentOrderBe componentOrderBe = new ComponentOrderBe();
        componentOrderBe.setJobNumber(componentOrderParam.getJobNumber());
        componentOrderBe.setPartOrderPlanId(componentOrderParam.getPartOrderIds());
        componentOrderBe.setPartsDrawingNumber(componentOrderParam.getPartsDrawingNumber());
        componentOrderBe.setLjlb(componentOrderParam.getComponentType());
        componentOrderBe.setPfId(componentOrderParam.getPfId());
        componentOrderBe.setQty(componentOrderParam.getQty());
        componentOrderBe.setComponentDrawingNumber(componentOrderParam.getComponentDrawingNumber());
        componentOrderBe.setComponentDrawingName(componentOrderParam.getComponentDrawingName());
        componentOrderBe.setMomWorkshopld(componentOrderParam.getWorkShopId());
        componentOrderBe.setComponentOrderPid(getComponentOrderPid(componentOrderParam));
        componentOrderBe.setTubeLength(new BigDecimal(componentOrderParam.getMomlength()).intValue());
        componentOrderBe.setMommaterial(componentOrderParam.getMommaterial());
        componentOrderBe.setMomspecification(componentOrderParam.getMomspecification());
        componentOrderBe.setMompljlbid(componentOrderParam.getMompljlbid());
        componentOrderBe.setImportType(componentOrderParam.getImportType());
        return componentOrderBe;
    }

    public String getComponentOrderPid(ComponentOrderParam componentOrderParam) {
        String jobNumber = componentOrderParam.getJobNumber();
        String partsDrawingNumber = componentOrderParam.getPartsDrawingNumber();
        String componentDrawingNumber = componentOrderParam.getComponentDrawingNumber();
        IStandardLcp componentOrderLcp = LcpFactoryManagerUtils.createLcp(componentOrderNameSpace);
        List<IEntityData> componentOrders = componentOrderLcp.query(getEntityFilter(Arrays.asList("jobNumber","partsDrawingNumber","componentDrawingNumber","componentDrawingName"),Arrays.asList(jobNumber, partsDrawingNumber, componentDrawingNumber,GP),Arrays.asList(ExpressCompareType.Equal, ExpressCompareType.Equal, ExpressCompareType.Equal,ExpressCompareType.Like)));
        logger.error("通过工号:{},部件图号:{},零件图号:{},查询出零件订单数:{}",jobNumber,partsDrawingNumber,componentDrawingNumber,CollectionUtils.isEmpty(componentOrders) ? 0 : componentOrders.size());
        if (!CollectionUtils.isEmpty(componentOrders)) {
            for (IEntityData componentOrder : componentOrders) {
                String componentDrawingName = (String)componentOrder.getValue("componentDrawingName");
                logger.error("零件名称：{}",componentDrawingName);
                if (StringUtils.isEmpty(componentDrawingName)) {
                    throw new RuntimeException(String.format("通过工号:{%s},部件图号:{%s},零件图号:{%s},查询出包含管屏的零件名称为空!",jobNumber,partsDrawingNumber,componentDrawingNumber));
                }
                if (componentDrawingName.contains(GP)) {
                    return componentOrder.getID();
                }
            }
        }
        logger.error("未查询到管屏零件订单Id");
        return "";
    }

    private ComponentBatchOrderBe buildComponentBatchOrder(String componentOrderId, ComponentOrderParam componentOrderParam, String workShopId) {
        ComponentBatchOrderBe componentBatchOrderBe = new ComponentBatchOrderBe();
        componentBatchOrderBe.setComponentOrderId(componentOrderId);
        componentBatchOrderBe.setMomStockDemand(componentOrderParam.getMomStockDemand());
        componentBatchOrderBe.setMomDischargeId(componentOrderParam.getMompljlbid());
        componentBatchOrderBe.setComponentOrderIds(componentOrderId);
        componentBatchOrderBe.setLjlb(componentOrderParam.getComponentType());
        componentBatchOrderBe.setMomWorkshopld(workShopId);
        String momspecification = componentOrderParam.getMomspecification();
        componentBatchOrderBe.setMaterial(componentOrderParam.getMommaterial());
        componentBatchOrderBe.setSpecification(momspecification);
        componentBatchOrderBe.setLeftPolish(componentOrderParam.getMomleftpolish());
        componentBatchOrderBe.setLeftChamfer(componentOrderParam.getMomleftchamfer());
        componentBatchOrderBe.setLeftInsideBoring(componentOrderParam.getMomleftinsideboring());
        componentBatchOrderBe.setLeftWeld(componentOrderParam.getMomleftweld());
        componentBatchOrderBe.setLeftNecking(componentOrderParam.getMomleftnecking());

        componentBatchOrderBe.setRightPolish(componentOrderParam.getMomrightpolish());
        componentBatchOrderBe.setRightChamfer(componentOrderParam.getMomrightchamfer());
        componentBatchOrderBe.setRightInsideBoring(componentOrderParam.getMomrightinsideboring());
        componentBatchOrderBe.setRightWeld(componentOrderParam.getMomrightweld());
        componentBatchOrderBe.setRightNecking(componentOrderParam.getMomrightnecking());

        setOutDiameterWallThickness(componentBatchOrderBe, momspecification);

        componentBatchOrderBe.setLengthNum(new BigDecimal(String.valueOf(componentOrderParam.getMomlength())));
        Integer qty = componentOrderParam.getQty();
        componentBatchOrderBe.setQty(qty);
        componentBatchOrderBe.setComponetOrderQty(qty);
        componentBatchOrderBe.setImportType(componentOrderParam.getImportType());
        return componentBatchOrderBe;
    }

    private void setOutDiameterWallThickness(ComponentBatchOrderBe componentBatchOrderBe, String momspecification) {
        if (StringUtils.hasText(momspecification)) {
            logger.error(momspecification);
            //φ45×10 57x4
            String spec = momspecification.replaceAll("φ", "").replaceAll("Φ", "");
            String[] split = spec.replaceAll("×", "x").split("x");
            if (split.length == 2) {
                componentBatchOrderBe.setOutDiameter(new BigDecimal(split[0]));
                componentBatchOrderBe.setWallThickness(new BigDecimal(split[1]));
            }
        }
    }

}
