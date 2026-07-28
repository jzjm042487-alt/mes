package com.inspur.gs.dgmompt.dgmomgl.dgmomglljpdsym.dgmomglljpdsym.front.ljpdrwwh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

public class FilterCkVOAction extends AbstractHelpAction {

	public FilterCkVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		String sql = " SELECT " +
				" DISTINCT MOMWAREHOUSEID " +
				" FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
				" WHERE MOMDATASTATE = 0";
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		list.add(condition);
		filter.setFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
