package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingdatavo.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class PdwBeforeHelperVOAction extends AbstractHelpAction {

	public PdwBeforeHelperVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
		if (data == null) return;
		Object org = data.get("org");
		String[] jns = ((String) org).split(",");
		EntityFilter filter = lookupQueryParam.getFilter();
		if (filter == null) {
			filter = new EntityFilter();
			FilterCondition fcJn = new FilterCondition();
			fcJn.setFilterField("momJobNumber");
			fcJn.setInValues(Arrays.stream(jns).collect(Collectors.toList()));
			fcJn.setCompare(ExpressCompareType.In);
//			fcJn.setRelation(ExpressRelationType.And);
			/*FilterCondition statusJn = new FilterCondition();
			statusJn.setFilterField("momOrderStatus");
			statusJn.setValue("3");
			statusJn.setCompare(ExpressCompareType.Equal);*/
			filter.addFilterCondition(fcJn);
//			filter.addFilterCondition(statusJn);

			ArrayList<SortCondition> sortConditions = filter.getSortConditions();
			if (CollectionUtils.isEmpty(sortConditions)) {
				sortConditions = new ArrayList<>();
			}
			sortConditions.add(0,new SortCondition("momJobNumber",SortType.Desc));
			sortConditions.add(1,new SortCondition("momPartsDrawingNumber",SortType.Desc));
			filter.addSortConditions(sortConditions);


			lookupQueryParam.setFilter(filter);

		}
	}
}
