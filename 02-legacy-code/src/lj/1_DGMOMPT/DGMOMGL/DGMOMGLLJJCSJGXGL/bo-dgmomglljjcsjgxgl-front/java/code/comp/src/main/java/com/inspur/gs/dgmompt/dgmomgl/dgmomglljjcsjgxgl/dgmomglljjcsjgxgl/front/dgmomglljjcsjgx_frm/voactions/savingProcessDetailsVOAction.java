package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomglljjcsjgx_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.DeleteChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;

import java.util.ArrayList;

public class savingProcessDetailsVOAction extends AbstractFSAction<VoidActionResult> {

	private String id;
	private String[] childIds;
	public savingProcessDetailsVOAction(String id,String[] childIds) {

		this.id = id;
		this.childIds = childIds;
	}
	@Override
	public void execute() {
		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGXGL");
		//主表id
		ModifyChangeDetail changeDetail=new ModifyChangeDetail(id);
		for (String cid:childIds) {
			ArrayList<String> nodeCodes = new ArrayList<>();
			nodeCodes.add("DGMOMGLLJJCSJGXMX");
			ArrayList<String> list = new ArrayList<>();
			list.add(id);
			IEntityData data3 = lcp1.retrieveDefaultChild(nodeCodes, list);
			ModifyChangeDetail childChange = new ModifyChangeDetail(data3.getID());
			AssociationInfo associationInfo=new AssociationInfo();
			associationInfo.setValue("MomProcessId",cid);
			childChange.getPropertyChanges().put(
					"MomProcessId", associationInfo);
			changeDetail.addChildChangeSet("DGMOMGLLJJCSJGXMX", childChange);
			lcp1.modify(changeDetail);
			lcp1.save();

		}}
}
