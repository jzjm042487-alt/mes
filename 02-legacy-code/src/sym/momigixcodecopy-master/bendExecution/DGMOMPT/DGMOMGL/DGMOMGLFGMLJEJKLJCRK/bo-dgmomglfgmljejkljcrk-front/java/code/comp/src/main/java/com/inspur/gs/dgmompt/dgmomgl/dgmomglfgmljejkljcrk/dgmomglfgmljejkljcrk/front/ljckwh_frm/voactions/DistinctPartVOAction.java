package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljckwh_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

public class DistinctPartVOAction extends AbstractHelpAction {

    public DistinctPartVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {
        //仓库id
        String ckId = (String) this.getContext().getVariableData().getValue("momstoreidck");
        EntityFilter filter = new EntityFilter();
        String bqlStatement = " SELECT " +
                " a.ID " +
                " FROM ( " +
                "    SELECT t.ID,t.MOMPRODUCTIONPLAN,g.MOMJOBNUMBER,g.MOMPARTSDRAWINGNUMBER,g.MOMPARTSDRAWINGNAME,ROW_NUMBER() OVER(PARTITION BY MOMPRODUCTIONPLAN,MOMWAREHOUSEID ORDER BY MOMPRODUCTIONPLAN,MOMWAREHOUSEID) AS rn " +
                "    FROM DGMOMPTDGMOMGLSYMLJCRKBB  t " +
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL g ON t.MOMPRODUCTIONPLAN = g.ID " +
                "    WHERE g.HASDELETED = 0 AND t.MOMWAREHOUSEID = '" + ckId + "' and t.CURRENTINVENTORY > 0 " +
                ") a WHERE rn = 1 ";
        FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, bqlStatement, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter.addFilterCondition(condition);
        lookupQueryParam.setFilter(filter);
    }
}
