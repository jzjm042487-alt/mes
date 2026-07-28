package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmsymqygl.determinations;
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

public class GCJMSYMQYGLAssociatedComponyAreaFactoryCqDetermination extends AbstractB4SaveDetermination {
	public GCJMSYMQYGLAssociatedComponyAreaFactoryCqDetermination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		IEntityData data = getData();
		//所属厂区id
		String associatedPlantId = ((AssociationInfo) data.getValue("MomAssociatedPlant")).getValue("MomAssociatedPlant").toString();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//厂区
		IStandardLcp factoryLcp = iLcpFactory.createLcpByBEId("3858dfbb-cb50-41df-bc14-c3d84d82f4ea");
		//所属公司id
		String associatedComponyId = ((AssociationInfo) factoryLcp.retrieve(associatedPlantId).getData().getValue("AssociatedCompany")).getValue("AssociatedCompany_ID").toString();
		//所属基地id
		String associatedAreaId = ((AssociationInfo) factoryLcp.retrieve(associatedPlantId).getData().getValue("AssociatedArea")).getValue("AssociatedArea_ID").toString();
		//所属工厂id
		String associatedFactoryId = ((AssociationInfo) factoryLcp.retrieve(associatedPlantId).getData().getValue("MomAssociatedFactory")).getValue("MomAssociatedFactory_ID").toString();
		AssociationInfo associationInfo = new AssociationInfo();
		associationInfo.setValue("AssociatedCompany",associatedComponyId);
		data.setValue("AssociatedCompany",associationInfo);
		AssociationInfo associationInfo1 = new AssociationInfo();
		associationInfo1.setValue("AssociatedArea",associatedAreaId);
		data.setValue("AssociatedArea",associationInfo1);
		AssociationInfo associationInfo2 = new AssociationInfo();
		associationInfo2.setValue("MomAssociatedFactory",associatedFactoryId);
		data.setValue("MomAssociatedFactory",associationInfo2);
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}