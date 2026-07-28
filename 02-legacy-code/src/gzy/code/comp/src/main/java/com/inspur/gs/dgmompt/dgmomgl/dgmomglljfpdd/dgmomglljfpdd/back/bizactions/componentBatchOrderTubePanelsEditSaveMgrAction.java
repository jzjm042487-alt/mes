package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;

public class componentBatchOrderTubePanelsEditSaveMgrAction extends AbstractManagerAction<VoidActionResult> {
    private Object[] workshopSections;

    public componentBatchOrderTubePanelsEditSaveMgrAction(IBEManagerContext managerContext, Object[] workshopSections) {
        super(managerContext);
        this.workshopSections = workshopSections;
    }

    @Override
    public void execute() {
        if (workshopSections == null || workshopSections.length == 0) {
            throw new RuntimeException("参数错误!");
        }
//        ComponentOrderServiceImpl.getInstance().cboPartWorkshopSectionEdit(workshopSections);
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}