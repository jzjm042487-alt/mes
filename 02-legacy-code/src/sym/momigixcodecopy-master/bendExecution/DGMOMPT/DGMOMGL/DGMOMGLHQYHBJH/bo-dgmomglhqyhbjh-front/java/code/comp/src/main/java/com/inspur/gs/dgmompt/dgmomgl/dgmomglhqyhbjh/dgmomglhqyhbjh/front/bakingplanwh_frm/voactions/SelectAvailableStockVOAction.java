package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.api.manager.context.RetrieveContext;
import com.inspur.edp.bff.spi.action.retrieve.AfterRetrieveAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.commonmodel.engine.api.data.AssociationInfo;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SelectAvailableStockVOAction extends AfterRetrieveAction {

    public SelectAvailableStockVOAction(RetrieveContext context) {
        super(context);
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        ArrayList<IEntityData> result = getRetrieveContext().getRetrieveResult();
        IEntityData entityData = result.get(0);
        String ckId = (String)((AssociationInfo) entityData.getValue("MomWareHouse")).getValue("MomWareHouse");
        IEntityDataCollection mxCollection = entityData.getChilds().get("DGMOMGLHQYHBJHMX");
        for (IEntityData data : mxCollection) {
            String wlId = (String)((AssociationInfo) data.getValue("MomMaterialID")).getValue("MomMaterialID");
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition1 = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, wlId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            entityFilter.addFilterCondition(condition1);
            List<IEntityData> query = inventoryLcp.query(entityFilter);
            BigDecimal sum = BigDecimal.ZERO;
            if (query.size() != 0) {
                for (IEntityData list : query) {
                    sum = sum.add(list.getValue("MomAvailableStock") == null ? BigDecimal.ZERO : (BigDecimal) list.getValue("MomAvailableStock"));
                }
            }
            data.setValue("MomAvailableStock", sum);
        }
    }
}
