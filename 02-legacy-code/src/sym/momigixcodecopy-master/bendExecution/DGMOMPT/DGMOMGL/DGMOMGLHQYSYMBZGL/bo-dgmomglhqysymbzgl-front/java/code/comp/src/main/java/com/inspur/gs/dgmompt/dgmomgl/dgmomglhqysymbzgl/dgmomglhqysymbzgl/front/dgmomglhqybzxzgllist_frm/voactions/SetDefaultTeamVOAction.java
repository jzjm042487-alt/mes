package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * 设置默认小组
 */
public class SetDefaultTeamVOAction extends AbstractFSAction<VoidActionResult> {

	private String mainId;
	private String teamId;
	public SetDefaultTeamVOAction(String mainId,String teamId) {
		this.mainId = mainId;
		this.teamId = teamId;
	}
	@Override
	public void execute() {
		Iterator<IEntityData> ryList = getLcp().retrieve(mainId).getData().getChilds().get("DGMOMGLHQYXZBZGLRY").iterator();
		List<String> currentEmployeeIds = new ArrayList<>();
		while (ryList.hasNext()) {
			IEntityData item = ryList.next();
			currentEmployeeIds.add(((AssociationInfo) (item.getValue("MomEmployeeId"))).getValue("MomEmployeeId").toString());
		}
		EntityFilter filter = new EntityFilter();
		FilterCondition condition = new FilterCondition(0, "MomTeamGroupId", ExpressCompareType.Equal, teamId, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.NotEqual, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		filter.addFilterCondition(condition);
		filter.addFilterCondition(condition1);
		List<IEntityData> mainList = getLcp().query(filter);
		//直接设置为默认班组
		if(mainList.isEmpty()){
			ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
			detail.getPropertyChanges().put("MomIsDefaultTeam","1");
			getLcp().modify(detail);
		} else {
			for (int i = 0; i < mainList.size(); i++) {
				Iterator<IEntityData> list = getLcp().retrieve(mainList.get(i).getID()).getData().getChilds().get("DGMOMGLHQYXZBZGLRY").iterator();
				List<String> EmployeeIds = new ArrayList<>();
				while (list.hasNext()) {
					IEntityData item = list.next();
					EmployeeIds.add(((AssociationInfo) (item.getValue("MomEmployeeId"))).getValue("MomEmployeeId").toString());
				}
				boolean b = Collections.disjoint(currentEmployeeIds, EmployeeIds);
				if (b == false && mainList.get(i).getValue("MomIsDefaultTeam").equals("1")){
					throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "此班组下已有满足条件的默认小组!", null,
							ExceptionLevel.Warning, true);
				}
				if (i == mainList.size()-1){
					ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
					detail.getPropertyChanges().put("MomIsDefaultTeam","1");
					getLcp().modify(detail);
				}
			}
		}
		getLcp().save();
	}
}
