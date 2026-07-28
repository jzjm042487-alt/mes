package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.partinehistory_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 入库红冲
 */
public class copyDataRKVOAction extends AbstractFSAction<String> {
    //主表id
    private String mainId;
    //子表ids
    private String[] childIds;

    public copyDataRKVOAction(String[] childIds, String mainId) {
        this.childIds = childIds;
        this.mainId = mainId;
    }

    @Override
    public void execute() {
        List<String> childIdList = Arrays.asList(childIds);
        if (childIdList.isEmpty()) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要红冲的数据", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition Condition = new FilterCondition(0, "ID", ExpressCompareType.In, childIdList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(Condition);
        //零件出入库明细
        List<IEntityData> childList = this.getLcp().query("DGMOMLJCRKMXSYM", entityFilter);
        //===================================================================零件出入库主表数据=================================================================
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //新增数据默认变更集
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            if (childList.size() > 0) {
                for (IEntityData child : childList) {
                    //入库数量
                    BigDecimal momNumber = BigDecimal.ZERO;
                    if (child.getValue("MomNumber") != null) {
                        momNumber = new BigDecimal(child.getValue("MomNumber").toString());
                    }
                    String momBBID = child.getValue("MomBBID").toString();
                    IEntityData bbData = BBLcp.retrieve(momBBID).getData();
                    BigDecimal kc = new BigDecimal(bbData.getValue("CurrentInventory").toString());
                    BigDecimal res = kc.subtract(momNumber);
                    ModifyChangeDetail bbMainChange = new ModifyChangeDetail(bbData.getID());
                    bbMainChange.getPropertyChanges().put("CurrentInventory", res);
                    BBLcp.modify(bbMainChange);
                    //===================================================================红冲开始==========================================================================
                    ArrayList<String> nodeCodes = new ArrayList<>();
                    nodeCodes.add("DGMOMLJCRKMXSYM");
                    ArrayList<String> list = new ArrayList<>();
                    list.add(mainId);
                    IEntityData newChildData = this.getLcp().retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail newChildDataChange = new ModifyChangeDetail(newChildData.getID());
                    //零件清单
                    AssociationInfo momPartListAssInfo = new AssociationInfo();
                    momPartListAssInfo.setValue("MomPartList", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList"));
                    momPartListAssInfo.setValue("MomPartList_ID", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_ID"));
                    momPartListAssInfo.setValue("MomPartList_Drawing", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_Drawing"));
                    momPartListAssInfo.setValue("MomPartList_CompCode", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_CompCode"));
                    momPartListAssInfo.setValue("MomPartList_CompName", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_CompName"));
                    momPartListAssInfo.setValue("MomPartList_Mrl", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_Mrl"));
                    momPartListAssInfo.setValue("MomPartList_SingleWeight", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_SingleWeight"));
                    momPartListAssInfo.setValue("MomPartList_PlmGuige", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_PlmGuige"));
                    momPartListAssInfo.setValue("MomPartList_RouteLine", ((AssociationInfo) child.getValue("MomPartList")).getValue("MomPartList_RouteLine"));
                    newChildDataChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                    newChildDataChange.getPropertyChanges().put("MomCurrentInventory", child.getValue("MomCurrentInventory"));
                    //货位
                    AssociationInfo momGoodsAllocationAssInfo = new AssociationInfo();
                    momGoodsAllocationAssInfo.setValue("MomGoodsAllocation", ((AssociationInfo) child.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                    momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_ID", ((AssociationInfo) child.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_ID"));
                    momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", ((AssociationInfo) child.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                    newChildDataChange.getPropertyChanges().put("MomGoodsAllocation", momGoodsAllocationAssInfo);
                    //库区
                    AssociationInfo MomReservoirAreaAssInfo = new AssociationInfo();
                    MomReservoirAreaAssInfo.setValue("MomReservoirArea", ((AssociationInfo) child.getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                    MomReservoirAreaAssInfo.setValue("MomReservoirArea_ID", ((AssociationInfo) child.getValue("MomReservoirArea")).getValue("MomReservoirArea_ID"));
                    MomReservoirAreaAssInfo.setValue("MomReservoirArea_MomReservoirAreaName", ((AssociationInfo) child.getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                    newChildDataChange.getPropertyChanges().put("MomReservoirArea", MomReservoirAreaAssInfo);
                    BigDecimal result = new BigDecimal(child.getValue("MomNumber").toString()).subtract(new BigDecimal("2").multiply(new BigDecimal(child.getValue("MomNumber").toString())));
                    newChildDataChange.getPropertyChanges().put("MomNumber", result);
                    newChildDataChange.getPropertyChanges().put("MomBoxNo", child.getValue("MomBoxNo"));
                    newChildDataChange.getPropertyChanges().put("MomNotes", child.getValue("MomNotes"));
                    newChildDataChange.getPropertyChanges().put("MomBBID", child.getValue("MomBBID"));
                    //是否红冲
                    newChildDataChange.getPropertyChanges().put("MomRedRush", "1");
                    newChildDataChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                    newChildDataChange.getPropertyChanges().put("MomMaterialCode", child.getValue("MomMaterialCode"));
                    newChildDataChange.getPropertyChanges().put("MomMaterialId", child.getValue("MomMaterialId"));
                    newChildDataChange.getPropertyChanges().put("MomBJGUID", child.getValue("MomBJGUID"));
                    //================================================新增数据id回写到原素据标识字段==================================================================
                    ModifyChangeDetail detail = new ModifyChangeDetail(child.getID());
                    detail.getPropertyChanges().put("MomFlag", newChildData.getID());
                    detail.getPropertyChanges().put("MomRedRush", "1");
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", newChildDataChange);
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", detail);
                    mainChange.getPropertyChanges().put("Version", new Date());
                    this.getLcp().modify(mainChange);
                    this.getLcp().save();
                    //===================================================================红冲结束=========================================================================
                }
            }
            BBLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "红冲失败！" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
