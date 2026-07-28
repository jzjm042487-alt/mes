package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;

import java.util.ArrayList;


public class CJQueryBeforeFilterVOAction extends AbstractHelpAction {

	public CJQueryBeforeFilterVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		String factoryId = new CommonMethods().getDefaultFactoryId();
		EntityFilter filter = new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, factoryId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
