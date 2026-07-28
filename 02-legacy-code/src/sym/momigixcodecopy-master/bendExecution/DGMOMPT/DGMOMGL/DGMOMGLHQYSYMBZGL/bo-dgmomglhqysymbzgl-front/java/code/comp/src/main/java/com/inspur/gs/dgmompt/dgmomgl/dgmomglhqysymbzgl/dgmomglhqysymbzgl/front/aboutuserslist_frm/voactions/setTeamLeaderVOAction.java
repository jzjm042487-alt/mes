package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.aboutuserslist_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;

import javax.persistence.criteria.From;

public class setTeamLeaderVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] ids;
	public setTeamLeaderVOAction(String[] ids) {

		this.ids = ids;
	}
	@Override
	public void execute() {
		if (ids.length > 0){
			for (String id : ids){
				IEntityData data = getLcp().retrieve(id).getData();
				String s = data.getValue("MomIsTeamLeader") == null ? "0" : data.getValue("MomIsTeamLeader").toString();
				ModifyChangeDetail detail = new ModifyChangeDetail(id);
				if (s.equals("0")){
					detail.getPropertyChanges().put("MomIsTeamLeader","1");
				}
				if (s.equals("1")){
					detail.getPropertyChanges().put("MomIsTeamLeader","0");
				}
				getLcp().modify(detail);
			}
			getLcp().save();
		}
	}
}
