package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common;

/**
 * @Author sym
 * @name ReportingWorkSql
 * @Date 2024:01:18 16:14:50
 **/
public class ReportingWorkSql {

    //获取部件id
    public String getPartIdSql(String ljId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " PARTORDERPLANID  " +
                "FROM " +
                " componentOrder.componentOrder  " +
                "WHERE " +
                " HASDELETED = 0  " +
                " AND ID = '" + ljId + "' ");
        return sb.toString();
    }

    //获取部件订单下所有的零件订单
    public String getComponentOrderSql(String bjId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID  " +
                "FROM " +
                " componentOrder.componentOrder  " +
                "WHERE " +
                " HASDELETED = 0  " +
                " AND PARTORDERPLANID = '" + bjId + "' ");
        return sb.toString();
    }

    //获取部件订单下所有的派工单（工序）
    public String getDispatcherOrderSql(String bjId) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT " +
                " ID " +
                " FROM dispatchOrder.dispatchOrder " +
                " WHERE HASDELETED = 0 " +
                " AND PARTORDERPLANID = '"+bjId+"' ");
        return sb.toString();
    }
}
