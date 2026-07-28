package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.dgmomglyjyhwbdfromt_frm.voactions;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

public class reservoirAreaQueryVOAction extends AbstractHelpAction {
	IBqlExecuter bqlExecuter = getBqlExecuter();

	private IBqlExecuter getBqlExecuter() {
		if (bqlExecuter == null) {
			bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
		}
		return bqlExecuter;
	}
	public reservoirAreaQueryVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//取到页面选择的仓库id
		Object momWarehouseName = this.getContext().getVariableData().getValue("cid");

		if( momWarehouseName==null ) return;

		if (momWarehouseName!= null) {
			EntityFilter entityFilter = new EntityFilter();
			ArrayList<FilterCondition> list = new ArrayList<>();
			List<String> nameList = new ArrayList<>();
			FilterCondition filterCondition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momWarehouseName.toString(), 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition filterCondition2 = new FilterCondition(0, "MomReservoirAreaType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			list.add(filterCondition);
			list.add(filterCondition2);
			entityFilter.setFilterConditions(list);
			lookupQueryParam.setFilter(entityFilter);
		} else {
			EntityFilter entityFilter = new EntityFilter();
			FilterCondition filterCondition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, " ", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			ArrayList<FilterCondition> list = new ArrayList<>();
			list.add(filterCondition);
			entityFilter.setFilterConditions(list);
			lookupQueryParam.setFilter(entityFilter);
		}
	}
}
