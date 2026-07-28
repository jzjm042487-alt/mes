package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingplandvo.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.web.help.api.LookupQueryParam;

import java.util.LinkedHashMap;

public class RecipientBHVOAction extends AbstractHelpAction {

	public RecipientBHVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
		if (data == null) return;
		Object org = data.get("org");
		EntityFilter filter = lookupQueryParam.getFilter();
		if (filter == null) {
			filter = new EntityFilter();
			FilterCondition statusJn = new FilterCondition();
			statusJn.setFilterField("parentId");
			statusJn.setValue(org.toString());
			statusJn.setCompare(ExpressCompareType.Equal);
			filter.addFilterCondition(statusJn);
			lookupQueryParam.setFilter(filter);
		}
	}
}
