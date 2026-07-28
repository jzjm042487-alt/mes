package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljtkwh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

/**
 * 退库过滤库区
 */
public class TKFilterReservoirAreaNameVOAction extends AbstractHelpAction {

	public TKFilterReservoirAreaNameVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//仓库id
		String momStoreId = (String) this.getContext().getVariableData().getValue("momstoreidtk");
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momStoreId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		list.add(condition);
		filter.addFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
