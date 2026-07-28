package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljthhelpvo.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class FilterPLMNAMEVOAction extends AbstractHelpAction {

    public FilterPLMNAMEVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object drawing = data.get("drawing");
        String sql = " select res.ID\n" +
                "   from (select a.ID,\n" +
                "                row_number() over (partition by a.PLMNAME order by ID) rn\n" +
                "         from (select ID,\n" +
                "                      NVL(nvl(PLMNAME, COMPNAME), '其它') PLMNAME\n" +
                "               from DGMOMPTDGFGMCOMPONENT\n" +
                "               where SSBJGUID = (SELECT SSBJGUID\n" +
                "                                 FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                 WHERE DRAWING = '" + drawing + "'\n" +
                "                                 ORDER BY SSBJBB DESC\n" +
                "                                     FETCH FIRST 1 ROW ONLY)) a) res\n" +
                "                             where res.rn = 1 ";
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(condition);
        filter.setFilterConditions(list);
        if (filter.getFilterConditions().size() > 0) {
            filter.getFilterConditions().get(filter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
        }
        lookupQueryParam.setFilter(filter);
    }
}
