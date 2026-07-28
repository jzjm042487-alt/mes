package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.service.impl;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.service.IInventoryTaskService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.vo.InventoryTaskVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author sym
 * @name IInventoryTaskImpl
 * @title null.java
 * @Date 2024:09:30 13:37:03
 **/
@Service
public class IInventoryTaskImpl extends BaseService implements IInventoryTaskService {
    /**
     * 新增盘点任务明细数据
     *
     * @param inventoryTaskVos
     * @return
     */
    @Override
    public Result addPdDetailData(List<InventoryTaskVo> inventoryTaskVos) {
        if (CollectionUtils.isEmpty(inventoryTaskVos)) {
            return Result.error("新增对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.KCMXMETAID.getMetaId());
//        IStandardLcp wlLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.WLJCSJWHMETAID.getMetaId());
        IStandardLcp pdLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PDRWMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ArrayList<String> childCode = new ArrayList<>();
            childCode.add("DGMOMGLSYMPDMX");
            ArrayList<String> mainId = new ArrayList<>();
            mainId.add(inventoryTaskVos.get(0).getMainId());
            ModifyChangeDetail pdMainChange = new ModifyChangeDetail(inventoryTaskVos.get(0).getMainId());
            for (InventoryTaskVo inventoryTaskVo : inventoryTaskVos) {
                IEntityData kcmxData = kcmxLcp.retrieveDefault();
                ModifyChangeDetail kcmxChange = encapsulatingData(kcmxData, inventoryTaskVo);
                kcmxLcp.modify(kcmxChange);
                IEntityData PDMXData = pdLcp.retrieveDefaultChild(childCode, mainId);
                ModifyChangeDetail childChange = new ModifyChangeDetail(PDMXData.getID());
                AssociationInfo inventoryAssociationInfo = new AssociationInfo();
                inventoryAssociationInfo.setValue("MomInventoryDetailsId", kcmxData.getID());
                childChange.getPropertyChanges().put("MomInventoryDetailsId", inventoryAssociationInfo);
                childChange.getPropertyChanges().put("MomPhysicalInventory", BigDecimal.ZERO);
                childChange.getPropertyChanges().put("ProfitLossFigures", inventoryTaskVo.getMomNumber());
                childChange.getPropertyChanges().put("MomInventoryNumber", inventoryTaskVo.getMomNumber());
                AssociationInfo ryAss = new AssociationInfo();
                ryAss.setValue("MomEmployeeId",  CAFContext.current.getCurrentSession().getUserId());
                childChange.getPropertyChanges().put("MomEmployeeId", ryAss);
                pdMainChange.addChildChangeSet("DGMOMGLSYMPDMX", childChange);
                pdLcp.modify(pdMainChange);
            }
            kcmxLcp.save();
            pdLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("新增失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return Result.OK("新增成功！");
    }

    private ModifyChangeDetail encapsulatingData(IEntityData kcmxData, InventoryTaskVo inventoryTaskVo) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxData.getID());
        kcmxChange.getPropertyChanges().put("MomPhysicallnventory", BigDecimal.ZERO);
        //货位
        AssociationInfo goodsAllocationAssociationInfo = new AssociationInfo();
        goodsAllocationAssociationInfo.setValue("MomGoodsAllocationId", inventoryTaskVo.getHwId());
        kcmxChange.getPropertyChanges().put("MomGoodsAllocationId", goodsAllocationAssociationInfo);
        //货位
        AssociationInfo ckAssociationInfo = new AssociationInfo();
        ckAssociationInfo.setValue("MomWarehouseId", inventoryTaskVo.getCkId());
        kcmxChange.getPropertyChanges().put("MomWarehouseId", ckAssociationInfo);
        //库区
        AssociationInfo reservoirAreaAssociationInfo = new AssociationInfo();
        reservoirAreaAssociationInfo.setValue("MomReservoirAreaId", inventoryTaskVo.getKqId());
        kcmxChange.getPropertyChanges().put("MomReservoirAreaId", reservoirAreaAssociationInfo);
        //库区
        AssociationInfo wlAssociationInfo = new AssociationInfo();
        wlAssociationInfo.setValue("MomMaterialId", inventoryTaskVo.getWlId());
        kcmxChange.getPropertyChanges().put("MomMaterialId", wlAssociationInfo);
        kcmxChange.getPropertyChanges().put("MomInspectionCode", inventoryTaskVo.getVerifyCode());
        kcmxChange.getPropertyChanges().put("MomPeriodValidity", (inventoryTaskVo.getPeriodValidity() == null || "".equals(inventoryTaskVo.getPeriodValidity())) ? new Date() : format.parse(inventoryTaskVo.getPeriodValidity()));
        return kcmxChange;
    }
}
