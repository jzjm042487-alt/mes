package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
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
    private String shortCode = "102";
    private String qgProcess = "切管";
    private String componentOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";
    private String componentBatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentBatchOrder";

    private String dispatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.dispatchOrder";
    private String dgYjyStandardProcessNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess";

    private String processTemplateStandardBql = "select distinct mbmx.MOMPROCESSID processId from DGMOMPTDGMOMGLLJBZGXMB gxmb ,DGMOMPTDGMOMGLLJBZGXMXB mbmx,DGMOMPTDGMOMGLLJGXGYCSB gycs "
            + " where gxmb.id = mbmx.PARENTID and mbmx.id = gycs.PARENTID and (gxmb.MOMDATASTATE is null or gxmb.MOMDATASTATE = '0') and (mbmx.MOMDATASTATE is null or mbmx.MOMDATASTATE = '0') and (gycs.MOMDATASTATE is null or gycs.MOMDATASTATE = '0') "
            + " and gxmb.MOMPARTCATEGORY = @partTypeId and gxmb.MOMCOMPONENTCATEGORY = @componentTypeName and gycs.MOMPROCESSPARAMETERNAME = @processName";

    private List<String> processTemplateStandardMetaId = Arrays.asList("9717922d-aec3-403d-a899-f395728bb066");

    public void generateComponentOrderAndDispatchOrder(List<ComponentOrderParam> componentOrderParams) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (!CollectionUtils.isEmpty(componentOrderParams)) {
                    String workShopId = getWorkShopId(shortCode);
                    for (ComponentOrderParam componentOrderParam : componentOrderParams) {
                        String jobNumber = componentOrderParam.getJobNumber();
                        String partsDrawingNumber = componentOrderParam.getPartsDrawingNumber();
                        String ljlb = componentOrderParam.getComponentType();
                        Integer qty = componentOrderParam.getQty();
                        Double momlength = componentOrderParam.getMomlength();
                        if (!StringUtils.hasText(jobNumber) || !StringUtils.hasText(partsDrawingNumber) || qty == null || qty.intValue() < 0 || momlength == null || momlength < 0) {
                            throw new RuntimeException("参数错误.");
                        }
                        //零件订单  分批订单
                        ComponentOrderBe componentOrderBe = buildComponentOrder(jobNumber, partsDrawingNumber, ljlb, qty, workShopId);
                        String componentOrderId = saveComponentOrder(componentOrderBe);
                        ComponentBatchOrderBe componentBatchOrderBe = buildComponentBatchOrder(componentOrderId, componentOrderParam, workShopId);
                        saveComponentBatchOrder(componentBatchOrderBe);
                        //派工单
                        generateDispatchOrder(componentBatchOrderBe, componentOrderParam);
                    }
                }
            }
        });
    }

    public void generateDispatchOrder(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam) {
        Class<? extends ComponentOrderParam> aClass = componentOrderParam.getClass();
        String qgProcessId = getQgProcessId();
        //切管 派工单
        saveDispatchByProcessId(componentBatchOrderBe,componentOrderParam,qgProcessId);
        for (Wg value : Wg.values()) {
            String otherCode = value.getOtherCode();
            try {
                Method declaredMethod = aClass.getDeclaredMethod("get" + otherCode.substring(0, 1).toUpperCase() + otherCode.substring(1));
                String wgValue = (String) declaredMethod.invoke(componentOrderParam);
                if (StringUtils.hasText(wgValue)) {
                    String processId = queryProcessTemplateStandardProcessId(value.getDesc(), wgValue, componentOrderParam.getPartsTypeId(), componentOrderParam.getComponentType());
                    saveDispatchByProcessId(componentBatchOrderBe, componentOrderParam, processId);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public String getQgProcessId() {
        IStandardLcp lcp = getLcp(dgYjyStandardProcessNameSpace);
        List<IEntityData> momProcessName = lcp.query(getEntityFilter(Arrays.asList("MomProcessName"), Arrays.asList(qgProcess)));
        return momProcessName == null ? "" : momProcessName.get(0).getID();
    }

    public void saveDispatchByProcessId(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam, String processId) {
        if (StringUtils.hasText(processId)) {
            Process process = getProcess(processId);
            DispatchOrderBe dispatchOrderBe = new DispatchOrderBe();
            dispatchOrderBe.setMomWorkshopld(componentBatchOrderBe.getMomWorkshopld());
            dispatchOrderBe.setQty(componentBatchOrderBe.getQty());
            dispatchOrderBe.setBatchComponentOrderId(componentBatchOrderBe.getId());
            dispatchOrderBe.setProcessName(process.getMomProcessName());
            dispatchOrderBe.setProcessNo(process.getMomProcessCode());
            dispatchOrderBe.setProcessContent(process.getMomProcessContent());
            //材质 壁厚 外径比较
            setWorkHour(componentBatchOrderBe, componentOrderParam, process, dispatchOrderBe);

            saveDispatchOrder(dispatchOrderBe);
        }
    }

    public void saveWgDispatchOrder(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam) {

    }

    public void saveDispatchOrder(DispatchOrderBe dispatchOrderBe) {
        IStandardLcp lcp = getLcp(dispatchOrderNameSpace);
        IEntityData iEntityData = lcp.retrieveDefault();
        dispatchOrderBe.setId(iEntityData.getID());
        LcpEntityDataUtils.generateByBe(iEntityData, dispatchOrderBe);
        lcp.save();
    }

    public Process getProcess(String processId) {
        IStandardLcp lcp = getLcp(dgYjyStandardProcessNameSpace);
        RespectiveRetrieveResult retrieve = lcp.retrieve(processId);
        if (retrieve == null) {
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

                if (mommaterial.equalsIgnoreCase(mommaterialquality)
                        && (wallThickness.compareTo(momod == null ? BigDecimal.ZERO : momod) == 0)
                        && (outDiameter.compareTo(momsch == null ? BigDecimal.ZERO : momsch) == 0)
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

    public String queryProcessTemplateStandardProcessId(String processName, String wgValue, String partsTypeId, String componentType) {
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(processTemplateStandardBql, processTemplateStandardMetaId
                , new IDbParameter[]{
                        getBqlExecuter().makeInParam("partTypeId", partsTypeId),
                        getBqlExecuter().makeInParam("componentTypeName", componentType),
                        getBqlExecuter().makeInParam("processName", processName)
                });
        return CollectionUtils.isEmpty(resultRows) ? "" : (String) resultRows.get(0).get("processId");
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


    private ComponentOrderBe buildComponentOrder(String jobNumber, String partsDrawingNumber, String ljlb, Integer qty, String workShopId) {
        ComponentOrderBe componentOrderBe = new ComponentOrderBe();
        componentOrderBe.setJobNumber(jobNumber);
        componentOrderBe.setPartsDrawingNumber(partsDrawingNumber);
        componentOrderBe.setLjlb(ljlb);
        componentOrderBe.setQty(qty);
        componentOrderBe.setMomWorkshopld(workShopId);
        return componentOrderBe;
    }

    private ComponentBatchOrderBe buildComponentBatchOrder(String componentOrderId, ComponentOrderParam componentOrderParam, String workShopId) {
        ComponentBatchOrderBe componentBatchOrderBe = new ComponentBatchOrderBe();
        componentBatchOrderBe.setComponentOrderId(componentOrderId);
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
        if (StringUtils.hasText(momspecification)) {
            logger.error(momspecification);
            //φ45×10
            String spec = momspecification.replaceAll("φ", "");
            String[] split = spec.split("×");
            if (split.length == 2) {
                componentBatchOrderBe.setOutDiameter(new BigDecimal(split[0]));
                componentBatchOrderBe.setWallThickness(new BigDecimal(split[1]));
            }
        }
        componentBatchOrderBe.setLengthNum(new BigDecimal(String.valueOf(componentOrderParam.getMomlength())));
        Integer qty = componentOrderParam.getQty();
        componentBatchOrderBe.setQty(qty);
        componentBatchOrderBe.setComponetOrderQty(qty);
        return componentBatchOrderBe;
    }
}
