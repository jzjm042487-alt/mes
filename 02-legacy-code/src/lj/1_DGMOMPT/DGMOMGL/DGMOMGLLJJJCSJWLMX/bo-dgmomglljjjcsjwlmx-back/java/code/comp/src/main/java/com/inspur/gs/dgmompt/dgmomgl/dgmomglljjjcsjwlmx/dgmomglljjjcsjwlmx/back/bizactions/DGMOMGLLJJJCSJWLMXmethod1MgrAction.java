package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjcsjwlmx.dgmomglljjjcsjwlmx.back.bizactions;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;

public class DGMOMGLLJJJCSJWLMXmethod1MgrAction extends AbstractManagerAction<VoidActionResult> {
	public DGMOMGLLJJJCSJWLMXmethod1MgrAction(IBEManagerContext managerContext) {
		super(managerContext);
	}
	@Override
	public  void execute() {
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}