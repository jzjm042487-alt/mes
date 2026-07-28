package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.DispatchOrderDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner.ApsResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner.ApsResult102;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.text.ParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description
 * @date 2023年06月19日 16:52
 */
public class DispatchDetailServiceImpl extends BaseService {
    private String QG = "切管";
    private String ZNBLDG = "智能备料二线短管加工站";
    private Logger logger = LoggerFactory.getLogger(DispatchDetailServiceImpl.class);
    private static final DispatchDetailServiceImpl singleton = new DispatchDetailServiceImpl();
    private String componentOrderBql = "update dispatchOrder.dispatchOrder set apsCurrentNum = apsCurrentNum - @apsQty where BATCHCOMPONENTORDERID = @bcoID";
    private List<String> componentOrderConfigId = Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
    private String lineMetaDataId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjgcxgl.dgmomglyjyzzjgcxgl.back.DgYjylineManagement";

    private DispatchDetailServiceImpl() {
        super();
    }

    public static DispatchDetailServiceImpl getInstance() {
        return singleton;
    }

    private void setPlanDate(ApsResult apsResult, DispatchOrderDetail dod) {
        try {
            dod.setPlanDate(DateUtils.parseDate(apsResult.getPlanDate(), "yyyy-MM-dd"));
            dod.setPlanEndDate(DateUtils.parseDate(apsResult.getPlanEndDate(), "yyyy-MM-dd"));
        } catch (ParseException e) {
            dod.setPlanDate(new Date());
            dod.setPlanEndDate(new Date());
        }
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

    public ArrayList<FilterCondition> getFilterConditions(String bcoIds) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition idFilterCondition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.Equal, bcoIds, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition hadDeletedFilterCondition = new FilterCondition(0, "hasDeleted", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(idFilterCondition);
        list.add(hadDeletedFilterCondition);
        return list;
    }
    public ArrayList<FilterCondition> getFilterConditions(List<String> bcoIds) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition idFilterCondition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.In, bcoIds, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(idFilterCondition);
        return list;
    }

    public void generateDispatchDetail(List<ApsResult> apsResults, IStandardLcp dispatchOrderDetailLcp, IStandardLcp dispatchOrderLcp, boolean aps) {
        Set<String> jobNumbers = new HashSet<>();
        Set<String> partsDrawingNumbers = new HashSet<>();
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(lineMetaDataId);
        for (ApsResult apsResult : apsResults) {
            //手动线不生成派工单明细
            String productionLineId = apsResult.getProductionLineId();
            RespectiveRetrieveResult retrieve = lcp.retrieve(productionLineId);
            if (retrieve == null) {
                throw new RuntimeException("产线查询失败!参数productionLineId:" + productionLineId);
            }

            if (("0".equals((String) retrieve.getData().getValue("MomLineMethod")) || ((String) retrieve.getData().getValue("MomLineName")).contains("手动"))) {
                continue;
            }

            String batchComponentOrderId = apsResult.getBatchComponentOrderId();
            Integer dispatchNumber = apsResult.getDispatchNumber();

            EntityFilter filters = new EntityFilter();
            filters.addFilterConditions(getFilterConditions(batchComponentOrderId));
            List<IEntityData> dispatchOrdersEntityData = dispatchOrderLcp.query(filters);
            //生产派工单明细
            for (IEntityData dispatchOrdersEntityDatum : dispatchOrdersEntityData) {
                String id = dispatchOrdersEntityDatum.getID();
                AssociationInfo materialId = (AssociationInfo) dispatchOrdersEntityDatum.getValue("materialId");
                DispatchOrderDetail dod = new DispatchOrderDetail();
                dod.setDispatchOrderId(id);
                dod.setCuttingWayId(apsResult.getCuttingWayId());
                dod.setProductionLineId(apsResult.getProductionLineId());
                dod.setTeamClasses(apsResult.getTeamClasses());
                dod.setMaterialSpecification((String) materialId.getValue("materialId"));
                dod.setSequenceNo(String.valueOf(apsResult.getSequenceNo()));
                dod.setGroupNo(String.valueOf(apsResult.getGroupNo()));
                dod.setDispatchNumber(dispatchNumber);
                dod.setRawMaterial(String.valueOf(apsResult.getRawMaterial()));
                dod.setApsGenerate(aps ? "1" : "0");
                dod.setMomWorkshopld((String)dispatchOrdersEntityDatum.getValue("MomWorkshopld"));

                setPlanDate(apsResult, dod);
                IEntityData dispatchOrderDetailData = dispatchOrderDetailLcp.retrieveDefault();
                dod.setId(dispatchOrderDetailData.getID());
                LcpEntityDataUtils.generateByBe(dispatchOrderDetailData, dod);
                dispatchOrderDetailLcp.save();
                jobNumbers.add((String) dispatchOrdersEntityDatum.getValue("jobNumber"));
                partsDrawingNumbers.add((String) dispatchOrdersEntityDatum.getValue("partsDrawingNumber"));
            }
            if (aps) {
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
                int i = getBqlExecuter().executeBqlStatement(componentOrderBql, componentOrderConfigId, new IDbParameter[]{getBqlExecuter().makeInParam("bcoID", batchComponentOrderId), getBqlExecuter().makeInParam("apsQty", dispatchNumber)});
            }
        }
        updateApsReqAndRespParamLog(apsResults,jobNumbers,partsDrawingNumbers);
    }

    public String getZnbldgLineId(IStandardLcp lcp) {
        List<IEntityData> query = lcp.query(getEntity());
        if (!CollectionUtils.isEmpty(query)) {
            return query.get(0).getID();
        }
        return "";
    }

    private EntityFilter getEntity() {
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition();
        condition.setFilterField("MomLineName");
        condition.setValue(ZNBLDG);
        entityFilter.addFilterCondition(condition);
        return entityFilter;
    }

    public void generateDispatchDetail102(List<ApsResult102> apsResults, IStandardLcp dispatchOrderDetailLcp, IStandardLcp dispatchOrderLcp, boolean aps) {
        Set<String> jobNumbers = new HashSet<>();
        Set<String> partsDrawingNumbers = new HashSet<>();
        IStandardLcp lcpLine = LcpFactoryManagerUtils.createLcp(lineMetaDataId);
        String znbldgLineId = getZnbldgLineId(lcpLine);
        for (ApsResult102 apsResult : apsResults) {
            //手动线不生成派工单明细
            String productionLineId = apsResult.getProductionLineId();
            RespectiveRetrieveResult retrieve = lcpLine.retrieve(productionLineId);
            if (retrieve == null) {
                throw new RuntimeException("产线查询失败!参数productionLineId:" + productionLineId);
            }

            String batchComponentOrderId = apsResult.getBatchComponentOrderId();
            Integer dispatchNumber = apsResult.getDispatchNumber();

            EntityFilter filters = new EntityFilter();
            filters.addFilterConditions(getFilterConditions(batchComponentOrderId));
            List<IEntityData> dispatchOrdersEntityData = dispatchOrderLcp.query(filters);
            //生产派工单明细
            for (IEntityData dispatchOrdersEntityDatum : dispatchOrdersEntityData) {
                String id = dispatchOrdersEntityDatum.getID();
                AssociationInfo materialId = (AssociationInfo) dispatchOrdersEntityDatum.getValue("materialId");
                DispatchOrderDetail dod = new DispatchOrderDetail();
                dod.setDispatchOrderId(id);
                dod.setCuttingWayId(apsResult.getCuttingWayId());
                dod.setCuttingWayDetailId(apsResult.getCuttingWayDetailId());
                String processName = (String) dispatchOrdersEntityDatum.getValue("processName");
                if (QG.equals(processName)) {
                    dod.setProductionLineId(apsResult.getProductionLineId());
                } else {
                    dod.setProductionLineId(znbldgLineId);
                }
                dod.setTeamClasses(apsResult.getTeamClasses());
                dod.setMaterialSpecification((String) materialId.getValue("materialId"));
                dod.setSequenceNo(String.valueOf(apsResult.getSequenceNo()));
                dod.setGroupNo(apsResult.getGroupNo());
                dod.setDispatchNumber(dispatchNumber);
                dod.setApsGenerate(aps ? "1" : "0");
                dod.setPartQuantity(apsResult.getPartQuantity());
                dod.setJhNo(apsResult.getNo());
                if (apsResult.getIsPartChange() != null) {
                    dod.setIsChange(String.valueOf(apsResult.getIsPartChange()));
                }
                if (apsResult.getPlanType() != null) {
                    dod.setPlanType(String.valueOf(apsResult.getPlanType()));
                }
                setPlanDate(apsResult, dod);
                IEntityData dispatchOrderDetailData = dispatchOrderDetailLcp.retrieveDefault();
                dod.setId(dispatchOrderDetailData.getID());
                LcpEntityDataUtils.generateByBe(dispatchOrderDetailData, dod);
                dispatchOrderDetailLcp.save();

                jobNumbers.add((String) dispatchOrdersEntityDatum.getValue("jobNumber"));
                partsDrawingNumbers.add((String) dispatchOrdersEntityDatum.getValue("partsDrawingNumber"));
            }
            /*if (aps) {
                int i = getBqlExecuter().executeBqlStatement(componentOrderBql, componentOrderConfigId, new IDbParameter[]{getBqlExecuter().makeInParam("bcoID", batchComponentOrderId), getBqlExecuter().makeInParam("apsQty", dispatchNumber)});
            }*/
        }

        updateApsReqAndRespParamLog102(apsResults, jobNumbers, partsDrawingNumbers);
    }

    public void updateApsReqAndRespParamLog102(List<ApsResult102> apsResults, Set<String> jobNumbers, Set<String> partsDrawingNumbers) {
        /*String apsResultsLog = JSON.toJSONString(apsResults);
        String blobStr = longStrToBlob(apsResultsLog);
        String sql = "update DGMOMPTDGMOMGLBJPCGLCZ a set a.MOMRETURNRESULT = " + blobStr + " where a.id in (select id from DGMOMPTDGMOMGLBJPCGLCZ where momby2 like '" + getJobNumberAndPartsParam(jobNumbers, partsDrawingNumbers) + "' and ROWNUM = 1)";
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        getBqlExecuter().executeScalar(sql);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);*/
    }

    private String longStrToBlob(String apsResultsLog) {
        int interval = 2000;
        if (apsResultsLog.length() < interval) {
            return apsResultsLog;
        }
        String regex = "(?<=\\G.{" + interval + "})";
        String[] split = apsResultsLog.split(regex);
        StringBuilder stringBuilder = new StringBuilder();
        Arrays.stream(split).forEach(s -> stringBuilder.append("to_blob(" + "'"+ s +"'" + ") || "));
        return stringBuilder.substring(0,stringBuilder.length() - 3);
    }

    public void updateApsReqAndRespParamLog(List<ApsResult> apsResults, Set<String> jobNumbers, Set<String> partsDrawingNumbers) {
        /*String apsResultsLog = JSON.toJSONString(apsResults);
        String blobStr = longStrToBlob(apsResultsLog);
        String sql = "update DGMOMPTDGMOMGLBJPCGLCZ a set a.MOMRETURNRESULT = "+ blobStr +" where a.id in (select id from DGMOMPTDGMOMGLBJPCGLCZ where momby2 like '" + getJobNumberAndPartsParam(jobNumbers, partsDrawingNumbers) + "' and ROWNUM = 1)";
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        getBqlExecuter().executeScalar(sql);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);*/
    }

    private String getJobNumberAndPartsParam(Set<String> jobNumbers, Set<String> partsDrawingNumbers) {
        String jobNumbersLike = jobNumbers.stream().collect(Collectors.joining("%"));
        String partsDrawingNumbersLike = partsDrawingNumbers.stream().collect(Collectors.joining("%"));
        return "%" + jobNumbersLike + "%" + partsDrawingNumbersLike + "%";
    }

}
