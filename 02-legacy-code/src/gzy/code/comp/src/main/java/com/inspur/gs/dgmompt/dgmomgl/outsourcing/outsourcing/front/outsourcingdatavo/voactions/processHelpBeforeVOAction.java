package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingdatavo.voactions;

import com.inspur.edp.bff.spi.AbstractHelpAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

public class processHelpBeforeVOAction extends AbstractHelpAction {

    public processHelpBeforeVOAction() {
    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        Object org = data == null ? null : data.get("org");
        String batchOrderId = "xxx000";
        batchOrderId = org != null && StringUtils.isNotBlank(org.toString()) ? org.toString() : batchOrderId;
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.In, Arrays.asList(batchOrderId.split(",")), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition dispatchType = new FilterCondition(0, "dispatchType", ExpressCompareType.In, Arrays.asList("2","3","7","8","9","10"), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition ProcessNoNotNull = new FilterCondition(0, "processNo", ExpressCompareType.IsNot, "null", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition notDeleted = new FilterCondition(0, "hasDeleted", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition outsourcingNull = new FilterCondition(0, "outsourcingDetailId", ExpressCompareType.Is, "null", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition ProcessNameNotNull = new FilterCondition(0, "processName", ExpressCompareType.IsNot, "null", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        list.add(condition);
        list.add(dispatchType);
        list.add(ProcessNoNotNull);
        list.add(notDeleted);
        list.add(outsourcingNull);
        list.add(ProcessNameNotNull);
        filter.setFilterConditions(list);
        lookupQueryParam.setFilter(filter);
    }
}
