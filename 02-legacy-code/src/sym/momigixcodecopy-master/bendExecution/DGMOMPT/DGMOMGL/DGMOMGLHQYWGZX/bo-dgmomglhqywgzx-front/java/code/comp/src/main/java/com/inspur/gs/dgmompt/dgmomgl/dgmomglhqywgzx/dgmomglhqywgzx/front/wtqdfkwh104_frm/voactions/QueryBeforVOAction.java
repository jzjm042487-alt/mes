package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wtqdfkwh104_frm.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;

import java.util.ArrayList;

/**
 * 根据当前登录人权限过滤车间
 */
public class QueryBeforVOAction extends AbstractHelpAction {

    public QueryBeforVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        String factoryId = new CommonMethods().getDefaultFactoryId();
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, factoryId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        list.add(condition);
        filter.setFilterConditions(list);
        lookupQueryParam.setFilter(filter);
    }
}
