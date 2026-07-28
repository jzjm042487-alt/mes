package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;

import java.util.ArrayList;

public class copydatanewVOAction extends AbstractFSAction<String> {

	private String id;
	public copydatanewVOAction(String id) {
		this.id = id;
	}
	@Override
	public void execute() {
		//原始数据
		IEntityData data = getLcp().retrieve(id).getData();
		IEntityData data1 = this.getLcp().retrieveDefault();
		//新增数据默认变更集
		ModifyChangeDetail changeDetail = new ModifyChangeDetail(data1.getID());
		//提报人
		((IValuesContainer) data1.getValue("MomEmployeeID")).setValue("MomEmployeeID_ID", ((IValuesContainer) data.getValue("MomEmployeeID")).getValue("MomEmployeeID_ID"));
		((IValuesContainer) data1.getValue("MomEmployeeID")).setValue("MomEmployeeID_Name", ((IValuesContainer) data.getValue("MomEmployeeID")).getValue("MomEmployeeID_Name"));
		((IValuesContainer) data1.getValue("MomEmployeeID")).setValue("MomEmployeeID_Code", ((IValuesContainer) data.getValue("MomEmployeeID")).getValue("MomEmployeeID_Code"));
		changeDetail.getPropertyChanges().put("MomEmployeeID", data1.getValue("MomEmployeeID"));
		//提报班组
		((IValuesContainer) data1.getValue("MomTeamGroup")).setValue("MomTeamGroup_ID", ((IValuesContainer) data.getValue("MomTeamGroup")).getValue("MomTeamGroup_ID"));
		((IValuesContainer) data1.getValue("MomTeamGroup")).setValue("MomTeamGroup_MomTeamName", ((IValuesContainer) data.getValue("MomTeamGroup")).getValue("MomTeamGroup_MomTeamName"));
		changeDetail.getPropertyChanges().put("MomTeamGroup", data1.getValue("MomTeamGroup"));
		//所属仓库
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse_ID", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse_ID"));
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse_MomWarehouseName", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse_MomWarehouseName"));
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse_MomWarehouseCode", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse_MomWarehouseCode"));
		changeDetail.getPropertyChanges().put("MomWareHouse", data1.getValue("MomWareHouse"));
		//生产管理
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_ID", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_ID"));
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_momJobNumber", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_momJobNumber"));
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_momPartsDrawingNumber", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_momPartsDrawingNumber"));
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_momPartsDrawingName", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_momPartsDrawingName"));
		changeDetail.getPropertyChanges().put("MomProductionManagement", data1.getValue("MomProductionManagement"));
		changeDetail.getPropertyChanges().put("MomBakingStatus", data1.getValue("MomBakingStatus"));
		//子表数据
		for (IEntityData data2 : data.getChilds().get("DGMOMGLHQYHBJHMX")) {
			ArrayList<String> nodeCodes = new ArrayList<>();
			nodeCodes.add("DGMOMGLHQYHBJHMX");
			ArrayList<String> list = new ArrayList<>();
			list.add(data1.getID());
			IEntityData data3 = this.getLcp().retrieveDefaultChild(nodeCodes, list);
			ModifyChangeDetail childChange = new ModifyChangeDetail(data3.getID());
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomInventory_MomAvailableStock", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomInventory_MomAvailableStock"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomInventory_MomMaterialId_MomMaterialCode", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomInventory_MomMaterialId_MomMaterialCode"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomInventory_MomMaterialId_MomMaterialName", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomInventory_MomMaterialId_MomMaterialName"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomInventory_MomMaterialId_MomMark", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomInventory_MomMaterialId_MomMark"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomInventory_MomMaterialId_MomSpecifications", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomInventory_MomMaterialId_MomSpecifications"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomInventory_MomMaterialId_MomUnit", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomInventory_MomMaterialId_MomUnit"));
/*
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomAvailableStock", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomAvailableStock"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomOutBoundQuantity", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomOutBoundQuantity"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"));
			((IValuesContainer) data1.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit", ((IValuesContainer) data.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit"));
*/
			childChange.getPropertyChanges().put("MomInventory", data2.getValue("MomInventory"));
			childChange.getPropertyChanges().put("MomNumber", data2.getValue("MomNumber"));
			childChange.getPropertyChanges().put("MomNotes", data2.getValue("MomNotes"));
//			childChange.getPropertyChanges().put("MomBakingStatus", data2.getValue("MomBakingStatus"));
			changeDetail.addChildChangeSet("DGMOMGLHQYHBJHMX", childChange);
			getLcp().modify(changeDetail);
			setResult(data1.getID());
		}
	}
}
