package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 * 过滤用户数据
 */
public class FilterUserDataVOAction extends AbstractHelpAction {

    public FilterUserDataVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object bz = data.get("org");
        if (bz != null) {
            String teamId = bz.toString();
            String sql = " SELECT " +
                    " u.MOMEMPLOYEEID " +
                    "FROM " +
                    " DGMOMPTABOUTUSERS u LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON u.PARENTID = b.ID  " +
                    "WHERE " +
                    " u.MOMDATASTATE = 0  " +
                    " AND b.ID = '" + teamId + "' ";
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
            list.add(condition);
            filter.setFilterConditions(list);
            lookupQueryParam.setFilter(filter);
        }
    }
}
