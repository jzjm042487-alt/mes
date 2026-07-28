package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.dgmomglsymxtsjsbtzform_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;

import java.util.Arrays;
import java.util.List;

public class EnableDeactivateVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] ids;
	private String flag;
	public EnableDeactivateVOAction(String[] ids,String flag) {

		this.ids = ids;
		this.flag = flag;
	}
	@Override
	public void execute() {
		List<String> list = Arrays.asList(ids);
		for (String id : list) {
			ModifyChangeDetail dataChange = new ModifyChangeDetail(id);
			if (flag.equals("0")) {
				dataChange.getPropertyChanges().put("MomEnableStatus", "0");
				this.getLcp().modify(dataChange);
				this.getLcp().save();
			}
			if (flag.equals("1")) {
				dataChange.getPropertyChanges().put("MomEnableStatus", "1");
				this.getLcp().modify(dataChange);
				this.getLcp().save();
			}
		}
	}
}
