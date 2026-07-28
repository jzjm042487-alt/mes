package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

/**
 * 根据仓库id过滤检验编码
 */
public class FilterInspectionCodeVOAction extends AbstractHelpAction {

	public FilterInspectionCodeVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//获取vo上变量的值 仓库id
		Object ckId = this.getContext().getVariableData().getValue("ckId");
		//单据状态哦 0:手动生成 1：自动生成
		Object status = this.getContext().getVariableData().getValue("status");
		Object materialId = this.getContext().getVariableData().getValue("materialId");
		EntityFilter filter = new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		if(ckId != null ) {
			FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId.toString(), 0, ExpressRelationType.And, ExpressValueType.Value);
			list.add(condition);
		}
		if(status != null && status.toString().equals("1") && materialId != null){
			FilterCondition condition = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, materialId.toString(), 0, ExpressRelationType.And, ExpressValueType.Value);
			list.add(condition);
		}
		filter.setFilterConditions(list);
		if (filter.getFilterConditions().size()>0){
			filter.getFilterConditions().get(filter.getFilterConditions().size()-1).setRelation(ExpressRelationType.Empty);
		}
		lookupQueryParam.setFilter(filter);
	}
}
