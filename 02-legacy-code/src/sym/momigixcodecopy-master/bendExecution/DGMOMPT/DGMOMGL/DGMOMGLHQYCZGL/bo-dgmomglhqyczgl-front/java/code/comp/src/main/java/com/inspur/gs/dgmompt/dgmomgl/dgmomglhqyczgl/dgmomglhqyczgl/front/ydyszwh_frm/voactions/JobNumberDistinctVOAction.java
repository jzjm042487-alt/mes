package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyczgl.dgmomglhqyczgl.front.ydyszwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

public class JobNumberDistinctVOAction extends AbstractHelpAction {

    public JobNumberDistinctVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        String sql = " select ID\n" +
                "from (\n" +
                "         select ID,\n" +
                "                row_number() over (partition by MOMJOBNUMBER order by MOMCREATEEDIT_CREATEDON desc) rn\n" +
                "         from DGMOMPTDGMOMGLCLFSCGL\n" +
                "         where HASDELETED = 0\n" +
                "     ) a\n" +
                "where a.rn = 1 ";
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        list.add(condition);
        filter.setFilterConditions(list);
        lookupQueryParam.setFilter(filter);
    }
}
