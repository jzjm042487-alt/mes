package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.util;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;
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

    /**
     * 获取默认仓库信息
     * @return
     */
    public String getDefaultCJInfo() {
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


    public String getDefaultFactoryId(){
        DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
        DataPermissionQueryFilter x=null;
        String dataAuthResultFilter = "";
        x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
//        if(IpConfig.getIp().equals("10.81.132.33")|| IpConfig.getIp().equals("10.81.132.30")) {
//            x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
//        }
//        else {
//            x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "通过当前登录用户所属工厂过滤");
//        }
        dataAuthResultFilter = x.getDataAuthResultFilter();
        return dataAuthResultFilter;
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
        if (momBoxNo == null || "".equals(momBoxNo)) {
            sb.append(" AND MOMBOXNO IS NULL ");
        } else {
            sb.append(" AND MOMBOXNO = '" + momBoxNo + "' ");
        }
        return sb.toString();
    }
}
