package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.ICefData;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 更新库存明细货位库区信息
 */
public class updateMomlnventoryVOAction extends AbstractFSAction<VoidActionResult> {

    //移库任务明细ids
    private String[] migrationTaskIds;

    public updateMomlnventoryVOAction(String[] migrationTaskIds) {

        this.migrationTaskIds = migrationTaskIds;

    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //烘机管理的beId
        IStandardLcp hjglLcp = iLcpFactory.createLcpByBEId("cc20122f-bf7c-4be9-8773-c98af8288d9f");
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, Arrays.asList(migrationTaskIds), 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter.addFilterCondition(condition);
        List<IEntityData> dgmomglykrwmx = this.getLcp().query("DGMOMGLYKRWMX", filter);
        if (dgmomglykrwmx.size() != 0) {
            //仓库id
            String MomWarehouseId = ((AssociationInfo) this.getLcp().retrieve(dgmomglykrwmx.get(0).getValue("ParentID").toString()).getData().getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(dgmomglykrwmx.get(0).getValue("ParentID").toString());
            for (IEntityData entityData : dgmomglykrwmx){
                //库存明细
                IEntityData data = inventoryLcp.retrieve(((AssociationInfo)entityData.getValue("Momlnventory")).getValue("Momlnventory_ID").toString()).getData();
                //移出货位
                String MomGoodsAllocationMoveOut = ((AssociationInfo) entityData.getValue("MomGoodsAllocationMoveOut")).getValue("MomGoodsAllocationMoveOut_ID").toString();
                //移入货位
                String MomGoodsAllocationMoveOn = ((AssociationInfo) entityData.getValue("MomGoodsAllocationMoveOn")).getValue("MomGoodsAllocationMoveOn_ID").toString();
                //移入库区
                String MomReservoirAreaMoveOn = ((AssociationInfo) entityData.getValue("MomReservoirAreaMoveOn")).getValue("MomReservoirAreaMoveOn_ID").toString();
                //移出库区
                String MomReservoirAreaMoveOut = ((AssociationInfo) entityData.getValue("MomReservoirAreaMoveOut")).getValue("MomReservoirAreaMoveOut_ID").toString();
                //物料id
                String MomBasicData = ((AssociationInfo) entityData.getValue("MomBasicData")).getValue("MomBasicData").toString();
                //如果移出货位和移入货位相同，并且移除库区和移入库区相同，那么就表示并没有做移库操作
                if (MomGoodsAllocationMoveOn.equals(MomGoodsAllocationMoveOut) && MomReservoirAreaMoveOut.equals(MomReservoirAreaMoveOn)){
                    throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "移出货位和移入货位相同，并且移出库区和移入库区相同！", null,
                            ExceptionLevel.Warning, true);
                }
                //正常移库操作   更新库存明细表
                ModifyChangeDetail kcmxChange = new ModifyChangeDetail(data.getID());
                //数量
                BigDecimal momNumber1 = new BigDecimal(entityData.getValue("MomNumber").toString());
                BigDecimal momNumber = ((BigDecimal) data.getValue("MomPhysicallnventory")).subtract(momNumber1);
                kcmxChange.getPropertyChanges().put("MomPhysicallnventory",momNumber);
                inventoryLcp.modify(kcmxChange);
                inventoryLcp.save();
                EntityFilter filter1 = new EntityFilter();
                FilterCondition condition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, MomWarehouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition2 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, MomReservoirAreaMoveOn, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition3 = new FilterCondition(0, "MomGoodsAllocationId", ExpressCompareType.Equal, MomGoodsAllocationMoveOn, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition4 = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, MomBasicData, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter1.addFilterCondition(condition1);
                filter1.addFilterCondition(condition2);
                filter1.addFilterCondition(condition3);
                filter1.addFilterCondition(condition4);
                List<IEntityData> ckmxList = inventoryLcp.query(filter1);
                //先判断是否有仓库id，库区id，货位id，物料id相同的数据，有就直接加库存，没有就直接新增一条数据
                if (ckmxList.size()>0){
                    IEntityData data1 = ckmxList.get(0);
                    ModifyChangeDetail ckmx = new ModifyChangeDetail(data1.getID());
                    //数量
                    BigDecimal sum = ((BigDecimal)data1.getValue("MomPhysicallnventory")).add(momNumber1);
                    ckmx.getPropertyChanges().put("MomPhysicallnventory",sum);
                    inventoryLcp.modify(ckmx);
                    inventoryLcp.save();
                }
                else {
                    //新增一条库存明细记录
                    IEntityData inventoryNewData = inventoryLcp.clone(data.getID(), null);
                    ModifyChangeDetail kcmxChange1 = new ModifyChangeDetail(inventoryNewData.getID());
                    //实物库存
                    kcmxChange1.getPropertyChanges().put("MomPhysicallnventory",momNumber1);
                    //货位
                    AssociationInfo goodsAllocationAssociationInfo = new AssociationInfo();
                    goodsAllocationAssociationInfo.setValue("MomGoodsAllocationId", MomGoodsAllocationMoveOn);
                    kcmxChange1.getPropertyChanges().put("MomGoodsAllocationId", goodsAllocationAssociationInfo);
                    //库区
                    AssociationInfo reservoirAreaAssociationInfo = new AssociationInfo();
                    reservoirAreaAssociationInfo.setValue("MomReservoirAreaId", MomReservoirAreaMoveOn);
                    kcmxChange1.getPropertyChanges().put("MomReservoirAreaId", reservoirAreaAssociationInfo);
                    inventoryLcp.modify(kcmxChange1);
                    inventoryLcp.save();
                    ModifyChangeDetail detail = new ModifyChangeDetail(entityData.getID());
                    detail.getPropertyChanges().put("MomTansferTime",new Date());
                    mainChange.addChildChangeSet("DGMOMGLYKRWMX",detail);
                }
                //主表状态改为已完成
                mainChange.getPropertyChanges().put("MomExecutionStatus", "2");
                this.getLcp().modify(mainChange);
                this.getLcp().save();

                EntityFilter hjFilter = new EntityFilter();
                FilterCondition hjCondition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, MomWarehouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition hjCondition1 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, MomReservoirAreaMoveOut, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                hjFilter.addFilterCondition(hjCondition);
                hjFilter.addFilterCondition(hjCondition1);
                List<IEntityData> hjDatas = hjglLcp.query(hjFilter);
                //根据仓库id，库区id，库存明细
                EntityFilter kcmxFilter = new EntityFilter();
                FilterCondition kcmxCondition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, MomWarehouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition kcmxCondition2 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, MomReservoirAreaMoveOut, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition kcmxCondition3 = new FilterCondition(0, "MomPhysicallnventory", ExpressCompareType.Greater, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
                kcmxFilter.addFilterCondition(kcmxCondition1);
                kcmxFilter.addFilterCondition(kcmxCondition2);
                kcmxFilter.addFilterCondition(kcmxCondition3);
                List<IEntityData> kcmxDatas = inventoryLcp.query(kcmxFilter);
                //烘机管理主表数据
                IEntityData hjData;
                if (hjDatas.size() > 0){
                    //修改烘机状态为空闲中
                    if (kcmxDatas.size() == 0){
                        hjData = hjDatas.get(0);
                        ModifyChangeDetail hjChange = new ModifyChangeDetail(hjData.getID());
                        hjChange.getPropertyChanges().put("MomDryingMachineStatus","0");
                        hjglLcp.modify(hjChange);
                        hjglLcp.save();
                    }
                }
            }
        }
    }
}
