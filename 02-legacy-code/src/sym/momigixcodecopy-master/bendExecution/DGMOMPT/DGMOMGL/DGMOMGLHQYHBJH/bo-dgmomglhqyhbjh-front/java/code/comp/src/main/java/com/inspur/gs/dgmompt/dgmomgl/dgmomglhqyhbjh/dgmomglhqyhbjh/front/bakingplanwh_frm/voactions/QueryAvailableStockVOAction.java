package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QueryAvailableStockVOAction extends AbstractFSAction<String> {

    private String ckId;
    private String wlId;
    private String childId;

    public QueryAvailableStockVOAction(String ckId, String wlId, String childId) {

        this.ckId = ckId;
        this.wlId = wlId;
        this.childId = childId;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        List<String> refIds = Arrays.asList("90cd86d6-dcc5-4907-b058-4cd940443de7", "e64dc412-7970-4a23-9b98-f7f30e63c036");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, wlId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(condition);
        entityFilter.addFilterCondition(condition1);
        List<IEntityData> query = inventoryLcp.query(entityFilter);
        BigDecimal sum = BigDecimal.ZERO;
        if (query.size() != 0) {
            for (IEntityData data : query) {
                sum = sum.add((BigDecimal) data.getValue("MomAvailableStock"));
            }
        }
        String sql = getSql(ckId, wlId);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        Object o = getBqlExecuter().executeScalar(sql, refIds);
        String MomBakedInventory = "0";
        if (o != null) {
            MomBakedInventory = o.toString();
        }
        String res = childId + "/" + sum + "/" + MomBakedInventory;
        setResult(res);
    }

    private String getSql(String ckid, String wlId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " sum( k.MOMPHYSICALLNVENTORY ) count " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX k " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID  " +
                "WHERE " +
                " k.MOMDATASTATE = 0 " +
                " AND q.MOMRESERVOIRAREATYPE = 1");
        if (ckid != null && !"".equals(ckid)) {
            sb.append(" AND k.MOMWAREHOUSEID = '" + ckid + "' ");
        }
        if (wlId != null && !"".equals(wlId)) {
            sb.append(" AND k.MOMMATERIALID = '" + wlId + "' ");
        }
        return sb.toString();
    }

}
