package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdrw_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * 结束盘点
 */
public class EndInventoryVOAction extends AbstractFSAction<VoidActionResult> {

    //盘点任务id
    private String id;
    //标识（1：pc 2：app）
    private String flag;
    //0：审核通过 1：审核不通过
    private String status;

    public EndInventoryVOAction(String id, String flag, String status) {
        this.id = id;
        this.flag = flag;
        this.status = status;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //申领出入库信息的beId    申领1出入库明细编号：LJSLCRKMX
        IStandardLcp slcrkxxLcp = iLcpFactory.createLcpByBEId("e9f11515-8d28-41c0-b152-5ae1d87826cf");
        EntityFilter entityFilter1 = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, id, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter1.addFilterCondition(condition);
        //此盘点任务下的所有盘点明细数据
        List<IEntityData> pdmxList = this.getLcp().query("DGMOMGLSYMPDMX", entityFilter1);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //主表变更集
            ModifyChangeDetail mainChange1 = new ModifyChangeDetail(id);
            //盘点状态改为已完成
           /* if (flag != null && flag.equals("1")) {
                if (status != null && status.equals("0")) {
                    mainChange1.getPropertyChanges().put("MomInventoryState", "2");
                } else {
                    mainChange1.getPropertyChanges().put("MomInventoryState", "1");
                }
            } else {
                mainChange1.getPropertyChanges().put("MomInventoryState", "4");
            }*/
            mainChange1.getPropertyChanges().put("MomInventoryState", flag != null && flag.equals("2") ? "3" : status != null && status.equals("0") ? "2" : "1");
            for (IEntityData data : pdmxList) {
                BigDecimal bigDecimal = data.getValue("MomInventoryNumber") == null ? BigDecimal.ZERO : new BigDecimal(data.getValue("MomInventoryNumber").toString());
                if (bigDecimal.compareTo(BigDecimal.ZERO) == 0) {
                    //子表变更集
                    ModifyChangeDetail childChange = new ModifyChangeDetail(data.getID());
                    //实物库存
                    Object value = ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomPhysicallnventory");
                    if (value == null) {
                        throw new Exception("盘点明细对应的库存明细实物库存为null,盘点明细ID为：" + data.getID());
                    }
                    String momPhysicallnventory = value.toString();
                    childChange.getPropertyChanges().put("MomInventoryNumber", new BigDecimal(momPhysicallnventory));
                    mainChange1.addChildChangeSet("DGMOMGLSYMPDMX", childChange);
                }
                this.getLcp().modify(mainChange1);
            }
            this.getLcp().save();
            if (flag != null && flag.equals("1") && status != null && status.equals("0")) {
                //需要生成的报损数据的盘点任务明细ids
                List<IEntityData> reportingLosses = new ArrayList<>();
                //需要生成的报溢数据的盘点任务明细ids
                List<IEntityData> overflowIds = new ArrayList<>();
                //盘点主表数据
                IEntityData pdMainData = this.getLcp().retrieve(id).getData();
                //仓库id
                String momWareHouseId = ((AssociationInfo) pdMainData.getValue("MomWareHouseId")).getValue("MomWareHouseId").toString();
                String momWareHouseName = ((AssociationInfo) pdMainData.getValue("MomWareHouseId")).getValue("MomWareHouseId_MomWarehouseName").toString();
                for (IEntityData mxData : pdmxList) {
                    //如果实物库存和盘点数量相同，就不生成报损报溢数据
                    if (!mxData.getValue("MomInventoryNumber").toString().equals("0")) {
                        //库存明细id
                        String inventoryId = ((AssociationInfo) mxData.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId").toString();
                        //实物库存
                        IEntityData data = inventoryLcp.retrieve(inventoryId).getData();
//                    String kqId = ((AssociationInfo) data.getValue("MomReservoirAreaId")).getValue("MomReservoirAreaId").toString();
                        String momPhysicallnventory = data.getValue("MomPhysicallnventory").toString();
                        //盘点数量
                        String momInventoryNumber = mxData.getValue("MomInventoryNumber").toString();
                        String ykNumber = mxData.getValue("ProfitLossFigures").toString();
                        int res = new BigDecimal(momPhysicallnventory).compareTo(new BigDecimal(momInventoryNumber));
                        //生成报损数据
                        if (res > 0) {
                            reportingLosses.add(mxData);
                            ModifyChangeDetail detail = new ModifyChangeDetail(inventoryId);
                            detail.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(momPhysicallnventory).subtract(new BigDecimal(ykNumber).abs()));
                            inventoryLcp.modify(detail);
                        }
                        //生成报溢数据
                        if (res < 0) {
                            overflowIds.add(mxData);
                            ModifyChangeDetail detail = new ModifyChangeDetail(inventoryId);
                            detail.getPropertyChanges().put("MomPhysicallnventory", new BigDecimal(momPhysicallnventory).add(new BigDecimal(ykNumber)));
                            inventoryLcp.modify(detail);
                        }
                    }
                }
                if (reportingLosses.size() != 0) {
                    //===================================================新增申领出入库主表信息=============================================================
                    IEntityData slcrkxxdata = slcrkxxLcp.retrieveDefault();
                    //主表变更集
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(slcrkxxdata.getID());
                    String momCode = "BSD" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + String.valueOf(new Random().nextInt(999) + 100);
                    //单据编号
                    mainChange.getPropertyChanges().put("MomNumber", momCode);
                    //单据时间
                    mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                    //出入库仓库
                    AssociationInfo MomWarehouseAssociationInfo = new AssociationInfo();
                    //仓库id
                    MomWarehouseAssociationInfo.setValue("MomWarehouse", momWareHouseId);
                    mainChange.getPropertyChanges().put("MomWarehouse", MomWarehouseAssociationInfo);
                    mainChange.getPropertyChanges().put("MomWarehouseName", momWareHouseName);
                    //单据状态
                    mainChange.getPropertyChanges().put("MomDocumentStatus", "1");
                    //经手人
                    String userName = CAFContext.current.getCurrentSession().getUserName();
                    mainChange.getPropertyChanges().put("MomHandledBy", userName);
                    //单据类型
                    mainChange.getPropertyChanges().put("MomDocumentType", "5");
                    //报溢报损类型
                    mainChange.getPropertyChanges().put("MomReportLossesType", "0");
                    for (IEntityData data : reportingLosses) {
                        Object kqId = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomReservoirAreaId")).getValue("MomReservoirAreaId");
//                    Object kqName = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomReservoirAreaId")).getValue("MomReservoirArea_MomReservoirAreaName");
                        Object MomGoodsAllocationId = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomGoodsAllocationId")).getValue("MomGoodsAllocationId");
//                    Object hwName = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomGoodsAllocationId")).getValue("MomGoodsAllocation_MomGoodsAllocation");
                        Object code = ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomInspectionCode");
                        Object periodValidity = ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomPeriodValidity");
                        //新增
                        if (((AssociationInfo) data.getValue("MomSLCRKMX")).getValue("MomSLCRKMX") == null) {
                            //新增申领出入库明细数据============================================================
                            ArrayList<String> childCode = new ArrayList<>();
                            childCode.add("LJSLCRKMX");
                            ArrayList<String> mainId = new ArrayList<>();
                            mainId.add(slcrkxxdata.getID());
                            IEntityData SLCRKMXData = slcrkxxLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(SLCRKMXData.getID());
                            //物料id
                            AssociationInfo MaterialAssociationInfo = new AssociationInfo();
                            String momMaterialId = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomMaterialId")).getValue("MomMaterialId").toString();
                            MaterialAssociationInfo.setValue("MomMaterialId", momMaterialId);
                            childChange.getPropertyChanges().put("MomMaterialId", MaterialAssociationInfo);
                            //盘点数量---盈亏数
                            childChange.getPropertyChanges().put("MomQuantity", new BigDecimal(data.getValue("ProfitLossFigures").toString()).abs());
                            childChange.getPropertyChanges().put("MomPeriodValidity", periodValidity);
                            childChange.getPropertyChanges().put("MomInspectionCode", code);
                            childChange.getPropertyChanges().put("MomInOrOutBoundTime", new Date());
                            //出入库货位
                            AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                            GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", MomGoodsAllocationId);
                            childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                            //出入库库区
                            AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                            ReservoirAreaAssociationInfo.setValue("MomReservoirArea", kqId);
                            childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                            //检验编码
                            mainChange.addChildChangeSet("LJSLCRKMX", childChange);
                            slcrkxxLcp.modify(mainChange);
                            slcrkxxLcp.save();
                            //==============================================把生成的申领出入库信息id存到盘点任务明细==========================================
                            //主表变更集
                            ModifyChangeDetail pdMainChange = new ModifyChangeDetail(id);
                            ModifyChangeDetail pdrwDetail = new ModifyChangeDetail(data.getID());
                            AssociationInfo SLCRKMXAreaAssociationInfo = new AssociationInfo();
                            SLCRKMXAreaAssociationInfo.setValue("MomSLCRKMX", SLCRKMXData.getID());
                            pdrwDetail.getPropertyChanges().put("MomSLCRKMX", SLCRKMXAreaAssociationInfo);
                            pdMainChange.addChildChangeSet("DGMOMGLSYMPDMX", pdrwDetail);
                            this.getLcp().modify(pdMainChange);
                            this.getLcp().save();
                        }
                    }
                }
                if (overflowIds.size() != 0) {
                    //===================================================新增申领出入库主表信息=============================================================
                    IEntityData slcrkxxdata = slcrkxxLcp.retrieveDefault();
                    //主表变更集
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(slcrkxxdata.getID());
                    //单据编号
                    mainChange.getPropertyChanges().put("MomNumber", "BYD" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + String.valueOf(new Random().nextInt(999) + 100));
                    //单据时间
                    mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                    //出入库仓库
                    AssociationInfo MomWarehouseAssociationInfo = new AssociationInfo();
                    //仓库id
                    MomWarehouseAssociationInfo.setValue("MomWarehouse", momWareHouseId);
                    mainChange.getPropertyChanges().put("MomWarehouse", MomWarehouseAssociationInfo);
                    mainChange.getPropertyChanges().put("MomWarehouseName", momWareHouseName);
                    //单据状态
                    mainChange.getPropertyChanges().put("MomDocumentStatus", "1");
                    //经手人
                    String userName = CAFContext.current.getCurrentSession().getUserName();
                    mainChange.getPropertyChanges().put("MomHandledBy", userName);
                    //单据类型
                    mainChange.getPropertyChanges().put("MomDocumentType", "6");
                    //报溢报损类型
                    mainChange.getPropertyChanges().put("MomReportLossesType", "1");
                    for (IEntityData data : overflowIds) {
                        Object kqId = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomReservoirAreaId")).getValue("MomReservoirAreaId");
//                    Object kqName = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomReservoirAreaId")).getValue("MomReservoirArea_MomReservoirAreaName");
                        Object MomGoodsAllocationId = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomGoodsAllocationId")).getValue("MomGoodsAllocationId");
//                    Object hwName = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomGoodsAllocationId")).getValue("MomGoodsAllocation_MomGoodsAllocation");
                        Object code = ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomInspectionCode");
                        Object periodValidity = ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomPeriodValidity");
                        //新增
                        if (((AssociationInfo) data.getValue("MomSLCRKMX")).getValue("MomSLCRKMX") == null) {
                            //新增申领出入库明细数据============================================================
                            ArrayList<String> childCode = new ArrayList<>();
                            childCode.add("LJSLCRKMX");
                            ArrayList<String> mainId = new ArrayList<>();
                            mainId.add(slcrkxxdata.getID());
                            IEntityData SLCRKMXData = slcrkxxLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(SLCRKMXData.getID());
                            //物料id
                            AssociationInfo MaterialAssociationInfo = new AssociationInfo();
                            String momMaterialId = ((AssociationInfo) ((AssociationInfo) data.getValue("MomInventoryDetailsId")).getValue("MomInventoryDetailsId_MomMaterialId")).getValue("MomMaterialId").toString();
                            MaterialAssociationInfo.setValue("MomMaterialId", momMaterialId);
                            childChange.getPropertyChanges().put("MomMaterialId", MaterialAssociationInfo);
                            //盘点数量
                            childChange.getPropertyChanges().put("MomQuantity", new BigDecimal(data.getValue("ProfitLossFigures").toString()));
                            childChange.getPropertyChanges().put("MomPeriodValidity", periodValidity);
                            childChange.getPropertyChanges().put("MomInOrOutBoundTime", new Date());
                            //出入库货位
                            AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                            GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", MomGoodsAllocationId);
                            childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                            //出入库库区
                            AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                            ReservoirAreaAssociationInfo.setValue("MomReservoirArea", kqId);
                            childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                            //检验编码
                            childChange.getPropertyChanges().put("MomInspectionCode", code);
                            mainChange.addChildChangeSet("LJSLCRKMX", childChange);
                            slcrkxxLcp.modify(mainChange);
                            slcrkxxLcp.save();
                            //==============================================把生成的申领出入库信息id存到盘点任务明细==========================================
                            //主表变更集
                            ModifyChangeDetail pdMainChange = new ModifyChangeDetail(id);
                            ModifyChangeDetail pdrwDetail = new ModifyChangeDetail(data.getID());
                            AssociationInfo SLCRKMXAreaAssociationInfo = new AssociationInfo();
                            SLCRKMXAreaAssociationInfo.setValue("MomSLCRKMX", SLCRKMXData.getID());
                            pdrwDetail.getPropertyChanges().put("MomSLCRKMX", SLCRKMXAreaAssociationInfo);
                            pdMainChange.addChildChangeSet("DGMOMGLSYMPDMX", pdrwDetail);
                            this.getLcp().modify(pdMainChange);
                            this.getLcp().save();
                        }
                    }
                }
                inventoryLcp.save();
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode" + e.getLocalizedMessage(), e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
