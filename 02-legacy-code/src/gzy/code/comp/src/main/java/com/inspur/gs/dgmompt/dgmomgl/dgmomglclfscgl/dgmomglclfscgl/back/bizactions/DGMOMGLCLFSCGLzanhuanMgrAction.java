package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import org.apache.commons.lang3.StringUtils;

public class DGMOMGLCLFSCGLzanhuanMgrAction extends AbstractManagerAction<String> {
	private String id;
	public DGMOMGLCLFSCGLzanhuanMgrAction(IBEManagerContext managerContext, String id) {
		super(managerContext);
		this.id = id;
	}
	@Override
	public  void execute() {
		String[] ids = id.split(",");
		for (String s : ids) {
			if (StringUtils.isNotEmpty(s)) {
				IBusinessEntity entity=getEntity(s);
				entity.retrieve();
				//参数为BE实体动作的编号
				entity.executeBizAction("suspend",s);
				//参数为be的configid,在业务实体的配置tab页可查看
				IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
				lcp.save();
			}
		}
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}