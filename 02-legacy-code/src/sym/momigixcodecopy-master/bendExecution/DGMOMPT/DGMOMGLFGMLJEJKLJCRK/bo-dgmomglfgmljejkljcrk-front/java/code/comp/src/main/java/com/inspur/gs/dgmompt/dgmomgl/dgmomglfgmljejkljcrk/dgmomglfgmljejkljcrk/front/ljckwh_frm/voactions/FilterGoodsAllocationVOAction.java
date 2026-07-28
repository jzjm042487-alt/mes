package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljckwh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

public class FilterGoodsAllocationVOAction extends AbstractHelpAction {

	public FilterGoodsAllocationVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//仓库id
		String momStoreId = (String) this.getContext().getVariableData().getValue("momstoreidck");
		//库区id
		String reservoirAreaId = (String) this.getContext().getVariableData().getValue("reservoirareaidck");
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momStoreId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(condition);
		/*if (reservoirAreaId!=null){
			FilterCondition condition2 = new FilterCondition(0, "MomReservoirAreaMessage", ExpressCompareType.Equal, reservoirAreaId, 0, ExpressRelationType.And, ExpressValueType.Value);
			list.add(condition2);
		}*/
		filter.setFilterConditions(list);
		if (filter.getFilterConditions().size()>0){
			filter.getFilterConditions().get(filter.getFilterConditions().size()-1).setRelation(ExpressRelationType.Empty);
		}
		lookupQueryParam.setFilter(filter);
	}
}
