package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.dgmomglhdhbgzwh_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.action.retrievedefault.AfterRetrieveDefaultAction;
import com.inspur.edp.bff.api.manager.context.RetrieveDefaultContext;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.commoncmps.EntityIdEnum;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

public class addDtataVOAction extends AfterRetrieveDefaultAction {

	public addDtataVOAction(RetrieveDefaultContext context) {
		super(context);
	}
	@Override
	public void execute() {
		//获取新增后vo上数据
		IEntityData data = getRetrieveDefaultContext().getRetrieveDefaultResult();
		ModifyChangeDetail changeDetail=new ModifyChangeDetail(data.getID());
		IEntityDataCollection mxs = data.getChilds().get("DGMOMGLLJJHCRJKBWSJ");
		//momtype字段赋值
		for (IEntityData idata: mxs) {
			 ModifyChangeDetail childChange = new ModifyChangeDetail(idata.getID());
			childChange.getPropertyChanges().put( "MomType", 1);
			changeDetail.addChildChangeSet("DGMOMGLLJJHCRJKBWSJ", childChange);
		}
		getLcp().modify(changeDetail);
		getLcp().save();
	}
}
