package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.List;

/**
 * 判断编辑状态
 */
public class checkStatusVOAction extends AbstractFSAction<Boolean> {

	private String mainId;
	public checkStatusVOAction(String mainId) {

		this.mainId = mainId;
	}
	@Override
	public void execute() {
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		filter.addFilterCondition(condition);
		List<IEntityData> query = this.getLcp().query("DGMOMGLHQYXZBZGLRY", filter);
		if (query.size() > 0){
			setResult(false);
		}else {
			setResult(true);
		}
	}
}
