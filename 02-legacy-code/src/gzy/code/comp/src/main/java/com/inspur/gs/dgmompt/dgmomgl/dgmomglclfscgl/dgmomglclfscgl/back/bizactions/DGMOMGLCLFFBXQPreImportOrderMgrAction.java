package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;

public class DGMOMGLCLFFBXQPreImportOrderMgrAction extends AbstractManagerAction<String> {
    private ArrayList<Object> orders;

    public DGMOMGLCLFFBXQPreImportOrderMgrAction(IBEManagerContext managerContext, ArrayList<Object> orders) {
        super(managerContext);
        this.orders = orders;
    }

    @Override
    public void execute() {
        if (CollectionUtils.isEmpty(orders)) {
            throw new RuntimeException("参数不能为空!");
        }
        String preImportOrder = ComponentOrderServiceImpl.getInstance().preImportOrder(orders);
        this.setResult(preImportOrder);
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}