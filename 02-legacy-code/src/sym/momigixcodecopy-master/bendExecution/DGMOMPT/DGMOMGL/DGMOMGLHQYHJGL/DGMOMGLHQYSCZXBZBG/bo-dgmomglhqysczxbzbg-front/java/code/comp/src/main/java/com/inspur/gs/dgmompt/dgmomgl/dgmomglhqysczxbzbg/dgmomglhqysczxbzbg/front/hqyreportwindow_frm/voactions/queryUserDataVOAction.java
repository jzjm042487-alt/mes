package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class queryUserDataVOAction extends AbstractHelpAction {

	public queryUserDataVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//班组的beId
		IStandardLcp lcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
		//班组管理主表所有的数据
		List<IEntityData> mainDatas = lcp.query();
		if (CollectionUtils.isEmpty(mainDatas)){
			return;
		}
		List<String> resList = new ArrayList<>();
		for (int i = 0; i < mainDatas.size(); i++) {
			//取到当前主表数据下的子表数据
			Iterator<IEntityData> aboutUsers = lcp.retrieve(String.valueOf(lcp.query().get(i).getValue("ID"))).getData().getChilds().get("AboutUsers").iterator();
			while (aboutUsers.hasNext()){
				IEntityData aboutUser = aboutUsers.next();
				if (aboutUser.getValue("ParentID").equals(mainDatas.get(i).getValue("ID"))){
					//拼接主表班组名称+人员名称
					String resName = mainDatas.get(i).getValue("MomTeamName")+"_"+((AssociationInfo)(aboutUser.getValue("MomEmployeeID"))).getValue("MomEmployeeID_Name").toString();
					aboutUser.setValue("MomUserName",resName);
					resList.add(aboutUser.getValue("ID").toString());

					ModifyChangeDetail change = new ModifyChangeDetail(String.valueOf(lcp.query().get(i).getValue("ID")));
					//创建子表变更集
					ModifyChangeDetail childChange = new ModifyChangeDetail(aboutUser.getValue("ID").toString());
					childChange.getPropertyChanges().put("MomUserName", resName);
					change.addChildChangeSet("AboutUsers",childChange);
					lcp.modify(change);
				}
			}
		}
		EntityFilter entityFilter = new EntityFilter();
		FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, resList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter.addFilterCondition(filterCondition);
		lookupQueryParam.setFilter(entityFilter);

	}
}
