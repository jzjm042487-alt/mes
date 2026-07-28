package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomglljgpjgdjbd_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.action.retrievedefault.AbstractRetrieveDefaultAction;
import com.inspur.edp.bff.api.manager.context.RetrieveDefaultContext;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.ICefData;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.List;

public class AddVerificationData1VOAction extends AbstractRetrieveDefaultAction {

	public AddVerificationData1VOAction(RetrieveDefaultContext context) {
		super(context);
	}
	@Override
	public void execute() {
//		ICefData data=getContext().getVariableData();
//		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGPJGDJ");
//		EntityFilter entityFilter=new EntityFilter();
//		ArrayList<FilterCondition> filterConditions=new ArrayList<>();
//		FilterCondition filterCondition = new FilterCondition(0,"MomTemplateEncoding", ExpressCompareType.Equal,(String) data.getValue("MomTemplateEncoding"),0, ExpressRelationType.Or, ExpressValueType.Value);
//		FilterCondition filterCondition1 = new FilterCondition(0,"MomTemplateName", ExpressCompareType.Equal,(String) data.getValue("MomTemplateName"),0, ExpressRelationType.And, ExpressValueType.Value);
//		FilterCondition filterCondition2 = new FilterCondition(0,"MomEffectiveWorkshop", ExpressCompareType.Equal,(String) ((AssociationInfo) data.getValue("MomEffectiveWorkshop")).getValue("MomEffectiveWorkshop"),0, ExpressRelationType.And, ExpressValueType.Value);
//		filterConditions.add(filterCondition);
//		filterConditions.add(filterCondition1);
//		filterConditions.add(filterCondition2);
//		entityFilter.setFilterConditions(filterConditions);
//		List<IEntityData> iEntityData=lcp1.query(entityFilter);
//		if (iEntityData.size()>0){
//			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "该车间下已存在该模板编号或编码！", null,
//					ExceptionLevel.Warning, true);
//		}
	}
}
