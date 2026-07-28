package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjgylx.dgmomglfgmjcsjgylx.front.dgmompipeprocesscardz_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;

public class JLXHORDERBYVOAction extends BeforeQueryAction {

	public JLXHORDERBYVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {

		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<SortCondition> sortConditions = filter.getSortConditions();
//		for (SortCondition sortCondition : sortConditions) {
//			if(sortCondition.getSortField().equals("Jlxh")){
//				System.out.println(sortCondition);
//				sortCondition.setSortField("TO_NUMBER('Jlxh','9999')");
//			}
//		}


//		String momEncode = getContext().getVariableData().getValue("momEncode").toString();
//		if (momEncode != null && !momEncode.equals("")) {
//			EntityFilter filter = getQueryContext().getFilter();
//			FilterCondition filterCondition;
//			if (filter == null) {
//				filter = new EntityFilter();
//			}
//			int size = filter.getFilterConditions().size();
//			if (size > 0) {
//				filterCondition = new FilterCondition(0,"MomEncode", ExpressCompareType.Equal,momEncode,0, ExpressRelationType.And, ExpressValueType.Bql);
//			} else {
//				filterCondition = new FilterCondition(0,"MomEncode",ExpressCompareType.Equal,momEncode,0,ExpressRelationType.Empty,ExpressValueType.Bql);
//			}
//			filter.getFilterConditions().add(0,filterCondition);
//
//		}


	}
}
