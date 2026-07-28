package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomglljjcsjgx_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class filterqueryVOAction extends BeforeQueryAction {

    public filterqueryVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        String id = (String) getContext().getVariableData().getValue("MomFactoryId");
        String zid = (String) getContext().getVariableData().getValue("cids");
        IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGXGL");
        IEntityDataCollection data = lcp1.retrieve(zid).getData().getChilds().get("DGMOMGLLJJCSJGXMX");
        List<String> pid = new ArrayList<>();
        for (IEntityData d : data) {
            pid.add((String) ((AssociationInfo) d.getValue("MomProcessId")).getValue("MomProcessId"));
        }
        pid.removeAll(Collections.singleton(null));
        EntityFilter filter = getQueryContext().getFilter();
        int size = filter.getFilterConditions().size();
        ArrayList<FilterCondition> list = new ArrayList<>();
        if (id != null && !"".equals(id)) {
                FilterCondition filterCondition = new FilterCondition(0, "MomAffiliatedFactory", ExpressCompareType.Equal, id, 0, ExpressRelationType.And, ExpressValueType.Value);
                list.add(filterCondition);
        }
        if (pid.size() > 0) {
                FilterCondition filterCondition2 = new FilterCondition(0, "ID", ExpressCompareType.NotIn, pid, 0, ExpressRelationType.And, ExpressValueType.Value);
                list.add(filterCondition2);
        }
        if (list.size() > 0) {
            list.get(list.size()-1).setRelation(ExpressRelationType.Empty);
        }
        filter.addFilterConditions(list);
    }
}
