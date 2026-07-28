package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.overduequerysym_frm.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.util.CommonMethod;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 超期查询列表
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
        refEntityIDs.add("90cd86d6-dcc5-4907-b058-4cd940443de7");
        refEntityIDs.add("746dabd6-d7bc-4068-ae03-85124b5d74ba");
        refEntityIDs.add("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        refEntityIDs.add("68ff0dcb-991b-4ab1-9a9c-89d0ded24666");
        refEntityIDs.add("e64dc412-7970-4a23-9b98-f7f30e63c036");
        refEntityIDs.add("871e6a5f-ecb2-43e8-9972-5ec6cfd62e6a");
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
            resultMap.put("queryResult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }

    }


    //过滤条件
    private String getBqlCondition() {
        String defaultCJInfo = new CommonMethod().getDefaultFactoryId();
        String bqlStatement1 = " AND k.MOMWAREHOUSEID IN ( select ID\n" +
                "from DGMOMPTDGMOMGLLJJCKGLCKXX\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMAFFILIATEDFACTORY IN (" + defaultCJInfo + ") )";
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
            //检验编码
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomInspectionCode")) {
                bqlStatement1 = bqlStatement1 + " AND k.MOMINSPECTIONCODE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            //超期状态
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomOverdueIdentification")) {
                bqlStatement1 = bqlStatement1 + " AND k.MOMOVERDUEIDENTIFICATION LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
        }
        return bqlStatement1;
    }

    //计算count
    private String getCount(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " count(1) count " +
                "FROM " +
                " ( " +
                " SELECT " +
                "  k.ID, " +
                "  k.MOMWAREHOUSEID, " +
                "  k.MOMRESERVOIRAREAID, " +
                "  k.MOMGOODSALLOCATIONID, " +
                "  k.MOMMATERIALID, " +
                "  k.MOMINSPECTIONCODE, " +
                "  c.MOMWAREHOUSENAME, " +
                "  q.MOMRESERVOIRAREANAME, " +
                "  h.MOMGOODSALLOCATION, " +
                "  w.MOMMATERIALCODE, " +
                "  w.MOMMATERIALNAME, " +
                "  w.MOMMARK, " +
                "  w.MOMSPECIFICATIONS, " +
                "  k.MOMOVERDUEIDENTIFICATION, " +
                "  k.MOMCREATEEDIT_LASTCHANGEDON,\n" +
                "  k.MOMBY1," +
                "  to_char(k.MOMPERIODVALIDITY,'YYYY-MM-DD HH24:MI:SS') MOMPERIODVALIDITY, " +
                "  sum(nvl( k.MOMPHYSICALLNVENTORY, 0 )) over ( PARTITION BY k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID, k.MOMGOODSALLOCATIONID, " +
                " k.MOMMATERIALID,k.MOMINSPECTIONCODE ) MOMPHYSICALLNVENTORY, " +
                "  sum(nvl( k.MOMBAKINGCOUNT, 0 )) over ( PARTITION BY k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID, k.MOMGOODSALLOCATIONID, k.MOMMATERIALID,k.MOMINSPECTIONCODE ) MOMBAKINGCOUNT, " +
                "  row_number () over ( PARTITION BY k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID, k.MOMGOODSALLOCATIONID, k.MOMMATERIALID, " +
                " k.MOMINSPECTIONCODE ORDER BY k.MOMBAKINGCOUNT ) AS rn  " +
                " FROM " +
                "  DGMOMPTDGMOMGLLJJCKGLKCMX k " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON k.MOMWAREHOUSEID = c.ID " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON k.MOMGOODSALLOCATIONID = h.ID " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON k.MOMMATERIALID = w.ID " +
                "  WHERE k.MOMDATASTATE = 0 " +
                "  AND c.MOMDATASTATE = 0 " +
                "  AND q.MOMDATASTATE = 0 " +
                "  AND h.MOMDATASTATE = 0 " +
                "  AND w.MOMDATASTATE = 0 " +
                "  AND k.MOMPHYSICALLNVENTORY > 0  " +
                "  AND k.MOMPERIODVALIDITY < SYSDATE  " + bqlCondition +
//                "  OR k.MOMBY1 IS NOT NULL  " +
                " ) res  " +
                "WHERE " +
                " rn = 1  ");
        return sb.toString();
    }

    //sql
    private String getBqlStatement(String bqlCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " res.ID, " +
                " res.MOMWAREHOUSEID, " +
                " res.MOMWAREHOUSENAME, " +
                " res.MOMRESERVOIRAREAID, " +
                " res.MOMRESERVOIRAREANAME, " +
                " res.MOMGOODSALLOCATIONID, " +
                " res.MOMGOODSALLOCATION, " +
                " res.MOMMATERIALID, " +
                " res.MOMMATERIALCODE, " +
                " res.MOMMATERIALNAME, " +
                " res.MOMMARK, " +
                " res.MOMSPECIFICATIONS, " +
                " res.MOMINSPECTIONCODE, " +
                " res.MOMOVERDUEIDENTIFICATION, " +
                " res.MOMBAKINGCOUNT, " +
                " res.MOMPHYSICALLNVENTORY, " +
                " res.MOMPERIODVALIDITY," +
                " res.MOMCREATEEDIT_LASTCHANGEDON,\n" +
                " NVL(res.MOMBY1,'0')  MOMBY1 " +
                "FROM " +
                " ( " +
                " SELECT " +
                "  k.ID, " +
                "  k.MOMWAREHOUSEID, " +
                "  k.MOMRESERVOIRAREAID, " +
                "  k.MOMGOODSALLOCATIONID, " +
                "  k.MOMMATERIALID, " +
                "  k.MOMINSPECTIONCODE, " +
                "  c.MOMWAREHOUSENAME, " +
                "  q.MOMRESERVOIRAREANAME, " +
                "  h.MOMGOODSALLOCATION, " +
                "  w.MOMMATERIALCODE, " +
                "  w.MOMMATERIALNAME, " +
                "  w.MOMMARK, " +
                "  w.MOMSPECIFICATIONS, " +
                "  nvl(k.MOMOVERDUEIDENTIFICATION,'0') MOMOVERDUEIDENTIFICATION, " +
                "  k.MOMPERIODVALIDITY, " +
                "  k.MOMCREATEEDIT_LASTCHANGEDON,\n" +
                "  k.MOMBY1," +
                "  sum(nvl( k.MOMPHYSICALLNVENTORY, 0 )) over ( PARTITION BY k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID, k.MOMGOODSALLOCATIONID, " +
                " k.MOMMATERIALID,k.MOMINSPECTIONCODE ) MOMPHYSICALLNVENTORY, " +
                "  sum(nvl( k.MOMBAKINGCOUNT, 0 )) over ( PARTITION BY k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID, k.MOMGOODSALLOCATIONID, k.MOMMATERIALID,k.MOMINSPECTIONCODE) MOMBAKINGCOUNT, " +
                "  row_number () over ( PARTITION BY k.MOMWAREHOUSEID, k.MOMRESERVOIRAREAID, k.MOMGOODSALLOCATIONID, k.MOMMATERIALID, " +
                " k.MOMINSPECTIONCODE ORDER BY k.MOMBAKINGCOUNT ) AS rn  " +
                " FROM " +
                "  DGMOMGLLJJCKGLKCMX.DGMOMGLLJJCKGLKCMX k " +
                "  LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON k.MOMWAREHOUSEID = c.ID " +
                "  LEFT JOIN DGMOMGLLJJCKGLKQXX.DGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID " +
                "  LEFT JOIN DGMOMGLLJJCKGLHWXX.DGMOMGLLJJCKGLHWXX h ON k.MOMGOODSALLOCATIONID = h.ID " +
                "  LEFT JOIN DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH w ON k.MOMMATERIALID = w.ID " +
                "  WHERE k.MOMDATASTATE = 0 " +
                "  AND c.MOMDATASTATE = 0 " +
                "  AND q.MOMDATASTATE = 0 " +
                "  AND h.MOMDATASTATE = 0 " +
                "  AND w.MOMDATASTATE = 0 " +
                "  AND k.MOMPHYSICALLNVENTORY > 0  " +
                "  AND k.MOMPERIODVALIDITY < SYSDATE " + bqlCondition +
//                "  OR k.MOMBY1 IS NOT NULL " +
                " ) res  " +
                "WHERE " +
                " rn = 1  ");
        return sb.toString();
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
            setValue(engineRootData, columnValue, "ID", index++);
            //仓库关联字段赋值
            AssociationInfo houseNameAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                houseNameAssociationInfo.setValue("MomWarehouseId", "");
            } else {
                houseNameAssociationInfo.setValue("MomWarehouseId", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                houseNameAssociationInfo.setValue("MomWarehouse_MomWarehouseName", "");
            } else {
                houseNameAssociationInfo.setValue("MomWarehouse_MomWarehouseName", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomWarehouseId", houseNameAssociationInfo);
            //库区
            AssociationInfo kqAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                kqAssociationInfo.setValue("MomReservoirAreaId", "");
            } else {
                kqAssociationInfo.setValue("MomReservoirAreaId", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                kqAssociationInfo.setValue("MomReservoirArea_MomReservoirAreaName", "");
            } else {
                kqAssociationInfo.setValue("MomReservoirArea_MomReservoirAreaName", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomReservoirAreaId", kqAssociationInfo);
            //货位
            AssociationInfo hwAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                hwAssociationInfo.setValue("MomGoodsAllocationId", "");
            } else {
                hwAssociationInfo.setValue("MomGoodsAllocationId", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                hwAssociationInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", "");
            } else {
                hwAssociationInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomGoodsAllocationId", hwAssociationInfo);
            //基础数据关联字段赋值
            AssociationInfo baseDataAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                baseDataAssociationInfo.setValue("MomMaterialId", "");
            } else {
                baseDataAssociationInfo.setValue("MomMaterialId", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialCode", "");
            } else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialCode", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialName", "");
            } else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMaterialName", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMark", "");
            } else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomMark", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                baseDataAssociationInfo.setValue("MomMaterialId_MomSpecifications", "");
            } else {
                baseDataAssociationInfo.setValue("MomMaterialId_MomSpecifications", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomMaterialId", baseDataAssociationInfo);
            setValue(engineRootData, columnValue, "MomInspectionCode", index++);
            setValue(engineRootData, columnValue, "MomOverdueIdentification", index++);
            setDecimalValue(engineRootData, columnValue, "MomBakingCount", index++);
            setDecimalValue(engineRootData, columnValue, "MomPhysicallnventory", index++);
            setDateValue(engineRootData, columnValue, "MomPeriodValidity", index++);
            setDateValue(engineRootData, columnValue, "MomUpdateTime", index++);
            setValue(engineRootData, columnValue, "MomBy1", index);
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
