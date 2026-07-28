package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.inventorydetails.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 货位查询
 */
public class QueryDataVOAction extends AbstractQueryAction {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        return this.bqlExecuter;
    }

    public QueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = new ArrayList<>();
        refEntityIDs.add("90cd86d6-dcc5-4907-b058-4cd940443de7");//库存明细be的id
        refEntityIDs.add("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");//仓库信息be的id
        refEntityIDs.add("e64dc412-7970-4a23-9b98-f7f30e63c036");//库区信息be的id
        refEntityIDs.add("746dabd6-d7bc-4068-ae03-85124b5d74ba");//基础数据维护be的id
        //过滤条件
        String bqlCondition = getBqlCondition();
        //查询语句
        String bqlStatement = getBqlStatement(bqlCondition);
        int count = 0;
        //获取数量
        String countBql = getCount(bqlCondition);
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        Object obj = getBqlExecuter().executeScalar(countBql, refEntityIDs);
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
        EntityFilter filter = getQueryContext().getFilter();
        iBqlExecuter.getOptions().setOptionType(OptionType.ExecuteBql);
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(count);//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        List<DynamicResultRow> bqlResult = iBqlExecuter.executeSelectStatementInPagination(bqlStatement, refEntityIDs, getQueryContext().getPageInfo(), rowCount, revisedPageNumber);//执行bql分页取数语句
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);//将查询结果转成相应的结构
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryresult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
    }

    //sql
    private String getBqlStatement(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "( SELECT MOMWAREHOUSENAME FROM DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX WHERE MOMDATASTATE = 0 AND ID = m.MOMWAREHOUSEID ) MOMWAREHOUSENAME, " +
                "( SELECT MOMMATERIALNAME FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE MOMDATASTATE = 0 AND ID = m.MOMMATERIALID ) MOMMATERIALNAME, " +
                "( SELECT MOMMATERIALCODE FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE MOMDATASTATE = 0 AND ID = m.MOMMATERIALID ) MOMMATERIALCODE, " +
                "( SELECT MOMSPECIFICATIONS FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE MOMDATASTATE = 0 AND ID = m.MOMMATERIALID ) MOMSPECIFICATIONS, " +
                "( SELECT MOMMARK FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE MOMDATASTATE = 0 AND ID = m.MOMMATERIALID ) MOMMARK, " +
                "( SELECT MOMISSPECIALUSE FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE MOMDATASTATE = 0 AND ID = m.MOMMATERIALID ) MOMISSPECIALUSE, " +
                "( SELECT MOMUNIT FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE MOMDATASTATE = 0 AND ID = m.MOMMATERIALID ) MOMUNIT, " +
                "( SELECT  MOMAVAILABLESTOCK  FROM  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX WHERE MOMDATASTATE = 0 AND MOMWAREHOUSEID = m.MOMWAREHOUSEID AND MOMMATERIALID = m.MOMMATERIALID AND ROWNUM = 1) MOMAVAILABLESTOCK, " +
                "( SELECT sum( MOMPHYSICALLNVENTORY ) FROM  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX WHERE MOMDATASTATE = 0 AND MOMWAREHOUSEID = m.MOMWAREHOUSEID AND MOMMATERIALID = m.MOMMATERIALID ) MOMPHYSICALLNVENTORY, " +
                "( SELECT sum( MOMOUTBOUNDQUANTITY ) FROM  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX WHERE MOMDATASTATE = 0 AND MOMWAREHOUSEID = m.MOMWAREHOUSEID AND MOMMATERIALID = m.MOMMATERIALID ) MOMOUTBOUNDQUANTITY, " +
                "( " +
                "SELECT " +
                " sum(x.MOMPHYSICALLNVENTORY)  " +
                "FROM " +
                "  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX x " +
                " LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX k ON x.MOMRESERVOIRAREAID = k.ID  " +
                "WHERE " +
                " k.MOMRESERVOIRAREATYPE = 1 AND x.MOMDATASTATE = 0 AND k.MOMDATASTATE = 0 " +
                " AND x.MOMWAREHOUSEID = m.MOMWAREHOUSEID  " +
                " AND x.MOMMATERIALID = m.MOMMATERIALID  " +
                " ) MOMCOLLECTIBLEQUANTITY  " +
                "FROM " +
                "  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX m  " +
                " LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH w on m.MOMMATERIALID = w.ID " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c on m.MOMWAREHOUSEID = c.ID " +
                " WHERE 1=1 AND m.MOMDATASTATE = 0 AND w.MOMDATASTATE = 0 AND c.MOMDATASTATE = 0 " + bqlCondition +
                " GROUP BY " +
                " m.MOMWAREHOUSEID, m.MOMMATERIALID");
        return sb.toString();
    }

    //计算count
    private String getCount(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " COUNT(1)  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " m.MOMWAREHOUSEID, " +
                " m.MOMMATERIALID  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX m " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON m.MOMMATERIALID = w.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON m.MOMWAREHOUSEID = c.ID  " +
                "WHERE " +
                " 1 = 1  " + bqlCondition +
                "GROUP BY " +
                " ( m.MOMWAREHOUSEID, m.MOMMATERIALID )) a");
        return sb.toString();
    }

    //过滤条件
    private String getBqlCondition() {
        String bqlStatement1 = "";
        EntityFilter filter = getQueryContext().getFilter();
        //处理筛选条件,对空进行优化。
        if (filter == null || filter.getFilterConditions() == null)
            return "";
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            //仓库名称
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomWarehouse_MomWarehouseName")) {
                bqlStatement1 = bqlStatement1 + " AND c.MOMWAREHOUSENAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //物料名称
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMaterialId_MomMaterialName")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMMATERIALNAME  LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //物料编码
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMaterialId_MomMaterialCode")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMMATERIALCODE  LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //牌号
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMaterialId_MomMark")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMMARK LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //规格
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMaterialId_MomSpecifications")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMSPECIFICATIONS LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
        }
        return bqlStatement1;
    }

    public List convert(List list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            setValue(engineRootData, columnValue, "momwarehousename", index++);//仓库名称
            setValue(engineRootData, columnValue, "mommaterialname", index++);//物料名称
            setValue(engineRootData, columnValue, "mommaterialcode", index++);//物料编码
            setValue(engineRootData, columnValue, "momspecifications", index++);//规格
            setValue(engineRootData, columnValue, "mommark", index++);//牌号
            setValue(engineRootData, columnValue, "momisspecialuse", index++);//是否专用
            setValue(engineRootData, columnValue, "momunit", index++);//单位
            setDecimalValue(engineRootData, columnValue, "momavailablestock", index++);//可用库存
            setDecimalValue(engineRootData, columnValue, "momphysicallnventory", index++);//实物库存
            setDecimalValue(engineRootData, columnValue, "momoutboundquantity", index++);//待出库数量
            setDecimalValue(engineRootData, columnValue, "momcollectiblequantity", index++);//可领用库存
            queryResultList.add(engineRootData);
        }
        return queryResultList;
    }

    private void setValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index).toString());
        else
            engineRootData.setValue(propertyName, "");
    }

    private void setBooleanValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index));
        else
            engineRootData.setValue(propertyName, "");
    }

    private void setDateValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, (Date) columnValue.get(index));
        else
            engineRootData.setValue(propertyName, "");
    }

    private void setDecimalValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index));
        else
            engineRootData.setValue(propertyName, 0);
    }
}
