package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

/**
 * 过滤物料
 */
public class FilterMaterialVOAction extends AbstractHelpAction {

    public FilterMaterialVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        //获取vo上变量的值  仓库id
        String momWareHouseId = (String) this.getContext().getVariableData().getValue("momWareHouseId");
        //获取vo上变量的值  库区id
        String momReservoirAreaId = (String) this.getContext().getVariableData().getValue("momReservoirAreaId");
        //组装过滤条件
        EntityFilter filter = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        if (momReservoirAreaId != null && !"".equals(momReservoirAreaId)) {
            FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, momWareHouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition1 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, momReservoirAreaId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            list.add(condition);
            list.add(condition1);
            filter.setFilterConditions(list);
        } else {
            FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, momWareHouseId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition);
        }
        //设置帮助过滤条件
        lookupQueryParam.setFilter(filter);
    }
}
