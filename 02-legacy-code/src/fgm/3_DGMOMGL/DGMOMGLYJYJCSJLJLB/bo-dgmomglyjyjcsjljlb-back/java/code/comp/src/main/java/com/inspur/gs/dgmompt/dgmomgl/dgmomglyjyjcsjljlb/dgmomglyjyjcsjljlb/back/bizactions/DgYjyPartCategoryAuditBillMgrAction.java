 package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjljlb.dgmomglyjyjcsjljlb.back.bizactions;
 import com.inspur.edp.bef.api.lcp.IStandardLcp;
 import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
 import com.inspur.edp.cef.api.message.*;
 import com.inspur.edp.bef.api.action.determination.*;
 import com.inspur.edp.bef.api.action.validation.*;
 import com.inspur.edp.cef.entity.changeset.*;
 import com.inspur.edp.bef.api.be.*;
 import com.inspur.edp.bef.api.action.VoidActionResult;
 import com.inspur.edp.bef.spi.action.AbstractManagerAction;

 public class DgYjyPartCategoryAuditBillMgrAction extends AbstractManagerAction<String> {
     private String[] ids;
 	private String flag;
 	public DgYjyPartCategoryAuditBillMgrAction(IBEManagerContext managerContext, String[] ids, String flag) {
 		super(managerContext);
 		this.ids = ids;
 		this.flag = flag;
 	}
 	@Override
 	public  void execute() {
        //获取修改的数据对象
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjljlb.dgmomglyjyjcsjljlb.back.DgYjyPartCategory");
        for (String id : ids) {
            //封装修改的数据
            ModifyChangeDetail change = new ModifyChangeDetail(id);
            change.getPropertyChanges().put("MomDataState", true);
            lcp.modify(change);
            //执行
            lcp.save();
        }

 	}
 	private IBusinessEntity getEntity(String dataId) {
 		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
 	}	private IBEService getMgr() {
 		return (IBEService)super.getBEManagerContext().getBEManager();
 	}
 }