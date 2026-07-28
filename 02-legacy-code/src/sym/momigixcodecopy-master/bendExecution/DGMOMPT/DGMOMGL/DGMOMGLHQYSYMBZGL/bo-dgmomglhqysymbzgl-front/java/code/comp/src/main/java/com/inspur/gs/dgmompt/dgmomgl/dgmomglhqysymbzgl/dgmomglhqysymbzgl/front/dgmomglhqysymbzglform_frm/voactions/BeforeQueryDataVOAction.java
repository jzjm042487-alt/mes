package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqysymbzglform_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;

public class BeforeQueryDataVOAction extends BeforeQueryAction {

	public BeforeQueryDataVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0,"MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
	}
}
