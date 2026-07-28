package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.balanceoutsourcingpage_frm.voactions;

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

public class ApprovalBfVOAction extends AfterQueryAction {
	private IBqlExecuter bqlExecuter;

	public IBqlExecuter getBqlExecuter() {
		if (bqlExecuter == null) {
			bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
		}
		return bqlExecuter;
	}

	public ApprovalBfVOAction(QueryContext context){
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
			List<String> currentApprovers = new ArrayList<>();
			List<String> workItemIds = new ArrayList<>();
			getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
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

			List<DynamicResultRow> workItemIdRows = getBqlExecuter().executeSelectStatement(String.format(workItemIdSql,id,id));
			if (!CollectionUtils.isEmpty(workItemIdRows)) {
				workItemIdRows.forEach(dynamicResultRow -> {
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
