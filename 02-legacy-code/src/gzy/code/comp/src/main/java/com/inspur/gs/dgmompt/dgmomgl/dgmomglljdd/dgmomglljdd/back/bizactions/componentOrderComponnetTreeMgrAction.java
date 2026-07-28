package com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.bizactions;

import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.service.ComponentOrderServiceImpl;
import org.apache.commons.lang3.StringUtils;

public class componentOrderComponnetTreeMgrAction extends AbstractManagerAction<String> {
    private String partDrawingNumber;
    private String jobNumber;

    public componentOrderComponnetTreeMgrAction(IBEManagerContext managerContext, String partDrawingNumber, String jobNumber) {
        super(managerContext);
        this.partDrawingNumber = partDrawingNumber;
        this.jobNumber = jobNumber;
    }

    @Override
    public void execute() {
        if (StringUtils.isEmpty(partDrawingNumber)) {
            throw new RuntimeException("请输入部件图号搜索!");
        }
        this.setResult(ComponentOrderServiceImpl.getInstance().getComponentOrderTree(partDrawingNumber,jobNumber));
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}