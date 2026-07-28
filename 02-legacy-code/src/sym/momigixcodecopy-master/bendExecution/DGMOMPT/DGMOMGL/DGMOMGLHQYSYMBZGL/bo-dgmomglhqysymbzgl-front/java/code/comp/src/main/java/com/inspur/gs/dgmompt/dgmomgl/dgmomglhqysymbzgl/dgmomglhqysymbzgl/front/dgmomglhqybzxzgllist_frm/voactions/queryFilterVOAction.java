package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class queryFilterVOAction extends BeforeQueryAction {

	public queryFilterVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		EntityFilter resFilter = getQueryContext().getFilter();
		String userId = CAFContext.current.getCurrentSession().getUserId();
		String userName = CAFContext.current.getCurrentSession().getUserName();
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomEmployeeId", ExpressCompareType.Equal, userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		filter.addFilterCondition(condition);
		List<IEntityData> query = this.getLcp().query("DGMOMGLHQYXZBZGLRY", filter);
		List<String> mainIds = new ArrayList<>();
		if (query.size() > 0){
			query.stream().forEach(e->mainIds.add(e.getValue("ParentID").toString()));
		}
		ArrayList<FilterCondition> list = new ArrayList<>();
		if (mainIds.size() > 0){
			FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, mainIds, 0, ExpressRelationType.Or, ExpressValueType.Value);
			list.add(condition1);
		}
		FilterCondition condition2 = new FilterCondition(0, "MomCreateEdit_CreatedBy", ExpressCompareType.Equal, userName, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(condition2);
		resFilter.addFilterConditions(list);
	}
}
