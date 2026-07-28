package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.inventoryalert.voactions;

import com.alibaba.druid.sql.ast.statement.SQLForeignKeyImpl;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class FilterateDataVOAction extends AbstractQueryAction {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        return this.bqlExecuter;
    }

    public FilterateDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = new ArrayList<>();
        //库存明细beId
        refEntityIDs.add("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //基础数据维护
        refEntityIDs.add("746dabd6-d7bc-4068-ae03-85124b5d74ba");
        //仓库管理
        refEntityIDs.add("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        refEntityIDs.add("68ff0dcb-991b-4ab1-9a9c-89d0ded24666");
        //获取数量
        //过滤条件
        String bqlCondition = getBqlCondition();
        String countBql = getCount(bqlCondition);
        //查询语句
        String bqlStatement = getBqlStatement(bqlCondition);
        EntityFilter filter = getQueryContext().getFilter();
        iBqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        Object obj = getBqlExecuter().executeScalar(countBql, refEntityIDs);
        int count = 0;
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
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
                " res.MOMWAREHOUSENAME,res.MOMMATERIALNAME,res.MOMMATERIALCODE,res.MOMSPECIFICATIONS,res.MOMMARK,res.MOMUNIT,res.MOMINVENTORYLOWERLIMIT, " +
                " res.MOMINVENTORYUPPERLIMIT,res.MOMPHYSICALLNVENTORY " +
                " FROM " +
                " (" +
                " SELECT " +
                " ( SELECT MOMWAREHOUSENAME FROM DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX WHERE ID = m.MOMWAREHOUSEID ) MOMWAREHOUSENAME, " +
                " ( SELECT MOMMATERIALNAME FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE ID = m.MOMMATERIALID ) MOMMATERIALNAME, " +
                " ( SELECT MOMMATERIALCODE FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE ID = m.MOMMATERIALID ) MOMMATERIALCODE, " +
                " ( SELECT MOMSPECIFICATIONS FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE ID = m.MOMMATERIALID ) MOMSPECIFICATIONS, " +
                " ( SELECT MOMMARK FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE ID = m.MOMMATERIALID ) MOMMARK, " +
                " ( SELECT MOMUNIT FROM DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH WHERE ID = m.MOMMATERIALID ) MOMUNIT, " +
                " ( SELECT MOMINVENTORYLOWERLIMIT FROM DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ WHERE MOMMATERIALID = m.MOMMATERIALID AND MOMWAREHOUSEID = m.MOMWAREHOUSEID ) MOMINVENTORYLOWERLIMIT, " +
                " ( SELECT MOMINVENTORYUPPERLIMIT FROM DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ WHERE MOMMATERIALID = m.MOMMATERIALID AND MOMWAREHOUSEID = m.MOMWAREHOUSEID ) MOMINVENTORYUPPERLIMIT, " +
                " ( SELECT sum( MOMPHYSICALLNVENTORY ) FROM  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX WHERE MOMWAREHOUSEID = m.MOMWAREHOUSEID AND MOMMATERIALID = m.MOMMATERIALID ) MOMPHYSICALLNVENTORY " +
                "FROM " +
                "  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX m " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON m.MOMWAREHOUSEID = c.ID  " +
                " LEFT JOIN DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ p ON p.MOMMATERIALID = m.MOMMATERIALID "+
                " LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH w ON m.MOMMATERIALID = w.ID " +
                "WHERE " +
                " m.MOMDATASTATE = 0 " +
                " AND m.MOMPHYSICALLNVENTORY < p.MOMINVENTORYLOWERLIMIT " + bqlCondition +
                " GROUP BY " +
                " m.MOMWAREHOUSEID, m.MOMMATERIALID )res WHERE  res.MOMPHYSICALLNVENTORY < res.MOMINVENTORYLOWERLIMIT");
        return sb.toString();
    }

    //计算count
    private String getCount(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " count( 1 )  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " m.MOMWAREHOUSEID, " +
                " m.MOMMATERIALID  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX m " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON m.MOMWAREHOUSEID = c.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYKCYJPZ p ON p.MOMMATERIALID = m.MOMMATERIALID "+
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON m.MOMMATERIALID = w.ID " +
                "WHERE " +
                " m.MOMDATASTATE = 0 AND m.MOMPHYSICALLNVENTORY < w.MOMINVENTORYLOWERLIMIT  " + bqlCondition +
                "GROUP BY " +
                " m.MOMWAREHOUSEID, " +
                " m.MOMMATERIALID  " +
                " ) a");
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
            if (filter.getFilterConditions().get(i).getFilterField().equals("MOMWAREHOUSENAME")) {
                bqlStatement1 = bqlStatement1 + " AND c.MOMWAREHOUSENAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //物料名称
            if (filter.getFilterConditions().get(i).getFilterField().equals("MOMMATERIALNAME")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMMATERIALNAME  LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //物料编码
            if (filter.getFilterConditions().get(i).getFilterField().equals("MOMMATERIALCODE")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMMATERIALCODE  LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //牌号
            if (filter.getFilterConditions().get(i).getFilterField().equals("MOMMARK")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMMARK LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //规格
            if (filter.getFilterConditions().get(i).getFilterField().equals("MOMSPECIFICATIONS")) {
                bqlStatement1 = bqlStatement1 + " AND w.MOMSPECIFICATIONS LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
        }
        return bqlStatement1;
    }

    /**
     * 构造页面数据模型
     *
     * @param list
     * @return
     */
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
            setValue(engineRootData, columnValue, "momunit", index++);//单位
            setDecimalValue(engineRootData, columnValue, "lowerlimitinventory", index++);//库存下限
            setDecimalValue(engineRootData, columnValue, "upperlimitinventory", index++);//库存上限
            setDecimalValue(engineRootData, columnValue, "momphysicallnventory", index++);//实物库存
            queryResultList.add(engineRootData);
        }
        /*for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            //仓库关联字段赋值
            AssociationInfo houseNameAssociationInfo = new AssociationInfo();
            if(columnValue.get(index)==null){
                houseNameAssociationInfo.setValue("MomWarehouseId", "");
            }else{
                houseNameAssociationInfo.setValue("MomWarehouseId", columnValue.get(index).toString());
            }
            index++;
            if(columnValue.get(index)==null){
                houseNameAssociationInfo.setValue("MomWarehouse_MomWarehouseName", "");
            }else {
                houseNameAssociationInfo.setValue("MomWarehouse_MomWarehouseName", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomWarehouseId", houseNameAssociationInfo);
            //基础数据关联字段赋值
            AssociationInfo baseDataAssociationInfo = new AssociationInfo();
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId", "");
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId", columnValue.get(index).toString());
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialName", "");//物料名称
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialName", columnValue.get(index).toString());//物料名称
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialCode", "");//物料编码
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialCode", columnValue.get(index).toString());//物料编码
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomSpecifications", "");
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomSpecifications", columnValue.get(index).toString());//物料规格
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomMark", "");//物料牌号
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMark", columnValue.get(index).toString());//物料牌号
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomUnit", "");//物料牌号
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomUnit", columnValue.get(index).toString());//物料牌号
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomInventoryLowerLimit", "");//物料牌号
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomInventoryLowerLimit", columnValue.get(index).toString());//物料牌号
            }
            index++;
            if(columnValue.get(index)==null){
                baseDataAssociationInfo.setValue("MomMaterialId_MomInventoryUpperLimit", "");//物料牌号
            }else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomInventoryUpperLimit", columnValue.get(index).toString());//物料牌号
            }
            index++;
            engineRootData.setValue("MomMaterialId", baseDataAssociationInfo);
            setValue(engineRootData, columnValue, "ID", index++);//订单行ID
            setValue(engineRootData, columnValue, "MomPhysicallnventory", index++);
            setValue(engineRootData, columnValue, "MomExpectedReplenishment", index++);
            queryResultList.add(engineRootData);
        }*/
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

