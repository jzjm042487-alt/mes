package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomgljcsjgxgltc_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class savingProcessAssociationVOAction extends AbstractFSAction<VoidActionResult> {

	private String id;
	private String[] childIds;
	public savingProcessAssociationVOAction(String id,String[] childIds) {

		this.id = id;
		this.childIds = childIds;
	}
	@Override
	public void execute() {
		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGPJGDJ");
		//主表id
		ModifyChangeDetail changeDetail=new ModifyChangeDetail(id);
		for (String cid:childIds) {
			ArrayList<String> nodeCodes = new ArrayList<>();
			nodeCodes.add("DGMOMGLLJJCSJJGDJMX");
			ArrayList<String> list = new ArrayList<>();
			list.add(id);
			IEntityData data3 = lcp1.retrieveDefaultChild(nodeCodes, list);
			ModifyChangeDetail childChange = new ModifyChangeDetail(data3.getID());
			AssociationInfo associationInfo=new AssociationInfo();
			associationInfo.setValue("MomProcessId",cid);
			childChange.getPropertyChanges().put(
					"MomProcessId", associationInfo);
			changeDetail.addChildChangeSet("DGMOMGLLJJCSJJGDJMX", childChange);
			lcp1.modify(changeDetail);
			lcp1.save();

		}
	}
}
