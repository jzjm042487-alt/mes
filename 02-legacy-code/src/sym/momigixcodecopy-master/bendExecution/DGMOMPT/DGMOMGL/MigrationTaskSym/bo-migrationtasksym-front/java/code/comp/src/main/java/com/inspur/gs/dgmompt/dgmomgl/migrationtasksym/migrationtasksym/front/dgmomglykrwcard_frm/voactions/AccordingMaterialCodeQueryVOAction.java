package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class AccordingMaterialCodeQueryVOAction extends AbstractHelpAction {

	public AccordingMaterialCodeQueryVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//获取vo上变量的值 物料编码
		String materialcode = this.getContext().getVariableData().getValue("materialcode").toString();
		if(materialcode != null) {
			EntityFilter filter = new EntityFilter();
			FilterCondition condition = new FilterCondition(0, "MomMaterialCode", ExpressCompareType.Equal, materialcode, 0, ExpressRelationType.Empty, ExpressValueType.Value);
			ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
			list.add(condition);
			filter.setFilterConditions(list);
			lookupQueryParam.setFilter(filter);
		}
	}
}
