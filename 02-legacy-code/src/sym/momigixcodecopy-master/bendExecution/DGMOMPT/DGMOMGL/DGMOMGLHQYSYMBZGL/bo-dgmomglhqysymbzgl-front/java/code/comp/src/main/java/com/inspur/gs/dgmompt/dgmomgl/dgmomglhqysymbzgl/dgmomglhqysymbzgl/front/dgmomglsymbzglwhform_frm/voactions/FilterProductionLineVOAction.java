package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglsymbzglwhform_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

public class FilterProductionLineVOAction extends AbstractHelpAction {

	public FilterProductionLineVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//取到页面选择的工厂名称
		String momWorkCenterId = this.getContext().getVariableData().getValue("momWorkCenterId").toString();
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition filterCondition = new FilterCondition(0, "MomWorkCenterName", ExpressCompareType.Equal, momWorkCenterId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(filterCondition);
		lookupQueryParam.setFilter(entityFilter);
	}
}
