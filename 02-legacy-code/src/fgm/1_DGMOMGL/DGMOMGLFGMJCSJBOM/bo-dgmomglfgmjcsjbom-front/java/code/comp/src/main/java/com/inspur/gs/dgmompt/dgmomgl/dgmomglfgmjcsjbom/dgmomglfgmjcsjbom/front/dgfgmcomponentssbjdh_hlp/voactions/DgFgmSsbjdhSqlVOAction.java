package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjbom.dgmomglfgmjcsjbom.front.dgfgmcomponentssbjdh_hlp.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.condition.advanceconditions.BqlConditionValue;

import java.util.ArrayList;

public class DgFgmSsbjdhSqlVOAction extends BeforeQueryAction {

	public DgFgmSsbjdhSqlVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {

		EntityFilter filter = getQueryContext().getFilter();
		if (filter == null) {
			filter = new EntityFilter();
		}
		FilterCondition filterCondition;
		int size = filter.getFilterConditions().size();
		if (size > 0) {
			filterCondition = new FilterCondition(0,"ID", ExpressCompareType.In,"",0, ExpressRelationType.And, ExpressValueType.Bql);
		} else {
			filterCondition = new FilterCondition(0,"ID",ExpressCompareType.In,"",0,ExpressRelationType.Empty,ExpressValueType.Bql);
		}
		String sql = " SELECT   " +
				"   max( ID ) AS ID    " +
				"FROM   " +
				"   DGMOMPTDGFGMCOMPONENT    " +
				"WHERE   " +
				"   ISDELETE = 0    " +
				"GROUP BY   " +
				"   SSBJBB,   " +
				"   SSBJDH ";
		BqlConditionValue bal = new BqlConditionValue( null, sql);
		filterCondition.setCustomConditionValue(bal);
		filter.getFilterConditions().add(0,filterCondition);
	}
}











//		if (size > 0) {
//			ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
//			for (FilterCondition condition : filterConditions) {
//				String filterField = condition.getFilterField();
//				String value = condition.getValue();
//				System.out.println(filterField+"=================================="+value);
//			}
//		}