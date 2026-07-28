package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.common;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author sym 通用方法
 * @name CommonMethod
 * @title null.java
 * @Date 2024:06:19 10:39:06
 **/
public class CommonMethod {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public String getDefaultInfo() {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " MOMWAREHOUSEID " +
                " FROM DGMOMPTDGMOMGLLXRYFZXX " +
                " WHERE MOMDATASTATE = 0 " +
                " AND ID = '" + userId + "' ");
        List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(sb.toString());
        String resStr = "";
        if (dynamicResultRows.size() > 0) {
            ArrayList<Object> values = dynamicResultRows.get(0).getValues();
            for (Object value : values) {
                String s = (String)value;
                if (s == null){
                    return "";
                }
                if (!s.contains(",")) {
                    resStr = resStr + "'" + s + "',";
                } else {
                    String[] split = s.split(",");
                    for (String a : split) {
                        resStr = resStr + "'" + a + "',";
                    }
                }
            }
        }
        return "".equals(resStr) ? resStr : resStr.substring(0, resStr.length() - 1);
    }

    public String queryBBDataSql(String momWarehouseId, String momProductionPlan, String momPartList, String momReservoirArea, String momGoodsAllocation, String momBoxNo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID, " +
                "       CURRENTINVENTORY " +
                "FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
                "WHERE MOMWAREHOUSEID = '" + momWarehouseId + "' " +
                "  AND MOMRESERVOIRAREA = '" + momReservoirArea + "' " +
                "  AND MOMGOODSALLOCATION = '" + momGoodsAllocation + "' " +
                "  AND MOMPRODUCTIONPLAN = '" + momProductionPlan + "' " +
                "  AND MOMPARTLIST = '" + momPartList + "' ");
        if (momBoxNo == null) {
            sb.append(" AND MOMBOXNO IS NULL ");
        } else {
            sb.append(" AND MOMBOXNO = '" + momBoxNo + "' ");
        }
        return sb.toString();
    }
}
