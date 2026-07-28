package com.inspur.gs.dgmompt.dgmomgl.dgmomglljpdsym.dgmomglljpdsym.front.ljpdrwwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class FilterKqVOAction extends AbstractHelpAction {

    public FilterKqVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        String ckId = (String) data.get("ckId");
        String sql = " SELECT " +
                " DISTINCT MOMRESERVOIRAREA " +
                " FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
                "WHERE MOMDATASTATE = 0 " +
                " AND MOMWAREHOUSEID = '" + ckId + "' ";
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        list.add(condition);
        filter.setFilterConditions(list);
        lookupQueryParam.setFilter(filter);
    }
}
