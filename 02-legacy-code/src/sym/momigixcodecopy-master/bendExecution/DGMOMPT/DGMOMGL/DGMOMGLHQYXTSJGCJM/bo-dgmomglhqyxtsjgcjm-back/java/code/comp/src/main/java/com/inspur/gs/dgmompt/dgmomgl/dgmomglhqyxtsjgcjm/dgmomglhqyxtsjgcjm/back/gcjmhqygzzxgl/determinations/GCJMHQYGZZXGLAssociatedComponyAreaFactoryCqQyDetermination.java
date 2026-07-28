package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmhqygzzxgl.determinations;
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

public class GCJMHQYGZZXGLAssociatedComponyAreaFactoryCqQyDetermination extends AbstractB4SaveDetermination {
	public GCJMHQYGZZXGLAssociatedComponyAreaFactoryCqQyDetermination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		IEntityData data = getData();
		//所属区域id
		String plantId = ((AssociationInfo) data.getValue("MomMomAssociatedArea")).getValue("MomMomAssociatedArea").toString();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//区域
		IStandardLcp plantLcp = iLcpFactory.createLcpByBEId("0dc73e75-bb12-47e0-866a-389be0b5a46c");
		//所属公司id
		String associatedComponyId = ((AssociationInfo) plantLcp.retrieve(plantId).getData().getValue("AssociatedCompany")).getValue("AssociatedCompany_ID").toString();
		//所属基地id
		String associatedAreaId = ((AssociationInfo) plantLcp.retrieve(plantId).getData().getValue("AssociatedArea")).getValue("AssociatedArea_ID").toString();
		//所属工厂id
		String associatedFactoryId = ((AssociationInfo) plantLcp.retrieve(plantId).getData().getValue("MomAssociatedFactory")).getValue("MomAssociatedFactory_ID").toString();
		//所属厂区id
		String associatedPlantId = ((AssociationInfo) plantLcp.retrieve(plantId).getData().getValue("MomAssociatedPlant")).getValue("MomAssociatedPlant_ID").toString();
		AssociationInfo associationInfo = new AssociationInfo();
		associationInfo.setValue("AssociatedCompany",associatedComponyId);
		data.setValue("AssociatedCompany",associationInfo);
		AssociationInfo associationInfo1 = new AssociationInfo();
		associationInfo1.setValue("AssociatedArea",associatedAreaId);
		data.setValue("AssociatedArea",associationInfo1);
		AssociationInfo associationInfo2 = new AssociationInfo();
		associationInfo2.setValue("MomAssociatedFactory",associatedFactoryId);
		data.setValue("MomAssociatedFactory",associationInfo2);
		AssociationInfo associationInfo3 = new AssociationInfo();
		associationInfo3.setValue("MomAssociatedPlant",associatedPlantId);
		data.setValue("MomAssociatedPlant",associationInfo3);
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}