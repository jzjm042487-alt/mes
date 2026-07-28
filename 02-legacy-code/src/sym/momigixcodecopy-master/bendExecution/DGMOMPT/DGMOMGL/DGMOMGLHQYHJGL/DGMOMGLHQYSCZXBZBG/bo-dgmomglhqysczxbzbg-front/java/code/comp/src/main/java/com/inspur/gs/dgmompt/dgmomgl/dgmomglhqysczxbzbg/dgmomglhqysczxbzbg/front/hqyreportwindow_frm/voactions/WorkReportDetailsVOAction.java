package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.DeleteChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class WorkReportDetailsVOAction extends AbstractFSAction<VoidActionResult> {

	private String MomDispatchOrderDetailId;
	private String userIds;
	private String teamID;
	public WorkReportDetailsVOAction(String MomDispatchOrderDetailId,String userIds,String teamID) {

		this.MomDispatchOrderDetailId = MomDispatchOrderDetailId;
		this.userIds = userIds;
		this.teamID = teamID;
	}
	@Override
	public void execute() {
		//选择的人员ids
		List<String> userIdsList = Arrays.asList(userIds.split(","));
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//班组的beId
		IStandardLcp lcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
		//AboutUsers班组管理的子表关联用户表编号
		IStandardLcp lcpAboutUsers = LcpFactoryManagerUtils.createLcp("AboutUsers");
		ModifyChangeDetail change = new ModifyChangeDetail(MomDispatchOrderDetailId);
		for (int i = 0; i < userIdsList.size(); i++) {
			String childID = UUID.randomUUID().toString();
			ModifyChangeDetail childChange = new ModifyChangeDetail(childID);
			String parentID = lcpAboutUsers.retrieve(userIdsList.get(i)).getData().getValue("ParentID").toString();
			childChange.getPropertyChanges().put("MomTeamGroup", parentID);
			String employeeId = lcp.retrieve(userIdsList.get(i)).getData().getValue("MomEmployeeID").toString();
			//报工人
			childChange.getPropertyChanges().put("MomEmployeeId", employeeId);
			//是否本班组
			if (teamID.equals(parentID)){
				childChange.getPropertyChanges().put("MomIsThisTeam", "0");
			}
			childChange.getPropertyChanges().put("MomIsThisTeam", "1");
			//DGMOMHQYBZBGDMX为派工单报工明细表编号
			change.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
		}
	}
}
