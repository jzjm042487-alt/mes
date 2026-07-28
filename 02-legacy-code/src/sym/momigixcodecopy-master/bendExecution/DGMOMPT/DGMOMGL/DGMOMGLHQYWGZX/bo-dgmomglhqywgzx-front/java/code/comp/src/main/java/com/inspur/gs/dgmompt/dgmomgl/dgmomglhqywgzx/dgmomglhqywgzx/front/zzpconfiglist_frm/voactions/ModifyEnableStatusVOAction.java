package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.zzpconfiglist_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.Arrays;
import java.util.List;

public class ModifyEnableStatusVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] mainIds;
	private String flag;
	public ModifyEnableStatusVOAction(String[] mainIds,String flag) {

		this.mainIds = mainIds;
		this.flag = flag;
	}
	@Override
	public void execute() {
		if (mainIds.length == 0){
			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要启用或停用的数据！", null,
					ExceptionLevel.Warning, true);
		}
		List<String> list = Arrays.asList(mainIds);
		for (String mainId : list){
			ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
			detail.getPropertyChanges().put("MomEnable",flag);
			getLcp().modify(detail);
		}
		getLcp().save();
	}
}
