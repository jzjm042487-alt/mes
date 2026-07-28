package com.inspur.gs.dgmompt.dgmomgl.dgmomqualitydataxcfz.dgmomqualitydataxcfz.front.dgmomqualitydataxcfzwh_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomqualitydataxcfz.dgmomqualitydataxcfz.front.dgmomqualitydataxcfz_frm.voactions.dto.ItemGrouping;

import java.util.Arrays;
import java.util.List;

public class batchAddVOAction extends AbstractFSAction<VoidActionResult> {

	private String groupingType;
	private String[] ids;
	public batchAddVOAction(String groupingType,String[] ids) {

		this.groupingType = groupingType;
		this.ids = ids;
	}
	@Override
	public void execute() {
		List<String> list = Arrays.asList(ids);
		if (list.size()!=0){
			for (int i = 0; i < list.size(); i++) {
				ModifyChangeDetail dataChange = new ModifyChangeDetail(list.get(i));
				dataChange.getPropertyChanges().put("MomGroupingType", groupingType);
				this.getLcp().modify(dataChange);
			}
		}
	}
}
