package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.voactions;
import com.inspur.edp.bff.api.manager.context.DataMapperContext;
import com.inspur.edp.bff.spi.action.datamapping.DataMappingAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class PipelineDataMappingVOAction extends DataMappingAction {

	public PipelineDataMappingVOAction(DataMapperContext context){
		super(context);
	}
	@Override
	public void execute() {
		ArrayList<IEntityData> entityData=new ArrayList<>();
		if(getMapContext().getSourceData().containsKey("queryresult")){
			entityData=(ArrayList<IEntityData>)getMapContext().getSourceData().get("queryresult");
		}
		getMapContext().setTargetResult(entityData);
	}
}
