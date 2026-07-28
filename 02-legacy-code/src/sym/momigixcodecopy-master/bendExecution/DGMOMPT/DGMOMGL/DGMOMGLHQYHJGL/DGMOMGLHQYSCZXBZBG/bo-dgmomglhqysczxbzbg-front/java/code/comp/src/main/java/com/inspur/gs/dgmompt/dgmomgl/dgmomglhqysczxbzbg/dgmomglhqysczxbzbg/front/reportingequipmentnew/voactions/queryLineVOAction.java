package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipmentnew.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.List;

public class queryLineVOAction extends AbstractHelpAction {

	public queryLineVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//获取当前登录人id
		String userId = CAFContext.current.getCurrentSession().getUserId();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//班组管理的beId
		IStandardLcp teamGroupLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
		//产线管理的beId
		IStandardLcp lineLcp = iLcpFactory.createLcpByBEId("a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab");
		EntityFilter aboutUserFilter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomEmployeeID", ExpressCompareType.Equal, userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		aboutUserFilter.addFilterCondition(condition);
		List<IEntityData> aboutUsers = teamGroupLcp.query("AboutUsers", aboutUserFilter);
		ArrayList<String> workCenterIds = new ArrayList<>();
		if (aboutUsers.size()!=0){
			for (IEntityData aboutUser: aboutUsers){
				String workCenterId = ((AssociationInfo) teamGroupLcp.retrieve(aboutUser.getValue("ParentID").toString()).getData().getValue("MomAssociatedWorkCenter")).getValue("MomAssociatedWorkCenter_ID").toString();
				workCenterIds.add(workCenterId);
			}
		}else {
			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "当前用户不属于某一个班组，没有对应的产线信息！", null,
					ExceptionLevel.Warning, true);
		}
		EntityFilter lineFilter = new EntityFilter();
		FilterCondition lineCondition = new FilterCondition(0, "MomWorkCenterName", ExpressCompareType.In, workCenterIds, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		lineFilter.addFilterCondition(lineCondition);
		List<IEntityData> lines = lineLcp.query(lineFilter);
		ArrayList<String> lineIDs = new ArrayList<>();
		for (IEntityData line :lines){
			String lineID = line.getValue("ID").toString();
			lineIDs.add(lineID);
		}
		EntityFilter filter = new EntityFilter();
		FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, lineIDs, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		list.add(condition1);
		filter.setFilterConditions(list);
		lookupQueryParam.setFilter(filter);
	}
}
