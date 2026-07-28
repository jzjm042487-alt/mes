package com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.front.gjgzdcldj_frm.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;

import java.util.ArrayList;

public class QueryBeforeVOAction extends BeforeQueryAction {

	public QueryBeforeVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
		DataPermissionQueryFilter x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
		String sql = x.getDataAuthResultFilter();
		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition filterCondition = new FilterCondition(0, "MomWorkShopId", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		filter.addFilterConditions(list);
	}
}
