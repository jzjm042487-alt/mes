package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.partouthistory_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 出库红冲
 */
public class copyDataCKVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] childIds;
    private String mainId;

    public copyDataCKVOAction(String[] childIds, String mainId) {

        this.childIds = childIds;
        this.mainId = mainId;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        List<String> childIdList = Arrays.asList(childIds);
        if (childIdList.size() == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要红冲的数据", null,
                    ExceptionLevel.Warning, true);
        }
        //零件出入库明细ids
        List<String> ljcrkMXIds = new ArrayList<>();
        //报表ids
        List<String> bbIds = new ArrayList<>();
        //拼出来的子表id和报表的id ,隔开
        for (String id : childIdList) {
            String[] split = id.split(",");
            //子表id
            String childId = split[0];
            ljcrkMXIds.add(childId);
            //报表id
            String bbId = split[1];
            bbIds.add(bbId);
        }
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition Condition = new FilterCondition(0, "ID", ExpressCompareType.In, ljcrkMXIds, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(Condition);
        List<IEntityData> childList = this.getLcp().query("DGMOMLJCRKMXSYM", entityFilter);
        //新增数据默认变更集
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        if (childList.size() > 0) {
            for (int i = 0; i < childList.size(); i++) {
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMLJCRKMXSYM");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainId);
                IEntityData newChildData = this.getLcp().retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail newChildDataChange = new ModifyChangeDetail(newChildData.getID());
                //零件清单
                AssociationInfo momPartListAssInfo = new AssociationInfo();
                momPartListAssInfo.setValue("MomPartList", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList"));
                momPartListAssInfo.setValue("MomPartList_ID", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_ID"));
                momPartListAssInfo.setValue("MomPartList_Drawing", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_Drawing"));
                momPartListAssInfo.setValue("MomPartList_CompCode", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_CompCode"));
                momPartListAssInfo.setValue("MomPartList_CompName", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_CompName"));
                momPartListAssInfo.setValue("MomPartList_Mrl", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_Mrl"));
                momPartListAssInfo.setValue("MomPartList_SingleWeight", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_SingleWeight"));
                momPartListAssInfo.setValue("MomPartList_PlmGuige", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_PlmGuige"));
                momPartListAssInfo.setValue("MomPartList_RouteLine", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_RouteLine"));
                newChildDataChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                newChildDataChange.getPropertyChanges().put("MomCurrentInventory", childList.get(i).getValue("MomCurrentInventory"));
                //货位
                AssociationInfo momGoodsAllocationAssInfo = new AssociationInfo();
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation", ((AssociationInfo) childList.get(i).getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_ID", ((AssociationInfo) childList.get(i).getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_ID"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", ((AssociationInfo) childList.get(i).getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                newChildDataChange.getPropertyChanges().put("MomGoodsAllocation", momGoodsAllocationAssInfo);
                //库区
                AssociationInfo MomReservoirAreaAssInfo = new AssociationInfo();
                MomReservoirAreaAssInfo.setValue("MomReservoirArea", ((AssociationInfo) childList.get(i).getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_ID", ((AssociationInfo) childList.get(i).getValue("MomReservoirArea")).getValue("MomReservoirArea_ID"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_MomReservoirAreaName", ((AssociationInfo) childList.get(i).getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                newChildDataChange.getPropertyChanges().put("MomReservoirArea", MomReservoirAreaAssInfo);
                BigDecimal res = new BigDecimal(childList.get(i).getValue("MomNumber").toString()).subtract(new BigDecimal("2").multiply(new BigDecimal(childList.get(i).getValue("MomNumber").toString())));
                newChildDataChange.getPropertyChanges().put("MomNumber", res);
                newChildDataChange.getPropertyChanges().put("MomBoxNo", childList.get(i).getValue("MomBoxNo"));
                newChildDataChange.getPropertyChanges().put("MomNotes", childList.get(i).getValue("MomNotes"));
                //是否红冲
                newChildDataChange.getPropertyChanges().put("MomRedRush", "1");
                newChildDataChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                newChildDataChange.getPropertyChanges().put("MomMaterialCode", childList.get(i).getValue("MomMaterialCode"));
                newChildDataChange.getPropertyChanges().put("MomMaterialId", childList.get(i).getValue("MomMaterialId"));
                newChildDataChange.getPropertyChanges().put("MomBJGUID", childList.get(i).getValue("MomBJGUID"));
                //=============================================新增数据id回写到原素据标识字段==================================================
                ModifyChangeDetail detail = new ModifyChangeDetail(childList.get(i).getID());
                detail.getPropertyChanges().put("MomFlag", newChildData.getID());
                detail.getPropertyChanges().put("MomRedRush", "1");
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", newChildDataChange);
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", detail);
                mainChange.getPropertyChanges().put("Version", new Date());
                this.getLcp().modify(mainChange);
                //=========================================================报表减库存============================================================
                //报表数据
                IEntityData bbData = BBLcp.retrieve(bbIds.get(i)).getData();
                BigDecimal momNumber = new BigDecimal(childList.get(i).getValue("MomNumber").toString());
                //报表当前库存
                BigDecimal bbCurrentInventory = new BigDecimal(bbData.getValue("CurrentInventory").toString());
                ModifyChangeDetail bbChange = new ModifyChangeDetail(bbData.getID());
                bbChange.getPropertyChanges().put("CurrentInventory", bbCurrentInventory.add(momNumber));
                BBLcp.modify(bbChange);
            }
        }
        this.getLcp().save();
        BBLcp.save();
    }
}
