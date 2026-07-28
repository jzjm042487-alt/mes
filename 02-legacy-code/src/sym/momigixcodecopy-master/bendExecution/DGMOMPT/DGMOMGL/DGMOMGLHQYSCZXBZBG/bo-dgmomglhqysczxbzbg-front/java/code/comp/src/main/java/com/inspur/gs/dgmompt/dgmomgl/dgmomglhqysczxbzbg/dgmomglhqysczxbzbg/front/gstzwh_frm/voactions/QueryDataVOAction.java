package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzwh_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzwh_frm.vo.AdjustmentWorkHoursVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.majorprocessesmanagevo.vo.MajorProcessManagementVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.conver.BaseConvertToList;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * 自定义查询数据   工时调整新增列表
 */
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
        String getQueryCondition = getQueryConditions(filter);
        String mainListCountBql = getMainListCountBql(getQueryCondition);
        Object o = getBqlExecuter().executeScalar(mainListCountBql);
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(o == null ? 0 : Integer.valueOf(o.toString()));//总页数
        RowCount rowCount = new RowCount();
        rowCount.number = filter.getPagination().getPageSize();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        revisedPageNumber.number = filter.getPagination().getPageIndex();
        String mainListBql = getMainListBql(getQueryCondition, rowCount, revisedPageNumber);
        List<AdjustmentWorkHoursVo> bqlResult = getBqlExecuter().executeSelectStatement(mainListBql, refIds, new BaseConvertToList<AdjustmentWorkHoursVo>() {
        });
        ArrayList queryList = null;
        if (bqlResult.size() != 0) {
            queryList = (ArrayList) convert(bqlResult);//将查询结果转成相应的结构
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryResult", queryList);
            setResult(resultMap);//将结果集放到相应的上下文中
        }
    }

    private String getQueryConditions(EntityFilter filter) {
        ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
        StringBuilder sb = new StringBuilder();
        if (filterConditions != null && filterConditions.size() > 0) {
            for (FilterCondition filterCondition : filterConditions) {
                if (filterCondition.getFilterField().equals("jobNumber")) {
                    sb.append(" AND o.JOBNUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("partsDrawingNumber")) {
                    sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("processNo")) {
                    sb.append(" AND o.PROCESSNO LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("MomCodeNumber")) {
                    sb.append(" AND m.MOMCODENUMBER LIKE '%" + filterCondition.getValue() + "%' ");
                }
                if (filterCondition.getFilterField().equals("processName")) {
                    sb.append(" AND o.PROCESSNAME LIKE '%" + filterCondition.getValue() + "%' ");
                }
            }
        }
        return sb.toString();
    }

    /**
     * 构造页面数据模型
     *
     * @param list
     * @return
     */
    public List convert(List<AdjustmentWorkHoursVo> list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (AdjustmentWorkHoursVo data : list) {
            IEntityData engineRootData = getContext().getBffManager().createData();
            engineRootData.setValue("ID", data.getID());
            engineRootData.setValue("jobNumber", data.getJOBNUMBER());
            engineRootData.setValue("partsDrawingNumber", data.getPARTSDRAWINGNUMBER());
            engineRootData.setValue("componentDrawingNumber", data.getCOMPONENTDRAWINGNUMBER());
            engineRootData.setValue("MomCodeNumber", data.getMOMCODENUMBER());
            engineRootData.setValue("processNo", data.getPROCESSNO());
            engineRootData.setValue("processName", data.getPROCESSNAME());
            engineRootData.setValue("baseTotalManHour", data.getBASETOTALMANHOUR());
            engineRootData.setValue("Mombhbzmx", data.getMOMBHBZMX());
            queryResultList.add(engineRootData);
        }
        return queryResultList;
    }

    //列表sql
    private String getMainListBql(String getQueryCondition, RowCount rowCount, RevisedPageNumber revisedPageNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT\n" +
                "    a.ID,\n" +
                "    a.JOBNUMBER,\n" +
                "    a.PARTSDRAWINGNUMBER,\n" +
                "    a.COMPONENTDRAWINGNUMBER,\n" +
                "    a.MOMCODENUMBER,\n" +
                "    a.PROCESSNO,\n" +
                "    a.PROCESSNAME,\n" +
                "    a.BASETOTALMANHOUR,\n" +
                "    a.MOMBHBZMX\n" +
//                "    a.MOMACTUALHOUR\n" +
                "FROM (\n" +
                "         SELECT o.ID,\n" +
                "                o.JOBNUMBER,\n" +
                "                o.PARTSDRAWINGNUMBER,\n" +
                "                o.COMPONENTDRAWINGNUMBER,\n" +
                "                m.MOMCODENUMBER,\n" +
                "                o.PROCESSNO,\n" +
                "                o.PROCESSNAME,\n" +
                "                o.BASETOTALMANHOUR,\n" +
                "                m.ID MOMBHBZMX,\n" +
//                "                p.MOMACTUALHOUR,\n" +
                "                ROWNUM rn\n" +
                "         FROM DGMOMPTDISPATCHORDER o\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX m ON m.MOMCOMPONENTBATCHID = o.BATCHCOMPONENTORDERID\n" +
//                "                  LEFT JOIN DGMOMPTDGMOMGLHQYGSPZB p ON p.MOMDISPATCHERORDERID = o.ID\n" +
                "         WHERE o.HASDELETED = 0\n" +
                "           AND m.MOMDATASTATE = 0\n" +
//                "           AND NVL(p.MOMDATASTATE,0) = 0\n" +
//                "           AND p.MOMACTUALHOUR is null\n" +
                "           " + getQueryCondition +
                "           AND ROWNUM <= ( " + revisedPageNumber.number + " * " + rowCount.number + " )" +
                " ) a WHERE a.rn > (( " + revisedPageNumber.number + " - 1 ) * " + rowCount.number + " ) ");
        return sb.toString();
    }

    //列表countBql
    private String getMainListCountBql(String getQueryCondition) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT count(1) COUNT\n" +
                "FROM DGMOMPTDISPATCHORDER o\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX m ON m.MOMCOMPONENTBATCHID = o.BATCHCOMPONENTORDERID\n" +
//                "         LEFT JOIN DGMOMPTDGMOMGLHQYGSPZB p ON p.MOMDISPATCHERORDERID = o.ID\n" +
                "WHERE o.HASDELETED = 0\n" +
                "  AND m.MOMDATASTATE = 0\n" +
//                "  AND NVL(p.MOMDATASTATE,0) = 0 " +
//                "  AND p.MOMACTUALHOUR is null " +
                " " + getQueryCondition + " ");
        return sb.toString();
    }
}
