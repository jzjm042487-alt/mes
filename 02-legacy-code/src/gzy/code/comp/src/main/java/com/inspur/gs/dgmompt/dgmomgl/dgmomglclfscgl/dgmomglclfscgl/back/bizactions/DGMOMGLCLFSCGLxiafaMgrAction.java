package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.exceptions.BefException;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.entity.exception.ExceptionLevel;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.IssuesOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;
import com.spire.ms.System.Exception;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DGMOMGLCLFSCGLxiafaMgrAction extends AbstractManagerAction<String> {
    private Logger logger = LoggerFactory.getLogger(DGMOMGLCLFSCGLxiafaMgrAction.class);
    private String id;
    private List<String> ORDER_TYPE = Arrays.asList("1", "2", "4", "5", "6", "7");
    private Date baseEndDate;
    private static final int TOP_LEVEL_CODE_LENGTH = 6;
    private static final int DEFAULT_IN_BATCH_NUM = 99999;
    private static final String DATE_FORMAT_PATTERN = "yyyy-MM-dd HH:mm:ss";
    private static final String F_103 = "103";
    private static final String F_102 = "102";
    private static final String F_106 = "106";
    private static final String F_104 = "104";
    private static final String F_201 = "201";
    private String queryPartsDrawingName = "select COMPNAME partsDrawingName,SUMWEIGHT sumWeight from DgFgmComponent.DgFgmComponent where DRAWING = @partsDrawingNumber and ISDELETE = 0 and SEQNO = '0' order by SSBJBB desc";

    private List<String> fgmEntityIds = Arrays.asList("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
    private IBqlExecuter bqlExecuter;

    private List<String> bomAndComponentEntityIds = Arrays.asList("7dc8c45e-c32a-4c4f-b172-884d936e2651", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa", "d49361e9-11d1-4eb2-b902-ffcaa628131a");
    private String queryComponentOrderBql = "select bom.MOMADVANCETIME advanceTime,bom.MOMPROCESSROUTEID processRouteId,bom.MOMBATCHQUANTITY batchQuantity,bom.MOMLOTQUANTITY lotQuantity, bom.MOMLEVELCODE levelCode,bom.MOMBOMID bomId,bom.MOMPBOMID pbomId,bom.MOMSSBJGUID ssbjGuid, bom.MOMBJGUID bjGuid,bom.momConversionQuantity conversionQuantity,bom.MOMCOMPONENTID materialId, bom.MOMCOMPONENTGID componentGid,comp.ROUTELINE routeLine,comp.SEQNO seqNumber,comp.COMPNAME componentDrawingName,comp.COMPCODE componentDrawingCode,comp.UDA2N orderType,comp.mrl MomBy3,comp.DRAWING componentDrawingNumber,comp.LJLB ljlb,comp.QTY qty,comp.SUMWEIGHT sumWeight,route.MOMFILENUMBERS craftFileNumber from DgFgmBom.DgFgmBom bom,DgFgmComponent.DgFgmComponent comp ,DgFgmProcessRoute.DgFgmProcessRoute route  where bom.MOMCOMPONENTGID = comp.id and bom.MOMBOMID = route.MOMBY10 and (comp.momVirtualPartStatus is null or comp.MomVirtualPartStatus = 1) and bom.MOMSSBJGUID = @ssbjguid order by TO_NUMBER(bom.MOMLEVELCODE)";
    private String drawing106 = "select distinct DRAWING partsDn from DGMOMPTDGFGMCOMPONENT where SEQNO = '0' and DRAWING != '%s' and DRAWING like '%s' and (ISDELETE = '0' or ISDELETE is null) and farm like '%s'";

    public DGMOMGLCLFSCGLxiafaMgrAction(IBEManagerContext managerContext, String id) {
        super(managerContext);
        this.id = id;
    }

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }


    /**
     * 部件订单计划下发,生成零件订单
     */
    @Override
    public synchronized void execute() {
        List<String> successDrawingNos = new ArrayList<>();
        List<String> failedDrawingNos = new ArrayList<>();
        List<String> failedReasons = new ArrayList<>();
        boolean xiafaWithSubOrder = false;
        String[] ids = id.split(",");
        List<String> listIds = Stream.of(ids).collect(Collectors.toList());
        /*List<String> newIds106Or104 = new ArrayList<>();
        createNewIf106Or104(ids, newIds106Or104);
        if (!CollectionUtils.isEmpty(newIds106Or104)) {
            xiafaWithSubOrder = true;
            listIds.addAll(newIds106Or104);
        }*/
        boolean anyXiafaSuccess = false;
        String currentDrawing = "";
        for (String s : listIds) {
            SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
            JpaTransaction tran = JpaTransaction.getTransaction();
            try {
                tran.begin(TransactionPropagation.REQUIRES_NEW);
                if (StringUtils.isNotEmpty(s)) {
                    IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
                    RespectiveRetrieveResult retrieve = lcp.retrieve(s);
                    IEntityData data = retrieve.getData();
                    String momProjectName = (String) data.getValue("momProjectName");
                    String momJobNumber = (String) data.getValue("momJobNumber");
                    String momPartsDrawingNumber = (String) data.getValue("momPartsDrawingNumber");
                    currentDrawing = momPartsDrawingNumber;
                    String momPartsDrawingName = (String) data.getValue("momPartsDrawingName");
                    String parentOrderId = (String) data.getValue("parentOrderId");
                    if (StringUtils.isBlank(momPartsDrawingName)) {
                        DynamicResultRow partsDrawingNameIfEmpty = getPartsDrawingNameIfEmpty(momPartsDrawingNumber);
                        if (partsDrawingNameIfEmpty != null) {
                            momPartsDrawingName = (String) partsDrawingNameIfEmpty.get("partsDrawingName");
                            String sumWeight = (String) partsDrawingNameIfEmpty.get("sumWeight");
                            data.setValue("momPartsDrawingName", momPartsDrawingName);
                            data.setValue("momTotalWeight", sumWeight);
                        }
                    }
                    String momPlanQtyStr = (String) data.getValue("momPlanQty");
                    String MomWorkshopId = (String) data.getValue("MomWorkshopld");
                    String momOrderStatus = (String) data.getValue("momOrderStatus");
                    if (!"WXF".equals(momOrderStatus)) {
                        throw new RuntimeException("部件下发异常,请刷新页面再重试！工号[" + momJobNumber + "],部件图号[" + momPartsDrawingNumber + "]");
                    }
                    baseEndDate = (Date) data.getValue("momTowerDate");
                    if (baseEndDate == null) {
                        baseEndDate = new Date();
                    }
                    int momPlanQty = Integer.parseInt(StringUtils.isBlank(momPlanQtyStr) ? "1" : momPlanQtyStr);
//                    String ssbjguid = ComponentOrderServiceImpl.getInstance().querySsbjguidByPartDrawingNumber(momPartsDrawingNumber);
                    IEntityData entityDataComp = ComponentOrderServiceImpl.getInstance().queryComponentDataByPartDrawingNumber(momPartsDrawingNumber);
                    if (Objects.isNull(entityDataComp)) {
                        // . ：子订单批量下发
                        if (xiafaWithSubOrder || momPartsDrawingNumber.contains(".") || StringUtils.isNotBlank(parentOrderId)) {
                            buildFailedMsg(failedDrawingNos, failedReasons, momPartsDrawingNumber, "零件清单未找到");
                            continue;
                        } else {
                            throw new RuntimeException(String.format("通过部件图号[%s]、seqNo[%s]、jlxh[%s],查询出所属部件GUID为空!", momPartsDrawingNumber, "0", "1"));
                        }
                    }
                    String ssbjguid = (String) entityDataComp.getValue("SsbjGuid");
                    String ssbjbb = (String) entityDataComp.getValue("Ssbjbb");

                    List<ComponentOrder> resultRows = queryDynamicResultRows(ssbjguid);
                    if (resultRows.isEmpty()) {
                        if (xiafaWithSubOrder || momPartsDrawingNumber.contains(".") || StringUtils.isNotBlank(parentOrderId)) {
                            buildFailedMsg(failedDrawingNos, failedReasons, momPartsDrawingNumber, "零件清单未找到");
                            continue;
                        } else {
                            throw new RuntimeException(String.format("通过所属部件GUID[%s],查不到数据!", ssbjguid));
                        }
                    }
                    String factoryShortName = getFactoryShortName(MomWorkshopId);
                    boolean success = generateComponentsOrder(parentOrderId, xiafaWithSubOrder, factoryShortName
                            , new IssuesOrder(s, momProjectName, momJobNumber, momPartsDrawingNumber
                                    , momPartsDrawingName, (String) data.getValue("MomWorkshopld")
                                    , momPlanQty)
                            , resultRows, ssbjguid);
                    if (!success) {
                        continue;
                    }
                    data.setValue("ssbjId", ssbjguid);
                    data.setValue("momOrderStatus", "2");
                    data.setValue("upgradedLog", ssbjbb);
                    if (F_103.equals(factoryShortName)) {
                        data.setValue("workshopSection", "1");
                    }
                    lcp.save();
                    successDrawingNos.add(momPartsDrawingNumber);
                }
                tran.commit();
                anyXiafaSuccess = true;
            } catch (Throwable e) {
                tran.rollback();
                e.printStackTrace();
                buildFailedMsg(failedDrawingNos, failedReasons, currentDrawing, e.getMessage());
            } finally {
                SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
            }
        }
        if (!anyXiafaSuccess) {
            if (failedDrawingNos.isEmpty()) {
                throw new BefException("10002", "下发失败!", new Exception("所有部件订单下发失败,请检查工艺数据!"), ExceptionLevel.Error);
            } else {
                throw new BefException("10002", "下发失败!", new Exception("下发失败部件图号[" + String.join(",", failedDrawingNos) + "];  下发失败原因[" + String.join(" , ", failedReasons) + "]"), ExceptionLevel.Error);

            }
        }
        super.setResult("下发成功部件图号:[" + String.join(",", successDrawingNos) + "];  " + (failedDrawingNos.isEmpty() ? "" : "下发失败部件图号[" + String.join(",", failedDrawingNos) + "];  下发失败原因[" + String.join(" , ", failedReasons) + "]"));
    }

    private void buildFailedMsg(List<String> failedDrawingNos, List<String> failedReasons, String momPartsDrawingNumber, String reason) {
        failedDrawingNos.add(momPartsDrawingNumber);
        failedReasons.add(reason);
    }

    public void createNewIf106Or104(String[] ids, List<String> newIds106) {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRES_NEW);
            IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
            for (String s : ids) {
                IEntityData data = getPartOrderEntityData(s);
                String MomWorkshopId = (String) data.getValue("MomWorkshopld");
                String factoryShortName = getFactoryShortName(MomWorkshopId);
                if (is104Or106(factoryShortName)) {
                    //1：未下发
                    List<String> subOrderIds = ComponentOrderServiceImpl.getInstance().getSubOrderIds(s, "1");
                    newIds106.addAll(subOrderIds);
                    String momPartsDrawingNumber = (String) data.getValue("momPartsDrawingNumber");
                    String momJobNumber = (String) data.getValue("momJobNumber");
                    if (momPartsDrawingNumber.endsWith("MX")) {
                        IEntityData entityData = ComponentOrderServiceImpl.getInstance().queryComponentDataByPartDrawingNumber(momPartsDrawingNumber);
                        String oneOfssbjbb = entityData == null ? "" : (String) entityData.getValue("Ssbjbb");
                        if (StringUtils.isNotBlank(oneOfssbjbb)) {
                            List<PartsDrawingNumber> partsDrawingNumbers = ComponentOrderServiceImpl.getInstance()
                                    .sqlQuery(String.format(drawing106, momPartsDrawingNumber, is104Or106(factoryShortName) ? momPartsDrawingNumber.replaceAll("MX", ".%MX") : momPartsDrawingNumber.replaceAll("MX", "%MX"), "%" + factoryShortName + "%"), new BaseConvertToList<PartsDrawingNumber>() {
                                    });
                            if (!CollectionUtils.isEmpty(partsDrawingNumbers)) {
                                for (PartsDrawingNumber partsDrawingNumber : partsDrawingNumbers) {
                                    String partsDn = partsDrawingNumber.getPartsDn();
                                    IEntityData partsOrderByDrawingNumber = ComponentOrderServiceImpl.getInstance().getPartsOrderByDrawingNumber(momJobNumber, partsDn, MomWorkshopId);
                                    if (Objects.isNull(partsOrderByDrawingNumber)) {
                                        String newId106 = ComponentOrderServiceImpl.getInstance().createNewPartsOrder(lcp, partsDn, s);
                                        newIds106.add(newId106);
                                    } else {
                                        String preNewId = partsOrderByDrawingNumber.getID();
                                        if (Objects.isNull(partsOrderByDrawingNumber.getValue("parentOrderId")) || StringUtils.isBlank((String) partsOrderByDrawingNumber.getValue("parentOrderId"))) {
                                            RespectiveRetrieveResult retrieve = lcp.retrieve(preNewId);
                                            IEntityData preUpdateParentId = retrieve.getData();
                                            preUpdateParentId.setValue("parentOrderId", s);
                                            lcp.save();
                                        }
                                        String os = (String) partsOrderByDrawingNumber.getValue("momOrderStatus");
                                        if (("1".equals(os) || "WXF".equals(os)) && !newIds106.contains(preNewId)) {
                                            newIds106.add(preNewId);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        }

    }

    private boolean is104Or106(String factoryShortName) {
        return F_104.equals(factoryShortName) || F_106.equals(factoryShortName) || F_201.equals(factoryShortName);
    }

    public IEntityData getPartOrderEntityData(String s) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        RespectiveRetrieveResult retrieve = lcp.retrieve(s);
        IEntityData data = retrieve.getData();
        return data;
    }

    public DynamicResultRow getPartsDrawingNameIfEmpty(String partsDrawingNumber) {
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryPartsDrawingName, fgmEntityIds, getBqlExecuter().makeInParam("partsDrawingNumber", partsDrawingNumber));
        return resultRows != null && !resultRows.isEmpty() ? resultRows.get(0) : null;
    }

    public String getFactoryShortName(String momWorkshopId) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL");
        RespectiveRetrieveResult retrieve = lcp.retrieve(momWorkshopId);
        IEntityData data = retrieve.getData();
        String factoryShortName = (String) data.getValue("MomFactoryShortName");
        return factoryShortName;
    }

    /**
     * 部件下发
     *
     * @param factoryShortName factoryShortName
     * @param issuesOrder      下发订单参数
     * @param componentOrders  生成订单
     */
    public boolean generateComponentsOrder(String parentOrderId, boolean xiafaWithSubOrder, String factoryShortName, IssuesOrder issuesOrder
            , List<ComponentOrder> componentOrders, String ssbjguid) {
        String idR = issuesOrder.getIdR();
        List<ComponentOrderBe> componentOrderBes = new ArrayList<>();
        List<BatchComponentOrderBe> batchComponentOrderBes = new ArrayList<>();
        int count = (int) componentOrders.stream().map(ComponentOrder::getLevelCode).distinct().count();
        int size = componentOrders.size();
        logger.error("count:{},size:{}", count, size);
        if (count != size) {
            if (xiafaWithSubOrder || issuesOrder.getMomPartsDrawingNumber().contains(".") || StringUtils.isNotBlank(parentOrderId)) {
                logger.error("xiafaWithSubOrder:{},momPartsDrawingNumber:{},parentOrderId:{}", xiafaWithSubOrder, issuesOrder.getMomPartsDrawingNumber(), parentOrderId);
                return false;
            } else {
                throw new RuntimeException("层级码(levelCode)重复,请联系管理员处理;工号[" + issuesOrder.getMomJobNumber() + "],部件图号[" + issuesOrder.getMomPartsDrawingNumber() + "]");
            }
        }
        Map<String, String> levelCode2ComponentGid = componentOrders.stream().collect(Collectors.toMap(ComponentOrder::getLevelCode, ComponentOrder::getComponentGid));
        Map<String, String> levelCode2ComponentOrderId = new HashMap<>();
        for (int i = 0; i < componentOrders.size(); i++) {
            ComponentOrder componentOrder = componentOrders.get(i);
            String componentDrawingNumber = componentOrder.getComponentDrawingNumber();
            if (StringUtils.isNotEmpty(componentDrawingNumber)) {
                validComponentOrder(componentOrder, issuesOrder.getMomPartsDrawingNumber(), factoryShortName);
                ComponentOrderBe componentOrderBe = new ComponentOrderBe();
                String levelCode = componentOrder.getLevelCode();
                buildCommonComponentBe(componentOrderBe, componentOrder, issuesOrder);
                levelCode2ComponentOrderId.put(levelCode, componentOrderBe.getId());
                String pLevelCode = levelCode.substring(0, levelCode.length() - 4);
                String pGid = levelCode2ComponentGid.get(pLevelCode);
                componentOrderBe.setComponentPgid(pGid);
                componentOrderBe.setComponentGid(componentOrder.getComponentGid());
                componentOrderBe.setRouteLine(componentOrder.getRouteLine());
                componentOrderBe.setMomWorkshopLd(issuesOrder.getMomWorkshopld());
                componentOrderBe.setAdvanceTime(componentOrder.getAdvanceTime());
                componentOrderBe.setInBatchNum(StringUtils.isEmpty(componentOrder.getLotQuantity()) ? DEFAULT_IN_BATCH_NUM : Integer.parseInt(componentOrder.getLotQuantity()));
//                componentOrderBe.setComponentOrderPid(levelCode2ComponentOrderId.get(pLevelCode));
                componentOrderBes.add(componentOrderBe);
            }
        }
        handleMrp(componentOrderBes);
        if (F_103.equals(factoryShortName)) {
            handleDivideBatch(componentOrderBes, batchComponentOrderBes);
        } else {
            handleCombinedBatch(componentOrderBes, batchComponentOrderBes);
        }
        String outSourcingDrawingMsg = issuesOrder.getMomJobNumber() + "-" + issuesOrder.getMomPartsDrawingNumber();
        boolean outSourcingPlanToUpdate = ComponentOrderServiceImpl.getInstance().getOutSourcingPlanCount(outSourcingDrawingMsg) > 0;
        ComponentOrderServiceImpl.getInstance().saveComponentOrderAndBatchOrder(outSourcingPlanToUpdate, componentOrderBes, batchComponentOrderBes);
        if (F_103.equals(factoryShortName)) {
            //工段计划
            ComponentOrderServiceImpl.getInstance().workshopSection(idR, ssbjguid, componentOrderBes.get(0).getMomWorkshopLd());
        }
        return true;
    }

    /**
     * 处理分批
     *
     * @param componentOrderBes      生成订单
     * @param batchComponentOrderBes 分批订单
     */
    public void handleDivideBatch
    (List<ComponentOrderBe> componentOrderBes, List<BatchComponentOrderBe> batchComponentOrderBes) {
        componentOrderBes.forEach(componentOrderBe -> componentOrderBe.setConversionQuantity(1));
        List<ComponentOrderBe> divideBatchCos = componentOrderBes.stream().filter(componentOrderBe -> componentOrderBe.getComponentDrawingNumber().endsWith("-0") && componentOrderBe.getConversionQuantity() != null && componentOrderBe.getQty().intValue() > componentOrderBe.getConversionQuantity().intValue()).collect(Collectors.toList());
        List<ComponentOrderBe> normalCos = componentOrderBes.stream().filter(componentOrderBe -> (!componentOrderBe.getComponentDrawingNumber().endsWith("-0")) || (componentOrderBe.getComponentDrawingNumber().endsWith("-0") && componentOrderBe.getQty().intValue() <= componentOrderBe.getConversionQuantity().intValue())).collect(Collectors.toList());
        //103部件下发：
        //管屏（-0）需要分批，根据用量分批
        //工艺设计数量：BOM管理  ->  用量
        divideBatchCos.forEach(componentOrderBe -> {
            int qty = componentOrderBe.getQty();
            //管屏
            //根据用量分批
            Integer conversionQuantity = componentOrderBe.getConversionQuantity();
            int divide = qty / conversionQuantity;
            int remainder = qty % conversionQuantity;

            for (int i = 0; i < divide; i++) {
                componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
                BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                batchComponentOrderBe.setBatchNo(i + 1 + "#");
                batchComponentOrderBe.setQty(conversionQuantity);
                batchComponentOrderBes.add(batchComponentOrderBe);
            }

            if (remainder > 0) {
                componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
                BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                batchComponentOrderBe.setBatchNo(1 + "#");
                batchComponentOrderBe.setQty(remainder);
                batchComponentOrderBes.add(batchComponentOrderBe);
            }

        });

        normalCos.forEach(componentOrderBe -> {
            int qty = componentOrderBe.getQty();
            componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
            BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "2");
            batchComponentOrderBe.setBatchNo(1 + "#");
            batchComponentOrderBe.setQty(qty);
            batchComponentOrderBes.add(batchComponentOrderBe);
        });
    }

    /**
     * 合批处理
     *
     * @param componentOrderBes      生成订单
     * @param batchComponentOrderBes 分批订单
     */
    public void handleCombinedBatch
    (List<ComponentOrderBe> componentOrderBes, List<BatchComponentOrderBe> batchComponentOrderBes) {
        List<ComponentOrderBe> fp = componentOrderBes.stream().filter(componentOrderBe -> componentOrderBe.getInBatchNum() != DEFAULT_IN_BATCH_NUM).collect(Collectors.toList());
        List<ComponentOrderBe> hp = componentOrderBes.stream().filter(componentOrderBe -> componentOrderBe.getInBatchNum() == DEFAULT_IN_BATCH_NUM).collect(Collectors.toList());

        //相同的物料ID 文件号 , 先和(分组),再根据合批数 分批;
        Map<String, List<ComponentOrderBe>> inCombineBatch = hp.stream().collect(Collectors.groupingBy(co -> co.getMaterialId() + "," + co.getCraftFileNumber()));
        inCombineBatch.forEach((k, v) -> {
            ComponentOrderBe componentOrderBe = v.get(0);
            int inBatchNum = componentOrderBe.getInBatchNum();
            int tmp = inBatchNum;
            int batchNo = 0;
            List<String> inCombineBatchComponentOrderIds = new ArrayList<>();
            for (int i = 0; i < v.size(); i++) {
                ComponentOrderBe cob = v.get(i);
                inCombineBatchComponentOrderIds.add(cob.getBaseLevelCode());
                int qty = cob.getQty();
                tmp -= qty;
                if (i == v.size() - 1) {
                    if (tmp <= 0) {
                        setInCombineBatchComponentOrderIds(inCombineBatchComponentOrderIds, cob);
                        BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(cob, "2");
                        batchComponentOrderBe.setBatchNo(++batchNo + "#");
                        batchComponentOrderBe.setQty(qty);
                        batchComponentOrderBes.add(batchComponentOrderBe);
                    } else {
                        setInCombineBatchComponentOrderIds(inCombineBatchComponentOrderIds, cob);
                        BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(cob, "2");
                        batchComponentOrderBe.setQty(inBatchNum - tmp);
                        batchComponentOrderBe.setBatchNo(++batchNo + "#");
                        batchComponentOrderBes.add(batchComponentOrderBe);
                    }
                } else {
                    if (tmp <= 0) {
                        setInCombineBatchComponentOrderIds(inCombineBatchComponentOrderIds, cob);
                        BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(cob, "2");
                        batchComponentOrderBe.setBatchNo(++batchNo + "#");
                        batchComponentOrderBe.setQty(inBatchNum);
                        batchComponentOrderBes.add(batchComponentOrderBe);
                        tmp += inBatchNum;
                    }
                }
            }
        });
        //103部件下发：
        //管屏（-0）需要分批，根据用量分批
        //工艺设计数量：BOM管理  ->  用量
        fp.forEach(componentOrderBe -> {
            int qty = componentOrderBe.getQty();
            //管屏
            //根据用量分批
            Integer conversionQuantity = componentOrderBe.getInBatchNum();
            int divide = qty / conversionQuantity;
            int remainder = qty % conversionQuantity;
            for (int i = 0; i < divide; i++) {
                componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
                BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                batchComponentOrderBe.setBatchNo(i + 1 + "#");
                batchComponentOrderBe.setQty(conversionQuantity);
                batchComponentOrderBes.add(batchComponentOrderBe);
            }
            if (remainder > 0) {
                componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
                BatchComponentOrderBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                batchComponentOrderBe.setBatchNo(1 + "#");
                batchComponentOrderBe.setQty(remainder);
                batchComponentOrderBes.add(batchComponentOrderBe);
            }
        });
    }

    private void setInCombineBatchComponentOrderIds
            (List<String> inCombineBatchComponentOrderIds, ComponentOrderBe cob) {
        cob.setInCombineBatchComponentOrderIds(String.join(",", inCombineBatchComponentOrderIds));
        inCombineBatchComponentOrderIds.clear();
    }

    /**
     * mrp日期简单处理
     *
     * @param componentOrderBes
     */
    public void handleMrp(List<ComponentOrderBe> componentOrderBes) {
        for (int i = 0; i < componentOrderBes.size(); i++) {
            ComponentOrderBe componentOrderBe = componentOrderBes.get(i);
            if (i == 0) {
                componentOrderBe.setPlanEndDate(DateFormatUtils.format(baseEndDate, DATE_FORMAT_PATTERN));
                componentOrderBe.setPlanBeginDate(calculateBeginDate(componentOrderBe.getAdvanceTime(), componentOrderBe.getPlanEndDate()));
            } else {
                ComponentOrderBe preComponentOrderBe = componentOrderBes.get(i - 1);
                componentOrderBe.setPlanEndDate(preComponentOrderBe.getPlanBeginDate());
                componentOrderBe.setPlanBeginDate(calculateBeginDate(componentOrderBe.getAdvanceTime(), componentOrderBe.getPlanEndDate()));
            }
        }
    }

    private String calculateBeginDate(String advanceTime, String planEndDate) {
        LocalDateTime time = LocalDateTime.parse(planEndDate, DateTimeFormatter.ofPattern(DATE_FORMAT_PATTERN));
        long at = StringUtils.isEmpty(advanceTime) ? 0l : new BigDecimal(advanceTime).longValue();
        time = time.plusMinutes(-at);
        return time.format(DateTimeFormatter.ofPattern(DATE_FORMAT_PATTERN));
    }

    @NotNull
    private BatchComponentOrderBe getBatchComponentOrderBe(ComponentOrderBe componentOrderBe, String
            batchOrCombined) {
        BatchComponentOrderBe batchComponentOrderBe = new BatchComponentOrderBe();
        buildCommonBatchComponentsOrderBe(componentOrderBe, batchComponentOrderBe, batchOrCombined);
        return batchComponentOrderBe;
    }

    private void buildCommonBatchComponentsOrderBe(ComponentOrderBe componentOrderBe, BatchComponentOrderBe
            batchComponentOrderBe, String batchOrCombined) {
//        batchComponentOrderBe.setId(UUID.randomUUID().toString());
        batchComponentOrderBe.setBaseLevelCode(componentOrderBe.getBaseLevelCode());
        batchComponentOrderBe.setPartOrderPlanId(componentOrderBe.getPartOrderPlanId());
        batchComponentOrderBe.setComponentOrderId(componentOrderBe.getId());
        batchComponentOrderBe.setSeqNumber(componentOrderBe.getSeqNumber());
        //是否补料批次(0:否,1:是)
        batchComponentOrderBe.setHasReplenishmented("0");
        //分批合批(1:分批,2:合批)
        batchComponentOrderBe.setBatchOrCombined(batchOrCombined);

        //生产类型(0:厂内,1:外协,2:外委,3:平衡) todo
//        select FARM from DGMOMPTDGFGMCOMPONENT group by FARM;
//        select ROUTELINE from DGMOMPTDGFGMCOMPONENT group by ROUTELINE;
        batchComponentOrderBe.setOrderType(componentOrderBe.getOrderType());
        batchComponentOrderBe.setHasIssued("0");
        batchComponentOrderBe.setOrderStatus("0");
        batchComponentOrderBe.setFinishQty(0);
        batchComponentOrderBe.setWasteQty(0);
        batchComponentOrderBe.setMomWorkshopLd(componentOrderBe.getMomWorkshopLd());
        batchComponentOrderBe.setComponetOrderQty(componentOrderBe.getQty());
        // todo 开始时间  结束时间
        batchComponentOrderBe.setBeginDate(componentOrderBe.getPlanBeginDate());
        batchComponentOrderBe.setEndDate(componentOrderBe.getPlanEndDate());

        batchComponentOrderBe.setComponentGid(componentOrderBe.getComponentGid());
        batchComponentOrderBe.setComponentPgid(componentOrderBe.getComponentPgid());
        batchComponentOrderBe.setLjlb(componentOrderBe.getLjlb());
        batchComponentOrderBe.setComponentOrderIds(componentOrderBe.getInCombineBatchComponentOrderIds());
        batchComponentOrderBe.setMaterialId(componentOrderBe.getMaterialId());
        batchComponentOrderBe.setCraftFileNumber(componentOrderBe.getCraftFileNumber());
        batchComponentOrderBe.setSsbjGuid(componentOrderBe.getSsbjGuid());
    }

    private void buildCommonComponentBe(ComponentOrderBe componentOrderBe, ComponentOrder
            componentOrder, IssuesOrder issuesOrder) {
//        componentOrderBe.setId(UUID.randomUUID().toString());
        componentOrderBe.setLjlb(componentOrder.getLjlb());
        componentOrderBe.setMomBy3(componentOrder.getMomBy3());
        componentOrderBe.setPartOrderPlanId(issuesOrder.getIdR());
        componentOrderBe.setBomId(componentOrder.getBomId());
        componentOrderBe.setSeqNumber(componentOrder.getSeqNumber());
        componentOrderBe.setProjectName(issuesOrder.getMomProjectName());
        componentOrderBe.setJobNumber(issuesOrder.getMomJobNumber());
        componentOrderBe.setPartsDrawingNumber(issuesOrder.getMomPartsDrawingNumber());
        componentOrderBe.setPartsDrawingName(issuesOrder.getMomPartsDrawingName());
        componentOrderBe.setLevelCode(changeLevelCode(componentOrder.getLevelCode()));
//        componentOrderBe.setLevelCode(componentOrder.getLevelCode());
        componentOrderBe.setQty(Integer.parseInt(componentOrder.getQty()) * issuesOrder.getMomPlanQty());
        componentOrderBe.setFinishQty(0);
        componentOrderBe.setWasteQty(0);
        componentOrderBe.setMaterialId(componentOrder.getMaterialId());
        componentOrderBe.setSsbjGuid(componentOrder.getSsbjGuid());
        //0:未开工,1:已开工,2:已完工
        componentOrderBe.setOrderStatus("0");
        //生产类型(0:厂内,1:外协,2:外委,3:平衡)
        String orderType = componentOrder.getOrderType();
        if (StringUtils.isNotBlank(orderType)) {
            if (!ORDER_TYPE.contains(orderType)) {
                orderType = "";
            }
        }
        componentOrderBe.setSumWeight(componentOrder.getSumWeight());
        componentOrderBe.setOrderType(orderType);
        //零件订单生成方式(0:手动下发,1:ERP同步,2:共同整合)
        componentOrderBe.setOrderGenerateType("0");
        componentOrderBe.setConversionQuantity(componentOrder.getConversionQuantity());
        componentOrderBe.setComponentDrawingName(componentOrder.getComponentDrawingName());
        componentOrderBe.setComponentDrawingNumber(componentOrder.getComponentDrawingNumber());
        componentOrderBe.setComponentDrawingCode(componentOrder.getComponentDrawingCode());
        componentOrderBe.setCraftFileNumber(componentOrder.getCraftFileNumber());
        componentOrderBe.setBaseLevelCode(componentOrder.getLevelCode());

    }

    private String changeLevelCode(String levelCode) {
        int length = levelCode.length();
        switch (length) {
            case TOP_LEVEL_CODE_LENGTH:
                return "1";
            case 10:
                return "2";
            case 14:
                return "3";
            case 18:
                return "4";
            case 22:
                return "5";
            case 26:
                return "6";
        }
        return "1";
    }

    private void validComponentOrder(ComponentOrder componentOrder, String pdn, String factoryShortName) {
        String levelCode = componentOrder.getLevelCode();
        String ljlb = componentOrder.getLjlb();
        if (StringUtils.isEmpty(levelCode)
                || levelCode.length() < TOP_LEVEL_CODE_LENGTH
                || StringUtils.isEmpty(componentOrder.getComponentGid())
                || StringUtils.isEmpty(componentOrder.getMaterialId())
                || StringUtils.isEmpty(componentOrder.getQty())
                || StringUtils.isEmpty(componentOrder.getSsbjGuid())
        ) {
            throw new RuntimeException("零件清单缺少必要参数,(层级码:" + levelCode + ",零件id:" + componentOrder.getComponentGid() + ",物料id:" + componentOrder.getMaterialId() + ",所属部件guid:" + componentOrder.getSsbjGuid() + ")");
        }
        if (F_102.equals(factoryShortName) && levelCode.length() == TOP_LEVEL_CODE_LENGTH && pdn.equals(componentOrder.getComponentDrawingNumber()) && StringUtils.isNotBlank(ljlb) && !ljlb.contains("虚拟")) {
            if (!ljlb.contains("DG")) {
                throw new RuntimeException("部件图号[" + pdn + "],零件类别[" + ljlb + "],请先联系工艺维护正确零件类别.");
            }
        }
    }

    public List<ComponentOrder> queryDynamicResultRows(String ssbjguid) {
        bqlExecuter = getBqlExecuter();
        IDbParameter[] params = getBomAndComponentDbQueryParameters(ssbjguid);
        List<ComponentOrder> componentOrders = bqlExecuter.executeSelectStatement(queryComponentOrderBql, bomAndComponentEntityIds, new BaseConvertToList<ComponentOrder>() {
        }, params);

        return componentOrders;
    }

    @NotNull
    private IDbParameter[] getBomAndComponentDbQueryParameters(String ssbjguid) {
        Map<String, Object> bqlParams = new LinkedHashMap<>();
        bqlParams.put("ssbjguid", ssbjguid);
        IDbParameter[] params = new DbParameter[bqlParams.size()];
        int paramCount = 0;
        for (Map.Entry<String, Object> bqlParam : bqlParams.entrySet()) {
            params[paramCount++] = bqlExecuter.makeInParam(bqlParam.getKey(), bqlParam.getValue());
        }
        return params;
    }


    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}