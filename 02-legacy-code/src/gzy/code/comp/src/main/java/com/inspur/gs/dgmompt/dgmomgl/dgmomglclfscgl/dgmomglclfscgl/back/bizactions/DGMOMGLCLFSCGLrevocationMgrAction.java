package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;

public class DGMOMGLCLFSCGLrevocationMgrAction extends AbstractManagerAction<VoidActionResult> {
    private String id;

    public DGMOMGLCLFSCGLrevocationMgrAction(IBEManagerContext managerContext, String id) {
        super(managerContext);
        this.id = id;
    }

    @Override
    public void execute() {
        ComponentOrderServiceImpl.getInstance().revocation(id);
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}