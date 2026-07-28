package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.jcyqpzlist_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class BeforeQueryVOAction extends BeforeQueryAction {

    public BeforeQueryVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        //定义filter
        EntityFilter filter = getQueryContext().getFilter();
        //过滤条件
        ArrayList<FilterCondition> list = new ArrayList<>();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (filter.getFilterConditions().size() > 0) {
            ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
            for (int i = 0; i < filterConditions.size(); i++) {
                if (filterConditions.get(i).getFilterField().equals("MomIsOverdue")) {
                    String momIsOverdue = filterConditions.get(i).getValue();
//					超期时间大于当前时间
                    if (momIsOverdue.equals("0")) {
                        FilterCondition filterCondition = new FilterCondition(0, "ValidityPeriod", ExpressCompareType.GreaterOrEqual, format.format(new Date()), 0, ExpressRelationType.And, ExpressValueType.Value);
                        list.add(filterCondition);
                    }
//					超期时间小于于当前时间
                    if (momIsOverdue.equals("1")) {
                        FilterCondition filterCondition = new FilterCondition(0, "ValidityPeriod", ExpressCompareType.LessOrEqual, format.format(new Date()), 0, ExpressRelationType.And, ExpressValueType.Value);
                        list.add(filterCondition);
                    }
                    filterConditions.remove(i);
                }
            }
        }
        if (list.size() >= 1) {
            list.get(list.size() - 1).setRelation(ExpressRelationType.Empty);
            filter.addFilterConditions(list);
        }
    }
}
