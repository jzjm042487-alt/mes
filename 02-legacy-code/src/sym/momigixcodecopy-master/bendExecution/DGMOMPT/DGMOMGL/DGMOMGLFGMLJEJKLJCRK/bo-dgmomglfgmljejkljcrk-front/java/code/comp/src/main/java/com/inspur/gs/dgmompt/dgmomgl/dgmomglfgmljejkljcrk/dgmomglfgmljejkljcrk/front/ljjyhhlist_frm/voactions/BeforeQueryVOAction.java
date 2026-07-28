package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljjyhhlist_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.common.CommonMethod;

import java.util.ArrayList;

public class BeforeQueryVOAction extends BeforeQueryAction {

    public BeforeQueryVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        String defaultCJInfo = new CommonMethod().getDefaultFactoryId();
        String sql = " SELECT ID\n" +
                "FROM DGMOMPTDGMOMGLCLFSCGL\n" +
                "WHERE HASDELETED = 0 AND MOMWORKSHOPLD IN (" + defaultCJInfo + ") ";
/*        String sql = " SELECT ID\n" +
                "                                          FROM DGMOMPTDGMOMGLCLFSCGL\n" +
                "                                          WHERE HASDELETED = 0\n" +
                "                                            AND MOMWORKSHOPLD IN (SELECT ID aodata\n" +
                "                                                                  from DGMOMPTGCJMSYMGCGL\n" +
                "                                                                  where ((ID = '4475f84f-4555-45c7-b063-d36e6aedfc47')))";*/
        //定义filter
        EntityFilter filter = getQueryContext().getFilter();
        //过滤条件
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition filterCondition = new FilterCondition(0, "MomJCProductionPlanID", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        //将条件添加到filter中
        filter.addFilterConditions(list);
    }
}
