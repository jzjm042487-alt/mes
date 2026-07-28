package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljtkwh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

/**
 * 过滤货位
 */
public class TKFilterGoodsAllocationVOAction extends AbstractHelpAction {

	public TKFilterGoodsAllocationVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//仓库id
		String momStoreId = (String) this.getContext().getVariableData().getValue("momstoreidtk");
		//库区id
		String reservoirAreaId = (String) this.getContext().getVariableData().getValue("reservoirareaidtk");
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momStoreId, 0, ExpressRelationType.And, ExpressValueType.Value);
		list.add(condition);
		if (reservoirAreaId!=null){
			FilterCondition condition2 = new FilterCondition(0, "MomReservoirAreaMessage", ExpressCompareType.Equal, reservoirAreaId, 0, ExpressRelationType.And, ExpressValueType.Value);
			list.add(condition2);
		}
		filter.addFilterConditions(list);
		if (filter.getFilterConditions().size()>0){
			filter.getFilterConditions().get(filter.getFilterConditions().size()-1).setRelation(ExpressRelationType.Empty);
		}
		lookupQueryParam.setFilter(filter);
	}
}
