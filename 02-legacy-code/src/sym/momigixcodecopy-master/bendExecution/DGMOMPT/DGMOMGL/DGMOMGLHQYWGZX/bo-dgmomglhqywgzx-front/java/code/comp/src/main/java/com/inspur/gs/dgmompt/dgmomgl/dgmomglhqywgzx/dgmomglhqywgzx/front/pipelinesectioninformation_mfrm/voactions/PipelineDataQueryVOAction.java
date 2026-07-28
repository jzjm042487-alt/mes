package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.voactions;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.FilterCondition;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class PipelineDataQueryVOAction extends AbstractQueryAction {

	private IBqlExecuter bqlExecuter;

	public IBqlExecuter getBqlExecuter() {
		if (this.bqlExecuter == null)
			this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
		return this.bqlExecuter;
	}

	public PipelineDataQueryVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		EntityFilter filter = getQueryContext().getFilter();
		ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
		String holeComponentNumber = filterConditions.get(0).getValue().toString();
		IBqlExecuter iBqlExecuter = getBqlExecuter();
		iBqlExecuter.getOptions().setOptionType(OptionType.ExecuteBql);
		List refEntityIDs = new ArrayList<>();
		//派工单明细beId
		refEntityIDs.add("018220d8-3684-4e02-bc85-8b0043938394");
		//派工单
		refEntityIDs.add("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
		//落料单弯管表
		refEntityIDs.add("797fe1e0-1500-4ae5-8b3e-a1ec70177f52");
		String dataBql = " SELECT " +
				"  d.MOMPARTDRAWINGNO, " +
				"  d.MOMBENDDRAWINGNO, " +
				"  d.MOMREQUIREDLENGTH, " +
				"  d.MOMREQUIREDNUMBER  " +
				"FROM " +
				"  DGMOMGLLXLLD.DGMOMGLLXLLDWG d  " +
				"WHERE " +
				"  d.MOMHOLEASSEMBLYNO LIKE '"+holeComponentNumber+"'";
		ArrayList queryList = null;
		List list = iBqlExecuter.executeSelectStatement(dataBql, refEntityIDs);
		queryList = (ArrayList) convert(list);//将查询结果转成相应的结构
		HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
		resultMap.put("queryresult", queryList);
		setResult(resultMap);//将结果集放到相应的上下文中
	}

	/**
	 * 构造页面数据模型
	 * @param list
	 * @return
	 */
	public List convert(List list) {
		ArrayList<IEntityData> queryResultList = new ArrayList<IEntityData>();
		for (Object data : list) {
			DynamicResultRow item = (DynamicResultRow) data;
			List columnValue = item.getValues();
			int index = 0;
			IEntityData engineRootData = getContext().getBffManager().createData();
			//关联字段赋值
			AssociationInfo wgAssociationInfo = new AssociationInfo();
			//零件图号
			if(columnValue.get(index)==null){
				wgAssociationInfo.setValue("elBowId_MomComponentDrawingNo", "");
			}else{
				wgAssociationInfo.setValue("elBowId_MomComponentDrawingNo", columnValue.get(index).toString());
			}
			index++;
			//弯管图号
			if(columnValue.get(index)==null){
				wgAssociationInfo.setValue("elBowId_MomBendDrawingNo", "");
			}else{
				wgAssociationInfo.setValue("elBowId_MomBendDrawingNo", columnValue.get(index).toString());
			}
			index++;
			//需求长度
			if(columnValue.get(index)==null){
				wgAssociationInfo.setValue("elBowId_MomRequiredLength", "");
			}else{
				wgAssociationInfo.setValue("elBowId_MomRequiredLength", columnValue.get(index).toString());
			}
			index++;
			//需求数量
			if(columnValue.get(index)==null){
				wgAssociationInfo.setValue("elBowId_MomRequiredNumber", "");
			}else{
				wgAssociationInfo.setValue("elBowId_MomRequiredNumber", columnValue.get(index).toString());
			}
			index++;
			engineRootData.setValue("elBowId", wgAssociationInfo);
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
}
