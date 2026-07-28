package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;

import java.util.ArrayList;

public class QueryBeforeVOAction extends AbstractHelpAction {
	private static final String sql = "select id\n" +
			"FROM (SELECT id,\n" +
			"             row_number() over (partition by DRAWING order by SSBJBB ASC) rn\n" +
			"      FROM DGMOMPTDGFGMCOMPONENT\n" +
			"      WHERE SEQNO = '0')\n" +
			"where rn = 1";
	public QueryBeforeVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		EntityFilter filter = new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
