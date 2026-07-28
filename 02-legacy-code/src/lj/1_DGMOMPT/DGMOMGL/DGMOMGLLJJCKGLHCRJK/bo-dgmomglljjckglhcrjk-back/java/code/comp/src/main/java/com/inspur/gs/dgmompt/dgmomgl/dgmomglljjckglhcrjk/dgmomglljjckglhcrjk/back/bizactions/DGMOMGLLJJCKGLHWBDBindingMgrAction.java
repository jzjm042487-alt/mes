package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.back.bizactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.bizentity.operation.internalbeaction.ModifyBEAction;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.asList;

public class DGMOMGLLJJCKGLHWBDBindingMgrAction extends AbstractManagerAction<VoidActionResult> {
	private String[] ids;
	private String cid;
	private String kid;
	private String hid;
	private String addid;
	public DGMOMGLLJJCKGLHWBDBindingMgrAction(IBEManagerContext managerContext, String[] ids, String cid, String kid, String hid,String addid) {
		super(managerContext);
		this.ids = ids;
		this.cid = cid;
		this.kid = kid;
		this.hid = hid;
		this.addid=addid;
	}
	@Override
	public  void execute() {
		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.back.DGMOMGLLJJCKGLHWBD");
		for (String i:ids) {
			ModifyChangeDetail changeDetail=new ModifyChangeDetail(i);
			AssociationInfo info1=new AssociationInfo();
			info1.setValue("MomWarehouseName",cid);
			AssociationInfo info2=new AssociationInfo();
			info2.setValue("MomReservoirAreaMassage",kid);
			AssociationInfo info3=new AssociationInfo();
			info3.setValue("MomGoodsAllocation",hid);
			changeDetail.getPropertyChanges().put("MomWarehouseName",info1);
			changeDetail.getPropertyChanges().put("MomReservoirAreaMassage",info2);
			changeDetail.getPropertyChanges().put("MomGoodsAllocation",info3);
			changeDetail.getPropertyChanges().put("MomIsBinding","1");

			lcp1.modify(changeDetail);
		}
		//DeleteChangeDetail childChange2 = new DeleteChangeDetail(addid);
			lcp1.delete(addid);
			lcp1.save();
		System.out.println("ids:"+ids+"-cid:"+cid+"-kid:"+kid+"-hid:"+hid);
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}

}