package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.qiscqts_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.util.CommonMethod;

import java.util.ArrayList;

public class BeforeQueryVOAction extends BeforeQueryAction {

	public BeforeQueryVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		String defaultCJInfo = new CommonMethod().getDefaultFactoryId();
		String sql = " select ID\n" +
				" from DGMOMPTDGMOMGLLJJCKGLCKXX\n" +
				" where MOMDATASTATE = 0\n" +
				"  and MOMAFFILIATEDFACTORY IN (" + defaultCJInfo + ") ";
		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
	}
}
