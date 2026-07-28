package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;

import java.util.ArrayList;

public class copyDataVOAction extends AbstractFSAction<VoidActionResult> {

	private String id;
	private String copyid;
	public copyDataVOAction(String id,String copyid) {

		this.id = id;
		this.copyid = copyid;
	}
	@Override
	public void execute() {
		//原始数据
		IEntityData data = getLcp().retrieve(id).getData();
		IEntityData data1 = this.getLcp().retrieve(copyid).getData();
		//新增数据默认变更集
		ModifyChangeDetail changeDetail = new ModifyChangeDetail(data1.getID());
		//提报人
		AssoInfoBase domainAssInfo = (AssoInfoBase) data1.getValue("MomEmployeeID");
		domainAssInfo.setValue("MomEmployeeID",((AssociationInfo)data.getValue("MomEmployeeID")).getValue("MomEmployeeID").toString());
		domainAssInfo.setValue("MomEmployeeID_Name",((AssociationInfo)data.getValue("MomEmployeeID")).getValue("MomEmployeeID_Name").toString());
		domainAssInfo.setValue("MomEmployeeID_Code",((AssociationInfo)data.getValue("MomEmployeeID")).getValue("MomEmployeeID_Code").toString());
		changeDetail.getPropertyChanges().put("MomEmployeeID", domainAssInfo);
		//提报班组
		((IValuesContainer) data1.getValue("MomTeamGroup")).setValue("MomTeamGroup", ((IValuesContainer) data.getValue("MomTeamGroup")).getValue("MomTeamGroup"));
		((IValuesContainer) data1.getValue("MomTeamGroup")).setValue("MomTeamGroup_ID", ((IValuesContainer) data.getValue("MomTeamGroup")).getValue("MomTeamGroup_ID"));
		((IValuesContainer) data1.getValue("MomTeamGroup")).setValue("MomTeamGroup_MomTeamName", ((IValuesContainer) data.getValue("MomTeamGroup")).getValue("MomTeamGroup_MomTeamName"));
		changeDetail.getPropertyChanges().put("MomTeamGroup", data1.getValue("MomTeamGroup"));
		//所属仓库
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse"));
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse_ID", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse_ID"));
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse_MomWarehouseName", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse_MomWarehouseName"));
		((IValuesContainer) data1.getValue("MomWareHouse")).setValue("MomWareHouse_MomWarehouseCode", ((IValuesContainer) data.getValue("MomWareHouse")).getValue("MomWareHouse_MomWarehouseCode"));
		changeDetail.getPropertyChanges().put("MomWareHouse", data1.getValue("MomWareHouse"));
		//生产管理
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("MomProductionManagement", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_ID"));
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_momJobNumber", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_momJobNumber"));
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_momPartsDrawingNumber", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_momPartsDrawingNumber"));
		((IValuesContainer) data1.getValue("MomProductionManagement")).setValue("Mom_momPartsDrawingName", ((IValuesContainer) data.getValue("MomProductionManagement")).getValue("Mom_momPartsDrawingName"));
		changeDetail.getPropertyChanges().put("MomProductionManagement", data.getValue("MomProductionManagement"));
		changeDetail.getPropertyChanges().put("MomNotes", data.getValue("MomNotes"));
		changeDetail.getPropertyChanges().put("MomBakingStatus", data.getValue("MomBakingStatus"));
		//子表数据
		for (IEntityData data2 : data.getChilds().get("DGMOMGLHQYHBJHMX")) {
			ArrayList<String> nodeCodes = new ArrayList<>();
			nodeCodes.add("DGMOMGLHQYHBJHMX");
			ArrayList<String> list = new ArrayList<>();
			list.add(data1.getID());
			IEntityData data3 = this.getLcp().retrieveDefaultChild(nodeCodes, list);
			ModifyChangeDetail childChange = new ModifyChangeDetail(data3.getID());
			/*((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomAvailableStock", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomAvailableStock"));
			((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomOutBoundQuantity", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomOutBoundQuantity"));
			((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"));
			((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"));
			((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark"));
			((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"));
			((IValuesContainer) data3.getValue("MomInventory")).setValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit", ((IValuesContainer) data2.getValue("MomInventory")).getValue("MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit"));
			childChange.getPropertyChanges().put("MomInventory", data2.getValue("MomInventory"));*/
			((IValuesContainer) data3.getValue("MomMaterialID")).setValue("MomMaterialID_MomMaterialCode", ((IValuesContainer) data2.getValue("MomMaterialID")).getValue("MomMaterialID_MomMaterialCode"));
			((IValuesContainer) data3.getValue("MomMaterialID")).setValue("MomMaterialID_MomMaterialName", ((IValuesContainer) data2.getValue("MomMaterialID")).getValue("MomMaterialID_MomMaterialName"));
			((IValuesContainer) data3.getValue("MomMaterialID")).setValue("MomMaterialID_MomMark", ((IValuesContainer) data2.getValue("MomMaterialID")).getValue("MomMaterialID_MomMark"));
			((IValuesContainer) data3.getValue("MomMaterialID")).setValue("MomMaterialID_MomSpecifications", ((IValuesContainer) data2.getValue("MomMaterialID")).getValue("MomMaterialID_MomSpecifications"));
			((IValuesContainer) data3.getValue("MomMaterialID")).setValue("MomMaterialID_MomUnit", ((IValuesContainer) data2.getValue("MomMaterialID")).getValue("MomMaterialID_MomUnit"));
			childChange.getPropertyChanges().put("MomMaterialID", data2.getValue("MomMaterialID"));
			childChange.getPropertyChanges().put("MomNumber", data2.getValue("MomNumber"));
			childChange.getPropertyChanges().put("MomNotes", data2.getValue("MomNotes"));
			changeDetail.addChildChangeSet("DGMOMGLHQYHBJHMX", childChange);
		}
		getLcp().modify(changeDetail);
	}
}
