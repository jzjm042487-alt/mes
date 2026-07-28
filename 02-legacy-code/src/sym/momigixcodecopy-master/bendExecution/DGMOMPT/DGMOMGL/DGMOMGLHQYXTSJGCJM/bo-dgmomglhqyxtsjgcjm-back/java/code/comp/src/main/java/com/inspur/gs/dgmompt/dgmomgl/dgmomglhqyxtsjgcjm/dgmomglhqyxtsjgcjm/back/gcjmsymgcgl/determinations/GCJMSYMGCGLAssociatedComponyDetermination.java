package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmsymgcgl.determinations;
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

public class GCJMSYMGCGLAssociatedComponyDetermination extends AbstractB4SaveDetermination {
	public GCJMSYMGCGLAssociatedComponyDetermination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		IEntityData data = getData();
		//所属基地id
		String associatedAreaId = ((AssociationInfo) data.getValue("AssociatedArea")).getValue("AssociatedArea").toString();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//基地
		IStandardLcp areaLcp = iLcpFactory.createLcpByBEId("a8276b13-f1bc-4a36-a414-0ed58429717a");
		//查询到对应的所属公司id
		String associatedComponyId = ((AssociationInfo) areaLcp.retrieve(associatedAreaId).getData().getValue("AssociatedCompony")).getValue("AssociatedCompony_ID").toString();
		AssociationInfo associationInfo = new AssociationInfo();
		associationInfo.setValue("AssociatedCompany",associatedComponyId);
		data.setValue("AssociatedCompany",associationInfo);
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}