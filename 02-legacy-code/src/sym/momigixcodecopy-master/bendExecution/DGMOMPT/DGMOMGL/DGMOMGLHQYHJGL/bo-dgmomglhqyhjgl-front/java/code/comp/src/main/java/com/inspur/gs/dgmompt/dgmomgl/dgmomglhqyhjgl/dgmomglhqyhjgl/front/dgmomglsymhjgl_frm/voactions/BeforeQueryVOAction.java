package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.common.CommonMethod;
import io.iec.edp.caf.boot.context.CAFContext;

import java.util.ArrayList;
import java.util.List;

/**
 * 烘机管理列表查询前过滤数据
 */
public class BeforeQueryVOAction extends BeforeQueryAction {

	public BeforeQueryVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		List<String> toList = new CommonMethod().getDefaultCKIdToList();
		//定义filter
		EntityFilter filter = getQueryContext().getFilter();
		//过滤条件
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0,"MomWarehouseId", ExpressCompareType.In, toList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		//将条件添加到filter中
		filter.addFilterConditions(list);
	}
}
