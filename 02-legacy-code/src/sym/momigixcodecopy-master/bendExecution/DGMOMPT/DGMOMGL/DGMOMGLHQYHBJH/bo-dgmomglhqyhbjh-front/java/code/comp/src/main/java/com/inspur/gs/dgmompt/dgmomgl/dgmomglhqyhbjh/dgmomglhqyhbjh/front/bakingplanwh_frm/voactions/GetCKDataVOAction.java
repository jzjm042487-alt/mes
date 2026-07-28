package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.ArrayList;
import java.util.List;

public class GetCKDataVOAction extends AbstractFSAction<Object> {

    public GetCKDataVOAction() {

    }

    @Override
    public void execute() {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ckLcp = iLcpFactory.createLcpByBEId("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        IStandardLcp employeeLcp = iLcpFactory.createLcpByBEId("a3934ba5-3c3a-48b5-b389-40e36b37da76");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, userId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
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
        if (list.size()>0){
            EntityFilter entityFilter1 = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, list, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition2 = new FilterCondition(0, "MomWarehouseName", ExpressCompareType.Like, "焊材", 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter1.addFilterCondition(condition1);
            entityFilter1.addFilterCondition(condition2);
            List<IEntityData> res = ckLcp.query(entityFilter1);
            setResult(res);
        }
    }
}
