package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljrkwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class FilterManufacturerVOAction extends AbstractHelpAction {

    public FilterManufacturerVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object ckId = data.get("ckId");
        String sql = "select MOMAFFILIATEDFACTORY " +
                "from DGMOMPTDGMOMGLLJJCKGLCKXX " +
                "where ID = '" + ckId + "'";
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWorkShopID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(condition);
        filter.setFilterConditions(list);
        if (filter.getFilterConditions().size() > 0) {
            filter.getFilterConditions().get(filter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
        }
        lookupQueryParam.setFilter(filter);
    }
}
