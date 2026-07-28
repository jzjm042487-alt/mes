package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.ComponentOrderServiceImpl;
import org.apache.commons.lang3.StringUtils;

public class componentBatchOrderRevocationDispatchOrderMgrAction extends AbstractManagerAction<VoidActionResult> {
	private String ids;
	public componentBatchOrderRevocationDispatchOrderMgrAction(IBEManagerContext managerContext, String ids) {
		super(managerContext);
		this.ids = ids;
	}
	@Override
	public  void execute() {
		if (StringUtils.isBlank(ids)) {
			throw new RuntimeException("ids参数为空!");
		}
		ComponentOrderServiceImpl.getInstance().revocationDispatchOrder(ids);
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}