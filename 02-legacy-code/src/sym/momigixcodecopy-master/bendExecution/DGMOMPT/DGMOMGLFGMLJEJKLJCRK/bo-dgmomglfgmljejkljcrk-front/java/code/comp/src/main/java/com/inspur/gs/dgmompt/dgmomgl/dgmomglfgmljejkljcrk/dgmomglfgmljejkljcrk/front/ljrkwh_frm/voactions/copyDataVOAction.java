package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljrkwh_frm.voactions;

import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;

/**
 * 入库复制数据
 */
public class copyDataVOAction extends AbstractFSAction<String> {
    private String id;
    private String copyid;

    public copyDataVOAction(String id, String copyid) {
        this.id = id;
        this.copyid = copyid;
    }

    @Override
    public void execute() {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        //原始数据
        IEntityData data = getLcp().retrieve(id).getData();
        IEntityData data1 = this.getLcp().retrieve(copyid).getData();
        //新增数据默认变更集
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data1.getID());
        //beID
        String beID = "e390cc79-b7f3-4c7e-b2d7-55f66cdafef8";
        //业务实体字段标签
        String beFieldLabel = "MomCode";
        //默认的编码规则ID
        String defaultCodeRuleId = "6779189f-3cca-4a1c-b815-316424c9bc9d";
        String momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, data1, defaultCodeRuleId);
        //入库单据编号
        changeDetail.getPropertyChanges().put("MomCode", momCode);
        //厂商
        changeDetail.getPropertyChanges().put("MomManufacturers", data.getValue("MomManufacturers"));
        //入库仓库
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId"));
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId_ID", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId_ID"));
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId_MomWarehouseName", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId_MomWarehouseName"));
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId_MomWarehouseCode", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId_MomWarehouseCode"));
        changeDetail.getPropertyChanges().put("MomWarehouseId", data1.getValue("MomWarehouseId"));
        //单据类型
        changeDetail.getPropertyChanges().put("MomDocumentType", data1.getValue("MomDocumentType"));
        //单据时间
        changeDetail.getPropertyChanges().put("MomDocumentTime", new Date());
        //经手人
        AssoInfoBase domainAssInfo = (AssoInfoBase) data1.getValue("MomHandledBy");
        domainAssInfo.setValue("MomHandledBy", ((IValuesContainer) data.getValue("MomHandledBy")).getValue("MomHandledBy").toString());
        domainAssInfo.setValue("MomHandledBy_Name", ((IValuesContainer) data.getValue("MomHandledBy")).getValue("MomHandledBy_Name").toString());
        domainAssInfo.setValue("MomHandledBy_Code", ((IValuesContainer) data.getValue("MomHandledBy")).getValue("MomHandledBy_Code").toString());
        changeDetail.getPropertyChanges().put("MomHandledBy", domainAssInfo);
        //生产管理
        AssociationInfo momProductionPlanAssInfo = new AssociationInfo();
        momProductionPlanAssInfo.setValue("MomProductionPlan", ((AssociationInfo) data.getValue("MomProductionPlan")).getValue("MomProductionPlan"));
        momProductionPlanAssInfo.setValue("MomProductionPlan_momJobNumber", ((AssociationInfo) data.getValue("MomProductionPlan")).getValue("MomProductionPlan_momJobNumber"));
        momProductionPlanAssInfo.setValue("MomProductionPlan_momPartsDrawingNumber", ((AssociationInfo) data.getValue("MomProductionPlan")).getValue("MomProductionPlan_momPartsDrawingNumber"));
        momProductionPlanAssInfo.setValue("MomProductionPlan_momPartsDrawingName", ((AssociationInfo) data.getValue("MomProductionPlan")).getValue("MomProductionPlan_momPartsDrawingName"));
        changeDetail.getPropertyChanges().put("MomProductionPlan", momProductionPlanAssInfo);
        changeDetail.getPropertyChanges().put("MomNotes", data.getValue("MomNotes"));
        //单据状态
        changeDetail.getPropertyChanges().put("MomDocumentState", data.getValue("MomDocumentType"));
        //库存总数((AssociationInfo)
        changeDetail.getPropertyChanges().put("MomTotalNumber", data.getValue("MomTotalNumber"));
        changeDetail.getPropertyChanges().put("MomJobNumber", data.getValue("MomJobNumber"));
        changeDetail.getPropertyChanges().put("MomPartDrawingNo", data.getValue("MomPartDrawingNo"));
//        AssociationInfo associationInfo = new AssociationInfo();
//        associationInfo.setValue("MomApplicant", userId);
//        associationInfo.setValue("MomApplicant_ID", userId);
//        associationInfo.setValue("MomApplicant_Name", userName);
//        changeDetail.getPropertyChanges().put("MomApplicant", associationInfo);
        changeDetail.getPropertyChanges().put("Version", new Date());
        //子表数据
        for (IEntityData data2 : data.getChilds().get("DGMOMLJCRKMXSYM")) {
            //如果状态为已红冲就不复制数据
            if (data2.getValue("MomRedRush").toString().equals("0")) {
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMLJCRKMXSYM");
                ArrayList<String> list = new ArrayList<>();
                list.add(data1.getID());
                IEntityData data3 = this.getLcp().retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(data3.getID());
                //零件清单id
                AssociationInfo momPartListAssInfo = new AssociationInfo();
                momPartListAssInfo.setValue("MomPartList", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList"));
                momPartListAssInfo.setValue("MomPartList_ID", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_ID"));
                momPartListAssInfo.setValue("MomPartList_Drawing", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_Drawing"));
                momPartListAssInfo.setValue("MomPartList_CompCode", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_CompCode"));
                momPartListAssInfo.setValue("MomPartList_CompName", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_CompName"));
                momPartListAssInfo.setValue("MomPartList_Mrl", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_Mrl"));
                momPartListAssInfo.setValue("MomPartList_SingleWeight", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_SingleWeight"));
                momPartListAssInfo.setValue("MomPartList_PlmGuige", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_PlmGuige"));
                momPartListAssInfo.setValue("MomPartList_RouteLine", ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList_RouteLine"));
                childChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                //当前库存
                childChange.getPropertyChanges().put("MomCurrentInventory", data2.getValue("MomCurrentInventory"));
                //入库货位
                AssociationInfo momGoodsAllocationAssInfo = new AssociationInfo();
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation", ((AssociationInfo) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_ID", ((AssociationInfo) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_ID"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", ((AssociationInfo) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                childChange.getPropertyChanges().put("MomGoodsAllocation", momGoodsAllocationAssInfo);
                //入库库区
                AssociationInfo MomReservoirAreaAssInfo = new AssociationInfo();
                MomReservoirAreaAssInfo.setValue("MomReservoirArea", ((AssociationInfo) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_ID", ((AssociationInfo) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea_ID"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_MomReservoirAreaName", ((AssociationInfo) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                childChange.getPropertyChanges().put("MomReservoirArea", MomReservoirAreaAssInfo);
                //入库数量
                childChange.getPropertyChanges().put("MomNumber", data2.getValue("MomNumber"));
                //箱号
                childChange.getPropertyChanges().put("MomBoxNo", data2.getValue("MomBoxNo"));
                //备注
                childChange.getPropertyChanges().put("MomNotes", data2.getValue("MomNotes"));
                //是否红冲
                childChange.getPropertyChanges().put("MomRedRush", data2.getValue("MomRedRush"));
                childChange.getPropertyChanges().put("MomMaterialCode", data2.getValue("MomMaterialCode"));
                childChange.getPropertyChanges().put("MomMaterialId", data2.getValue("MomMaterialId"));
                childChange.getPropertyChanges().put("MomBJGUID", data2.getValue("MomBJGUID"));
                //入库时间
                childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                changeDetail.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
            }
        }
        getLcp().modify(changeDetail);
    }
}
