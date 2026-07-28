package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljthhelpvo.voactions;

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
import com.spire.pdf.exporting.xps.schema.Baloo;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LJHelpVoQueryDataVOAction extends AbstractQueryAction {

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public LJHelpVoQueryDataVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List refEntityIDs = new ArrayList<>();
        //零件清单be的id
        refEntityIDs.add("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
        EntityFilter filter = getQueryContext().getFilter();
        String filterConditions = getQueryCondition(refEntityIDs);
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
            setValue(engineRootData, columnValue, "PartDrawingNumber", index++);
            setValue(engineRootData, columnValue, "ProcessRouteLine", index++);
            setValue(engineRootData, columnValue, "PartDrawingCode", index++);
            setValue(engineRootData, columnValue, "PartDrawingName", index++);
            setValue(engineRootData, columnValue, "PartSpecifications", index++);
            setValue(engineRootData, columnValue, "MomMaterial", index++);
            setValue(engineRootData, columnValue, "MomWeight", index++);
            setValue(engineRootData, columnValue, "MomBJGUID", index++);
            setDecimalValue(engineRootData, columnValue, "PartNumber", index++);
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
        sb.append(" SELECT count(1) COUNT  " +
                "FROM (  " +
                "         SELECT ID,  " +
                "                ROW_NUMBER() OVER ( PARTITION BY COMPCODE ORDER BY QTY ) RN  " +
                "         FROM DGMOMPTDGFGMCOMPONENT  " +
                "         WHERE 1 = 1  " + filterConditions +
                "           AND COMPCODE IS NOT NULL  " +
                "         UNION ALL  " +
                "         (  " +
                "             SELECT ID,  " +
                "                    RANK() OVER ( PARTITION BY COMPCODE order by COMPCODE) RN  " +
                "             FROM DGMOMPTDGFGMCOMPONENT  " +
                "             WHERE 1 = 1  " + filterConditions +
                "               AND COMPCODE IS NULL  " +
                "         )  " +
                "     ) res  " +
                "WHERE res.RN = 1 ");
        return sb.toString();
    }

    private String getQueryCondition(List refEntityIDs) {
        String bqlStatement1 = "";
        String str = "";
        EntityFilter filter = getQueryContext().getFilter();
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            if (filter.getFilterConditions().get(i).getFilterField().equals("MomPartNumber")) {
                String bbSql = getLatestBBSql(filter.getFilterConditions().get(i).getValue());
                Object obj = getBqlExecuter().executeScalar(bbSql, refEntityIDs);
                bqlStatement1 = bqlStatement1 + " AND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + filter.getFilterConditions().get(i).getValue() + "'" +
                        " AND SSBJBB = '" + obj + "' )";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("PartDrawingNumber")) {
                bqlStatement1 = bqlStatement1 + " AND DRAWING LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("ProcessRouteLine")) {
                bqlStatement1 = bqlStatement1 + " AND ROUTELINE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("PartDrawingCode")) {
                bqlStatement1 = bqlStatement1 + " AND COMPCODE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }

            if (filter.getFilterConditions().get(i).getFilterField().equals("PartDrawingName")) {
                str = str + " OR COMPNAME LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("PartSpecifications")) {
                bqlStatement1 = bqlStatement1 + " AND PLMGUIGE LIKE '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
        }
        if (str != ""){
            str = " AND (" + str.substring(3, str.length()) + ")";
        }
        return bqlStatement1 + str;
    }

    private String getQueryBql(String filterConditions, int pageSize, int pageIndex) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT a.ID, " +
                "       a.DRAWING,  " +
                "       a.ROUTELINE,  " +
                "       a.COMPCODE,  " +
                "       a.COMPNAME,  " +
                "       a.PLMGUIGE,  " +
                "       a.MRL,  " +
                "       a.SINGLEWEIGHT,  " +
                "       a.SSBJGUID,  " +
                "       a.QTY  " +
                "FROM (  " +
                "         SELECT res.ID,  " +
                "                res.DRAWING,  " +
                "                res.ROUTELINE,  " +
                "                res.COMPCODE,  " +
                "                res.COMPNAME,  " +
                "                res.PLMGUIGE,  " +
                "                res.MRL,  " +
                "                res.SINGLEWEIGHT,  " +
                "                res.SSBJGUID,  " +
                "                res.QTY,  " +
                "                ROWNUM rn  " +
                "         FROM (  " +
                "                  SELECT ID,  " +
                "                         DRAWING,  " +
                "                         ROUTELINE,  " +
                "                         COMPCODE,  " +
                "                         COMPNAME,  " +
                "                         PLMGUIGE,  " +
                "                         MRL,  " +
                "                         SINGLEWEIGHT,  " +
                "                         SSBJGUID,  " +
                "                         SUM(QTY) OVER ( PARTITION BY COMPCODE )                  QTY,  " +
                "                         ROW_NUMBER() OVER ( PARTITION BY COMPCODE ORDER BY QTY ) RN  " +
                "                  FROM DGMOMPTDGFGMCOMPONENT  " +
                "                  WHERE 1 = 1  " + filterConditions +
                "                    AND COMPCODE IS NOT NULL  " +
                "                  UNION ALL  " +
                "                  (  " +
                "                      SELECT ID,  " +
                "                             DRAWING,  " +
                "                             ROUTELINE,  " +
                "                             COMPCODE,  " +
                "                             COMPNAME,  " +
                "                             PLMGUIGE,  " +
                "                             MRL,  " +
                "                             SINGLEWEIGHT,  " +
                "                             SSBJGUID,  " +
                "                             TO_NUMBER(QTY)                                         qty,  " +
                "                             RANK() OVER ( PARTITION BY COMPCODE order by COMPCODE) RN  " +
                "                      FROM DGMOMPTDGFGMCOMPONENT  " +
                "                      WHERE 1 = 1  " + filterConditions +
                "                        AND COMPCODE IS NULL  " +
                "                  )  " +
                "              ) res  " +
                "         WHERE res.RN = 1  " +
                "           AND ROWNUM <= " + pageIndex + " * " + pageSize + "  " +
                "     ) a  " +
                "WHERE a.rn > (" + pageIndex + " - 1) * " + pageSize + " ");
       /* sb.append(" SELECT " +
                " a.ID, " +
                " a.DRAWING, " +
                " a.ROUTELINE, " +
                " a.COMPCODE, " +
                " a.COMPNAME, " +
                " a.PLMGUIGE, " +
                " a.MRL, " +
                " a.SINGLEWEIGHT, " +
                " a.QTY," +
                " SSBJGUID " +
                " FROM ( SELECT " +
                " ID, " +
                " DRAWING, " +
                " ROUTELINE, " +
                " COMPCODE, " +
                " COMPNAME, " +
                " PLMGUIGE, " +
                " MRL, " +
                " SINGLEWEIGHT," +
                " SSBJGUID, " +
                " SUM( QTY ) OVER ( PARTITION BY COMPCODE ) QTY, " +
                " ROW_NUMBER () OVER ( PARTITION BY COMPCODE ORDER BY QTY ) RN  " +
                " FROM " +
                " DgFgmComponent.DgFgmComponent  " +
                " WHERE 1=1 ");
        if (filterConditions != null && !"".equals(filterConditions)) {
            sb.append(" " + filterConditions + " ");
        }
        sb.append(" ) a WHERE a.RN = 1 ");*/
        return sb.toString();
    }

    private String getLatestBBSql(String drawing) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT SSBJBB\n" +
                "FROM DGMOMPTDGFGMCOMPONENT\n" +
                "WHERE DRAWING = '" + drawing + "'\n" +
                "ORDER BY SSBJBB DESC\n" +
                "FETCH FIRST 1 ROW ONLY ");
        return sb.toString();
    }
}
