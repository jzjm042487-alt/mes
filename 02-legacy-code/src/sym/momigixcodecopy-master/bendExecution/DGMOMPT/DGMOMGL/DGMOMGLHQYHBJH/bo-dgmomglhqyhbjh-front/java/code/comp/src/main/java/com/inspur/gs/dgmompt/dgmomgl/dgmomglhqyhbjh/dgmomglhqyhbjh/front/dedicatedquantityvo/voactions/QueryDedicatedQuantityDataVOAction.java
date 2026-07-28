package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.dedicatedquantityvo.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class QueryDedicatedQuantityDataVOAction extends AbstractQueryAction {

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public QueryDedicatedQuantityDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = new ArrayList<>();
        refEntityIDs.add("746dabd6-d7bc-4068-ae03-85124b5d74ba");
        refEntityIDs.add("90cd86d6-dcc5-4907-b058-4cd940443de7");
        EntityFilter filter = getQueryContext().getFilter();
        String filterConditions = getQueryCondition();
        String bqlStatement = getQueryBql(filterConditions);
        String countBql = getCountBql(filterConditions);
        Object obj = getBqlExecuter().executeScalar(countBql, refEntityIDs);
        int count = 0;
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(count);//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        List<DynamicResultRow> bqlResult = iBqlExecuter.executeSelectStatementInPagination(bqlStatement, refEntityIDs, getQueryContext().getPageInfo(), rowCount, revisedPageNumber);
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryResult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
    }

    public List convert(List list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            setValue(engineRootData, columnValue, "ID", index++);
            setValue(engineRootData, columnValue, "MomJobNumber", index++);
            setValue(engineRootData, columnValue, "MomPartDrawingNumber", index++);
            setValue(engineRootData, columnValue, "MomMaterialName", index++);
            setValue(engineRootData, columnValue, "MomBrand", index++);
            setValue(engineRootData, columnValue, "MomSpecifications", index++);
            setDecimalValue(engineRootData, columnValue, "MomNumber", index++);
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

    private void setDecimalValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index));
        else
            engineRootData.setValue(propertyName, 0);
    }

    private String getCountBql(String filterConditions) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " COUNT(1) COUNT " +
                "FROM " +
                " ( " +
                "SELECT " +
                " k.ID, " +
                " k.MOMJOBNUMBER, " +
                " k.MOMPARTNO, " +
                " j.MOMMATERIALNAME, " +
                " j.MOMMARK, " +
                " j.MOMSPECIFICATIONS, " +
                " sum( k.MOMPHYSICALLNVENTORY ) OVER ( PARTITION BY k.MOMJOBNUMBER, k.MOMPARTNO ) MOMPHYSICALLNVENTORY, " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY k.MOMJOBNUMBER, k.MOMPARTNO ORDER BY k.MOMPHYSICALLNVENTORY ) rn  " +
                "FROM " +
                " DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX k " +
                " LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH j ON k.MOMMATERIALID = j.ID  " +
                "WHERE " +
                " k.MOMDATASTATE = 0  " +
                " AND k.MOMISSPECIALUSE = 1 ");
        if (filterConditions != null && !"".equals(filterConditions)) {
            sb.append(" " + filterConditions + " ");
        }
        sb.append(" ) res  " +
                "WHERE " +
                " res.rn = 1 ");
        return sb.toString();
    }

    private String getQueryCondition() {
        String bqlStatement1 = "";
        EntityFilter filter = getQueryContext().getFilter();
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            if (filter.getFilterConditions().get(i).getFilterField().equals("WlId")) {
                bqlStatement1 = bqlStatement1 + " AND k.MOMMATERIALID = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("CkId")) {
                bqlStatement1 = bqlStatement1 + " AND k.MOMWAREHOUSEID = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("Gh") && filter.getFilterConditions().get(i).getValue() != null
                    && !"".equals(filter.getFilterConditions().get(i).getValue()) && !"null".equals(filter.getFilterConditions().get(i).getValue())) {
                bqlStatement1 = bqlStatement1 + " AND k.MOMJOBNUMBER = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("Bjth") && filter.getFilterConditions().get(i).getValue() != null
                    && !"".equals(filter.getFilterConditions().get(i).getValue()) && !"null".equals(filter.getFilterConditions().get(i).getValue())) {
                bqlStatement1 = bqlStatement1 + " AND k.MOMPARTNO = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
        }
        return bqlStatement1;
    }

    private String getQueryBql(String filterConditions) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " res.ID, " +
                " res.MOMJOBNUMBER, " +
                " res.MOMPARTNO, " +
                " res.MOMMATERIALNAME, " +
                " res.MOMMARK, " +
                " res.MOMSPECIFICATIONS, " +
                " res.MOMPHYSICALLNVENTORY  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " k.ID, " +
                " k.MOMJOBNUMBER, " +
                " k.MOMPARTNO, " +
                " j.MOMMATERIALNAME, " +
                " j.MOMMARK, " +
                " j.MOMSPECIFICATIONS, " +
                " sum( k.MOMPHYSICALLNVENTORY ) OVER ( PARTITION BY k.MOMJOBNUMBER, k.MOMPARTNO ) MOMPHYSICALLNVENTORY, " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY k.MOMJOBNUMBER, k.MOMPARTNO ORDER BY k.MOMPHYSICALLNVENTORY ) rn  " +
                "FROM " +
                " DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX k " +
                " LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH j ON k.MOMMATERIALID = j.ID  " +
                "WHERE " +
                " k.MOMDATASTATE = 0  " +
                " AND k.MOMISSPECIALUSE = 1 ");
        if (filterConditions != null && !"".equals(filterConditions)) {
            sb.append(" " + filterConditions + " ");
        }
        sb.append(" ) res  " +
                "WHERE " +
                " res.rn = 1 ");
        return sb.toString();
    }
}
