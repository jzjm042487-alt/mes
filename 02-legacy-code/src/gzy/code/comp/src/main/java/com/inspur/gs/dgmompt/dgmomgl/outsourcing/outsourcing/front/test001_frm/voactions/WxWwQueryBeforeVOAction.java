package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.test001_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WxWwQueryBeforeVOAction extends BeforeQueryAction {

	public WxWwQueryBeforeVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		EntityFilter filter = getQueryContext().getFilter();
		List<FilterCondition> otherFilterCondition = new ArrayList<>();
		if (filter == null) {
			filter = new EntityFilter();
		}
		ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
		int size = filterConditions.size();
		if (size > 0) {
			// and (planType in (1,2) or (planType = '3' and BillStatus02 = 'Approved'))
			otherFilterCondition.add(new FilterCondition(1, "planType", ExpressCompareType.In, Arrays.asList("1","2","4"), 0, ExpressRelationType.Or, ExpressValueType.Value));
			otherFilterCondition.add(new FilterCondition(1, "planType", ExpressCompareType.Equal, "3", 0, ExpressRelationType.And, ExpressValueType.Value));
			otherFilterCondition.add(new FilterCondition(0, "preBillStatus", ExpressCompareType.Equal, "1", 2, ExpressRelationType.And, ExpressValueType.Value));
		} else {
			otherFilterCondition.add(new FilterCondition(1, "planType", ExpressCompareType.In, Arrays.asList("1","2","4"), 0, ExpressRelationType.Or, ExpressValueType.Value));
			otherFilterCondition.add(new FilterCondition(1, "planType", ExpressCompareType.Equal, "3", 0, ExpressRelationType.And, ExpressValueType.Value));
			otherFilterCondition.add(new FilterCondition(0, "preBillStatus", ExpressCompareType.Equal, "1", 2, ExpressRelationType.Empty, ExpressValueType.Value));
		}
		filterConditions.addAll(0,otherFilterCondition);
		ArrayList<SortCondition> sortConditions = filter.getSortConditions();
		sortConditions.clear();
		SortCondition sc = new SortCondition();
		sc.setSortType(SortType.Desc);
		sc.setSortField("version");
		sortConditions.add(sc);
		filter.setSortConditions(sortConditions);
	}
}
