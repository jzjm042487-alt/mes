package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;

public class QcFormTemplateStandbyMgrAction extends AbstractManagerAction<VoidActionResult> {
	public QcFormTemplateStandbyMgrAction(IBEManagerContext managerContext) {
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