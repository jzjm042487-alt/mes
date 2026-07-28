package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.tqckwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class FilterCKDataVOAction extends AbstractHelpAction {

    public FilterCKDataVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        //获取视图模型上变量的值
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object ckId = data.get("ckId");
//		String ckId = (String)this.getContext().getVariableData().getValue("ckId");
        if (ckId != null) {
            //组装过滤条件
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
            ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
            list.add(condition);
            filter.setFilterConditions(list);
            //设置帮助过滤条件
            lookupQueryParam.setFilter(filter);
        } else {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "仓库ID为空!" + ckId, null,
                    ExceptionLevel.Warning, true);
        }
    }
}
