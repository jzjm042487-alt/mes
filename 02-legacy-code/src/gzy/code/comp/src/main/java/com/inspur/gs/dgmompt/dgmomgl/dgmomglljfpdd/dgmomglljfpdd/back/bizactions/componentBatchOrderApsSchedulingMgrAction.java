package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.bizactions;

import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.ApsServiceImpl;

import java.util.ArrayList;

public class componentBatchOrderApsSchedulingMgrAction extends AbstractManagerAction<VoidActionResult> {
    private ArrayList<Object> apsReq;

    public componentBatchOrderApsSchedulingMgrAction(IBEManagerContext managerContext, ArrayList<Object> apsReq) {
        super(managerContext);
        this.apsReq = apsReq;
    }

    @Override
    public void execute() {
        ApsServiceImpl.getInstance().apsComponentOrder(apsReq);
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}