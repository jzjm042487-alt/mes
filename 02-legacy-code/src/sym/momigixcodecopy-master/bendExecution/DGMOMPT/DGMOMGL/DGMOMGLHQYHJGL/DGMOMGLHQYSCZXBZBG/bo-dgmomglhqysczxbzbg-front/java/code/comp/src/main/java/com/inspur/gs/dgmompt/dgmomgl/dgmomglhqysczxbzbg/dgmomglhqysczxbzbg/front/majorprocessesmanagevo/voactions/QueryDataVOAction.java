package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.majorprocessesmanagevo.voactions;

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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.majorprocessesmanagevo.vo.MajorProcessManagementVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.conver.BaseConvertToList;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.*;

public class QueryDataVOAction extends AbstractQueryAction {

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public QueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        EntityFilter filter = getQueryContext().getFilter();
        List<String> refIds = Arrays.asList(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId(),
                EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.SCGLMETAID.getMetaId(), EntityIdEnum.CQGLMETAID.getMetaId(), EntityIdEnum.BHBZMETAID.getMetaId(),
                EntityIdEnum.REPORTWORKMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String mainListCountBql = getMainListCountBql(filter);
        List<MajorProcessManagementVo> res = getBqlExecuter().executeSelectStatement(mainListCountBql, refIds, new BaseConvertToList<MajorProcessManagementVo>() {
        });
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(res.get(0).getISSUEDCOUNT().intValue());//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        String mainListBql = getMainListBql(filter, rowCount, revisedPageNumber);
        List<MajorProcessManagementVo> bqlResult = getBqlExecuter().executeSelectStatement(mainListBql, refIds, new BaseConvertToList<MajorProcessManagementVo>() {
        });
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        /*for (MajorProcessManagementVo data : bqlResult) {
            String bql = getCurrentProcessDetails(data.getBATCHID());
            Object obj = getBqlExecuter().executeScalar(bql, refIds);
            data.setCURRENTDETAILEDPROCESS(obj == null ? "" : obj.toString());
        }*/
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);//将查询结果转成相应的结构
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryResult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
    }

    private String getCurrentProcessDetails(String batchid) {
        StringBuilder sb = new StringBuilder();
        sb.append("   SELECT   " +
                "    CONCAT( CONCAT( PROCESSNO, '+' ), PROCESSNAME ) CURRENTDETAILEDPROCESS  " +
                "  FROM   " +
                "    dispatchOrder.dispatchOrder   " +
                "  WHERE   " +
                "        PROCESSSERIALNUMBER = ( SELECT MAX( TO_NUMBER ( PROCESSSERIALNUMBER ) ) FROM dispatchOrder.dispatchOrder " +
                "  WHERE HASDELETED = 0 AND BATCHCOMPONENTORDERID = '" + batchid + "' AND PRODUCTIONSTATUS != 0 )   " +
                "  AND BATCHCOMPONENTORDERID = '" + batchid + "'");
        return sb.toString();
    }

    /**
     * 构造页面数据模型
     *
     * @param list
     * @return
     */
    public List convert(List<MajorProcessManagementVo> list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (MajorProcessManagementVo data : list) {
            IEntityData engineRootData = getContext().getBffManager().createData();
            engineRootData.setValue("ID", data.getBATCHID());
            engineRootData.setValue("MomFactoryArea", data.getMOMPLANTNAME());
            engineRootData.setValue("MomJobNumber", data.getMOMJOBNUMBER());
            engineRootData.setValue("MomPartDrawingNumber", data.getMOMPARTSDRAWINGNUMBER());
            engineRootData.setValue("MomProcessNumber", data.getMOMCODENUMBER());
            engineRootData.setValue("ComponentDrawingNumber", data.getCOMPONENTDRAWINGNUMBER());
            engineRootData.setValue("MomProcessesCount", data.getPROCESSESCOUNT());
            engineRootData.setValue("MomIssuedCount", data.getISSUEDCOUNT());
            engineRootData.setValue("PlanTime", data.getBEGINDATE());
            engineRootData.setValue("TotalWorkingHours", data.getTOTALMANHOUR());
            engineRootData.setValue("CurrentProcessDetails", data.getCURRENTDETAILEDPROCESS());
            engineRootData.setValue("SubmitWorkingHours", data.getSUBMITWORKINGHOURS());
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

    //列表sql
    private String getMainListBql(EntityFilter filter, RowCount rowCount, RevisedPageNumber revisedPageNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT   " +
                "   BATCHID,   " +
                "   BEGINDATE,   " +
                "   MOMJOBNUMBER,   " +
                "   MOMPARTSDRAWINGNUMBER,   " +
                "   SUBMITWORKINGHOURS,   " +
                "   COMPONENTDRAWINGNUMBER,   " +
                "   MOMCODENUMBER,   " +
                "   MOMPLANTNAME,   " +
                "   TOTALMANHOUR,   " +
                "   ISSUEDCOUNT,   " +
                "   PROCESSESCOUNT   " +
                " FROM ( SELECT  " +
                "    b.BATCHID,  " +
                "    b.BEGINDATE,  " +
                "    b.MOMJOBNUMBER,  " +
                "    b.MOMPARTSDRAWINGNUMBER,  " +
                "    b.SUBMITWORKINGHOURS,  " +
                "    b.COMPONENTDRAWINGNUMBER,  " +
                "    b.MOMCODENUMBER,  " +
                "    b.MOMPLANTNAME,  " +
                "    b.TOTALMANHOUR,  " +
                "    b.ISSUEDCOUNT,  " +
                "    b.PROCESSESCOUNT,  " +
                "    ROWNUM rn  " +
                " FROM  " +
                " (SELECT  " +
                " a.BATCHID,  " +
                " a.BEGINDATE,  " +
                " a.MOMJOBNUMBER,  " +
                " a.MOMPARTSDRAWINGNUMBER,  " +
                " a.COMPONENTDRAWINGNUMBER,  " +
                " a.MOMCODENUMBER,  " +
                " a.MOMPLANTNAME,  " +
                " a.SUBMITWORKINGHOURS,  " +
                " a.PRODUCTIONSTATUS,  " +
                " SUM( CASE WHEN a.PRODUCTIONSTATUS != 0 THEN 1 ELSE 0 END ) OVER ( PARTITION BY a.BATCHID ) ISSUEDCOUNT,  " +
                " COUNT( 1 ) OVER ( PARTITION BY a.BATCHID ) PROCESSESCOUNT,  " +
                " SUM( a.BASETOTALMANHOUR + a.QUASIMANHOUR ) OVER ( PARTITION BY a.BATCHID ) TOTALMANHOUR,  " +
                " ROW_NUMBER () OVER ( PARTITION BY a.BATCHID ORDER BY a.MOMJOBNUMBER ) rn   " +
                "FROM  " +
                " (  " +
                "SELECT  " +
                " c.ID BATCHID,  " +
                " c.BEGINDATE,  " +
                " s.MOMJOBNUMBER,  " +
                " s.MOMPARTSDRAWINGNUMBER,  " +
                " o.COMPONENTDRAWINGNUMBER,  " +
                " b.MOMCODENUMBER,  " +
                " q.MOMPLANTNAME,  " +
                " g.MOMCOMPLETEDQUANTNO,  " +
                " d.BASETOTALMANHOUR,  " +
                " d.QUASIMANHOUR,  " +
                " d.PRODUCTIONSTATUS, " +
                " b.MOMCREATEEDIT_LASTCHANGEDON LASTCHANGEDON, " +
                " SUM( g.MOMCOMPLETEDQUANTNO ) OVER ( PARTITION BY d.ID ) SUBMITWORKINGHOURS,  " +
                " ROW_NUMBER () OVER ( PARTITION BY d.ID ORDER BY b.MOMCREATEEDIT_LASTCHANGEDON ) rn   " +
                "FROM  " +
                " DGMOMPTCOMPONENTBATCHORDER c   " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON c.COMPONENTORDERID = o.ID   " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON c.PARTORDERPLANID = s.ID   " +
                " LEFT JOIN DGMOMPTGCJMSYMCQGL q ON s.FACTORYAREA = q.ID   " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX b ON c.ID = b.MOMCOMPONENTBATCHID   " +
                " LEFT JOIN DGMOMPTDISPATCHORDER d ON d.BATCHCOMPONENTORDERID = c.ID   " +
                " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG g ON g.MOMPARTORDER = c.ID   " +
                "WHERE  " +
                " c.HASDELETED = 0  " +
                " AND o.HASDELETED = 0   " +
                " AND s.HASDELETED = 0   " +
                " AND b.MOMCODENUMBER IS NOT NULL ");
        ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
        if (filterConditions != null && filterConditions.size() > 0) {
            for (FilterCondition filterCondition : filterConditions) {
                if (filterCondition.getFilterField().equals("MomFactoryArea")) {
                    sb.append(" AND q.ID = '" + filterCondition.getValue() + "' ");
                }
                if (filterCondition.getFilterField().equals("MomJobNumber")) {
                    sb.append(" AND s.MOMJOBNUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("MomPartDrawingNumber")) {
                    sb.append(" AND s.MOMPARTSDRAWINGNUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("PartPlanTime") && filterCondition.getCompare().name().equals("GreaterOrEqual")) {
                    sb.append(" AND c.BEGINDATE >=  '" + filterCondition.getValue() + "'");
                }
                if (filterCondition.getFilterField().equals("PartPlanTime") && filterCondition.getCompare().name().equals("LessOrEqual")) {
                    sb.append(" AND c.BEGINDATE <= '" + filterCondition.getValue() + "'");
                }
            }
        }
        sb.append("  ) a  " +
                " WHERE 1=1 " +
//                "   a.rn = 1 " +
                "  ORDER BY a.LASTCHANGEDON DESC,a.MOMCODENUMBER ) b  " +
                "   WHERE " +
                "  b.rn = 1 " +
                "  AND  " +
                "   ROWNUM <= ( " + revisedPageNumber.number + " * " + rowCount.number + " )" +
                " ) WHERE rn > (( " + revisedPageNumber.number + " - 1 ) * " + rowCount.number + " ) ");
        return sb.toString();
    }

    //列表countBql
    private String getMainListCountBql(EntityFilter filter) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT  " +
                "    COUNT(1) ISSUEDCOUNT  " +
                " FROM  " +
                " (SELECT  " +
                " a.BATCHID,  " +
                " a.BEGINDATE,  " +
                " a.MOMJOBNUMBER,  " +
                " a.MOMPARTSDRAWINGNUMBER,  " +
                " a.COMPONENTDRAWINGNUMBER,  " +
                " a.MOMCODENUMBER,  " +
                " a.MOMPLANTNAME,  " +
                " a.SUBMITWORKINGHOURS,  " +
                " a.PRODUCTIONSTATUS," +
                " a.LASTCHANGEDON,  " +
                " SUM( CASE WHEN a.PRODUCTIONSTATUS != 0 THEN 1 ELSE 0 END ) OVER ( PARTITION BY a.BATCHID ) ISSUEDCOUNT,  " +
                " COUNT( 1 ) OVER ( PARTITION BY a.BATCHID ) PROCESSESCOUNT,  " +
                " SUM( a.BASETOTALMANHOUR + a.QUASIMANHOUR ) OVER ( PARTITION BY a.BATCHID ) TOTALMANHOUR,  " +
                " ROW_NUMBER () OVER ( PARTITION BY a.BATCHID ORDER BY a.MOMJOBNUMBER ) rn   " +
                " FROM  " +
                " (  " +
                " SELECT  " +
                " c.ID BATCHID,  " +
                " c.BEGINDATE,  " +
                " s.MOMJOBNUMBER,  " +
                " s.MOMPARTSDRAWINGNUMBER,  " +
                " o.COMPONENTDRAWINGNUMBER,  " +
                " b.MOMCODENUMBER,  " +
                " q.MOMPLANTNAME,  " +
                " g.MOMCOMPLETEDQUANTNO,  " +
                " d.BASETOTALMANHOUR,  " +
                " d.QUASIMANHOUR,  " +
                " d.PRODUCTIONSTATUS, " +
                " b.MOMCREATEEDIT_LASTCHANGEDON LASTCHANGEDON, " +
                " SUM( g.MOMCOMPLETEDQUANTNO ) OVER ( PARTITION BY d.ID ) SUBMITWORKINGHOURS,  " +
                " ROW_NUMBER () OVER ( PARTITION BY d.ID ORDER BY s.MOMJOBNUMBER ) rn  " +
                " FROM DGMOMPTCOMPONENTBATCHORDER c   " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON c.COMPONENTORDERID = o.ID   " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON c.PARTORDERPLANID = s.ID   " +
                " LEFT JOIN DGMOMPTGCJMSYMCQGL q ON s.FACTORYAREA = q.ID   " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX b ON c.ID = b.MOMCOMPONENTBATCHID   " +
                " LEFT JOIN DGMOMPTDISPATCHORDER d ON d.BATCHCOMPONENTORDERID = c.ID   " +
                " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG g ON g.MOMPARTORDER = c.ID   " +
//                " FROM componentBatchOrder.componentBatchOrder c " +
//                " LEFT JOIN componentOrder.componentOrder o ON c.COMPONENTORDERID = o.ID " +
//                " LEFT JOIN DGMOMGLCLFSCGL.DGMOMGLCLFSCGL s ON c.PARTORDERPLANID = s.ID " +
//                " LEFT JOIN GCJMSYMCQGL.GCJMSYMCQGL q ON s.FACTORYAREA = q.ID " +
//                " LEFT JOIN DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX b ON c.ID = b.MOMCOMPONENTBATCHID " +
//                " LEFT JOIN dispatchOrder.dispatchOrder b ON c.ID = b.MOMCOMPONENTBATCHID " +
//                " LEFT JOIN DGMOMGLHQYSYMSCZXBZBG.DGMOMGLSCZXBZBG b ON c.ID = b.MOMCOMPONENTBATCHID " +
                " WHERE  " +
                " c.HASDELETED = 0  " +
                " AND o.HASDELETED = 0   " +
                " AND s.HASDELETED = 0   " +
                " AND b.MOMCODENUMBER IS NOT NULL ");
        ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
        if (filterConditions != null && filterConditions.size() > 0) {
            for (FilterCondition filterCondition : filterConditions) {
                if (filterCondition.getFilterField().equals("MomFactoryArea")) {
                    sb.append(" AND q.ID = '" + filterCondition.getValue() + "' ");
                }
                if (filterCondition.getFilterField().equals("MomJobNumber")) {
                    sb.append(" AND s.MOMJOBNUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("MomPartDrawingNumber")) {
                    sb.append(" AND s.MOMPARTSDRAWINGNUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("PartPlanTime") && filterCondition.getCompare().name().equals("GreaterOrEqual")) {
                    sb.append(" AND c.BEGINDATE >=  '" + filterCondition.getValue() + "'");
                }
                if (filterCondition.getFilterField().equals("PartPlanTime") && filterCondition.getCompare().name().equals("LessOrEqual")) {
                    sb.append(" AND c.BEGINDATE <= '" + filterCondition.getValue() + "'");
                }
            }
        }
        sb.append(" ORDER BY c.BEGINDATE desc ) a  " +
                " WHERE 1=1 " +
//                "   a.rn = 1 " +
                " ORDER BY a.LASTCHANGEDON ) b  " +
//                "   WHERE b.rn = 1  " +
                " ");
        return sb.toString();
    }
}
