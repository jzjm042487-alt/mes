package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.LinkedHashMap;

public class FilterKQVOAction extends AbstractHelpAction {

	public FilterKQVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
		if (data == null) return;
		Object ckId = data.get("ckid");
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, ckId.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(condition);
		lookupQueryParam.setFilter(entityFilter);
	}
}
