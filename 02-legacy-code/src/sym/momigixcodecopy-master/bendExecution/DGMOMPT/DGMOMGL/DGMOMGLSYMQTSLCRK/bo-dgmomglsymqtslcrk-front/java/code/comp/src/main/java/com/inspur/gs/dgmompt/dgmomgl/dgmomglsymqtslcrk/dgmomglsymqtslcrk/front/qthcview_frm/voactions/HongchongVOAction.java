package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcview_frm.voactions;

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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class HongchongVOAction extends AbstractFSAction<String> {

    private String mainId;
    private String[] childIds;
    private String flag;

    public HongchongVOAction(String mainId, String[] childIds, String flag) {

        this.mainId = mainId;
        this.childIds = childIds;
        this.flag = flag;
    }

    @Override
    public void execute() {
        List<String> childIdList = Arrays.asList(childIds);
        if (childIdList.size() == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要红冲的数据", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp kcmxLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition Condition = new FilterCondition(0, "ID", ExpressCompareType.In, childIdList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(Condition);
        List<IEntityData> childList = this.getLcp().query("LJSLCRKMX", entityFilter);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //新增数据默认变更集
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            mainChange.getPropertyChanges().put("MomHandledBy", CAFContext.current.getCurrentSession().getUserName());
//            mainChange.getPropertyChanges().put("Version", new Date());
            ArrayList<String> code = new ArrayList<>();
            code.add("LJSLCRKMX");
            ArrayList<String> mainIds = new ArrayList<>();
            mainIds.add(mainId);
            if (childList.size() > 0) {
                for (IEntityData child : childList) {
                    IEntityData newChildData = this.getLcp().retrieveDefaultChild(code, mainIds);
                    BigDecimal momQuantity = new BigDecimal(child.getValue("MomQuantity").toString());
                    String kcmxId = child.getValue("MomBy9").toString();
                    ModifyChangeDetail newDetail = new ModifyChangeDetail(newChildData.getID());
                    AssociationInfo wlAss = new AssociationInfo();
                    wlAss.setValue("MomMaterialId", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId"));
                    wlAss.setValue("MomMaterialId_MomMaterialCode", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId_MomMaterialCode"));
                    wlAss.setValue("MomMaterialId_MomMaterialName", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId_MomMaterialName"));
                    wlAss.setValue("MomMaterialId_MomMark", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId_MomMark"));
                    wlAss.setValue("MomMaterialId_MomSpecifications", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId_MomSpecifications"));
                    wlAss.setValue("MomMaterialId_MomUnit", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId_MomUnit"));
                    wlAss.setValue("MomMaterialId", ((AssociationInfo) child.getValue("MomMaterialId")).getValue("MomMaterialId"));
                    newDetail.getPropertyChanges().put("MomMaterialId", wlAss);
                    newDetail.getPropertyChanges().put("MomQuantity", child.getValue("MomQuantity"));
                    newDetail.getPropertyChanges().put("MomIsSpecialUse", child.getValue("MomIsSpecialUse"));
                    AssociationInfo hwAss = new AssociationInfo();
                    hwAss.setValue("MomGoodsAllocation", ((AssociationInfo) child.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                    hwAss.setValue("MomGoodsAllocation_MomGoodsAllocation", ((AssociationInfo) child.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                    newDetail.getPropertyChanges().put("MomGoodsAllocation", hwAss);
                    newDetail.getPropertyChanges().put("MomGoodsAllocationName", ((AssociationInfo) child.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                    newDetail.getPropertyChanges().put("MomWorkOrderRemarks", child.getValue("MomWorkOrderRemarks"));
                    AssociationInfo kqAss = new AssociationInfo();
                    kqAss.setValue("MomReservoirArea", ((AssociationInfo) child.getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                    kqAss.setValue("MomReservoirArea_MomReservoirAreaName", ((AssociationInfo) child.getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                    newDetail.getPropertyChanges().put("MomReservoirArea", kqAss);
                    newDetail.getPropertyChanges().put("MomReservoirAreaName", ((AssociationInfo) child.getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                    newDetail.getPropertyChanges().put("MomInOrOutBoundTime", new Date());
                    newDetail.getPropertyChanges().put("MomInspectionCode", child.getValue("MomInspectionCode"));
                    newDetail.getPropertyChanges().put("MomPeriodValidity", child.getValue("MomPeriodValidity"));
                    newDetail.getPropertyChanges().put("MomIsSpecialUse", child.getValue("MomIsSpecialUse"));
                    newDetail.getPropertyChanges().put("MomBakingCount", child.getValue("MomBakingCount"));
                    newDetail.getPropertyChanges().put("MomJobNumber", child.getValue("MomJobNumber"));
                    newDetail.getPropertyChanges().put("MomComponentDrawing", child.getValue("MomComponentDrawing"));
                    ModifyChangeDetail oldDetail = new ModifyChangeDetail(child.getID());
                    newDetail.getPropertyChanges().put("MomQuantity", momQuantity.subtract(momQuantity).subtract(momQuantity));
                    newDetail.getPropertyChanges().put("MomRedRush", "2");
                    oldDetail.getPropertyChanges().put("MomRedRush", "1");
                    mainChange.addChildChangeSet("LJSLCRKMX", oldDetail);
                    mainChange.addChildChangeSet("LJSLCRKMX", newDetail);
                    this.getLcp().modify(mainChange);
                    IEntityData kcmxData = kcmxLcp.retrieve(kcmxId).getData();
                    if (kcmxData == null) {
                        throw new Exception("不存在库存明细，ID为" + kcmxId + " 请检查数据是否存在！");
                    }
                    BigDecimal momPhysicallnventory = new BigDecimal(kcmxData.getValue("MomPhysicallnventory").toString());
                    ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxId);
                    if (flag.equals("0")) {
                        kcmxChange.getPropertyChanges().put("MomPhysicallnventory", momPhysicallnventory.subtract(momQuantity));
                    } else {
                        kcmxChange.getPropertyChanges().put("MomPhysicallnventory", momPhysicallnventory.add(momQuantity));
                    }
                    kcmxLcp.modify(kcmxChange);
                }
            }
            this.getLcp().save();
            kcmxLcp.save();
            tran.commit();
        } catch (Throwable e) {
            e.printStackTrace();
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "红冲失败!" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
