package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljrkwh_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;

/**
 * 过滤库区
 */
public class FilterReservoirAreaNameVOAction extends AbstractHelpAction {

	public FilterReservoirAreaNameVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//仓库id
		String momStoreId = (String) this.getContext().getVariableData().getValue("momstoreid");
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momStoreId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		list.add(condition);
		filter.addFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
