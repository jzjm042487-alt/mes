package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.PublicStatisticsMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.GenerateQcTaskServiceImpl;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.SneakyThrows;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * pc报工，手动报工
 */
public class updataTableDataVOAction extends AbstractFSAction<VoidActionResult> {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    private String uuid;

    public updataTableDataVOAction(String uuid) {
        this.uuid = uuid;
    }

    @Transactional
    @SneakyThrows
    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, uuid, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filterConditions.add(0, condition);
        entityFilter.addFilterConditions(filterConditions);
        //新保存的报工记录数据
        IEntityData reportWorkData = reportWorkLcp.query(entityFilter).get(0);
        //检索派工单明细表对应id数据
        String dispatchOrderDetailId = ((AssociationInfo) reportWorkData.getValue("MomDispatchOrderDetail")).getValue("MomDispatchOrderDetail_ID").toString();
        IEntityData dispatchOrderDetailData = dispatchDetailIdLcp.retrieve(dispatchOrderDetailId).getData();
        String dispatcherOrderId = ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
        //查询子表报工人
        EntityFilter filter = new EntityFilter();
        FilterCondition condition1 = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, uuid, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter.addFilterCondition(condition1);
        List<IEntityData> dgmomhqybzbgdmx = reportWorkLcp.query("DGMOMHQYBZBGDMX", filter);
        List<String> reportWorks = new ArrayList<>();
        for (IEntityData mxDatum : dgmomhqybzbgdmx) {
            String s = ((AssociationInfo) mxDatum.getValue("MomEmployeeId")).getValue("MomEmployeeId").toString();
            reportWorks.add(s);
        }
        List<Object> list = PublicStatisticsMethods.getInstance().encapsulatingData(dispatcherOrderId, reportWorks);
        //调光明接口
        String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
        if (codeNum.equals("5000")){
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "调用统计报工人员接口失败！", null,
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
        ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getValue("ID").toString());
        reportWorkChange.getPropertyChanges().put("MomTotalHours", Integer.valueOf((int) momTotalHours));
        //派工单id关联字段
        AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
        DispatchOrderAssociationInfo.setValue("MomDispatchOrder",dispatcherOrderId);
        reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
        //零件订单分批id
        String componentBatchOrderID = dispatchOrderLcp.retrieve(((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString()).getData().getValue("batchComponentOrderId").toString();
        //零件订单分批id关联字段
        AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
        PartOrderAssociationInfo.setValue("MomPartOrder", componentBatchOrderID);
        reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
        reportWorkLcp.modify(reportWorkChange);
        reportWorkLcp.save();
        //更新派工单明细表的报工数量和报工状态=============================================================================================================
        //已报工数量
        float reportQty1 = Float.parseFloat(dispatchOrderDetailData.getValue("reportQty").toString());
        //计划数量
        float dispatchNumber = Float.parseFloat(dispatchOrderDetailData.getValue("dispatchNumber").toString());
        ModifyChangeDetail detailChange = new ModifyChangeDetail(((AssociationInfo) reportWorkData.getValue("MomDispatchOrderDetail")).getValue("MomDispatchOrderDetail").toString());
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
        } else {
            componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
            componentOrderChange.getPropertyChanges().put("orderStatus", "1");
        }
        componentBatchOrderLcp.modify(componentBatchOrderChange);
        componentBatchOrderLcp.save();
        componentOrderLcp.modify(componentOrderChange);
        componentOrderLcp.save();
        //判断是否完工，调用质检接口
        new GenerateQcTaskServiceImpl().generateQcTask(momDispatchOrderId, Integer.valueOf(reportWorkData.getValue("MomCompletedQuantNo").toString()));
    }
}
