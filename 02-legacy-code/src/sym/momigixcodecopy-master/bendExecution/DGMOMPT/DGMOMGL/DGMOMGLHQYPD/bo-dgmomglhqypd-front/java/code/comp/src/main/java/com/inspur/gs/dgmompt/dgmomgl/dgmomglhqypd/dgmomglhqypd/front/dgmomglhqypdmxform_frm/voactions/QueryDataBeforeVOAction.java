package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglhqypdmxform_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;

public class QueryDataBeforeVOAction extends BeforeQueryAction {

	public QueryDataBeforeVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		String mainId = (String) this.getContext().getVariableData().getValue("mainId");
		//定义filter
		EntityFilter filter = getQueryContext().getFilter();
		//过滤条件
		ArrayList<FilterCondition> list = new ArrayList<>();
		//过滤条件1，可以是多个,多个的时候用ExpressRelationType.And连接符.IBracketCount是前后括号数，ExpressCompareType.Equal是条件类型， ExpressValueType.Value表示表达式类型是值，也可以是bql
		FilterCondition filterCondition = new FilterCondition(0,"ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		//将条件添加到filter中
		filter.addFilterConditions(list);
	}
}
