package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.front.dgmomglhqyjhcnlist_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;

public class BeforeQueryDataVOAction extends BeforeQueryAction {

	public BeforeQueryDataVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		EntityFilter filter = getQueryContext().getFilter();
		if (filter.getFilterConditions().size()>0) {
			//过滤条件
			ArrayList<FilterCondition> list = new ArrayList<>();
			for (int i = 0; i < filter.getFilterConditions().size(); i++) {
				//下限
				if (filter.getFilterConditions().get(i).getFilterField().equals("MomLowerLimitWallThickness") && filter.getFilterConditions().get(i).getCompare().name().equals("GreaterOrEqual")) {
					FilterCondition filterCondition = new FilterCondition(0, "MomLowerLimitWallThickness", ExpressCompareType.Equal, filter.getFilterConditions().get(i).getValue(), 0, ExpressRelationType.And, ExpressValueType.Value);
					list.add(filterCondition);
				}
				//上限
				if (filter.getFilterConditions().get(i).getFilterField().equals("MomLowerLimitWallThickness") && filter.getFilterConditions().get(i).getCompare().name().equals("LessOrEqual")) {
					FilterCondition filterCondition = new FilterCondition(0, "MomUpperLimitWallThickness", ExpressCompareType.LessOrEqual, filter.getFilterConditions().get(i).getValue(), 0, ExpressRelationType.And, ExpressValueType.Value);
					list.add(filterCondition);
				}
				//下限
				if (filter.getFilterConditions().get(i).getFilterField().equals("MomRangeLower") && filter.getFilterConditions().get(i).getCompare().name().equals("GreaterOrEqual")) {
					FilterCondition filterCondition = new FilterCondition(0, "MomRangeLower", ExpressCompareType.Equal, filter.getFilterConditions().get(i).getValue(), 0, ExpressRelationType.And, ExpressValueType.Value);
					list.add(filterCondition);
				}
				//上限
				if (filter.getFilterConditions().get(i).getFilterField().equals("MomRangeLower") && filter.getFilterConditions().get(i).getCompare().name().equals("LessOrEqual")) {
					FilterCondition filterCondition = new FilterCondition(0, "MomRangeUpper", ExpressCompareType.LessOrEqual, filter.getFilterConditions().get(i).getValue(), 0, ExpressRelationType.And, ExpressValueType.Value);
					list.add(filterCondition);
				}

			}
			if (list.size() > 0) {
				list.get(list.size() - 1).setRelation(ExpressRelationType.Empty);
			}
			filter.addFilterConditions(list);
		}
	}
}
