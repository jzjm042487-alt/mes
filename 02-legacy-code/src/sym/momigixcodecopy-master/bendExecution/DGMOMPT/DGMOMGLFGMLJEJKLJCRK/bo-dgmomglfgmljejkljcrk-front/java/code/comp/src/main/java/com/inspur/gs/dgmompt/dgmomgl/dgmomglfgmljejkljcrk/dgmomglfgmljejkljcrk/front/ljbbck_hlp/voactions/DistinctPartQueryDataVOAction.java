package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljbbck_hlp.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 零件出库工号帮助 根据仓库id对帮助去重
 */
public class DistinctPartQueryDataVOAction extends AbstractQueryAction {

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public DistinctPartQueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        List refEntityIDs = new ArrayList<>();
        //零件出入库报表的id
        refEntityIDs.add("7f251ff8-84a7-406c-ac43-7276aad701ae");
        //生产管理   DGMOMGLCLFSCGL
        refEntityIDs.add("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b");
        String bqlStatement1 = "";
        EntityFilter filter = getQueryContext().getFilter();
        //处理筛选条件,对空进行优化。
        //工号部件号部件名称
        if (filter.getFilterConditions().size() > 0) {
            bqlStatement1 = bqlStatement1 + " AND ( g.MOMJOBNUMBER LIKE '%" + filter.getFilterConditions().get(0).getValue() + "%' OR g.MOMPARTSDRAWINGNUMBER LIKE '%" + filter.getFilterConditions().get(0).getValue() + "%' OR g.MOMPARTSDRAWINGNAME LIKE '%" + filter.getFilterConditions().get(0).getValue() + "%') ";
        }
        String bqlStatement = " SELECT " +
                " a.ID,a.MOMPRODUCTIONPLAN,a.MOMJOBNUMBER,a.MOMPARTSDRAWINGNUMBER,a.MOMPARTSDRAWINGNAME " +
                " FROM ( " +
                "    SELECT t.ID,t.MOMPRODUCTIONPLAN,g.MOMJOBNUMBER,g.MOMPARTSDRAWINGNUMBER,g.MOMPARTSDRAWINGNAME,ROW_NUMBER() OVER(PARTITION BY MOMPRODUCTIONPLAN,MOMWAREHOUSEID ORDER BY MOMPRODUCTIONPLAN,MOMWAREHOUSEID) AS rn " +
                "    FROM DGMOMGLSYMLJCRKBB.DGMOMGLSYMLJCRKBB t " +
                "    LEFT JOIN DGMOMGLCLFSCGL.DGMOMGLCLFSCGL g ON t.MOMPRODUCTIONPLAN = g.ID " +
                "    WHERE g.HASDELETED = 0 " + bqlStatement1 +
                ") a WHERE rn = 1 ";
        int count = 0;
        //计算总条数
        String countBql = " SELECT " +
                " count( 1 ) COUNT " +
                " FROM ( " +
                "    SELECT t.ID,t.MOMPRODUCTIONPLAN,g.MOMJOBNUMBER,g.MOMPARTSDRAWINGNUMBER,g.MOMPARTSDRAWINGNAME,ROW_NUMBER() OVER(PARTITION BY MOMPRODUCTIONPLAN,MOMWAREHOUSEID ORDER BY MOMPRODUCTIONPLAN,MOMWAREHOUSEID) AS rn " +
                "    FROM DGMOMGLSYMLJCRKBB.DGMOMGLSYMLJCRKBB t " +
                "    LEFT JOIN DGMOMGLCLFSCGL.DGMOMGLCLFSCGL g ON t.MOMPRODUCTIONPLAN = g.ID " +
                "    WHERE g.HASDELETED = 0 " + bqlStatement1 +
                ") a WHERE rn = 1 ";
        Object obj = getBqlExecuter().executeScalar(countBql, refEntityIDs);
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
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
            //生产管理字段赋值
            AssociationInfo scglAssociationInfo = new AssociationInfo();
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan", columnValue.get(index).toString());
            }
            index++;
            //工号
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan_momJobNumber", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan_momJobNumber", columnValue.get(index).toString());
            }
            index++;
            //部件号
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingNumber", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingNumber", columnValue.get(index).toString());
            }
            index++;
            //部件名称
            if (columnValue.get(index) == null) {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingName", "");
            } else {
                scglAssociationInfo.setValue("MomProductionPlan_momPartsDrawingName", columnValue.get(index).toString());
            }
            engineRootData.setValue("MomProductionPlan", scglAssociationInfo);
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
}
