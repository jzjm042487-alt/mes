package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljckwh_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 过滤零件清单数据
 */
public class FilterPartsVOAction extends AbstractHelpAction {

	public FilterPartsVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition Condition = new FilterCondition(0, "MomDocumentType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(Condition);
		List<IEntityData> mainData = this.getLcp().query(entityFilter);
		//单据类型为入库的所有主表数据id
		List<String> mainIds = new ArrayList<>();
		if (mainData.size()>0){
			for (IEntityData data : mainData){
				mainIds.add(data.getID());
			}
		}
		EntityFilter filter = new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		FilterCondition Condition1 = new FilterCondition(0, "ParentID", ExpressCompareType.In, mainIds, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition Condition2 = new FilterCondition(0, "MomRedRush", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition Condition3 = new FilterCondition(0, "MomFlag", ExpressCompareType.Is, "", 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(Condition1);
		list.add(Condition2);
		list.add(Condition3);
		filter.setFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
