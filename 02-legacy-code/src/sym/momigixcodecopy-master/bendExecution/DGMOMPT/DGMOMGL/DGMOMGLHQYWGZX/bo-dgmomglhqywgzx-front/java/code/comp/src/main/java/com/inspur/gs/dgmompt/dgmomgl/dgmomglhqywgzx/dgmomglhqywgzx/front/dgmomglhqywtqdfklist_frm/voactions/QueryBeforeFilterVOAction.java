package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;

import java.util.ArrayList;

public class QueryBeforeFilterVOAction extends BeforeQueryAction {

	public QueryBeforeFilterVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		String factoryId = new CommonMethods().getDefaultFactoryId();
		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0, "ProposeWorkshopId", ExpressCompareType.In, factoryId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
	}
}
