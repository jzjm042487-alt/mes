package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqysymbzglform_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;

/**
 * 删除关联人员
 */
public class deleteUsersVOAction extends AbstractFSAction<VoidActionResult> {

	private String mainId;
	private String[] childIds;
	public deleteUsersVOAction(String mainId,String[] childIds) {

		this.mainId = mainId;
		this.childIds = childIds;
	}
	@Override
	public void execute() {
		ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
		for (String id : childIds){
			ModifyChangeDetail childChange = new ModifyChangeDetail(id);
			childChange.getPropertyChanges().put("MomDataState",true);
			mainChange.addChildChangeSet("AboutUsers", childChange);
			this.getLcp().modify(mainChange);
		}
		this.getLcp().save();
	}
}
