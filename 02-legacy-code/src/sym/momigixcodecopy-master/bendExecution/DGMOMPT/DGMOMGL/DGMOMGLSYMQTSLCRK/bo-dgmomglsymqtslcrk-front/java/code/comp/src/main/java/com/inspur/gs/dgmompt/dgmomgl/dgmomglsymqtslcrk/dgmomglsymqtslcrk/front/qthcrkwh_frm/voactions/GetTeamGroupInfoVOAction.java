package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GetTeamGroupInfoVOAction extends AbstractFSAction<Object> {

	public GetTeamGroupInfoVOAction() {

	}
	@Override
	public void execute() {
		String userId = CAFContext.current.getCurrentSession().getUserId();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//班组管理表的beId
		IStandardLcp teamGroupLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomEmployeeID", ExpressCompareType.Equal, userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(condition);
		Iterator<IEntityData> aboutUsers = teamGroupLcp.query("AboutUsers", entityFilter).iterator();
		List<IEntityData> teamGroupList = new ArrayList<>();
		while (aboutUsers.hasNext()){
			IEntityData aboutUser = aboutUsers.next();
			IEntityData parentID = teamGroupLcp.retrieve(aboutUser.getValue("ParentID").toString()).getData();
			teamGroupList.add(parentID);
		}
		setResult(teamGroupList);
	}
}
