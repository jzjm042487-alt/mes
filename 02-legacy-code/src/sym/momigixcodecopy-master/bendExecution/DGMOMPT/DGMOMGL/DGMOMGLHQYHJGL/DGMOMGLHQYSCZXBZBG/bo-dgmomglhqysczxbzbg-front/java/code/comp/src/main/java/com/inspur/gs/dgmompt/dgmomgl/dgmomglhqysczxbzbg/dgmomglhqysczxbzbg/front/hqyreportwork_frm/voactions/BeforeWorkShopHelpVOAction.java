package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwork_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BeforeWorkShopHelpVOAction extends AbstractHelpAction {

	public BeforeWorkShopHelpVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//获取当前登录用户
		String userId = CAFContext.current.getCurrentSession().getUserId();
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//班组的beId
		IStandardLcp lcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
		//所有班组数据
		List<IEntityData> query = lcp.query();
		if (CollectionUtils.isEmpty(query)) {
			return;
		}
		//工厂id
		List<String> momAffFactoryLists = new ArrayList<>();
		for (int i = 0; i < query.size(); i++) {
			//取到当前主表数据下的子表数据
			Iterator<IEntityData> aboutUsers = lcp.retrieve(String.valueOf(lcp.query().get(i).getValue("ID"))).getData().getChilds().get("AboutUsers").iterator();
			while (aboutUsers.hasNext()){
				IEntityData aboutUser = aboutUsers.next();
				if (((AssociationInfo) (aboutUser.getValue("MomEmployeeID"))).getValue("MomEmployeeID").toString().equals(userId)){
					momAffFactoryLists.add(((AssociationInfo)query.get(i).getValue("MomAssociatedFactory")).getValue("MomAssociatedFactory").toString());
				}
			}
		}
		if (momAffFactoryLists.size()!=0){
			EntityFilter filter1 = new EntityFilter();
			FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, momAffFactoryLists, 0, ExpressRelationType.Empty, ExpressValueType.Value);
			ArrayList<FilterCondition> list1 = new ArrayList<FilterCondition>();
			list1.add(condition);
			filter1.setFilterConditions(list1);
			lookupQueryParam.setFilter(filter1);
		}
	}
}
