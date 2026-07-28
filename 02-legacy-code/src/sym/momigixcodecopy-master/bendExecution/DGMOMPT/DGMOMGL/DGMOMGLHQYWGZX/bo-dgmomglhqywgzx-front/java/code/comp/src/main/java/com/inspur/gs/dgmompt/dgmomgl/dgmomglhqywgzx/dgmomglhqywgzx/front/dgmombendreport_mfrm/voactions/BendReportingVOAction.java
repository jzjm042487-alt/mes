package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmombendreport_mfrm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class BendReportingVOAction extends AbstractFSAction<VoidActionResult> {

    //派工单详情id
    private String dispatcherDetailId;
    //弯管报工数量
    private Integer benNumber;
    //划线报工数量
    private Integer scribeNumber;
    //0:划线报工 1:弯管报工
    private Integer flag;

    public BendReportingVOAction(String dispatcherDetailId, Integer benNumber, Integer scribeNumber, Integer flag) {

        this.dispatcherDetailId = dispatcherDetailId;
        this.benNumber = benNumber;
        this.scribeNumber = scribeNumber;
        this.flag = flag;
    }

    @Override
    public void execute() {
        //报工业务开始==========================================================================================================================================
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报工单表的beId
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId("35509577-8acd-4b36-a08d-6bbe939b66a9");
        //派工单明细表的beId
        IStandardLcp dispatchDetailIdLcp = iLcpFactory.createLcpByBEId("018220d8-3684-4e02-bc85-8b0043938394");
        //派工单表的beId
        IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
        //零件订单分批表的beId
        IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp("e8fc0ae7-8956-48ef-9266-6d180350cdd5");
        //零件订单表的beId
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp("92a86773-bfc3-403b-91c3-e15b83cb448f");
        //在制表的beId
        IStandardLcp zzLcp = iLcpFactory.createLcp("10214c5e-f8fe-4985-9057-832d7f13057f");
        //落料单的beId
        IStandardLcp lldLcp = iLcpFactory.createLcp("797fe1e0-1500-4ae5-8b3e-a1ec70177f52");
        //执行保存到派工单报工记录表=============================================================
        IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
        ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
        //派工单明细id关联字段
        AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
        DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatcherDetailId);
        reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
        //派工单id关联字段
        String momDispatchOrderId = ((AssociationInfo) dispatchDetailIdLcp.retrieve(dispatcherDetailId).getData().getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
        AssociationInfo dispatchOrderAssociationInfo = new AssociationInfo();
        dispatchOrderAssociationInfo.setValue("MomDispatchOrder", dispatcherDetailId);
        reportWorkChange.getPropertyChanges().put("MomDispatchOrder", dispatchOrderAssociationInfo);
        //零件分批订单id关联字段
        String componentBatchOrderId = dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("batchComponentOrderId").toString();
        AssociationInfo componentBatchOrderAssociationInfo = new AssociationInfo();
        componentBatchOrderAssociationInfo.setValue("MomPartOrder", componentBatchOrderId);
        reportWorkChange.getPropertyChanges().put("MomPartOrder", componentBatchOrderAssociationInfo);
        //零件订单id关联字段
        String componentOrderId = ((AssociationInfo) componentBatchOrderLcp.retrieve(componentBatchOrderId).getData().getValue("componentOrderId")).getValue("componentOrderId").toString();
        AssociationInfo componentOrderAssociationInfo = new AssociationInfo();
        componentOrderAssociationInfo.setValue("MomComponentOrderId", componentOrderId);
        reportWorkChange.getPropertyChanges().put("MomComponentOrderId", componentOrderAssociationInfo);
        //拼法id关联字段
       /* String pfId = componentOrderLcp.retrieve(componentOrderId).getData().getValue("pfID").toString();
        AssociationInfo pfAssociationInfo = new AssociationInfo();
        pfAssociationInfo.setValue("MomSpellingId", pfId);
        reportWorkChange.getPropertyChanges().put("MomSpellingId", pfAssociationInfo);*/
        //落料单弯管id
        String wgId = ((AssociationInfo) dispatchDetailIdLcp.retrieve(dispatcherDetailId).getData().getValue("elBowId")).getValue("elBowId").toString();
        AssociationInfo wgAssociationInfo = new AssociationInfo();
        wgAssociationInfo.setValue("MomBendId", wgId);
        reportWorkChange.getPropertyChanges().put("MomBendId", wgAssociationInfo);
        //报工时间
        reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
        //当前登录人的id =============================================新增报工子表数据======================================================
        String userId = CAFContext.current.getCurrentSession().getUserId();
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
        reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
        //划线报工
        if (flag == 0) {
            //划线报工数量
            reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(scribeNumber));
            reportWorkLcp.modify(reportWorkChange);
            reportWorkLcp.save();
            //===========================================更新派工单明细=====================================================
            IEntityData detailData = dispatchDetailIdLcp.retrieve(dispatcherDetailId).getData();
            ModifyChangeDetail detailChange = new ModifyChangeDetail(detailData.getValue("ID").toString());
            detailChange.getPropertyChanges().put("reportQty", BigDecimal.valueOf(Float.parseFloat(detailData.getValue("reportQty").toString()) + Float.parseFloat(scribeNumber.toString())));
            //状态改为已完工
            //已报工数量
            float reportQty1 = Float.parseFloat(detailData.getValue("reportQty").toString());
            //计划数量
            float dispatchNumber = Float.parseFloat(detailData.getValue("dispatchNumber").toString());
            detailChange.getPropertyChanges().put("reportStatus", "1");
            if (dispatchNumber <= reportQty1 + Float.parseFloat(scribeNumber.toString())) {
                detailChange.getPropertyChanges().put("reportStatus", "2");
            }
            dispatchDetailIdLcp.modify(detailChange);
            dispatchDetailIdLcp.save();
            //===========================================更新派工单=====================================================
            //派工单表计划数量
            float orderQty = Float.parseFloat(dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("qty").toString());
            //已报数量
            float finishedNum = Float.parseFloat(dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("finishedNum").toString());
            ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
            //计划数量=已报工数量+完工数量
            dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
            if (orderQty <= finishedNum + Float.parseFloat(scribeNumber.toString())) {
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
            }
            dispatchOrderChange.getPropertyChanges().put("finishedNum", BigDecimal.valueOf(finishedNum + Float.parseFloat(scribeNumber.toString())));
            dispatchOrderLcp.modify(dispatchOrderChange);
            dispatchOrderLcp.save();
        }
        //弯管报工
        if (flag == 1) {
            //弯管报工数量
            reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(benNumber));
            reportWorkLcp.modify(reportWorkChange);
            reportWorkLcp.save();
            //===========================================更新派工单明细=====================================================
            IEntityData detailData = dispatchDetailIdLcp.retrieve(dispatcherDetailId).getData();
            ModifyChangeDetail detailChange = new ModifyChangeDetail(detailData.getValue("ID").toString());
            detailChange.getPropertyChanges().put("reportQty", BigDecimal.valueOf(Float.parseFloat(detailData.getValue("reportQty").toString()) + Float.parseFloat(benNumber.toString())));
            //状态改为已完工
            //已报工数量
            float reportQty1 = Float.parseFloat(detailData.getValue("reportQty").toString());
            //计划数量
            float dispatchNumber = Float.parseFloat(detailData.getValue("dispatchNumber").toString());
            detailChange.getPropertyChanges().put("reportStatus", "1");
            if (dispatchNumber <= reportQty1 + Float.parseFloat(benNumber.toString())) {
                detailChange.getPropertyChanges().put("reportStatus", "2");
            }
            dispatchDetailIdLcp.modify(detailChange);
            dispatchDetailIdLcp.save();
            //===========================================更新派工单=====================================================
            //派工单表计划数量
            float orderQty = Float.parseFloat(dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("qty").toString());
            //已报数量
            float finishedNum = Float.parseFloat(dispatchOrderLcp.retrieve(momDispatchOrderId).getData().getValue("finishedNum").toString());
            ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
            //计划数量=已报工数量+完工数量
            dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
            if (orderQty <= finishedNum + Float.parseFloat(benNumber.toString())) {
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
            }
            dispatchOrderChange.getPropertyChanges().put("finishedNum", BigDecimal.valueOf(finishedNum + Float.parseFloat(benNumber.toString())));
            dispatchOrderLcp.modify(dispatchOrderChange);
            dispatchOrderLcp.save();
            //=========================================================更新零件订单分批表===================================================
            //零件分批表id
            IEntityData componentBatchData = componentBatchOrderLcp.retrieve(componentBatchOrderId).getData();
            ModifyChangeDetail componentBatchChange = new ModifyChangeDetail(componentBatchData.getID());
            //已报工数量
            Integer finishQty = Integer.valueOf(componentBatchData.getValue("finishQty").toString()) + benNumber;
            //计划数量
            Integer qty = Integer.valueOf(componentBatchData.getValue("qty").toString());
            componentBatchChange.getPropertyChanges().put("finishQty", finishQty);
            if (finishQty >= qty) {
                componentBatchChange.getPropertyChanges().put("orderStatus", "2");
            }
            componentBatchChange.getPropertyChanges().put("orderStatus", "1");
            componentBatchOrderLcp.modify(componentBatchChange);
            componentBatchOrderLcp.save();
            //=========================================================更新零件订单表===================================================
            IEntityData componentData = componentOrderLcp.retrieve(componentOrderId).getData();
            ModifyChangeDetail componentChange = new ModifyChangeDetail(componentData.getID());
            //已报工数量
            Integer componentFinishQty = Integer.valueOf(componentData.getValue("finishQty").toString()) + benNumber;
            //计划数量
            Integer componentQty = Integer.valueOf(componentData.getValue("qty").toString());
            componentChange.getPropertyChanges().put("finishQty", finishQty);
            if (componentFinishQty >= componentQty) {
                componentChange.getPropertyChanges().put("orderStatus", "2");
            }
            componentChange.getPropertyChanges().put("orderStatus", "1");
            componentOrderLcp.modify(componentChange);
            componentOrderLcp.save();
            //===========================================================更新数据到在制表===================================================
            IEntityData zzData = zzLcp.retrieveDefault();
            ModifyChangeDetail zzChange = new ModifyChangeDetail(zzData.getID());
            //物料类型
            zzChange.getPropertyChanges().put("MomMaterialType", "1");
            //关联工序
            zzChange.getPropertyChanges().put("MomRelatedProcesses", "弯管");
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, wgId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            List<IEntityData> dgmomgllxlldwg = lldLcp.query("DGMOMGLLXLLDWG", entityFilter);
            if (dgmomgllxlldwg.size() != 0) {
                IEntityData wgData = lldLcp.query("DGMOMGLLXLLDWG", entityFilter).get(0);
                //工号
                if (wgData.getValue("MomJobNumber") != null) {
                    zzChange.getPropertyChanges().put("MomJobNumber", wgData.getValue("MomJobNumber").toString());
                } else {
                    zzChange.getPropertyChanges().put("MomJobNumber", "");
                }
                //零件图号
                if (wgData.getValue("MomComponentDrawingNo") != null) {
                    zzChange.getPropertyChanges().put("MomPartDrawingNumber", wgData.getValue("MomComponentDrawingNo").toString());
                } else {
                    zzChange.getPropertyChanges().put("MomPartDrawingNumber", "");
                }
                //部件图号
                if (wgData.getValue("MomPartDrawingNo") != null) {
                    zzChange.getPropertyChanges().put("MomComponentDrawingNo", wgData.getValue("MomPartDrawingNo").toString());
                } else {
                    zzChange.getPropertyChanges().put("MomComponentDrawingNo", "");
                }
                //材质
                if (wgData.getValue("MomMaterial") != null) {
                    zzChange.getPropertyChanges().put("MomMaterialQuality", wgData.getValue("MomMaterial").toString());
                } else {
                    zzChange.getPropertyChanges().put("MomMaterialQuality", "");
                }
                //零件名称
                if (((AssociationInfo) wgData.getValue("MomComponentId")) != null && ((AssociationInfo) wgData.getValue("MomComponentId")).getValue("MomComponentId_CompName") != null) {
                    zzChange.getPropertyChanges().put("MomPartName", ((AssociationInfo) wgData.getValue("MomComponentId")).getValue("MomComponentId_CompName").toString());
                } else {
                    zzChange.getPropertyChanges().put("MomPartName", "");
                }
                //规格
                if (wgData.getValue("MomSpecification") != null) {
                    zzChange.getPropertyChanges().put("MomSpecifications", wgData.getValue("MomSpecification").toString());
                } else {
                    zzChange.getPropertyChanges().put("MomSpecifications", "");
                }
                //长度/mm
                if (wgData.getValue("MomRequiredLength") != null) {
                    zzChange.getPropertyChanges().put("MomLength", BigDecimal.valueOf(Float.parseFloat(wgData.getValue("MomRequiredLength").toString())));
                } else {
                    zzChange.getPropertyChanges().put("MomLength", BigDecimal.ZERO);
                }
                //数量
                if (wgData.getValue("MomRequiredNumber") != null) {
                    zzChange.getPropertyChanges().put("MomNumber", Integer.valueOf(wgData.getValue("MomRequiredNumber").toString()));
                } else {
                    zzChange.getPropertyChanges().put("MomNumber", 0);
                }
                //所属仓库
                zzChange.getPropertyChanges().put("MomWareHouse", "103");
                //左倒角
                zzChange.getPropertyChanges().put("MomLeftChamfer", "");
                //右倒角
                zzChange.getPropertyChanges().put("MomRightChamfer", "");
                //接长形式
                zzChange.getPropertyChanges().put("MomExtensionForm", "");
                //弯曲半径、
                if (wgData.getValue("MomBendingRadius") != null) {
                    zzChange.getPropertyChanges().put("MomBendingRadius", BigDecimal.valueOf(Float.parseFloat(wgData.getValue("MomBendingRadius").toString())));
                } else {
                    zzChange.getPropertyChanges().put("MomBendingRadius", BigDecimal.ZERO);
                }
                //弯管头数
                if (wgData.getValue("MomElbowHeadNumber") != null) {
                    zzChange.getPropertyChanges().put("MomBendsHeadNumber", Integer.valueOf(wgData.getValue("MomElbowHeadNumber").toString()));
                } else {
                    zzChange.getPropertyChanges().put("MomBendsHeadNumber", 0);
                }
                //跑屏形式
                zzChange.getPropertyChanges().put("MomRunningScreenfFormat", "");
                //管子数量
                zzChange.getPropertyChanges().put("MomPipesNumbers", 0);
                //拼屏形式
                zzChange.getPropertyChanges().put("MomScreenSplicingForm", "");
                //检验编码
                zzChange.getPropertyChanges().put("MomInspectionCode", "");
                //数据所属车间
                zzChange.getPropertyChanges().put("Workshopld", "");
                //报工人
                AssociationInfo reportPeopleAssociationInfo = new AssociationInfo();
                reportPeopleAssociationInfo.setValue("MomReportingWorkers", userId);
                zzChange.getPropertyChanges().put("MomReportingWorkers", reportPeopleAssociationInfo);
                //落料单弯管id
                AssociationInfo wgAssociationInfo1 = new AssociationInfo();
                wgAssociationInfo1.setValue("MomBendId", wgId);
                zzChange.getPropertyChanges().put("MomBendId", wgAssociationInfo1);
                zzLcp.modify(zzChange);
                zzLcp.save();
            }
        }
    }
}
