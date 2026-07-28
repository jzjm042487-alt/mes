package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.utils.LoginPersonInfo;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class queryDataVOAction extends AbstractHelpAction {

	public queryDataVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		LinkedHashMap data = (LinkedHashMap)lookupQueryParam.getCustomData();
		if( data==null ) return;
		String ckId = (String)data.get("org");
		String Sql = " SELECT  " +
				" res.ID  " +
				" FROM " +
				" ( " +
				" SELECT " +
				" w.ID, " +
				" k.MOMPHYSICALLNVENTORY, " +
				" SUM( nvl ( k.MOMPHYSICALLNVENTORY, 0 ) ) OVER ( PARTITION BY w.ID ) MOMTOTALNUMBER, " +
				" ROW_NUMBER ( ) OVER ( PARTITION BY w.ID ORDER BY w.ID ) rn  " +
				" FROM " +
				" DGMOMPTDGMOMGLLJJCKGLJCSJWH w " +
				" LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKCMX k ON w.ID = k.MOMMATERIALID  " +
				" WHERE w.MOMDATASTATE = 0 AND k.MOMDATASTATE = 0 AND w.MOMMATERIALNAME NOT LIKE '%焊丝%' AND k.MOMPHYSICALLNVENTORY > 0 " +
				" AND k.MOMWAREHOUSEID = '" + ckId + "' " +
				" ) res " +
				" WHERE res.rn = 1 " +
				" AND res.MOMTOTALNUMBER > 0 ";
		EntityFilter entityFilter1 = new EntityFilter();
		FilterCondition filterCondition = new FilterCondition(0,"ID", ExpressCompareType.In, Sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		entityFilter1.addFilterCondition(filterCondition);
		lookupQueryParam.setFilter(entityFilter1);
	}
}
