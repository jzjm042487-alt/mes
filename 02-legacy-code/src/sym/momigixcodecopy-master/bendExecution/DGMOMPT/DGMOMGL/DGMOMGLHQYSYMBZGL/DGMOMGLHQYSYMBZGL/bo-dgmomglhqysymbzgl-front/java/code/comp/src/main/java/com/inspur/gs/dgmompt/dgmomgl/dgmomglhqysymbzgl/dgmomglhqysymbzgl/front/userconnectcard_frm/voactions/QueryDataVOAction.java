package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.userconnectcard_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class QueryDataVOAction extends AbstractQueryAction {

    public QueryDataVOAction(QueryContext context) {
        super(context);
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        this.bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return this.bqlExecuter;
    }

    @Override
    public void execute() {
        EntityFilter filter = getQueryContext().getFilter();
        String filterStr = getFilterCondition(filter);
        String mainSql = getMainSql();
        Pagination pagination = filter.getPagination();
        int pageIndex = pagination.getPageIndex();
        int pageSize = pagination.getPageSize();
        String sql = getSql(filterStr, pageIndex, pageSize);
        String countSql = getCountSql(filterStr);
        ArrayList queryList = new ArrayList();
        Object o = getBqlExecuter().executeScalar(getMainSql() + countSql);
        List<DynamicResultRow> resultRowList = getBqlExecuter().executeSelectStatement(mainSql + sql);
        if (!CollectionUtils.isEmpty(resultRowList)) {
            queryList = (ArrayList) convert(resultRowList);
        }
        pagination.setTotalCount(o == null ? 0 : Integer.valueOf(o.toString()));
        pagination.setPageCount(resultRowList.size());
        HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
        resultMap.put("queryresult", queryList);

        setResult(resultMap);
    }

    public List convert(List list) {
        ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
        for (Object data : list) {
            DynamicResultRow item = (DynamicResultRow) data;
            List columnValue = item.getValues();
            int index = 0;
            IEntityData engineRootData = getContext().getBffManager().createData();
            setValue(engineRootData, columnValue, "ID", index++);
            setValue(engineRootData, columnValue, "code", index++);
            setValue(engineRootData, columnValue, "name", index++);
            setValue(engineRootData, columnValue, "topGroup", index++);
            setValue(engineRootData, columnValue, "curGroup", index++);
            setValue(engineRootData, columnValue, "orgName", index);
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

    private String getCountSql(String filterStr) {
        return "select COUNT(1) COUNT\n" +
                "from res_datas res\n" +
                "where 1 = 1" + filterStr;
    }

    private String getMainSql() {
        return "with top_user_group as (select id,\n" +
                "                               code,\n" +
                "                               layer,\n" +
                "                               name_chs,\n" +
                "                               parentId,\n" +
                "                               path,\n" +
                "                               sortOrder,\n" +
                "                               sysInit\n" +
                "                        from GSPUSERGROUP\n" +
                "                        where ID in ('97f620fa-98ca-ac6b-c850-073df5a6b952',\n" +
                "                                     '529c6a47-2dcb-bd00-6e51-5098c27e115e',\n" +
                "                                     '4122fb58-e238-666f-8b1a-f8eaa77a89fb',\n" +
                "                                     '6c043ba4-d1c4-0105-f159-790852889d41',\n" +
                "                                     '0dcfde78-2f1c-533e-e2cc-2eacb7b8b990')),\n" +
                "     child_and_top_group as (SELECT c.id,\n" +
                "                                    c.code,\n" +
                "                                    c.layer,\n" +
                "                                    c.name_chs,\n" +
                "                                    c.parentId,\n" +
                "                                    c.path,\n" +
                "                                    c.sortOrder,\n" +
                "                                    c.sysInit,\n" +
                "                                    g.NAME_CHS topGroup\n" +
                "                             FROM GSPUSERGROUP c\n" +
                "                                      left join top_user_group g on c.PATH like g.PATH || '%'\n" +
                "                             WHERE EXISTS (SELECT 1\n" +
                "                                           FROM GSPUSERGROUP t\n" +
                "                                           WHERE t.ID IN (\n" +
                "                                                          '97f620fa-98ca-ac6b-c850-073df5a6b952',\n" +
                "                                                          '529c6a47-2dcb-bd00-6e51-5098c27e115e',\n" +
                "                                                          '4122fb58-e238-666f-8b1a-f8eaa77a89fb',\n" +
                "                                                          '6c043ba4-d1c4-0105-f159-790852889d41',\n" +
                "                                                          '0dcfde78-2f1c-533e-e2cc-2eacb7b8b990'\n" +
                "                                               )\n" +
                "                                             AND c.path LIKE t.path || '%')),\n" +
                "     res_datas as (select u.ID,\n" +
                "                          u.CODE,\n" +
                "                          u.NAME_CHS NAME,\n" +
                "                          a.TOPGROUP,\n" +
                "                          a.NAME_CHS CURGROUP,\n" +
                "                          t.NAME_CHS ORGNAME\n" +
                "                   FROM child_and_top_group a\n" +
                "                            LEFT JOIN GSPOWNERASSGROUP g ON g.GROUPID = a.ID\n" +
                "                            LEFT JOIN GSPUSER u ON u.ID = g.OWNERID\n" +
                "                            LEFT JOIN GspOrgViewTree t ON u.sysorgid = t.id\n" +
                "                   WHERE 1 = 1\n" +
                "                     AND USERTYPE = '3')\n";
    }

    private String getSql(String filterStr, int pageIndex, int pageSize) {
        int offset = (pageIndex - 1) * pageSize;
        return "select res.ID,\n" +
                "       res.CODE,\n" +
                "       res.NAME,\n" +
                "       res.topGroup,\n" +
                "       res.CURGROUP,\n" +
                "       res.ORGNAME\n" +
                "from res_datas res\n" +
                "where 1 = 1 " + filterStr + "\n" +
                "OFFSET " + offset + " ROWS FETCH NEXT " + pageSize + " ROWS ONLY";
    }

    private String getFilterCondition(EntityFilter filter) {
        String str = "";
        if (filter == null || filter.getFilterConditions() == null)
            return "";
        for (int i = 0; i < filter.getFilterConditions().size(); i++) {
            if (filter.getFilterConditions().get(i).getFilterField().equals("ID")) {
                str = str + " and res.ID NOT IN (" + filter.getFilterConditions().get(i).getValue() + ") ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("code")) {
                str = str + " and res.CODE like '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("name")) {
                str = str + " and res.NAME like '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("topGroup")) {
                str = str + " and res.TOPGROUP like '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("curGroup")) {
                str = str + " and res.CURGROUP like '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
            if (filter.getFilterConditions().get(i).getFilterField().equals("orgName")) {
                str = str + " and res.ORGNAME like '%" + filter.getFilterConditions().get(i).getValue() + "%' ";
            }
        }
        return str;
    }
}
