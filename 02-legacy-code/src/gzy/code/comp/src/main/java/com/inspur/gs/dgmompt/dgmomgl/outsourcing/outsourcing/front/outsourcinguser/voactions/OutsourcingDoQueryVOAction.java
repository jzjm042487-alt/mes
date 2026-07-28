package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcinguser.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OutsourcingDoQueryVOAction extends AbstractQueryAction {

	public OutsourcingDoQueryVOAction(QueryContext context){
		super(context);
	}

	private IBqlExecuter bqlExecuter;

	public IBqlExecuter getBqlExecuter() {
		if (bqlExecuter == null) {
			bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
		}
		return bqlExecuter;
	}

	@Override
	public void execute() {
		ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
		String sql = "select bz.id id,bz.MOMTEAMNAME teamName from DGMOMPTDGMOMGLHQYBZGL bz where bz.MOMTEAMNAME like '外协%'";
		String userSql = "select gu.id id,gu.CODE userCode,gu.NAME_CHS userName from DGMOMPTABOUTUSERS au,GspUser gu where au.MOMEMPLOYEEID = gu.id and au.PARENTID = '%s'";
		List<DynamicResultRow> resultRows = sqlQueryWithDynamicResultRow(sql);
		for (int i = 0; i < resultRows.size(); i++) {
			IEntityData engineRootData = getContext().getBffManager().createData();
			DynamicResultRow resultRow = resultRows.get(i);
			String id = (String)resultRow.get("id");
			engineRootData.setValue("ID", id);
			engineRootData.setValue("teamName",resultRow.get("teamName"));

			List<DynamicResultRow> userResultRows = sqlQueryWithDynamicResultRow(String.format(userSql, id));
			if (!CollectionUtils.isEmpty(userResultRows)) {
				ArrayList<IEntityData> userResultList = new ArrayList<IEntityData>();
				for (DynamicResultRow userResultRow : userResultRows) {
					IEntityData subUser = (IEntityData)engineRootData.createChild("SubUser");
					subUser.setValue("ID",userResultRow.get("id"));
					subUser.setValue("userCode",userResultRow.get("userCode"));
					subUser.setValue("userName",userResultRow.get("userName"));
					userResultList.add(subUser);
				}
				engineRootData.mergeChildData("SubUser",userResultList);
			}
			queryResultList.add(engineRootData);
		}
		HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
		resultMap.put("queryresult", queryResultList);
		setResult(resultMap);
	}

	public List<DynamicResultRow> sqlQueryWithDynamicResultRow(String sql) {
		OptionType optionType = getBqlExecuter().getOptions().getOptionType();
		getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
		List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(sql);
		getBqlExecuter().getOptions().setOptionType(optionType);
		return resultRows;
	}
}
