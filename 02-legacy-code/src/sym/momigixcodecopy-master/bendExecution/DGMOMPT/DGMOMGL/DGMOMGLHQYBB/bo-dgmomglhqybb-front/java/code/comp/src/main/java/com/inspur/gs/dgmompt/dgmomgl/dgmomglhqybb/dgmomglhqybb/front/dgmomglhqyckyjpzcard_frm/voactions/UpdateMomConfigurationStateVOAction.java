package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.dgmomglhqyckyjpzcard_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;

import java.util.Arrays;
import java.util.List;

public class UpdateMomConfigurationStateVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] configuredIds;
	private String[] notConfiguredIds;
	public UpdateMomConfigurationStateVOAction(String[] configuredIds,String[] notConfiguredIds) {

		this.configuredIds = configuredIds;
		this.notConfiguredIds = notConfiguredIds;
	}
	@Override
	public void execute() {
		if (configuredIds.length>0){
			List<String> list = Arrays.asList(configuredIds);
			for (String id : list){
				ModifyChangeDetail mainChange = new ModifyChangeDetail(id);
				mainChange.getPropertyChanges().put("MomConfigurationState", "1");
				getLcp().modify(mainChange);
			}
		}
		if (notConfiguredIds.length>0){
			List<String> list = Arrays.asList(notConfiguredIds);
			for (String id : list){
				ModifyChangeDetail mainChange = new ModifyChangeDetail(id);
				mainChange.getPropertyChanges().put("MomConfigurationState", "0");
				getLcp().modify(mainChange);
			}
		}
		getLcp().save();
	}
}
