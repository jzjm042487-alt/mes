package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjbom.dgmomglfgmjcsjbom.front.dgfgmcomponentssbjdh_hlp.voactions;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AfterQueryAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

import java.util.ArrayList;

public class DgFgmSsbjdhGshVOAction extends AfterQueryAction {

	public DgFgmSsbjdhGshVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {

		ArrayList<IEntityData> iEntityDataArrayList = getQueryContext().getQueryResult();
		for (IEntityData iEntityData : iEntityDataArrayList) {
			System.out.println(iEntityData.getValue("Ssbjdh"));
			if(iEntityData.getValue("Ssbjdh") != null){
				String[] ssbjdhs = iEntityData.getValue("Ssbjdh").toString().split("/");
				iEntityData.setValue("Ssbjdh",ssbjdhs[0]);
			}

		}


	}
}
