package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;

public class DGMOMGLCLFFBXQImportOrderSaveMgrAction extends AbstractManagerAction<VoidActionResult> {
    private ArrayList<Object> orders;

    public DGMOMGLCLFFBXQImportOrderSaveMgrAction(IBEManagerContext managerContext, ArrayList<Object> orders) {
        super(managerContext);
        this.orders = orders;
    }

    @Override
    public void execute() {
        if (CollectionUtils.isEmpty(orders)) {
            throw new RuntimeException("参数不能为空!");
        }
        ComponentOrderServiceImpl.getInstance().importOrder(orders);
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}