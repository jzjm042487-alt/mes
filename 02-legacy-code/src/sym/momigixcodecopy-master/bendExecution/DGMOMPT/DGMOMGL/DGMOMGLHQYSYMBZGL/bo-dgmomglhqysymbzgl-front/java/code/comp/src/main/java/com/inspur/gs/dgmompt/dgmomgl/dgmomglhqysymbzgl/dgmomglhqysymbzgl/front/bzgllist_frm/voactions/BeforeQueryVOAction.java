package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.bzgllist_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.utils.CommonMethods;
import io.iec.edp.caf.boot.context.CAFContext;

import java.util.ArrayList;

public class BeforeQueryVOAction extends BeforeQueryAction {

	public BeforeQueryVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0,"MomAssociatedFactory", ExpressCompareType.In, defaultCJInfo, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
	}
}
