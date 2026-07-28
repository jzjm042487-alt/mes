package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomgljcsjgxgltc_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class filterQueryVOAction extends BeforeQueryAction {

	public filterQueryVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		String workId=(String) getContext().getVariableData().getValue("MomFactoryId");
		String zid=(String) getContext().getVariableData().getValue("id");
		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGPJGDJ");
		IEntityDataCollection data=lcp1.retrieve(zid).getData().getChilds().get("DGMOMGLLJJCSJJGDJMX");
		List<String> pid=new ArrayList<>();
		for(IEntityData d:data){
			pid.add((String) ((AssociationInfo) d.getValue("MomProcessId")).getValue("MomProcessId"));
		}

		pid.removeAll(Collections.singleton(null));
		EntityFilter filter = getQueryContext().getFilter();
		int size = filter.getFilterConditions().size();
		if(size>0){
			FilterCondition filterCondition;
			filter.getFilterConditions().get(0);
			filterCondition = new FilterCondition(0,"MomProcessCode", ExpressCompareType.Like,filter.getFilterConditions().get(0).getValue(),0, ExpressRelationType.And, ExpressValueType.Value);
			filter.getFilterConditions().remove(0);
			filter.addFilterCondition(filterCondition);
		}
		if (pid!=null&&pid.size()>0){
			FilterCondition filterCondition;
			if (filter == null) {
				filter = new EntityFilter();
			}
			if (size > 0) {
				filterCondition = new FilterCondition(0,"ID", ExpressCompareType.NotIn,pid,0, ExpressRelationType.And, ExpressValueType.Value);
			} else {
				filterCondition = new FilterCondition(0,"ID",ExpressCompareType.NotIn,pid,0,ExpressRelationType.And,ExpressValueType.Value);
			}
			filter.addFilterCondition(filterCondition);
		}
		//String[] cdata=(String[])data.getChilds().entrySet().toArray();
		if (workId != null && !workId.equals("")) {
			FilterCondition filterCondition;
			if (filter == null) {
				filter = new EntityFilter();
			}
			if (size > 0) {
				filterCondition = new FilterCondition(0,"MomEffectiveWorkshop", ExpressCompareType.Equal,workId,0, ExpressRelationType.And, ExpressValueType.Value);
			} else {
				filterCondition = new FilterCondition(0,"MomEffectiveWorkshop",ExpressCompareType.Equal,workId,0,ExpressRelationType.And,ExpressValueType.Value);
			}
			filter.addFilterCondition(filterCondition);
		}
	}

}
