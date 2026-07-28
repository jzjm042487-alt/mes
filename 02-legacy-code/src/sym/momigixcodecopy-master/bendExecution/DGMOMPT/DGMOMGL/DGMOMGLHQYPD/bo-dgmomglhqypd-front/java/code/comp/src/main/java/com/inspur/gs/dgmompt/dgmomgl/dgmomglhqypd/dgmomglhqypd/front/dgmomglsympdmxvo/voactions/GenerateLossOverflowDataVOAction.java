package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdmxvo.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 生成报损报溢数据(弃用)
 */
public class GenerateLossOverflowDataVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] ids;

    public GenerateLossOverflowDataVOAction(String[] ids) {

        this.ids = ids;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
//        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //申领出入库信息的beId    申领1出入库明细编号：LJSLCRKMX
        IStandardLcp slcrkxxLcp = iLcpFactory.createLcpByBEId("e9f11515-8d28-41c0-b152-5ae1d87826cf");
        //盘点任务明细的ids
        List<String> idList = Arrays.asList(ids);
        //需要生成的报损数据的盘点任务明细ids
        List<String> reportingLosses = new ArrayList<>();
        //需要生成的报溢数据的盘点任务明细ids
        List<String> overflowIds = new ArrayList<>();
        if (idList.size() != 0) {
            for (String id : idList) {
                //如果实物库存和盘点数量相同，就不生成报损报溢数据
                EntityFilter entityFilter = new EntityFilter();
                FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.Equal, id, 0, ExpressRelationType.And, ExpressValueType.Value);
                entityFilter.addFilterCondition(condition1);
                //盘点任务明细数据
                if (this.getLcp().query("DGMOMGLSYMPDMX", entityFilter).size() != 0) {
                    IEntityData data = this.getLcp().query("DGMOMGLSYMPDMX", entityFilter).get(0);
                    if (!data.getValue("MomInventoryNumber").toString().equals("0")) {
                        //库存明细id
                        String inventoryId = ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId").toString();
                        //实物库存
                        String momPhysicallnventory = inventoryLcp.retrieve(inventoryId).getData().getValue("MomPhysicallnventory").toString();
                        //盘点数量
                        String momInventoryNumber = data.getValue("MomInventoryNumber").toString();
                        int res = Integer.valueOf(momPhysicallnventory) - Integer.valueOf(momInventoryNumber);
                        //生成报损数据
                        if (res > 0) {
                            reportingLosses.add(id);
                        }
                        //生成报溢数据
                        if (res < 0) {
                            overflowIds.add(id);
                        }

                        //生成报损数据
                        if (res > 0) {
                            reportingLosses.add(id);
                        }
                        //生成报溢数据
                        if (res < 0) {
                            overflowIds.add(id);
                        }
                    }
                }
            }
        }
        if (reportingLosses.size() != 0) {
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.Equal, reportingLosses.get(0), 0, ExpressRelationType.And, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition1);
            //盘点任务明细数据
            IEntityData data = this.getLcp().query("DGMOMGLSYMPDMX", entityFilter).get(0);
            //盘点任务主表id
            String pdMainId = data.getValue("ParentID").toString();
            //盘点任务主表数据
            IEntityData mainData = this.getLcp().retrieve(pdMainId).getData();
            //仓库id
            String momWareHouseId = ((AssociationInfo) mainData.getValue("MomWareHouseId")).getValue("MomWareHouseId").toString();
            //新增
            if (((AssociationInfo) data.getValue("MomSLCRKMX")).getValue("MomSLCRKMX")==null){
                //===================================================新增申领出入库主表信息=============================================================
                IEntityData slcrkxxdata = slcrkxxLcp.retrieveDefault();
                //主表变更集
                ModifyChangeDetail mainChange = new ModifyChangeDetail(slcrkxxdata.getID());
                /*String beID = "e390cc79-b7f3-4c7e-b2d7-55f66cdafef8";
                //业务实体字段标签
                String beFieldLabel = "MomOutCode";
                //默认的编码规则ID
                String defaultCodeRuleId = "5efba762-c5ac-4982-a192-62f20cd82a10";
                String momCode = codeRuleBEAssignService.generate(beID,beFieldLabel,slcrkxxdata,defaultCodeRuleId);*/
                //单据编号
                mainChange.getPropertyChanges().put("MomNumber", "BSD" + new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + String.valueOf(new Random().nextInt(9999) + 1000));
                //单据时间
                mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                //出入库仓库
                AssociationInfo MomWarehouseAssociationInfo = new AssociationInfo();
                //仓库id
                MomWarehouseAssociationInfo.setValue("MomWarehouse", momWareHouseId);
                mainChange.getPropertyChanges().put("MomWarehouse", MomWarehouseAssociationInfo);
                //单据状态
                mainChange.getPropertyChanges().put("MomDocumentStatus", "");
                //经手人
                /*String userName = CAFContext.current.getCurrentSession().getUserName();
                mainChange.getPropertyChanges().put("MomHandledBy",userName);*/
                //单据类型
                mainChange.getPropertyChanges().put("MomDocumentType", "");
                //批量生成报损申领出入库明细数据
                for (String id : reportingLosses) {
                    //新增申领出入库明细数据============================================================
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("LJSLCRKMX");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(slcrkxxdata.getID());
                    IEntityData SLCRKMXData = slcrkxxLcp.retrieveDefaultChild(childCode, mainId);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(SLCRKMXData.getID());
                    IEntityData entityData = this.getLcp().retrieve(id).getData();
                    //物料id
                    AssociationInfo MaterialAssociationInfo = new AssociationInfo();
                    String momMaterialId = ((AssociationInfo) inventoryLcp.retrieve(id).getData().getValue("MomMaterialId")).getValue("MomMaterialId").toString();
                    MaterialAssociationInfo.setValue("MomMaterialId", momMaterialId);
                    childChange.getPropertyChanges().put("MomMaterialId", MaterialAssociationInfo);
                    //盘点数量
                    childChange.getPropertyChanges().put("MomQuantity", new BigDecimal(entityData.getValue("MomInventoryNumber").toString()));
                    //出入库货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    String MomGoodsAllocationId = ((AssociationInfo) entityData.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomGoodsAllocationId").toString();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", MomGoodsAllocationId);
                    childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    //出入库库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    String MomReservoirAreaId = ((AssociationInfo) entityData.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomReservoirAreaId").toString();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", MomReservoirAreaId);
                    childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    mainChange.addChildChangeSet("LJSLCRKMX", childChange);
                    slcrkxxLcp.modify(mainChange);
                    slcrkxxLcp.save();
                    //==============================================把生成的申领出入库信息id存到盘点任务明细==========================================
                    //主表变更集
                    ModifyChangeDetail pdMainChange = new ModifyChangeDetail(pdMainId);
                    ModifyChangeDetail pdrwDetail = new ModifyChangeDetail(SLCRKMXData.getID());
                    AssociationInfo SLCRKMXAreaAssociationInfo = new AssociationInfo();
                    SLCRKMXAreaAssociationInfo.setValue("MomReservoirArea", SLCRKMXData.getID());
                    pdrwDetail.getPropertyChanges().put("MomSLCRKMX", SLCRKMXAreaAssociationInfo);
                    pdMainChange.addChildChangeSet("DGMOMGLSYMPDMX", pdrwDetail);
                    this.getLcp().modify(pdMainChange);
                    this.getLcp().save();
                }
            }
            //修改
            else {
                //申领出入库明细id
                String momSLCRKMXId = ((AssociationInfo) data.getValue("MomSLCRKMX")).getValue("MomSLCRKMX").toString();
                EntityFilter entityFilter1 = new EntityFilter();
                FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.Equal, momSLCRKMXId, 0, ExpressRelationType.And, ExpressValueType.Value);
                entityFilter1.addFilterCondition(filterCondition);
                IEntityData SLCRKMXData = slcrkxxLcp.query("LJSLCRKMX", entityFilter1).get(0);
                //主表变更集
                ModifyChangeDetail mainChange = new ModifyChangeDetail(SLCRKMXData.getValue("ParentID").toString());
                ModifyChangeDetail childChange = new ModifyChangeDetail(SLCRKMXData.getID());
                childChange.getPropertyChanges().put("MomQuantity",new BigDecimal(data.getValue("MomInventoryNumber").toString()));
                mainChange.addChildChangeSet("LJSLCRKMX",childChange);
                slcrkxxLcp.modify(mainChange);
                slcrkxxLcp.save();
            }
        }
        if (overflowIds.size() != 0) {
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.Equal, overflowIds.get(0), 0, ExpressRelationType.And, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition1);
            //盘点任务明细数据
            IEntityData data = this.getLcp().query("DGMOMGLSYMPDMX", entityFilter).get(0);
            //盘点任务主表id
            String pdMainId = data.getValue("ParentID").toString();
            //盘点任务主表数据
            IEntityData mainData = this.getLcp().retrieve(pdMainId).getData();
            //仓库id
            String momWareHouseId = ((AssociationInfo) mainData.getValue("MomWareHouseId")).getValue("MomWareHouseId").toString();
            if (((AssociationInfo) data.getValue("MomSLCRKMX")).getValue("MomSLCRKMX")==null){
                //===================================================新增申领出入库主表信息=============================================================
                IEntityData slcrkxxdata = slcrkxxLcp.retrieveDefault();
                //主表变更集
                ModifyChangeDetail mainChange = new ModifyChangeDetail(slcrkxxdata.getID());
                //单据编号
                mainChange.getPropertyChanges().put("MomNumber", "BYD" + new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + String.valueOf(new Random().nextInt(9999) + 1000));
                //单据时间
                mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                //出入库仓库
                AssociationInfo MomWarehouseAssociationInfo = new AssociationInfo();
                //仓库id
                MomWarehouseAssociationInfo.setValue("MomWarehouse", momWareHouseId);
                mainChange.getPropertyChanges().put("MomWarehouse", MomWarehouseAssociationInfo);
                //单据状态
                mainChange.getPropertyChanges().put("MomDocumentStatus", "");
                //单据类型
                mainChange.getPropertyChanges().put("MomDocumentType", "");
                //批量生成报溢申领出入库明细数据
                for (String id : overflowIds) {
                    //新增申领出入库明细数据============================================================
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("LJSLCRKMX");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(slcrkxxdata.getID());
                    IEntityData SLCRKMXData = slcrkxxLcp.retrieveDefaultChild(childCode, mainId);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(SLCRKMXData.getID());
                    IEntityData entityData = this.getLcp().retrieve(id).getData();
                    //物料id
                    AssociationInfo MaterialAssociationInfo = new AssociationInfo();
                    String momMaterialId = ((AssociationInfo) inventoryLcp.retrieve(id).getData().getValue("MomMaterialId")).getValue("MomMaterialId").toString();
                    MaterialAssociationInfo.setValue("MomMaterialId", momMaterialId);
                    childChange.getPropertyChanges().put("MomMaterialId", MaterialAssociationInfo);
                    //盘点数量
                    childChange.getPropertyChanges().put("MomQuantity", new BigDecimal(entityData.getValue("MomInventoryNumber").toString()));
                    //出入库货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    String MomGoodsAllocationId = ((AssociationInfo) entityData.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomGoodsAllocationId").toString();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", MomGoodsAllocationId);
                    childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    //出入库库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    String MomReservoirAreaId = ((AssociationInfo) entityData.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomReservoirAreaId").toString();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", MomReservoirAreaId);
                    childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    mainChange.addChildChangeSet("LJSLCRKMX", childChange);
                    slcrkxxLcp.modify(mainChange);
                    slcrkxxLcp.save();
                    //==============================================把生成的申领出入库信息id存到盘点任务明细==========================================
                    //主表变更集
                    ModifyChangeDetail pdMainChange = new ModifyChangeDetail(pdMainId);
                    ModifyChangeDetail pdrwDetail = new ModifyChangeDetail(SLCRKMXData.getID());
                    AssociationInfo SLCRKMXAreaAssociationInfo = new AssociationInfo();
                    SLCRKMXAreaAssociationInfo.setValue("MomReservoirArea", SLCRKMXData.getID());
                    pdrwDetail.getPropertyChanges().put("MomSLCRKMX", SLCRKMXAreaAssociationInfo);
                    pdMainChange.addChildChangeSet("DGMOMGLSYMPDMX", pdrwDetail);
                    this.getLcp().modify(pdMainChange);
                    this.getLcp().save();
                }
            }
            //修改
            else {
                //申领出入库明细id
                String momSLCRKMXId = ((AssociationInfo) data.getValue("MomSLCRKMX")).getValue("MomSLCRKMX").toString();
                EntityFilter entityFilter1 = new EntityFilter();
                FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.Equal, momSLCRKMXId, 0, ExpressRelationType.And, ExpressValueType.Value);
                entityFilter1.addFilterCondition(filterCondition);
                IEntityData SLCRKMXData = slcrkxxLcp.query("LJSLCRKMX", entityFilter1).get(0);
                //主表变更集
                ModifyChangeDetail mainChange = new ModifyChangeDetail(SLCRKMXData.getValue("ParentID").toString());
                ModifyChangeDetail childChange = new ModifyChangeDetail(SLCRKMXData.getID());
                childChange.getPropertyChanges().put("MomQuantity",new BigDecimal(data.getValue("MomInventoryNumber").toString()));
                mainChange.addChildChangeSet("LJSLCRKMX",childChange);
                slcrkxxLcp.modify(mainChange);
                slcrkxxLcp.save();
            }
        }
    }
}
