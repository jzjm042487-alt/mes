package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.utils.LoginPersonInfo;
import io.iec.edp.caf.boot.context.CAFContext;

import java.util.ArrayList;

/**
 * 列表数据隔离
 */
public class BeforeQueryVOAction extends BeforeQueryAction {

    public BeforeQueryVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        //子查询   SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  (  (ID in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6')) )
        String factoryIdSql = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
        String sql = " select ID\n" +
                "from DGMOMPTDGMOMGLLJJCKGLCKXX\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMAFFILIATEDFACTORY IN (" + factoryIdSql + ") ";
        //定义filter
        EntityFilter filter = getQueryContext().getFilter();
        //过滤条件
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition filterCondition = new FilterCondition(0,"MomWareHouse", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        //将条件添加到filter中
        filter.addFilterConditions(list);
    }
}
