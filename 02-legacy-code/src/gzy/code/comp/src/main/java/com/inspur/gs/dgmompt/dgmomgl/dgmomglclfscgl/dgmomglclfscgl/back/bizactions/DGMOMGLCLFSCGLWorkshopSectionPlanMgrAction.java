package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

public class DGMOMGLCLFSCGLWorkshopSectionPlanMgrAction extends AbstractManagerAction<VoidActionResult> {
    private String ids;

    public DGMOMGLCLFSCGLWorkshopSectionPlanMgrAction(IBEManagerContext managerContext, String ids) {
        super(managerContext);
        this.ids = ids;
    }

    @Override
    public void execute() {
        if (StringUtils.isEmpty(ids)) {
            throw new RuntimeException("参数ids为空!");
        }
        ComponentOrderServiceImpl.getInstance().checkOrderWorkshopStatus(Arrays.asList(ids.split(",")));
        ComponentOrderServiceImpl.getInstance().workshopSectionBak(Arrays.asList(ids.split(",")));
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}