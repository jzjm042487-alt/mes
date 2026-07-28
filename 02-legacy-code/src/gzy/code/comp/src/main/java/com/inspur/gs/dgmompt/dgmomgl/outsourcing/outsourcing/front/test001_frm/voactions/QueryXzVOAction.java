package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.test001_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AfterQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class QueryXzVOAction extends AfterQueryAction {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public QueryXzVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        ArrayList<IEntityData> filteredQueryResult = this.getQueryContext().getQueryResult();
        if (CollectionUtils.isEmpty(filteredQueryResult)) {
            return;
        }
        Iterator<IEntityData> iterator = filteredQueryResult.iterator();
        String currentApproverSql = "select t.PARTICIPANTNAME currentApprover from GSPWFRUWORKITEM t where t.isDeleted = '0' and (t.processInstanceId = (select PROCESSINSTANCE from DGMOMPTOUTSOURCINGPLAN where id = '%s') or t.rootProcInstId = (select PROCESSINSTANCE from DGMOMPTOUTSOURCINGPLAN where id = '%s')) and t.STATE = '2'";
        String workItemIdSql = "select t.id id from GSPWFRUWORKITEM t where t.isDeleted = '0' and (t.processInstanceId = (select PROCESSINSTANCE from DGMOMPTOUTSOURCINGPLAN where id = '%s') or t.rootProcInstId = (select PROCESSINSTANCE from DGMOMPTOUTSOURCINGPLAN where id = '%s')) and t.PARTICIPANT = '"+ CAFContext.current.getUserId() +"' and t.state = 2 and ROWNUM = 1";
        while (iterator.hasNext()) {
            IEntityData next = iterator.next();
            String id = next.getID();
            String outSourcingFactory = (String)next.getValue("outSourcingFactory");
            outSourcingFactory = StringUtils.isBlank(outSourcingFactory) ? "" : outSourcingFactory;
            List<String> outs = new ArrayList<>();
            List<String> currentApprovers = new ArrayList<>();
            List<String> workItemIds = new ArrayList<>();
            String sql = "select OUTSOURCINGFACTORY as out from DGMOMPTOUTSOURCINGDATA where PARENTID = '" + id + "'";
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(sql);
            if (!CollectionUtils.isEmpty(resultRows)) {
                resultRows.forEach(dynamicResultRow -> {
                    List<String> columnNames = dynamicResultRow.get_columnNames();
                    if (!CollectionUtils.isEmpty(columnNames)) {
                        for (String columnName : columnNames) {
                            String outStr = (String) dynamicResultRow.get(columnName);
                            if (StringUtils.isNotBlank(outStr)) {
                                outs.add((String) dynamicResultRow.get(columnName));
                            }
                        }
                    }
                });
            }
            String osfs = outs.isEmpty() ? "" : outs.stream().flatMap(y -> Stream.of(y.split(","))).distinct().collect(Collectors.joining(","));
            if (StringUtils.isNotBlank(osfs) && osfs.length() != outSourcingFactory.length()) {
                String usql = "update DGMOMPTOUTSOURCINGPLAN set outSourcingFactory = '"+ osfs +"' where id = '"+id+"'";
                int i = getBqlExecuter().executeBqlStatement(usql);
            }
            next.setValue("outSourcingFactoryBy", osfs);

            List<DynamicResultRow> currentApproverResultRows = getBqlExecuter().executeSelectStatement(String.format(currentApproverSql,id,id));
            if (!CollectionUtils.isEmpty(currentApproverResultRows)) {
                currentApproverResultRows.forEach(dynamicResultRow -> {
                    List<String> columnNames = dynamicResultRow.get_columnNames();
                    if (!CollectionUtils.isEmpty(columnNames)) {
                        for (String columnName : columnNames) {
                            String outStr = (String) dynamicResultRow.get(columnName);
                            if (StringUtils.isNotBlank(outStr)) {
                                currentApprovers.add((String) dynamicResultRow.get(columnName));
                            }
                        }
                    }
                });
            }

            List<DynamicResultRow> workItemIdResultRows = getBqlExecuter().executeSelectStatement(String.format(workItemIdSql,id,id));
            if (!CollectionUtils.isEmpty(workItemIdResultRows)) {
                workItemIdResultRows.forEach(dynamicResultRow -> {
                    List<String> columnNames = dynamicResultRow.get_columnNames();
                    if (!CollectionUtils.isEmpty(columnNames)) {
                        for (String columnName : columnNames) {
                            String outStr = (String) dynamicResultRow.get(columnName);
                            if (StringUtils.isNotBlank(outStr)) {
                                workItemIds.add((String) dynamicResultRow.get(columnName));
                            }
                        }
                    }
                });
            }
            next.setValue("currentApprover", currentApprovers.stream().collect(Collectors.joining(",")));
            next.setValue("workItemId", workItemIds.isEmpty() ? "" : workItemIds.get(0));
        }
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
    }
}
