package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingdatavo.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class BqProcessNameVOAction extends AbstractHelpAction {

	public BqProcessNameVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		LinkedHashMap data = (LinkedHashMap)lookupQueryParam.getCustomData();
		if( data==null || data.get("jobNumber") == null || data.get("pwd") == null || data.get("cwd") == null || data.get("cwn") == null) {
			EntityFilter filter = new EntityFilter();
			ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
			FilterCondition emptyCondition = new FilterCondition(0, "id", ExpressCompareType.Equal, "001xxxxxxxxxxxx", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			list.add(emptyCondition);
			filter.setFilterConditions(list);
			lookupQueryParam.setFilter(filter);
			return;
		}
		String jobNumber = (String)data.get("jobNumber");
		String pwd = (String)data.get("pwd");
		String cwd = (String)data.get("cwd");
		String cwn = (String)data.get("cwn");

		EntityFilter filter = new EntityFilter();
		FilterCondition condition1 = new FilterCondition(0, "jobNumber", ExpressCompareType.Equal, jobNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition2 = new FilterCondition(0, "partsDrawingNumber", ExpressCompareType.Equal, pwd, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition3 = new FilterCondition(0, "componentDrawingNumber", ExpressCompareType.Equal, cwd, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition4 = new FilterCondition(0, "componentDrawingName", ExpressCompareType.Equal, cwn, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		list.add(condition1);
		list.add(condition2);
		list.add(condition3);
		list.add(condition4);
		filter.setFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
