package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingpwd.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;

import java.util.*;

public class PdwDoingVOAction extends AbstractQueryAction {

	public PdwDoingVOAction(QueryContext context){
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
		IBqlExecuter iBqlExecuter = getBqlExecuter();

		EntityFilter filter = getQueryContext().getFilter();
		String paramJn = "";
		if (filter.getFilterConditions().size() > 0) {
			FilterCondition condition = filter.getFilterConditions().get(0);
			paramJn = condition.getValue();
		}
		String bql = "select distinct MOMJOBNUMBER jobNumber,MOMPARTSDRAWINGNUMBER partsDrawingNumber from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL where  HASDELETED = '0' ";
		if (StringUtils.isNotBlank(paramJn)) {
			bql += " and MOMPARTSDRAWINGNUMBER like '%"+ paramJn +"%' ";
		}
		bql += " order by MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER ";

		List<DynamicResultRow> resultRows = iBqlExecuter.executeSelectStatement(bql, Arrays.asList("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b"));
		for (int i = 0; i < resultRows.size(); i++) {
			IEntityData engineRootData = getContext().getBffManager().createData();
			DynamicResultRow resultRow = resultRows.get(i);
			engineRootData.setValue("ID", i);
			engineRootData.setValue("jobNumber",resultRow.get("jobNumber"));
			engineRootData.setValue("partsDrawingNumber",resultRow.get("partsDrawingNumber"));
//			engineRootData.setValue("jnAndPwd",resultRow.get("jobNumber") + "-" + resultRow.get("partsDrawingNumber"));
			queryResultList.add(engineRootData);
		}
		HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
		resultMap.put("queryresult", queryResultList);
		setResult(resultMap);
	}
}
