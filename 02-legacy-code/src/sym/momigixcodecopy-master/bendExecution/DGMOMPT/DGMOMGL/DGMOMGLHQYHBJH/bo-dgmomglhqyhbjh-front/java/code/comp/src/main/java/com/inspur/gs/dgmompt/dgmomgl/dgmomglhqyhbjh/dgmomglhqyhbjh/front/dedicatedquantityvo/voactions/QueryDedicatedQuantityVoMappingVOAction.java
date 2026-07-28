package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.dedicatedquantityvo.voactions;
import com.inspur.edp.bff.api.manager.context.DataMapperContext;
import com.inspur.edp.bff.spi.action.datamapping.DataMappingAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class QueryDedicatedQuantityVoMappingVOAction extends DataMappingAction {

	public QueryDedicatedQuantityVoMappingVOAction(DataMapperContext context){
		super(context);
	}
	@Override
	public void execute() {
		ArrayList<IEntityData> queryList = new ArrayList<IEntityData>();
		if (this.getMapContext().getSourceData().containsKey("queryResult")) {
			queryList = (ArrayList<IEntityData>) this.getMapContext().getSourceData().get("queryResult");
		}
		this.getMapContext().setTargetResult(queryList);
	}
}
