package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.movestorewh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

public class FilterStorageLocationsVOAction extends AbstractHelpAction {

	public FilterStorageLocationsVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//仓库id
		String momStoreId = (String) this.getContext().getVariableData().getValue("momstoreid");
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momStoreId, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition1 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal,"0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(condition);
		list.add(condition1);
		filter.addFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
