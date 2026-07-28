package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.movestorewh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.BiConsumer;

/**
 * 更新报表的货位信息和库存信息
 */
public class FollowNewReportVOAction extends AbstractFSAction<VoidActionResult> {

    //报表id
    private String id;
    //移库的id
    private String newId;

    public FollowNewReportVOAction(String id, String newId) {

        this.id = id;
        this.newId = newId;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        //报表数据
        IEntityData bbData = BBLcp.retrieve(id).getData();
        //仓库id
        String momWarehouseId = ((AssociationInfo) bbData.getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
        String momProductionPlan = ((AssociationInfo) bbData.getValue("MomProductionPlan")).getValue("MomProductionPlan").toString();
        String momReservoirArea = ((AssociationInfo) bbData.getValue("MomReservoirArea")).getValue("MomReservoirArea").toString();
        String momGoodsAllocation = ((AssociationInfo) bbData.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation").toString();
        String momPartList = ((AssociationInfo) bbData.getValue("MomPartList")).getValue("MomPartList").toString();

        //=========================================================更新移库任务明细数据=========================================================
        IEntityData ykData = getLcp().retrieve(newId).getData();
        ModifyChangeDetail newChange = new ModifyChangeDetail(ykData.getID());
        AssociationInfo momWarehouseAssociationInfo = new AssociationInfo();
        momWarehouseAssociationInfo.setValue("MomWarehouseId", momWarehouseId);
        newChange.getPropertyChanges().put("MomWarehouseId", momWarehouseAssociationInfo);
        AssociationInfo momProductionPlanAssociationInfo = new AssociationInfo();
        momProductionPlanAssociationInfo.setValue("MomProductionPlan", momProductionPlan);
        newChange.getPropertyChanges().put("MomProductionPlan", momProductionPlanAssociationInfo);
        AssociationInfo momReservoirAreaAssociationInfo = new AssociationInfo();
        momReservoirAreaAssociationInfo.setValue("MomReservoirAreaOut", momReservoirArea);
        newChange.getPropertyChanges().put("MomReservoirAreaOut", momReservoirAreaAssociationInfo);
        AssociationInfo momGoodsAllocationAssociationInfo = new AssociationInfo();
        momGoodsAllocationAssociationInfo.setValue("MomGoodsAllocationOut", momGoodsAllocation);
        newChange.getPropertyChanges().put("MomGoodsAllocationOut", momGoodsAllocationAssociationInfo);
        AssociationInfo momPartListAssociationInfo = new AssociationInfo();
        momPartListAssociationInfo.setValue("MomPartList", momPartList);
        newChange.getPropertyChanges().put("MomPartList", momPartListAssociationInfo);
        this.getLcp().modify(newChange);
        this.getLcp().save();
        //=======================================================判断是否应该合并报表数据还是新增一条报表数据========================================================
        String momboxno = ykData.getValue("MomBoxNoIn").toString();
        String momReservoirAreaIn = ((AssociationInfo) ykData.getValue("MomReservoirAreaIn")).getValue("MomReservoirAreaIn").toString();
        String momGoodsAllocationIn = ((AssociationInfo) ykData.getValue("MomGoodsAllocationIn")).getValue("MomGoodsAllocationIn").toString();
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, momWarehouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "MomReservoirArea", ExpressCompareType.Equal, momReservoirAreaIn, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition2 = new FilterCondition(0, "MomGoodsAllocation", ExpressCompareType.Equal, momGoodsAllocationIn, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition3 = new FilterCondition(0, "MomProductionPlan", ExpressCompareType.Equal, momProductionPlan, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition4 = new FilterCondition(0, "MomPartList", ExpressCompareType.Equal, momPartList, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition5 = new FilterCondition(0, "MomBoxNo", ExpressCompareType.Equal, momboxno, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter.addFilterCondition(condition);
        filter.addFilterCondition(condition1);
        filter.addFilterCondition(condition2);
        filter.addFilterCondition(condition3);
        filter.addFilterCondition(condition4);
        filter.addFilterCondition(condition5);
        List<IEntityData> query = BBLcp.query(filter);
        if (!CollectionUtils.isEmpty(query) && query.size() > 0) {
            IEntityData iEntityData = query.get(0);
            String inventory = iEntityData.getValue("CurrentInventory").toString();
            //原有库存数量
            BigDecimal currentInventory = new BigDecimal(inventory);
            //移库数量
            String moveNum = ykData.getValue("MoveNumber").toString();
            BigDecimal moveQuantity = new BigDecimal(moveNum);
            ModifyChangeDetail bbChange = new ModifyChangeDetail(iEntityData.getID());
            bbChange.getPropertyChanges().put("CurrentInventory", currentInventory.subtract(moveQuantity));
            BBLcp.modify(bbChange);
            BBLcp.save();
        }
        else {
            //移入库区
            String ykMomReservoirArea = ((AssociationInfo) ykData.getValue("MomReservoirAreaIn")).getValue("MomReservoirAreaIn").toString();
            //移入货位
            String ykMomGoodsAllocation = ((AssociationInfo) ykData.getValue("MomGoodsAllocationIn")).getValue("MomGoodsAllocationIn").toString();
            //移入箱号
            String momBoxNoIn = ykData.getValue("MomBoxNoIn").toString();
            //移入数量
            String quantity =  ykData.getValue("MoveNumber").toString();
            BigDecimal moveNumber = new BigDecimal(quantity);
            IEntityData newBBData = BBLcp.clone(bbData.getID(), null);
            ModifyChangeDetail newChange2 = new ModifyChangeDetail(newBBData.getID());
            AssociationInfo warehouseAssociationInfo = new AssociationInfo();
            warehouseAssociationInfo.setValue("MomReservoirArea", ykMomReservoirArea);
            newChange2.getPropertyChanges().put("MomReservoirArea", warehouseAssociationInfo);
            //货位
            AssociationInfo warehouseAssociationInfo2 = new AssociationInfo();
            warehouseAssociationInfo2.setValue("MomGoodsAllocation", ykMomGoodsAllocation);
            newChange2.getPropertyChanges().put("MomGoodsAllocation", warehouseAssociationInfo2);
            //箱号
            newChange2.getPropertyChanges().put("MomBoxNo", momBoxNoIn);
            //数量
            newChange2.getPropertyChanges().put("CurrentInventory", moveNumber);
            BBLcp.modify(newChange2);
            BBLcp.save();
        }
    }
}
