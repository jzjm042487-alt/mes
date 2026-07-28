package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;

/**
 * 取消默认小组
 */
public class CancelDefaultVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] mainIds;
	public CancelDefaultVOAction(String[] mainIds) {

		this.mainIds = mainIds;
	}
	@Override
	public void execute() {
		for (String mainId : mainIds){
			ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
			detail.getPropertyChanges().put("MomIsDefaultTeam","0");
			getLcp().modify(detail);
		}
		getLcp().save();
	}
}
