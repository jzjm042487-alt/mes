package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.front.dgyjystandardprocesst_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.LinkedHashMap;

public class FilterTeamGroupVOAction extends AbstractHelpAction {

	public FilterTeamGroupVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {

		LinkedHashMap data = (LinkedHashMap)lookupQueryParam.getCustomData();
		if( data==null ) return;
		Object ckId = data.get("factoryid");
		EntityFilter entityFilter1 = new EntityFilter();
		FilterCondition condition1 = new FilterCondition(0, "MomAssociatedFactory", ExpressCompareType.Equal, ckId.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter1.addFilterCondition(condition1);
		lookupQueryParam.setFilter(entityFilter1);
	}
}
