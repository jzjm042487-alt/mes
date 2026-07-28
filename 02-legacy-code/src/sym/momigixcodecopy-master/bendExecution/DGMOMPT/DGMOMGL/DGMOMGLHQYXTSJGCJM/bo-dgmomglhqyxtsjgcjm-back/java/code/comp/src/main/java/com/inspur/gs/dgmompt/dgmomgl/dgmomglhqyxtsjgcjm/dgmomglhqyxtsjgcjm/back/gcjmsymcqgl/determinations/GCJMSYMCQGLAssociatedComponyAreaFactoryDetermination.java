package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmsymcqgl.determinations;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.spi.action.determination.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.spi.action.determination.AbstractDetermination;
import com.inspur.edp.bef.api.action.determination.IDeterminationContext;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.bef.api.action.determination.IBeforeRetrieveDtmContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

public class GCJMSYMCQGLAssociatedComponyAreaFactoryDetermination extends AbstractB4SaveDetermination {
	public GCJMSYMCQGLAssociatedComponyAreaFactoryDetermination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		IEntityData data = getData();
		//所属工厂id
		String associatedFactoryId = ((AssociationInfo) data.getValue("MomAssociatedFactory")).getValue("MomAssociatedFactory").toString();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//工厂
		IStandardLcp factoryLcp = iLcpFactory.createLcpByBEId("1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");
		//所属公司id
		String associatedComponyId = ((AssociationInfo) factoryLcp.retrieve(associatedFactoryId).getData().getValue("AssociatedCompany")).getValue("AssociatedCompany_ID").toString();
		//所属基地id
		String associatedAreaId = ((AssociationInfo) factoryLcp.retrieve(associatedFactoryId).getData().getValue("AssociatedArea")).getValue("AssociatedArea_ID").toString();
		AssociationInfo associationInfo = new AssociationInfo();
		associationInfo.setValue("AssociatedCompany",associatedComponyId);
		data.setValue("AssociatedCompany",associationInfo);
		AssociationInfo associationInfo1 = new AssociationInfo();
		associationInfo1.setValue("AssociatedArea",associatedAreaId);
		data.setValue("AssociatedArea",associationInfo1);
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}