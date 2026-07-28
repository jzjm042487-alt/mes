package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljbbck_hlp.voactions;
import com.inspur.edp.bff.api.manager.context.DataMapperContext;
import com.inspur.edp.bff.spi.action.datamapping.DataMappingAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class BBQueryDataMappingVOAction extends DataMappingAction {

	public BBQueryDataMappingVOAction(DataMapperContext context){
		super(context);
	}
	@Override
	public void execute() {
		ArrayList<IEntityData> queryList = new ArrayList<IEntityData>();
		if (this.getMapContext().getSourceData().containsKey("queryresult")) {
			queryList = (ArrayList<IEntityData>) this.getMapContext().getSourceData().get("queryresult");
		}
		this.getMapContext().setTargetResult(queryList);
	}
}
