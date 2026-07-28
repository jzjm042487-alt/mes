package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjglwh_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.List;

public class FilterReservoirAreaIdVOAction extends AbstractHelpAction {

	public FilterReservoirAreaIdVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		if(this.getContext().getVariableData().getValue("momWarehouseId")!=null){
			//取到页面选择的工厂名称
			String momWarehouseId = this.getContext().getVariableData().getValue("momWarehouseId").toString();
			EntityFilter entityFilter = new EntityFilter();
			FilterCondition filterCondition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momWarehouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition filterCondition1 = new FilterCondition(0, "MomReservoirAreaType", ExpressCompareType.Equal, "1", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			entityFilter.addFilterCondition(filterCondition);
			entityFilter.addFilterCondition(filterCondition1);
			lookupQueryParam.setFilter(entityFilter);
		}
	}
}
