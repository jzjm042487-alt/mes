package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qtrkvo.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.common.CommonMethod;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class QueryDataVOAction extends AbstractQueryAction {

    public QueryDataVOAction(QueryContext context) {
        super(context);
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
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = getRefEntityIDs();
        EntityFilter filter = getQueryContext().getFilter();
        String filterConditions = getFilterConditionsSql(filter);
        int count = 0;
        String getCountBql = getDataBqlCount(filterConditions);
        String bql = getDataBql(filterConditions);
        Object obj = getBqlExecuter().executeScalar(getCountBql, refEntityIDs);
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(count);//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        List<DynamicResultRow> bqlResult = iBqlExecuter.executeSelectStatementInPagination(bql, refEntityIDs, getQueryContext().getPageInfo(), rowCount, revisedPageNumber);
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);//将查询结果转成相应的结构
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryResult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
    }

    private List getRefEntityIDs() {
        List refEntityIDs = new ArrayList<>();
        //库存明细 DGMOMGLLJJCKGLKCMX
        refEntityIDs.add("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //申领出入库  DGMOMGLLJJCKGLSLCRK.LJSLCRKMX
        refEntityIDs.add("e9f11515-8d28-41c0-b152-5ae1d87826cf");
        //仓库  DGMOMGLLJJCKGLCKXX
        refEntityIDs.add("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        //库区  DGMOMGLLJJCKGLKQXX
        refEntityIDs.add("e64dc412-7970-4a23-9b98-f7f30e63c036");
        //货位  DGMOMGLLJJCKGLHWXX
        refEntityIDs.add("871e6a5f-ecb2-43e8-9972-5ec6cfd62e6a");
        //班组管理   DGMOMGLHQYBZGL
        refEntityIDs.add("d288c313-04e3-4c14-ad49-13784c1d011e");
        //基础数据  DGMOMGLLJJCKGLJCSJWH
        refEntityIDs.add("746dabd6-d7bc-4068-ae03-85124b5d74ba");
        //人员be的id   GSPUSER
        refEntityIDs.add("c31ae4d9-8ee1-43ec-a526-09720fb3f4c9");
        return refEntityIDs;
    }

    private String getFilterConditionsSql(EntityFilter filter) {
        String bqlStatement1 = "";
        String defaultInfo = new CommonMethod().getDefaultInfo();
        if (defaultInfo.length() > 0) {
            bqlStatement1 = bqlStatement1 + " AND s.MOMWAREHOUSE IN (" + defaultInfo + ")";
        } else {
            bqlStatement1 = bqlStatement1 + " AND s.MOMWAREHOUSE = '" + defaultInfo + "'";
        }
        String str = "";
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentCode")) {
                bqlStatement1 = bqlStatement1 + " AND s.MOMNUMBER LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomWarehouse")) {
                bqlStatement1 = bqlStatement1 + " AND c.MOMWAREHOUSENAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentType")) {
                str = str + "OR s.MOMDOCUMENTTYPE = '" + filter.getFilterConditions().get(i).getValue() + "' ";
//                bqlStatement1 = bqlStatement1 + " AND s.MOMDOCUMENTTYPE = '" + filter.getFilterConditions().get(i).getValue() + "'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentTime") && filter.getFilterConditions().get(i).getCompare().name().equals("GreaterOrEqual")) {
                bqlStatement1 = bqlStatement1 + " AND s.MOMDOCUMENTTIME >= TO_DATE ( '" + filter.getFilterConditions().get(i).getValue() + "', 'YYYY-MM-DD HH24:MI:SS')";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentTime") && filter.getFilterConditions().get(i).getCompare().name().equals("LessOrEqual")) {
                bqlStatement1 = bqlStatement1 + " AND s.MOMDOCUMENTTIME <= TO_DATE ( '" + filter.getFilterConditions().get(i).getValue() + "', 'YYYY-MM-DD HH24:MI:SS')";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMaterialName")) {
                bqlStatement1 = bqlStatement1 + " AND j.MOMMATERIALNAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMaterialCode")) {
                bqlStatement1 = bqlStatement1 + " AND j.MOMMATERIALCODE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomMark")) {
                bqlStatement1 = bqlStatement1 + " AND j.MOMMARK LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomSpecifications")) {
                bqlStatement1 = bqlStatement1 + " AND j.MOMSPECIFICATIONS LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomInspectionCode")) {
                bqlStatement1 = bqlStatement1 + " AND m.MOMINSPECTIONCODE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDocumentStatus")) {
                if (filter.getFilterConditions().get(i).getValue().equals("2")) {
                    bqlStatement1 = bqlStatement1 + " AND m.MomRedRush = '2'";
                } else {
                    bqlStatement1 = bqlStatement1 + " AND s.MOMDOCUMENTSTATUS = '" + filter.getFilterConditions().get(i).getValue() + "'";
                }
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomHandledBy")) {
                bqlStatement1 = bqlStatement1 + " AND s.MOMHANDLEDBY LIKE  '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomTeamName")) {
                bqlStatement1 = bqlStatement1 + " AND b.MOMTEAMNAME LIKE  '%" + filter.getFilterConditions().get(i).getValue() + "%'";
            }
        }
        bqlStatement1 = bqlStatement1 + " AND (" + ("".equals(str) ? str : str.substring(2, str.length() - 1) + ")");
        return bqlStatement1;
    }

    private String getDataBqlCount(String filterConditions) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "    COUNT(1) COUNT   " +
                " FROM DGMOMGLLJJCKGLSLCRK.DGMOMGLLJJCKGLSLCRK s " +
                "    LEFT JOIN DGMOMGLLJJCKGLSLCRK.LJSLCRKMX m ON s.ID = m.PARENTID " +
                "    LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON s.MOMWAREHOUSE = c.ID " +
                "    LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX k ON m.MOMRESERVOIRAREA = k.ID " +
                "    LEFT JOIN DGMOMGLLJJCKGLHWXX.DGMOMGLLJJCKGLHWXX h ON h.ID = m.MOMGOODSALLOCATION " +
                "    LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH j ON m.MOMMATERIALID = j.ID " +
                "    LEFT JOIN DGMOMGLHQYBZGL.DGMOMGLHQYBZGL b ON b.ID = s.MOMASSIGNMENTGROUP " +
                "    LEFT JOIN GSPUSER.GSPUSER g ON g.ID = s.MOMHANDLEDBY  " +
                "   WHERE s.MOMDATASTATE = 0 " +
                "   AND m.MOMDATASTATE = '0' " + filterConditions + "");
        return sb.toString();
    }

    private String getDataBql(String filterConditions) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "    s.ID, " +
                "    m.ID MXID," +
                "    s.MOMNUMBER, " +
                "    s.MOMDOCUMENTTIME, " +
                "    c.MOMWAREHOUSENAME, " +
                "    (CASE WHEN m.MOMREDRUSH = '2'  THEN m.MOMREDRUSH ELSE s.MOMDOCUMENTSTATUS END) MOMDOCUMENTSTATUS, " +
                "    s.MOMDOCUMENTTYPE, " +
                "    s.MOMASSIGNMENTGROUP, " +
                "    s.MOMHANDLEDBY, " +
                "    j.MOMMATERIALCODE, " +
                "    j.MOMMATERIALNAME, " +
                "    j.MOMSPECIFICATIONS, " +
                "    j.MOMMARK, " +
                "    j.MOMUNIT, " +
                "    m.MOMINSPECTIONCODE, " +
                "    m.MOMPERIODVALIDITY, " +
                "    m.MOMQUANTITY, " +
                "    m.MOMBAKINGCOUNT, " +
                "    h.MOMGOODSALLOCATION, " +
                "    k.MOMRESERVOIRAREANAME," +
                "    m.MOMISSPECIALUSE," +
                "    s.MOMNOTES," +
                "    m.MOMBY9," +
                "    s.MOMAPPLICANT " +
                " FROM DGMOMGLLJJCKGLSLCRK.DGMOMGLLJJCKGLSLCRK s " +
                "    LEFT JOIN DGMOMGLLJJCKGLSLCRK.LJSLCRKMX m ON s.ID = m.PARENTID " +
                "    LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON s.MOMWAREHOUSE = c.ID " +
                "    LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX k ON m.MOMRESERVOIRAREA = k.ID " +
                "    LEFT JOIN DGMOMGLLJJCKGLHWXX.DGMOMGLLJJCKGLHWXX h ON h.ID = m.MOMGOODSALLOCATION " +
                "    LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH j ON m.MOMMATERIALID = j.ID " +
//                "    LEFT JOIN DGMOMGLHQYBZGL.DGMOMGLHQYBZGL b ON b.ID = s.MOMASSIGNMENTGROUP " +
//                "    LEFT JOIN GSPUSER.GSPUSER g ON g.ID = s.MOMAPPLICANT  " +
                "   WHERE s.MOMDATASTATE = 0 " +
                "   AND m.MOMDATASTATE = '0'  " + filterConditions +
                "  ORDER BY s.MOMDOCUMENTTIME DESC ");
        return sb.toString();
    }

    /**
     * 构造页面数据模型
     *
     * @param list
     * @return
     */
    public List convert(List<DynamicResultRow> list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            setValue(engineRootData, columnValue, "ID", index++);//订单行ID
            setValue(engineRootData, columnValue, "ChildID", index++);
            setValue(engineRootData, columnValue, "MomDocumentCode", index++);
            setDateValue(engineRootData, columnValue, "MomDocumentTime", index++);
            setValue(engineRootData, columnValue, "MomWarehouse", index++);
            setValue(engineRootData, columnValue, "MomDocumentStatus", index++);
            setValue(engineRootData, columnValue, "MomDocumentType", index++);
            setValue(engineRootData, columnValue, "MomTeamName", index++);
            setValue(engineRootData, columnValue, "MomHandledBy", index++);
            setValue(engineRootData, columnValue, "MomMaterialCode", index++);
            setValue(engineRootData, columnValue, "MomMaterialName", index++);
            setValue(engineRootData, columnValue, "MomSpecifications", index++);
            setValue(engineRootData, columnValue, "MomMark", index++);
            setValue(engineRootData, columnValue, "MomUnit", index++);
            setValue(engineRootData, columnValue, "MomInspectionCode", index++);
            setDateValue(engineRootData, columnValue, "MomPeriodValidity", index++);
            setDecimalValue(engineRootData, columnValue, "MomNumber", index++);
            setDecimalValue(engineRootData, columnValue, "MomBakingCount", index++);
            setValue(engineRootData, columnValue, "MomGoodsAllocation", index++);
            setValue(engineRootData, columnValue, "MomReservoirAreaName", index++);
            setValue(engineRootData, columnValue, "MomIsSpecialUse", index++);
            setValue(engineRootData, columnValue, "MomNotes", index++);
            setValue(engineRootData, columnValue, "kcMxId", index++);
            setValue(engineRootData, columnValue, "MomApplicant", index++);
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
