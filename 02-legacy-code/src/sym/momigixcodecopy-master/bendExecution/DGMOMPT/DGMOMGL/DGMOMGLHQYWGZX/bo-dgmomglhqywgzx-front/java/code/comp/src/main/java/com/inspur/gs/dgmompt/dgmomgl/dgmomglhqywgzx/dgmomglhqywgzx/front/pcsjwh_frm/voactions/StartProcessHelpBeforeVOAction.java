package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pcsjwh_frm.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class StartProcessHelpBeforeVOAction extends AbstractHelpAction {

	public StartProcessHelpBeforeVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		LinkedHashMap data = (LinkedHashMap)lookupQueryParam.getCustomData();
		if( data==null ) return;
		Object gcId = data.get("gcId");
		if(gcId != null) {
			EntityFilter filter = new EntityFilter();
			FilterCondition condition = new FilterCondition(0, "MomAffiliatedFactory", ExpressCompareType.Equal, gcId.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
			ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
			list.add(condition);
			filter.setFilterConditions(list);
			lookupQueryParam.setFilter(filter);
		}
	}
}
