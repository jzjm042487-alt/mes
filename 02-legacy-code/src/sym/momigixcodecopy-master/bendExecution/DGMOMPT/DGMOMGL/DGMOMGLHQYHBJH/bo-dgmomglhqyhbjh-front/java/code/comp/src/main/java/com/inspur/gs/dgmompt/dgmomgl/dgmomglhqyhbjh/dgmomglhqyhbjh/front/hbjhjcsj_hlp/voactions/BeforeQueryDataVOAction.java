package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.hbjhjcsj_hlp.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 * 查询实物库存大于0的
 */
public class BeforeQueryDataVOAction extends BeforeQueryAction {

    public BeforeQueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
//        String ckId = (String) this.getContext().getVariableData().getValue("ckId");
        //定义filter
        EntityFilter filter = getQueryContext().getFilter();
        //过滤条件
        ArrayList<FilterCondition> list = new ArrayList<>();
        String Sql = " SELECT  " +
                " res.ID  " +
                " FROM " +
                " ( " +
                " SELECT " +
                " w.ID, " +
                " k.MOMPHYSICALLNVENTORY, " +
                " SUM( nvl ( k.MOMPHYSICALLNVENTORY, 0 ) ) OVER ( PARTITION BY w.ID ) MOMTOTALNUMBER, " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY w.ID ORDER BY w.ID ) rn  " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJCKGLJCSJWH w " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKCMX k ON w.ID = k.MOMMATERIALID  " +
                " WHERE w.MOMDATASTATE = 0 AND k.MOMDATASTATE = 0 AND w.MOMMATERIALNAME NOT LIKE '%焊丝%' AND k.MOMPHYSICALLNVENTORY > 0 " +
//                " AND k.MOMWAREHOUSEID = '" + ckId + "' " +
                " ) res " +
                " WHERE res.rn = 1 " +
                " AND res.MOMTOTALNUMBER > 0 ";
        FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, Sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        //将条件添加到filter中
        filter.addFilterConditions(list);
    }
}
