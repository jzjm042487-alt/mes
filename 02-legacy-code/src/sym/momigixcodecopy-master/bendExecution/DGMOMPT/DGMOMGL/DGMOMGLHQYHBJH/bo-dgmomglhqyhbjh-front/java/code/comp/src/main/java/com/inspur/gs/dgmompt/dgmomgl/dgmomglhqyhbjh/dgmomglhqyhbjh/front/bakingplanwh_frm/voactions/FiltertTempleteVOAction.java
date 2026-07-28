package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.LinkedHashMap;

public class FiltertTempleteVOAction extends AbstractHelpAction {

	public FiltertTempleteVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
//		String ckId = (String) this.getContext().getVariableData().getValue("storid");
		LinkedHashMap data = (LinkedHashMap)lookupQueryParam.getCustomData();
		if( data==null ) return;
		Object ckId = data.get("storid");
		EntityFilter entityFilter1 = new EntityFilter();
		FilterCondition condition1 = new FilterCondition(0, "MomWareHouseId", ExpressCompareType.Equal, ckId.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter1.addFilterCondition(condition1);
		lookupQueryParam.setFilter(entityFilter1);
	}
}
