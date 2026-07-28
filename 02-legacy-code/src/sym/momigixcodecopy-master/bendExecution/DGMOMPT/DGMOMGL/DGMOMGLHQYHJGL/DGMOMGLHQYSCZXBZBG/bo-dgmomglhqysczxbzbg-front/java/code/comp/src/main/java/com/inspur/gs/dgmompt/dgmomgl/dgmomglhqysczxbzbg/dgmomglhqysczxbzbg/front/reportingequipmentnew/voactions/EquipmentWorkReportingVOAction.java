package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipmentnew.voactions;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.PublicStatisticsMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.digitalTwin.ComponentFinish;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.digitalTwin.LayoutReportStatisticsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipment.dto.TaskOrderInformationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.utils.Sm3Tools;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.GenerateQcTaskServiceImpl;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;
import lombok.SneakyThrows;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 扫码报工
 */
public class EquipmentWorkReportingVOAction extends AbstractFSAction<VoidActionResult> {
    //报工记录的id
    private String uuid;
    //产线id
    private String LineId;
    //料箱编码
    private String MomBinBarCode;
    //实际报工数量（手填的）
    private String MomCompletedQuantNo;

    public EquipmentWorkReportingVOAction(String uuid, String LineId, String MomBinBarCode, String MomCompletedQuantNo) {
        this.uuid = uuid;
        this.LineId = LineId;
        this.MomBinBarCode = MomBinBarCode;
        this.MomCompletedQuantNo = MomCompletedQuantNo;
    }

    @SneakyThrows
    @Override
    public void execute() {
        TaskOrderInformationDto result = new TaskOrderInformationDto();
        String code = "";
        try {
            //集控系统料箱满转运接口===================================================================================================================
            if (MomBinBarCode != null) {
                if (LineId != null) {
                    result = getResult(LineId);
                }
                String userName = CAFContext.current.getCurrentSession().getUserName();
                //封装调满箱接口的对象
                TaskOrderInformationDto fullTankData = new TaskOrderInformationDto();
                fullTankData.setNumber(Integer.valueOf(result.getFinish_number()));
                fullTankData.setTask_id(result.getTask_id());
                fullTankData.setLine_id(LineId);
                fullTankData.setPlan_no(result.getPlan_no());
                fullTankData.setPersonal(userName);
                fullTankData.setType("满箱");
                fullTankData.setBin_code(MomBinBarCode);
                fullTankData.setSignal_source("mom");
                fullTankData.setWorkload_number(Integer.valueOf(MomCompletedQuantNo));
                //请求集控系统料箱满转运接口
                code = PostFullTank(fullTankData);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", String.valueOf(e), null,
                    ExceptionLevel.Warning, true);
        } finally {
            //报工业务开始==============================================================================================================================
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp lineLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LINEMETAID.getMetaId());
            IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
            IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
            IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
            IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
            List<ComponentFinish> res = new ArrayList<>();
            List<String> componentOrderIds = new ArrayList<>();
            EntityFilter entityFilter = new EntityFilter();
            ArrayList<FilterCondition> filterConditions = new ArrayList<>();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, uuid, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filterConditions.add(0, condition);
            entityFilter.addFilterConditions(filterConditions);
            IEntityData reportWorkData = reportWorkLcp.query(entityFilter).get(0);
            //检索派工单明细表对应id数据
            IEntityData dispatchOrderDetailData = dispatchDetailIdLcp.retrieve(((AssociationInfo) reportWorkData.getValue("MomDispatchOrderDetail")).getValue("MomDispatchOrderDetail").toString()).getData();
            //派工单id关联字段
            String dispatcherOrderId = ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
            String userId = CAFContext.current.getCurrentSession().getUserId();
            List<String> reportWorks = new ArrayList<>();
            reportWorks.add(userId);
            List<Object> list = PublicStatisticsMethods.getInstance().encapsulatingData(dispatcherOrderId, reportWorks);
            //调光明接口
            String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
            if (codeNum.equals("5000")){
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "调用统计报工人员接口失败！", null,
                        ExceptionLevel.Warning, true);
            }
            if (dispatchOrderDetailData == null) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "不存在派工单明细数据,数据更新失败！", null,
                        ExceptionLevel.Warning, true);
            }
            //准结工时
            float quasiManHour = 0;
            if (((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_quasiManHour") != null) {
                quasiManHour = Float.parseFloat(((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_quasiManHour").toString());
            }
            //单件工时
            float singleManHour = 0;
            if (((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_singleManHour") != null) {
                singleManHour = Float.parseFloat(((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_singleManHour").toString());
            }
            //完工数量
            float completedQuantNo = Float.parseFloat(reportWorkData.getValue("MomCompletedQuantNo").toString());
            //总工时
            float momTotalHours = quasiManHour * 60 + (singleManHour * 60 * completedQuantNo);
            //更新派工单报工记录表数据
            ModifyChangeDetail reportWorkDataChange = new ModifyChangeDetail(reportWorkData.getValue("ID").toString());
            //零件订单分批id
            String componentBatchOrderID = dispatchOrderLcp.retrieve(((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString()).getData().getValue("batchComponentOrderId").toString();
            //零件订单分批id关联字段
            AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
            PartOrderAssociationInfo.setValue("MomPartOrder", componentBatchOrderID);
            reportWorkDataChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
            reportWorkDataChange.getPropertyChanges().put("MomTotalHours", Integer.valueOf((int) momTotalHours));
            AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
            DispatchOrderAssociationInfo.setValue("MomDispatchOrder", dispatcherOrderId);
            reportWorkDataChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
            //产线关联字段id赋值
            AssociationInfo MomProductionLineAssociationInfo = new AssociationInfo();
            MomProductionLineAssociationInfo.setValue("MomProductionLine", result.getLine_id());
            reportWorkDataChange.getPropertyChanges().put("MomProductionLine", MomProductionLineAssociationInfo);
            reportWorkDataChange.getPropertyChanges().put("MomSynchronizationStatus", "1");
            reportWorkDataChange.getPropertyChanges().put("MomFailureReason", "200,请求集控系统料箱满转运接口成功！");
            if (code != null && "500".equals(code)) {
                //失败原因
                reportWorkDataChange.getPropertyChanges().put("MomSynchronizationStatus", "0");
                reportWorkDataChange.getPropertyChanges().put("MomFailureReason", "500,请求集控系统料箱满转运接口失败！");
            }
            reportWorkDataChange.getPropertyChanges().put("MomReportingEquipment", Integer.valueOf(result.getFinish_number()));
            //新增一条报工记录明细数据
            ArrayList<String> childCode = new ArrayList<>();
            childCode.add("DGMOMHQYBZBGDMX");
            ArrayList<String> mainId = new ArrayList<>();
            mainId.add(reportWorkData.getValue("ID").toString());
            IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
            ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
            AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
            EmployeeAssociationInfo.setValue("MomEmployeeId", userId);
            childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
            reportWorkDataChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
            reportWorkLcp.modify(reportWorkDataChange);
            reportWorkLcp.save();
            //更新派工单明细表的报工数量和报工状态=============================================================================================================
            //已报工数量
            float reportQty1 = Float.parseFloat(dispatchOrderDetailData.getValue("reportQty").toString());
            //计划数量
            float dispatchNumber = Float.parseFloat(dispatchOrderDetailData.getValue("dispatchNumber").toString());
            ModifyChangeDetail detailChange = new ModifyChangeDetail(((AssociationInfo) reportWorkData.getValue("MomDispatchOrderDetail")).getValue("MomDispatchOrderDetail_ID").toString());
            //状态改为已完工
            detailChange.getPropertyChanges().put("reportStatus", "1");
            if (dispatchNumber <= reportQty1 + completedQuantNo) {
                detailChange.getPropertyChanges().put("reportStatus", "2");
            }
            detailChange.getPropertyChanges().put("reportQty", BigDecimal.valueOf(reportQty1 + completedQuantNo));
            dispatchDetailIdLcp.modify(detailChange);
            dispatchDetailIdLcp.save();
            //更新派工单表的报工数量和报工状态==================================================================================================================
            String momDispatchOrderId = ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
            //派工单表计划数量
            float orderQty = Float.parseFloat(dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("qty").toString());
            //已报数量
            float finishedNum = Float.parseFloat(dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("finishedNum").toString());
            ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
            //计划数量=已报工数量+完工数量
            dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
            if (orderQty <= finishedNum + completedQuantNo) {
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
            }
            dispatchOrderChange.getPropertyChanges().put("finishedNum", BigDecimal.valueOf(finishedNum + completedQuantNo));
            dispatchOrderLcp.modify(dispatchOrderChange);
            dispatchOrderLcp.save();
            //更新零件分批表的报工数量和报工状态=======================================================================================================================
            //零件分批表id
            String componentBatchOrderId = dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("batchComponentOrderId").toString();
            EntityFilter entityFilter1 = new EntityFilter();
            //过滤出订单分批表对应的派工单数据
            FilterCondition filterCondition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.Equal, componentBatchOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter1.addFilterCondition(filterCondition);
            List<IEntityData> orderList = dispatchOrderLcp.query(entityFilter1);
            //需求数量与报工数量相同的工序
            ArrayList<Object> resList = new ArrayList<>();
            for (int i = 0; i < orderList.size(); i++) {
                if (BigDecimal.valueOf(Long.parseLong(orderList.get(i).getValue("qty").toString())).compareTo((BigDecimal) orderList.get(i).getValue("finishedNum")) == 0) {
                    resList.add(orderList.get(i));
                }
            }
            //如果所有工序的需求数量和已报工数量都相同，就可以更新零件订单分批表和零件订单表的报工数据
            ModifyChangeDetail componentBatchOrderChange = new ModifyChangeDetail(componentBatchOrderId);
            //零件订单id
            String componentOrderId = ((AssociationInfo) componentBatchOrderLcp.retrieve(componentBatchOrderId).getData().getValue("componentOrderId")).getValue("componentOrderId").toString();
            ModifyChangeDetail componentOrderChange = new ModifyChangeDetail(componentOrderId);
            if (orderList.size() == resList.size()) {
                //更新零件订单分批表报工数量==================================================================================================
                componentBatchOrderChange.getPropertyChanges().put("finishQty", componentBatchOrderLcp.retrieve(componentBatchOrderId).getData().getValue("qty"));
                componentBatchOrderChange.getPropertyChanges().put("orderStatus", "2");
                //更新零件订单表报工数量==================================================================================================
                componentOrderChange.getPropertyChanges().put("finishQty", componentOrderLcp.retrieve(componentOrderId).getData().getValue("qty"));
                componentOrderChange.getPropertyChanges().put("orderStatus", "2");
                componentOrderIds.add(componentOrderId + "/" + result.getLine_id());
                ComponentFinish componentFinish = new ComponentFinish();
                componentFinish.setLine_id(result.getLine_id());
                componentFinish.setPlan(Integer.valueOf(componentBatchOrderLcp.retrieve(componentBatchOrderId).getData().getValue("qty").toString()));
                LocalDate currentDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
                String currentYearMonth = currentDate.format(formatter);
                componentFinish.setYearmonth(currentYearMonth);
                componentFinish.setReal(1);
                IEntityData data = lineLcp.retrieve(result.getLine_id()).getData();
                if (data != null) {
                    if (data.getValue("MomLineName").toString().contains("长管")) {
                        componentFinish.setType("长管");
                    } else if (data.getValue("MomLineName").toString().contains("短管")) {
                        componentFinish.setType("短管");
                    } else if (data.getValue("MomLineName").toString().contains("大管")) {
                        componentFinish.setType("大管");
                    }
                }
                res.add(componentFinish);
            } else {
                componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
                componentOrderChange.getPropertyChanges().put("orderStatus", "1");
            }
            componentBatchOrderLcp.modify(componentBatchOrderChange);
            componentBatchOrderLcp.save();
            componentOrderLcp.modify(componentOrderChange);
            componentOrderLcp.save();
            //报工业务结束==============================================================================================================================
            //判断是否完工，调用质检接口
            new GenerateQcTaskServiceImpl().generateQcTask(momDispatchOrderId, Integer.valueOf(MomCompletedQuantNo));
            //零件统计接口
            if (res.size() > 0) {
                LayoutReportStatisticsServiceImpl.getInstance().postPartStatistics(res);
            }
            //部件统计接口
            if (!CollectionUtil.isEmpty(componentOrderIds)) {
                String bjCode = PublicStatisticsMethods.getInstance().postPartStatistics(componentOrderIds);
                if (bjCode.equals("500")) {
                    throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请求部件统计接口出错！", null,
                            ExceptionLevel.Warning, true);
                }
            }
        }
    }

    /**
     * 集控系统料箱满转运接口
     *
     * @param fullTankData
     * @throws UnsupportedEncodingException
     */
    public String PostFullTank(TaskOrderInformationDto fullTankData) throws UnsupportedEncodingException {
        String appKey = "controlApi";
        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new Date().getTime() / 1000L;
        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
        //集控线上
//        String url = "https://dfgl.35lz.com/controlApi/api/productFull";
        //esb
        String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.productFull";
        String str = HttpRequest
                .post(url)
                .header("X-App-Key", appKey)
                .header("X-Account", "mom")
                .header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.mdc.controlApi.productFull")
                .body(JSONObject.toJSONString(fullTankData))
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        return code;
    }


    /**
     * 任务单查询接口
     *
     * @param LineId
     * @return
     */
    public TaskOrderInformationDto getResult(String LineId) throws UnsupportedEncodingException {
        String appKey = "controlApi";
        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new Date().getTime() / 1000L;
        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
//        String url = "https://dfgl.35lz.com/controlApi/api/getProductOrder?line_id=" + LineId;
        //esb
        String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.getProductOrder?line_id=" + LineId;
        String str = HttpRequest
                .get(url)
                .header("X-App-Key", appKey)
                .header("X-Account", "mom")
                .header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.mdc.controlApi.getProductOrder")
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("200".equals(code)) {
            JSONObject result = data.getJSONObject("data");
            TaskOrderInformationDto taskOrderInformationDto = new TaskOrderInformationDto();
            if (result != null) {
                taskOrderInformationDto = result.toJavaObject(TaskOrderInformationDto.class);
            }
            return taskOrderInformationDto;
        } else {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "任务单查询接口获取数据失败！", null,
                    ExceptionLevel.Warning, true);
        }
    }


}
