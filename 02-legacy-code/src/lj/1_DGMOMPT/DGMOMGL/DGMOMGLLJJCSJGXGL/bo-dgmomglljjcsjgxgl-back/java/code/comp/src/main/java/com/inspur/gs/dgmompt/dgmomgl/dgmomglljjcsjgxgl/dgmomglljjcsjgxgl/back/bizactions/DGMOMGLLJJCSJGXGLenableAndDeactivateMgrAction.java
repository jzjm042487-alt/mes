package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.bizactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

public class DGMOMGLLJJCSJGXGLenableAndDeactivateMgrAction extends AbstractManagerAction<VoidActionResult> {
	private Object[] ids;
	private String flag;
	public DGMOMGLLJJCSJGXGLenableAndDeactivateMgrAction(IBEManagerContext managerContext, Object[] ids, String flag) {
		super(managerContext);
		this.ids = ids;
		this.flag = flag;
	}
	@Override
	public  void execute() {
		for (int i=0;i< ids.length;i++){
			getEntity(ids[i].toString()).retrieve().getData().setValue("MomTakeEffect",flag);
			IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGXGL");
			lcp1.save();
		}

	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}