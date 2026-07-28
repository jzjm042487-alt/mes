package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdrw_frm.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.edp.udt.entity.IUdtData;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class InventoryTaskQueryVOAction extends AbstractQueryAction {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        return this.bqlExecuter;
    }

    public InventoryTaskQueryVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = new ArrayList<>();
        refEntityIDs.add("835543ac-6e7c-4a1f-8e6e-1b01008eb701");
        refEntityIDs.add("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        refEntityIDs.add("e64dc412-7970-4a23-9b98-f7f30e63c036");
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

    /**
     * 构造页面数据模型
     *
     * @param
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
            setValue(engineRootData, columnValue, "ID", index++);
            setValue(engineRootData, columnValue, "MomTaskCode", index++);
            //盘点仓库
            AssociationInfo ckAssociationInfo = new AssociationInfo();
            ckAssociationInfo.setValue("MomWareHouseId", columnValue.get(index));
            index++;
            ckAssociationInfo.setValue("MomWareHouseId_MomWarehouseName", columnValue.get(index));
            index++;
            engineRootData.setValue("MomWareHouseId", ckAssociationInfo);
            int flag = 0;
            if (columnValue.get(index).toString().equals("2")) {
                flag = 1;
            }
            setValue(engineRootData, columnValue, "MomInventoryState", index++);
            String complete = columnValue.get(index).toString();
            index++;
            String total = columnValue.get(index).toString();
            engineRootData.setValue("MomWareProcess", complete + "/" + total);
            if (flag == 1) {
                engineRootData.setValue("MomWareProcess", total + "/" + total);
            }
            index++;
            setValue(engineRootData, columnValue, "MomDesignatedPeopleName", index++);
            setValue(engineRootData, columnValue, "Version", index++);
            AssociationInfo kqAssociationInfo = new AssociationInfo();
            kqAssociationInfo.setValue("MomReservoirArea", columnValue.get(index));
            index++;
            kqAssociationInfo.setValue("MomReservoirArea_MomReservoirAreaName", columnValue.get(index));
            index++;
            engineRootData.setValue("MomReservoirArea", kqAssociationInfo);
            queryResultList.add(engineRootData);
        }
        return queryResultList;
    }

    //sql
    private String getBqlStatement(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " p.ID, " +
                " p.MOMTASKCODE, " +
                " p.MOMWAREHOUSEID, " +
                " c.MOMWAREHOUSENAME, " +
                " p.MOMINVENTORYSTATE, " +
                " ( SELECT count( 1 ) FROM DGMOMGLSYMPD.DGMOMGLSYMPDMX WHERE MOMINVENTORYNUMBER IS NOT NULL AND PARENTID = p.ID ) COMPLETENUM, " +
                " ( SELECT count( 1 ) FROM DGMOMGLSYMPD.DGMOMGLSYMPDMX WHERE PARENTID = p.ID ) TOTALNUM, " +
                " p.MOMDESIGNATEDPEOPLENAME, " +
                " p.VERSION, " +
                " k.ID KQID, " +
                " k.MOMRESERVOIRAREANAME " +
                " FROM " +
                " DGMOMGLSYMPD.DGMOMGLSYMPD p " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON c.ID = p.MOMWAREHOUSEID " +
                " LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX k ON k.ID = p.MOMRESERVOIRAREA " +
                " WHERE " +
                "  p.MOMDATASTATE = 0 " + bqlCondition + " ORDER BY p.MOMCREATEEDIT_CREATEDON DESC ");
        return sb.toString();
    }

    //计算count
    private String getCount(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " COUNT(1) " +
                "FROM " +
                " DGMOMPTDGMOMGLSYMPD p " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON c.ID = p.MOMWAREHOUSEID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX k ON k.ID = p.MOMRESERVOIRAREA " +
                "WHERE " +
                "  p.MOMDATASTATE = 0 " + bqlCondition + " ");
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
            //编号
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomTaskCode")) {
                bqlStatement1 = bqlStatement1 + " AND p.MOMTASKCODE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //仓库名称
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomWareHouseId_MomWarehouseName")) {
                bqlStatement1 = bqlStatement1 + " AND p.MOMWAREHOUSEID  = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
            //盘点状态
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomInventoryState")) {
                bqlStatement1 = bqlStatement1 + " AND p.MOMINVENTORYSTATE = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
        }
        return bqlStatement1;
    }

    private void setValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, columnValue.get(index).toString());
        else
            engineRootData.setValue(propertyName, "");
    }

}
