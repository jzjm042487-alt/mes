package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.majorprocessesmanagevo.voactions;
import com.inspur.edp.bff.api.manager.context.DataMapperContext;
import com.inspur.edp.bff.spi.action.datamapping.DataMappingAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class QueryDataMappingVOAction extends DataMappingAction {

	public QueryDataMappingVOAction(DataMapperContext context){
		super(context);
	}
	@Override
	public void execute() {
		ArrayList<IEntityData> entityData=new ArrayList<>();
		if(getMapContext().getSourceData().containsKey("queryResult")){
			entityData=(ArrayList<IEntityData>)getMapContext().getSourceData().get("queryResult");
			getMapContext().setTargetResult(entityData);
		}
	}
}
