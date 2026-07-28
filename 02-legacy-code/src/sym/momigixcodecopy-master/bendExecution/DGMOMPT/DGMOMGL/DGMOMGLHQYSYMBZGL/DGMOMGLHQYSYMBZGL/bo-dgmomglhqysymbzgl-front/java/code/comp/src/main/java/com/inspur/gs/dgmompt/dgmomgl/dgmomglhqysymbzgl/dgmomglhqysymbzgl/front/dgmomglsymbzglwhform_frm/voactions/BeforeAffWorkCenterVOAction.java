package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglsymbzglwhform_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

public class BeforeAffWorkCenterVOAction extends AbstractHelpAction {

	public BeforeAffWorkCenterVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		String momAffFactoryID = this.getContext().getVariableData().getValue("momAffFactory").toString();
		if (momAffFactoryID == null || momAffFactoryID.equals("")){
			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请先选择工厂！", null,
					ExceptionLevel.Warning, true);
		}
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition filterCondition = new FilterCondition(0, "MomAssociatedFactory", ExpressCompareType.Equal, momAffFactoryID, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(filterCondition);
		lookupQueryParam.setFilter(entityFilter);
	}
}
