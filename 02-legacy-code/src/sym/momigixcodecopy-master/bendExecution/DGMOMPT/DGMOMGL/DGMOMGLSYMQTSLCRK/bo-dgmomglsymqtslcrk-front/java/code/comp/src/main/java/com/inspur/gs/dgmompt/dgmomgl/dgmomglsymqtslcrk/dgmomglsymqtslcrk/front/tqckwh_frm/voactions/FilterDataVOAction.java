package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.tqckwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 * 出库申请人帮助前事件  作废
 */
public class FilterDataVOAction extends AbstractHelpAction {

    public FilterDataVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object teamId = data.get("groupid");
        Object type = data.get("type");
        //其他出库
        if (type!=null && type.equals("8")){
            if (teamId != null) {
                String teamName = teamId.toString();
                String sql = " SELECT DISTINCT MOMEMPLOYEEID " +
                        " FROM DGMOMPTABOUTUSERS a " +
                        " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON a.PARENTID = b.ID " +
                        " WHERE a.MOMDATASTATE = 0 AND b.MOMDATASTATE = 0 " +
                        " AND b.MOMTEAMNAME = '" + teamName + "' ";
                EntityFilter filter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
                list.add(condition);
                filter.setFilterConditions(list);
                lookupQueryParam.setFilter(filter);
            }
        }
    }
}
