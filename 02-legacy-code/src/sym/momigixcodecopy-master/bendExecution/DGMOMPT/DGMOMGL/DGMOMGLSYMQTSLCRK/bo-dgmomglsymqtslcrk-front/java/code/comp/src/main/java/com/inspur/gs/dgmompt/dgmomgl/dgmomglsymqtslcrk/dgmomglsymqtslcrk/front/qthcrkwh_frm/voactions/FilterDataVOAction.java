package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class FilterDataVOAction extends AbstractHelpAction {

    public FilterDataVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object EmployeeId = data.get("EmployeeId");
        if (EmployeeId != null) {
            String employeeId = EmployeeId.toString();
            String sql = " SELECT  " +
                    " PARENTID " +
                    " FROM DGMOMPTABOUTUSERS " +
                    " WHERE MOMDATASTATE = '0' AND MOMEMPLOYEEID = (SELECT " +
                    " ID " +
                    " FROM GSPUSER " +
                    " WHERE NAME_CHS = '" + employeeId + "') ";
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
            list.add(condition);
            filter.setFilterConditions(list);
            lookupQueryParam.setFilter(filter);
        }
    }
}
