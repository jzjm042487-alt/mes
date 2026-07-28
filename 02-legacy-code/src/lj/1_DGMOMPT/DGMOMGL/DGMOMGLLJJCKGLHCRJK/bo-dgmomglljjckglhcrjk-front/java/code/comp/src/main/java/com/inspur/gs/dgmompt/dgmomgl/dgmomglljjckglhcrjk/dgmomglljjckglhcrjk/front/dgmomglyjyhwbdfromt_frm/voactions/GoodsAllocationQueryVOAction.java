package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.dgmomglyjyhwbdfromt_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class GoodsAllocationQueryVOAction extends AbstractHelpAction {

	public GoodsAllocationQueryVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//取到页面选择的仓库id
		Object momReservoirAreaMessage = this.getContext().getVariableData().getValue("kid");
		//取到页面选择的仓库id
		Object momWarehouseName = this.getContext().getVariableData().getValue("cid");
		if( momReservoirAreaMessage==null|| momWarehouseName==null) return;

		if (momReservoirAreaMessage!= null&&momWarehouseName!=null) {
			EntityFilter entityFilter = new EntityFilter();
			ArrayList<FilterCondition> list = new ArrayList<>();
			List<String> nameList = new ArrayList<>();
			FilterCondition filterCondition = new FilterCondition(0, "MomReservoirAreaMessage", ExpressCompareType.Equal, momReservoirAreaMessage.toString(), 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition filterCondition1 = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momWarehouseName.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
			list.add(filterCondition);
			list.add(filterCondition1);
			entityFilter.setFilterConditions(list);
			lookupQueryParam.setFilter(entityFilter);
		} else {
			EntityFilter entityFilter = new EntityFilter();
			FilterCondition filterCondition = new FilterCondition(0, "MomReservoirAreaMessage", ExpressCompareType.Equal, " ", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			ArrayList<FilterCondition> list = new ArrayList<>();
			list.add(filterCondition);
			entityFilter.setFilterConditions(list);
			lookupQueryParam.setFilter(entityFilter);
		}
	}

}
