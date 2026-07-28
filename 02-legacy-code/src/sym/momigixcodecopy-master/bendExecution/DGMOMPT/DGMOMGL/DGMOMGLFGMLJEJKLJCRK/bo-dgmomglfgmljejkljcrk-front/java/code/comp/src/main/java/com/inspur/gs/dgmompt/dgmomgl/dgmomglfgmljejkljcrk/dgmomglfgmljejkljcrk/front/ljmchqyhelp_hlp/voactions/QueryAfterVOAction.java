package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljmchqyhelp_hlp.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AfterQueryAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class QueryAfterVOAction extends AfterQueryAction {

	public QueryAfterVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		ArrayList<IEntityData> result = this.getQueryContext().getQueryResult();
		result.stream().forEach(item -> {
			if (item.getValue("CompName") == null ||  "".equals(item.getValue("CompName"))){
				item.setValue("CompName", item.getValue("PlmName"));
			}
		});
		result.stream().forEach(item -> {
			if (item.getValue("PlmName") == null ||  "".equals(item.getValue("PlmName"))){
				item.setValue("PlmName", item.getValue("CompName"));
			}
		});
		this.getQueryContext().setQueryResult(result);
	}
}
