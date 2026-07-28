package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.util.LoginPersonInfo;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class FilterGoodsAllocationVOAction extends AbstractHelpAction {

    public FilterGoodsAllocationVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        String factoryIdSql = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gcLcp = iLcpFactory.createLcpByBEId("1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, factoryIdSql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(filterCondition);
        List<IEntityData> gcList = gcLcp.query(entityFilter);
        if (gcList == null || gcList.size() == 0) {
            return;
        }
        List<String> names = gcList.stream()
                .map(e -> e.getValue("MomFactoryName").toString())
                .collect(Collectors.toList());
        boolean match = names.stream()
                .anyMatch(s -> s.contains("103"));
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        String momStoreId = (String) data.get("momstoreid");
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Equal, momStoreId, 0, ExpressRelationType.And, ExpressValueType.Value);
        if (match && names.size() == 1) {
            FilterCondition condition1 = new FilterCondition(0, "MomGoodsAllocation", ExpressCompareType.NotLikeStartWith, "T", 0, ExpressRelationType.And, ExpressValueType.Value);
            list.add(condition1);
        }
        list.add(condition);
        filter.addFilterConditions(list);
        if (filter.getFilterConditions().size() > 0) {
            filter.getFilterConditions().get(filter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
        }
        lookupQueryParam.setFilter(filter);
    }
}
