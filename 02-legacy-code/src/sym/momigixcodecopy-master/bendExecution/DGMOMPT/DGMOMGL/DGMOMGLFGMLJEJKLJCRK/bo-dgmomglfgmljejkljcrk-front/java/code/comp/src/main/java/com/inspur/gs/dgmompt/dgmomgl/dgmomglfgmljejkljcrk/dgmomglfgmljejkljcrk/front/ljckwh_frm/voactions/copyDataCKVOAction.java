package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljckwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * 出库复制数据
 */
public class copyDataCKVOAction extends AbstractFSAction<VoidActionResult> {

    private String id;
    private String copyid;


    public copyDataCKVOAction(String id, String copyid) {

        this.id = id;
        this.copyid = copyid;
    }

    @Override
    public void execute() {
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //零件出入库报表的beId
        IStandardLcp bbLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        //原始数据
        IEntityData data = getLcp().retrieve(id).getData();
        IEntityData data1 = this.getLcp().retrieve(copyid).getData();
        //新增数据默认变更集
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data1.getID());
        String beID = "e390cc79-b7f3-4c7e-b2d7-55f66cdafef8";
        //业务实体字段标签
        String beFieldLabel = "MomOutCode";
        //默认的编码规则ID
        String defaultCodeRuleId = "5efba762-c5ac-4982-a192-62f20cd82a10";
        String momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, data1, defaultCodeRuleId);
        //出库单据编号
        changeDetail.getPropertyChanges().put("MomOutCode", momCode);
        //厂商
        if (data.getValue("MomManufacturers") != null) {
            changeDetail.getPropertyChanges().put("MomManufacturers", data.getValue("MomManufacturers"));
        } else {
            changeDetail.getPropertyChanges().put("MomManufacturers", "");
        }
        String ckId = ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
        //入库仓库
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId"));
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId_ID", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId_ID"));
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId_MomWarehouseName", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId_MomWarehouseName"));
        ((IValuesContainer) data1.getValue("MomWarehouseId")).setValue("MomWarehouseId_MomWarehouseCode", ((IValuesContainer) data.getValue("MomWarehouseId")).getValue("MomWarehouseId_MomWarehouseCode"));
        changeDetail.getPropertyChanges().put("MomWarehouseId", data.getValue("MomWarehouseId"));
        //单据类型
        changeDetail.getPropertyChanges().put("MomDocumentType", data.getValue("MomDocumentType"));
        //单据时间
        changeDetail.getPropertyChanges().put("MomDocumentTime", new Date());
        //经手人
        AssoInfoBase domainAssInfo = (AssoInfoBase) data1.getValue("MomHandledBy");
        domainAssInfo.setValue("MomHandledBy", ((AssociationInfo) data.getValue("MomHandledBy")).getValue("MomHandledBy").toString());
        domainAssInfo.setValue("MomHandledBy_Name", ((AssociationInfo) data.getValue("MomHandledBy")).getValue("MomHandledBy_Name").toString());
        domainAssInfo.setValue("MomHandledBy_Code", ((AssociationInfo) data.getValue("MomHandledBy")).getValue("MomHandledBy_Code").toString());
        changeDetail.getPropertyChanges().put("MomHandledBy", domainAssInfo);
        //生产管理
        AssociationInfo momProductionPlanAssInfo = new AssociationInfo();
        momProductionPlanAssInfo.setValue("MomProductionPlan", ((IValuesContainer) data.getValue("MomProductionPlan")).getValue("MomProductionPlan"));
        momProductionPlanAssInfo.setValue("MomProductionPlan_momJobNumber", ((IValuesContainer) data.getValue("MomProductionPlan")).getValue("MomProductionPlan_momJobNumber"));
        momProductionPlanAssInfo.setValue("MomProductionPlan_momPartsDrawingNumber", ((IValuesContainer) data.getValue("MomProductionPlan")).getValue("MomProductionPlan_momPartsDrawingNumber"));
        momProductionPlanAssInfo.setValue("MomProductionPlan_momPartsDrawingName", ((IValuesContainer) data.getValue("MomProductionPlan")).getValue("MomProductionPlan_momPartsDrawingName"));
        changeDetail.getPropertyChanges().put("MomProductionPlan", momProductionPlanAssInfo);
        changeDetail.getPropertyChanges().put("MomNotes", data.getValue("MomNotes"));
        //单据状态
        changeDetail.getPropertyChanges().put("MomDocumentState", data.getValue("MomDocumentState"));
        changeDetail.getPropertyChanges().put("MomJobNumber", data.getValue("MomJobNumber"));
        changeDetail.getPropertyChanges().put("MomPartDrawingNo", data.getValue("MomPartDrawingNo"));
        changeDetail.getPropertyChanges().put("Version", new Date());
        //子表数据
        for (IEntityData data2 : data.getChilds().get("DGMOMLJCRKMXSYM")) {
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
                momPartListAssInfo.setValue("MomPartList_SsbjGuid", data2.getValue("MomBJGUID"));
                childChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                String momPartList = ((IValuesContainer) data2.getValue("MomPartList")).getValue("MomPartList").toString();
                String momGoodsAllocation = ((IValuesContainer) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation").toString();
                String momReservoirArea = ((IValuesContainer) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea").toString();
                String momBoxNo = data2.getValue("MomBoxNo").toString();
                //当前库存
                EntityFilter bbFilter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "MomPartList", ExpressCompareType.Equal, momPartList, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition2 = new FilterCondition(0, "MomReservoirArea", ExpressCompareType.Equal, momReservoirArea, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition3 = new FilterCondition(0, "MomGoodsAllocation", ExpressCompareType.Equal, momGoodsAllocation, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition4 = new FilterCondition(0, "MomBoxNo", ExpressCompareType.Equal, momBoxNo, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                bbFilter.addFilterCondition(condition);
                bbFilter.addFilterCondition(condition1);
                bbFilter.addFilterCondition(condition2);
                bbFilter.addFilterCondition(condition3);
                bbFilter.addFilterCondition(condition4);
                List<IEntityData> query = bbLcp.query(bbFilter);
                if (!query.isEmpty()) {
                    IEntityData bbData = query.get(0);
                    childChange.getPropertyChanges().put("MomCurrentInventory", bbData.getValue("CurrentInventory"));
                    childChange.getPropertyChanges().put("MomNumber", bbData.getValue("CurrentInventory"));
                }
                //入库货位
                AssociationInfo momGoodsAllocationAssInfo = new AssociationInfo();
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation", ((IValuesContainer) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_ID", ((IValuesContainer) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_ID"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", ((IValuesContainer) data2.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                childChange.getPropertyChanges().put("MomGoodsAllocation", momGoodsAllocationAssInfo);
                //入库库区
                AssociationInfo MomReservoirAreaAssInfo = new AssociationInfo();
                MomReservoirAreaAssInfo.setValue("MomReservoirArea", ((IValuesContainer) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_ID", ((IValuesContainer) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea_ID"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_MomReservoirAreaName", ((IValuesContainer) data2.getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                childChange.getPropertyChanges().put("MomReservoirArea", MomReservoirAreaAssInfo);
                //箱号
                childChange.getPropertyChanges().put("MomBoxNo", data2.getValue("MomBoxNo"));
                //备注
                childChange.getPropertyChanges().put("MomNotes", data2.getValue("MomNotes"));
                //是否红冲
                childChange.getPropertyChanges().put("MomRedRush", data2.getValue("MomRedRush"));
                //是否红冲
                childChange.getPropertyChanges().put("MomCopyId", data2.getValue("MomCopyId"));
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
