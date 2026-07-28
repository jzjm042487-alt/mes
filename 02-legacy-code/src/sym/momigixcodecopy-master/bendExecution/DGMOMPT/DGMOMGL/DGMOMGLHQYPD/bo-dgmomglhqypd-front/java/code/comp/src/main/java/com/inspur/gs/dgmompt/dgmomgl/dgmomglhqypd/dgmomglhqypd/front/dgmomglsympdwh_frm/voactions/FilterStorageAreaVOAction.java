package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

/**
 * 过滤库区
 */
public class FilterStorageAreaVOAction extends AbstractHelpAction {

    public FilterStorageAreaVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        //获取vo上变量的值  仓库id
        String momWareHouseId = (String) this.getContext().getVariableData().getValue("momWareHouseId");
        if (momWareHouseId != null && !"".equals(momWareHouseId)) {
            //组装过滤条件
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "MomWareHouseName", ExpressCompareType.Equal, momWareHouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition1 = new FilterCondition(0, "MomReservoirAreaName", ExpressCompareType.NotLike, "烘焙", 0, ExpressRelationType.Empty, ExpressValueType.Value);
            ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
            list.add(condition);
            list.add(condition1);
            filter.setFilterConditions(list);
            //设置帮助过滤条件
            lookupQueryParam.setFilter(filter);
        }
    }
}
