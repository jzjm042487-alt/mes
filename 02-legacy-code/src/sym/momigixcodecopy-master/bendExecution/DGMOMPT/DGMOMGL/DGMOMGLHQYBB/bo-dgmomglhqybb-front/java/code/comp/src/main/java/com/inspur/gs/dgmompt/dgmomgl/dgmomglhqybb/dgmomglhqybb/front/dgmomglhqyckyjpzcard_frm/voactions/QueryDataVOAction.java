package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.dgmomglhqyckyjpzcard_frm.voactions;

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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.dgmomglhqyckyjpzcard_frm.EntityIdEnum;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.*;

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
        EntityFilter filter = getQueryContext().getFilter();
        List<String> refIds = Arrays.asList(EntityIdEnum.KCYJPZMETAID.getMetaId(), EntityIdEnum.CKXXMETAID.getMetaId(), EntityIdEnum.WLXXMETAID.getMetaId());
        String bqlStatement = getBqlStatement(filter);
        String bqlCount = getCount(filter);
        int count = 0;
        Object obj = getBqlExecuter().executeScalar(bqlCount, refIds);
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(count);//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        List<DynamicResultRow> bqlResult = getBqlExecuter().executeSelectStatementInPagination(bqlStatement, refIds, getQueryContext().getPageInfo(), rowCount, revisedPageNumber);//执行bql分页取数语句
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);//将查询结果转成相应的结构
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryResult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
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
            //EngineRootData engineRootData = (EngineRootData) this.getContext().createData();//类型从api的entity包获取View。
            //仓库关联字段赋值
            AssociationInfo houseNameAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                houseNameAssociationInfo.setValue("MomWareHouseId", "");
            } else {
                houseNameAssociationInfo.setValue("MomWarehouseId", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                houseNameAssociationInfo.setValue("MomWareHouseId_MomWarehouseName", "");
            } else {
                houseNameAssociationInfo.setValue("MomWareHouseId_MomWarehouseName", columnValue.get(index).toString());
            }
            index++;
            engineRootData.setValue("MomWareHouseId", houseNameAssociationInfo);
            index++;
            //仓库关联字段赋值
            AssociationInfo materialAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                materialAssociationInfo.setValue("MomMaterialId", "");
            } else {
                materialAssociationInfo.setValue("MomMaterialId", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                materialAssociationInfo.setValue("MomMaterialId_MomMaterialCode", "");
            } else {
                materialAssociationInfo.setValue("MomMaterialId_MomMaterialCode", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                materialAssociationInfo.setValue("MomMaterialId_MomMaterialName", "");
            } else {
                materialAssociationInfo.setValue("MomMaterialId_MomMaterialName", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                materialAssociationInfo.setValue("MomMaterialId_MomMark", "");
            } else {
                materialAssociationInfo.setValue("MomMaterialId_MomMark", columnValue.get(index).toString());
            }
            index++;
            if (columnValue.get(index) == null) {
                materialAssociationInfo.setValue("MomMaterialId_MomSpecifications", "");
            } else {
                materialAssociationInfo.setValue("MomMaterialId_MomSpecifications", columnValue.get(index).toString());
            }
            engineRootData.setValue("MomMaterialId", materialAssociationInfo);
            setValue(engineRootData, columnValue, "MomInventoryUpperLimit", index++);
            setValue(engineRootData, columnValue, "MomInventoryLowerLimit", index++);
            setValue(engineRootData, columnValue, "MomConfigurationState", index);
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


    private String getBqlStatement(EntityFilter filter) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " a.CID, " +
                " a.MOMWAREHOUSENAME, " +
                " a.WID, " +
                " a.MOMMATERIALNAME, " +
                " a.MOMMATERIALCODE, " +
                " a.MOMMARK, " +
                " a.MOMSPECIFICATIONS, " +
                " a.MOMINVENTORYUPPERLIMIT, " +
                " a.MOMINVENTORYLOWERLIMIT, " +
                " a.MOMCONFIGURATIONSTATE " +
//                " a.MOMDATASTATE  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " c.ID CID, " +
                " c.MOMWAREHOUSENAME, " +
                " w.ID WID, " +
                " w.MOMMATERIALNAME, " +
                " w.MOMMATERIALCODE, " +
                " w.MOMMARK, " +
                " w.MOMSPECIFICATIONS, " +
                " k.MOMINVENTORYUPPERLIMIT, " +
                " k.MOMINVENTORYLOWERLIMIT, " +
                " nvl ( k.MOMCONFIGURATIONSTATE, 0 ) MOMCONFIGURATIONSTATE, " +
                " nvl ( k.MOMDATASTATE, 0 ) MOMDATASTATE  " +
                "FROM " +
                " DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH w " +
                " LEFT JOIN DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ k ON w.ID = k.MOMMATERIALID " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON c.ID = k.MOMWAREHOUSEID  " +
                "WHERE " +
                " w.MOMDATASTATE = 0");
        String res = "";
        if (filter.getFilterConditions().size() != 0) {
            for (FilterCondition condition : filter.getFilterConditions()) {
                if (condition.getFilterField().equals("")) {
                    sb.append(" AND c.MOMWAREHOUSENAME like '%" + condition.getValue() + "%'");
                }
                if (condition.getFilterField().equals("")) {
                    sb.append(" AND w.MOMMARK like '%" + condition.getValue() + "%'");
                }
                if (condition.getFilterField().equals("")) {
                    res = " AND a.MOMCONFIGURATIONSTATE = 0  ";
                }
            }
        }
        sb.append(" ) a  " +
                "WHERE " +
                " a.MOMDATASTATE = 0 " + res + " ");
        return sb.toString();
    }


    //计算count
    private String getCount(EntityFilter filter) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " COUNT(1) COUNT " +
                "FROM " +
                " ( " +
                "SELECT " +
                " nvl ( k.MOMCONFIGURATIONSTATE, 0 ) MOMCONFIGURATIONSTATE, " +
                " nvl ( k.MOMDATASTATE, 0 ) MOMDATASTATE  " +
                "FROM " +
                " DGMOMGLLJJCKGLJCSJWH.DGMOMGLLJJCKGLJCSJWH w " +
                " LEFT JOIN DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ k ON w.ID = k.MOMMATERIALID " +
                " LEFT JOIN DGMOMGLLJJCKGLCKXX.DGMOMGLLJJCKGLCKXX c ON c.ID = k.MOMWAREHOUSEID  " +
                "WHERE " +
                " w.MOMDATASTATE = 0");
        String res = "";
        if (filter.getFilterConditions().size() != 0) {
            for (FilterCondition condition : filter.getFilterConditions()) {
                if (condition.getFilterField().equals("")) {
                    sb.append(" AND c.MOMWAREHOUSENAME like '%" + condition.getValue() + "%'");
                }
                if (condition.getFilterField().equals("")) {
                    sb.append(" AND w.MOMMARK like '%" + condition.getValue() + "%'");
                }
                if (condition.getFilterField().equals("")) {
                    res = " AND a.MOMCONFIGURATIONSTATE = 0  ";
                }
            }
        }
        sb.append(" ) a  " +
                "WHERE " +
                " a.MOMDATASTATE = 0 " + res + " ");
        return sb.toString();
    }
}
