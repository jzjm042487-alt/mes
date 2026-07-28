package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingpwd2vo.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AfterQueryAction;
import com.inspur.edp.cef.entity.entity.IEntityData;
import org.apache.commons.collections.CollectionUtils;

import java.util.ArrayList;
import java.util.Iterator;

public class OutsourcingPwdQAVOAction extends AfterQueryAction {

    public OutsourcingPwdQAVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        ArrayList<IEntityData> filteredQueryResult = this.getQueryContext().getQueryResult();
        if (CollectionUtils.isEmpty(filteredQueryResult)) {
            return;
        }
        Iterator<IEntityData> iterator = filteredQueryResult.iterator();
        while (iterator.hasNext()) {
            IEntityData item = iterator.next();
//            item.setValue("jnAndPwd", item.getValue("momJobNumber") + "-" + item.getValue("momPartsDrawingNumber"));
        }
    }
}
