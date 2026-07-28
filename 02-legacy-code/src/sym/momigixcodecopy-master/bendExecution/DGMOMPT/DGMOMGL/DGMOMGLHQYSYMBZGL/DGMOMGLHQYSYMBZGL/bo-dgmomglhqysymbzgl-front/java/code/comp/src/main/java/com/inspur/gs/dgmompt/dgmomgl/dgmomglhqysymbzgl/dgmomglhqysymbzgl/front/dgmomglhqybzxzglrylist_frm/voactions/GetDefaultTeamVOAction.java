package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzglrylist_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.List;

public class GetDefaultTeamVOAction extends AbstractFSAction<Object> {

	public GetDefaultTeamVOAction() {

	}
	@Override
	public void execute() {
		String userId = CAFContext.current.getCurrentSession().getUserId();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		IStandardLcp bzLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomEmployeeID", ExpressCompareType.Equal, userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(condition);
		List<IEntityData> childList = bzLcp.query("AboutUsers",entityFilter);
		ArrayList<String> list = new ArrayList<>();
		if (!childList.isEmpty()) {
			String bzId = (String) childList.get(0).getValue("ParentID");
			list.add(bzId);
		}
		if (!list.isEmpty()){
			EntityFilter entityFilter1 = new EntityFilter();
			FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, list, 0, ExpressRelationType.Empty, ExpressValueType.Value);
			entityFilter1.addFilterCondition(condition1);
			List<IEntityData> res = bzLcp.query(entityFilter1);
			setResult(res);
		}
	}
}
