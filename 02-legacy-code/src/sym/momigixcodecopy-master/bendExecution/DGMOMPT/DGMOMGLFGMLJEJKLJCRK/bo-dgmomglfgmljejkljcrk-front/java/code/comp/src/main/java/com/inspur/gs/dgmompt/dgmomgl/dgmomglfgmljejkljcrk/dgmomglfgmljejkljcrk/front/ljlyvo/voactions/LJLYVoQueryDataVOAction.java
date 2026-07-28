package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljlyvo.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.common.CommonMethod;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LJLYVoQueryDataVOAction extends AbstractQueryAction {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public LJLYVoQueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List refEntityIDs = new ArrayList<>();
        refEntityIDs.add("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
        EntityFilter filter = getQueryContext().getFilter();
        String filterConditions = getQueryCondition();
        String countBql = getCountBql(filterConditions);
        Object obj = getBqlExecuter().executeScalar(countBql);
        int count = 0;
        if (obj != null) {
            count = Integer.parseInt(String.valueOf(obj));
        }
        getQueryContext().setPageInfo(filter.getPagination());//前端的分页信息
        getQueryContext().getPageInfo().setTotalCount(count);//总页数
        int pageSize = filter.getPagination().getPageSize();
        int pageIndex = filter.getPagination().getPageIndex();
        String bqlStatement = getQueryBql(filterConditions, pageSize, pageIndex);
        List<DynamicResultRow> bqlResult = iBqlExecuter.executeSelectStatement(bqlStatement);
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
            setValue(engineRootData, columnValue, "ParentID", index++);
            setValue(engineRootData, columnValue, "MomBBID", index++);
            setValue(engineRootData, columnValue, "MomCode", index++);
            setValue(engineRootData, columnValue, "MomDistributionStatus", index++);
            setValue(engineRootData, columnValue, "MomJobNumber", index++);
            setValue(engineRootData, columnValue, "MomPartDrawingNumber", index++);
            setValue(engineRootData, columnValue, "MomSeqNo", index++);
            setValue(engineRootData, columnValue, "MomComponentDrawingNo", index++);
            setValue(engineRootData, columnValue, "MomComponentName", index++);
            setValue(engineRootData, columnValue, "MomMrl", index++);
            setValue(engineRootData, columnValue, "MomSpecifications", index++);
            setValue(engineRootData, columnValue, "MomApplyer", index++);
            setDateValue(engineRootData, columnValue, "MomApplyTime", index++);
            setDecimalValue(engineRootData, columnValue, "MomApplyNumber", index++);
            setValue(engineRootData, columnValue, "MomWarehouse", index++);
            setValue(engineRootData, columnValue, "MomReservoirArea", index++);
            setValue(engineRootData, columnValue, "MomGoodsalLocation", index++);
            setDecimalValue(engineRootData, columnValue, "MomInventory", index++);
            setDecimalValue(engineRootData, columnValue, "MomHasGrantNumber", index++);
            setDecimalValue(engineRootData, columnValue, "MomGrantNumber", index++);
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

    private void setDateValue(IEntityData engineRootData, List columnValue, String propertyName, int index) {
        if (null != columnValue.get(index) && !"".equals((columnValue.get(index)).toString()))
            engineRootData.setValue(propertyName, (Date) columnValue.get(index));
        else
            engineRootData.setValue(propertyName, "");
    }

    private String getQueryCondition() {
        String bqlStatement1 = "  AND (l.MOMDOCUMENTSTATE = '3' OR m.MOMDISTRIBUTIONSTATUS = '1') ";
        List<String> list = new ArrayList<>();
        EntityFilter filter = getQueryContext().getFilter();
        new ArrayList<>();
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            list.add(filter.getFilterConditions().get(i).getFilterField());
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomWarehouse")) {
                bqlStatement1 = bqlStatement1 + " AND c.MOMWAREHOUSENAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomJobNumber")) {
                bqlStatement1 = bqlStatement1 + " AND l.MOMJOBNUMBER LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomPartDrawingNumber")) {
                bqlStatement1 = bqlStatement1 + " AND l.MOMPARTDRAWINGNO LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomComponentDrawingNo")) {
                bqlStatement1 = bqlStatement1 + " AND q.DRAWING LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomComponentName")) {
                bqlStatement1 = bqlStatement1 + " AND q.COMPNAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomDistributionStatus")) {
                bqlStatement1 = bqlStatement1 + " AND m.MOMDISTRIBUTIONSTATUS = '" + filter.getFilterConditions().get(i).getValue() + "' ";
            }
        }
        /*List<String> list1 = list.stream().filter(e -> {
            if (e.equals("MomDistributionStatus")) {
                return true;
            } else {
                return false;
            }
        }).collect(Collectors.toList());
        if (list1.size() == 0){
            bqlStatement1 = bqlStatement1 + " AND ( l.MOMDOCUMENTSTATE = '3' OR m.MOMDISTRIBUTIONSTATUS IN('0','1','2','3') )";
        }*/
        return bqlStatement1;
    }

    private String getCountBql(String filterConditions) {
        String defaultCJInfo = new CommonMethod().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT COUNT(1) COUNT " +
                "         FROM DGMOMPTDGMOMLJCRKMXSYM m " +
                "                  LEFT JOIN DGMOMPTDGMOMLJCRKSYM l ON l.ID = m.PARENTID " +
                "                  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = l.MOMPRODUCTIONPLAN " +
                "                  LEFT JOIN DGMOMPTDGFGMCOMPONENT q ON q.ID = m.MOMPARTLIST " +
                "                  LEFT JOIN GSPUSER g ON g.ID = l.MOMAPPLICANT " +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON c.ID = l.MOMWAREHOUSEID " +
                "         WHERE m.MOMDATASTATE = 0 " +
                "           AND l.MOMDATASTATE = 0 " +
                "           AND s.MOMWORKSHOPLD IN (" + defaultCJInfo + ") " +
                "            " + filterConditions + " ");
        return sb.toString();
    }

    private String getQueryBql(String filterConditions, int pageSize, int pageIndex) {
        String defaultCJInfo = new CommonMethod().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" select " +
                "    res.ID, " +
                "    res.PARENTID, " +
                "    res.MOMBBID, " +
                "    res.MOMOUTCODE, " +
                "    res.MOMDISTRIBUTIONSTATUS, " +
                "    res.MOMJOBNUMBER, " +
                "    res.MOMPARTDRAWINGNO, " +
                "    res.SEQNO, " +
                "    res.DRAWING, " +
                "    res.COMPNAME, " +
                "    res.MRL, " +
                "    res.PLMGUIGE, " +
                "    res.USERNAME, " +
                "    res.MOMDOCUMENTTIME, " +
                "    res.MOMAPPLYNUMBER, " +
                "    res.MOMWAREHOUSENAME, " +
                "    res.MOMRESERVOIRAREANAME, " +
                "    res.MOMGOODSALLOCATION, " +
                "    res.CURRENTINVENTORY, " +
                "    res.MOMNUMBER, " +
                "    res.DISTRIBUTEDNUMBER " +
                " FROM ( " +
                "         SELECT a.*,ROWNUM rn  FROM (SELECT m.ID, " +
                "                l.ID       PARENTID, " +
                "                m.MOMBBID, " +
                "                l.MOMOUTCODE, " +
                "                m.MOMDISTRIBUTIONSTATUS, " +
                "                l.MOMJOBNUMBER, " +
                "                l.MOMPARTDRAWINGNO, " +
                "                q.SEQNO, " +
                "                q.DRAWING, " +
                "                q.COMPNAME, " +
                "                q.MRL, " +
                "                q.PLMGUIGE, " +
                "                g.NAME_CHS USERNAME, " +
                "                l.MOMDOCUMENTTIME, " +
                "                m.MOMAPPLYNUMBER, " +
                "                c.MOMWAREHOUSENAME, " +
                "                kq.MOMRESERVOIRAREANAME, " +
                "                hw.MOMGOODSALLOCATION, " +
                "                b.CURRENTINVENTORY," +
                "                m.MOMNUMBER,  " +
                "                (m.MOMAPPLYNUMBER - m.MOMNUMBER) DISTRIBUTEDNUMBER  " +
                "         FROM DGMOMPTDGMOMLJCRKMXSYM m " +
                "                  LEFT JOIN DGMOMPTDGMOMLJCRKSYM l ON l.ID = m.PARENTID " +
                "                  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = l.MOMPRODUCTIONPLAN " +
                "                  LEFT JOIN DGMOMPTDGFGMCOMPONENT q ON q.ID = m.MOMPARTLIST " +
                "                  LEFT JOIN DGMOMPTDGMOMGLSYMLJCRKBB b ON b.ID = m.MOMBBID " +
                "                  LEFT JOIN GSPUSER g ON g.ID = l.MOMAPPLICANT " +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON c.ID = l.MOMWAREHOUSEID " +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON kq.ID = m.MOMRESERVOIRAREA " +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.ID = m.MOMGOODSALLOCATION " +
                "         WHERE m.MOMDATASTATE = 0 " +
                "           AND l.MOMDATASTATE = 0 " +
                "           AND s.MOMWORKSHOPLD IN (" + defaultCJInfo + ") " +
                "            " + filterConditions +
                "          ORDER BY  l.MOMDOCUMENTTIME DESC  ) a WHERE ROWNUM <= " + pageIndex + " * " + pageSize + "  " +
                "         ) res " +
                " WHERE res.rn > (" + pageIndex + " - 1) * " + pageSize + "  ORDER BY res.MOMDOCUMENTTIME DESC ");
        return sb.toString();
    }
}
