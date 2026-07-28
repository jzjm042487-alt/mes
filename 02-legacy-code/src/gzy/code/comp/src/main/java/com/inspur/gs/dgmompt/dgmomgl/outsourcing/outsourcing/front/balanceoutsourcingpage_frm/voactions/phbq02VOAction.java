package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.balanceoutsourcingpage_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

public class phbq02VOAction extends BeforeQueryAction {

	public phbq02VOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		EntityFilter filter = getQueryContext().getFilter();
		FilterCondition filterCondition;
		if (filter == null) {
			filter = new EntityFilter();
		}
		int size = filter.getFilterConditions().size();
		if (size > 0) {
			filterCondition = new FilterCondition(0, "planType", ExpressCompareType.Equal, "3", 0, ExpressRelationType.And, ExpressValueType.Value);
		} else {
			filterCondition = new FilterCondition(0, "planType", ExpressCompareType.Equal, "3", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		}
		filter.getFilterConditions().add(0,filterCondition);
	}
}
