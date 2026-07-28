package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.Arrays;
import java.util.List;

/**
 * 检修
 */
public class OverhaulVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] ids;
	public OverhaulVOAction(String[] ids) {

		this.ids = ids;
	}
	@Override
	public void execute() {
		List<String> idList = Arrays.asList(ids);
		for (String id : idList){
			IEntityData data = getLcp().retrieve(id).getData();
			ModifyChangeDetail hjglChange = new ModifyChangeDetail(id);
			if (data.getValue("MomDryingMachineStatus").toString().equals("3")){
				hjglChange.getPropertyChanges().put("MomDryingMachineStatus","0");
			}else {
				hjglChange.getPropertyChanges().put("MomDryingMachineStatus","3");
			}
			this.getLcp().modify(hjglChange);
			this.getLcp().save();
		}
	}
}
