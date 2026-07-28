package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class FilterWarehouseVOAction extends AbstractHelpAction {

    public FilterWarehouseVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        LinkedHashMap data = (LinkedHashMap) lookupQueryParam.getCustomData();
        if (data == null) return;
        Object userId = data.get("userid");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp employeeLcp = iLcpFactory.createLcpByBEId("a3934ba5-3c3a-48b5-b389-40e36b37da76");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, userId.toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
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
            if (ckId.contains(",")){
                String[] ckIds = ckId.split(",");
                for (String ckId1 : ckIds) {
                    list.add(ckId1);
                }
            }else {
                list.add(ckId);
            }
        }
        EntityFilter entityFilter1 = new EntityFilter();
        /*
        List<String> list = new ArrayList<>();
        if (employees.size() > 0) {
            for (IEntityData employee : employees) {
                String ckId = (String) employee.getValue("MomWareHouseId");
                list.add(ckId);
            }
        }*/
        FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, list, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter1.addFilterCondition(condition1);
        lookupQueryParam.setFilter(entityFilter1);
    }
}
