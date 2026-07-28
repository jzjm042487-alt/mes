package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class FilterWareHouseVOAction extends AbstractHelpAction {

    public FilterWareHouseVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object userId = data.get("userid");
//		String userId = (String) this.getContext().getVariableData().getValue("userid");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp employeeLcp = iLcpFactory.createLcpByBEId("a3934ba5-3c3a-48b5-b389-40e36b37da76");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, (String) userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(condition);
        //烘焙计划明细
        List<IEntityData> employees = employeeLcp.query(entityFilter);
        ArrayList<String> list = new ArrayList<>();
        outer:
        if (employees.size() > 0) {
            String ckId = (String) employees.get(0).getValue("MomWareHouseId");
            if (ckId == null || "".equals(ckId)){
                break outer;
            }
            if (ckId.contains(",")) {
                String[] ckIds = ckId.split(",");
                for (String ckId1 : ckIds) {
                    list.add(ckId1);
                }
            } else {
                list.add(ckId);
            }
        }
        EntityFilter entityFilter1 = new EntityFilter();
        FilterCondition condition1;
        FilterCondition condition2;
        if (list.size() > 0 ){
            condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, list, 0, ExpressRelationType.And, ExpressValueType.Value);
            condition2 = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Like, "焊材", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        }else {
            condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, "", 0, ExpressRelationType.And, ExpressValueType.Value);
            condition2 = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Like, "焊材", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        }
        entityFilter1.addFilterCondition(condition1);
        entityFilter1.addFilterCondition(condition2);
        lookupQueryParam.setFilter(entityFilter1);
    }
}
