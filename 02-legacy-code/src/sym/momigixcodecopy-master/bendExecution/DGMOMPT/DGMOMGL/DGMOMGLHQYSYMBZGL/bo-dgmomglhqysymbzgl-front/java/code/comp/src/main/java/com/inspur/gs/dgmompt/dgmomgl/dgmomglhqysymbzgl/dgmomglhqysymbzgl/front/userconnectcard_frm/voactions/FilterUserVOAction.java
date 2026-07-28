package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.userconnectcard_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;

/***
 * 关联用户时列表根据班组已绑定用户做过滤
 */
public class FilterUserVOAction extends BeforeQueryAction {

    public FilterUserVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        String bzId = (String) this.getContext().getVariableData().getValue("mainId");
        String sql = " select MOMEMPLOYEEID\n" +
                "FROM DGMOMPTABOUTUSERS\n" +
                "where MOMDATASTATE = 0\n" +
                "  and PARENTID = '" + bzId + "' ";
        EntityFilter filter = getQueryContext().getFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition filterCondition = new FilterCondition(0,"ID", ExpressCompareType.NotIn, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        filter.addFilterConditions(list);
    }
}
