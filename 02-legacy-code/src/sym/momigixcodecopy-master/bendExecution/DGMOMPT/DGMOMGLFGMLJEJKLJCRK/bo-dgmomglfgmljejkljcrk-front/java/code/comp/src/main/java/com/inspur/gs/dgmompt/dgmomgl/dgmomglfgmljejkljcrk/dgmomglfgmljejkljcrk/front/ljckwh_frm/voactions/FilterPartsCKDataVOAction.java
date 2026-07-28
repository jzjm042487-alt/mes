package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljckwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.List;

public class FilterPartsCKDataVOAction extends AbstractHelpAction {

    public FilterPartsCKDataVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        //部件计划id
        String scjhId = (String) this.getContext().getVariableData().getValue("momjobnumberplanidck");
        //仓库id
        String ckId = (String) this.getContext().getVariableData().getValue("momstoreidck");
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "MomProductionPlan", ExpressCompareType.Equal, scjhId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter.addFilterCondition(condition);
        filter.addFilterCondition(condition1);
        lookupQueryParam.setFilter(filter);
    }
}
