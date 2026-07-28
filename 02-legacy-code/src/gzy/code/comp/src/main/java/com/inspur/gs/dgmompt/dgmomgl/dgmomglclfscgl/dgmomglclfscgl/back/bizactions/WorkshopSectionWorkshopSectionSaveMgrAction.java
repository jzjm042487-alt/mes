package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;

public class WorkshopSectionWorkshopSectionSaveMgrAction extends AbstractManagerAction<VoidActionResult> {
	private Object[] workshopSections;
	public WorkshopSectionWorkshopSectionSaveMgrAction(IBEManagerContext managerContext, Object[] workshopSections) {
		super(managerContext);
		this.workshopSections = workshopSections;
	}
	@Override
	public  void execute() {
		if (workshopSections == null || workshopSections.length == 0) {
			throw new RuntimeException("参数错误");
		}
		ComponentOrderServiceImpl.getInstance().cboPartWorkshopSectionEdit(workshopSections);
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}