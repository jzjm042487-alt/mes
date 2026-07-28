package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjgylx.dgmomglfgmjcsjgylx.front.dgfgmprocessroutemxz_frm.voactions;

import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.condition.advanceconditions.BqlConditionValue;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class findSsbjbbByThVOAction extends AbstractHelpAction {

    public findSsbjbbByThVOAction() {

    }

    @Override
    public void beforeHelp(LookupQueryParam lookupQueryParam) {

        Object ssbjdhhd = this.getContext().getVariableData().getValue("ssbjdhhd");
        if (ssbjdhhd != null) {
            if (ssbjdhhd.toString() != null && !ssbjdhhd.toString().equals("")) {
                EntityFilter filter = lookupQueryParam.getFilter();
                if(filter == null){
                    filter = new EntityFilter();
                }
                FilterCondition filterCondition_qc = new FilterCondition(0, "ID", ExpressCompareType.In, "", 0, ExpressRelationType.Empty, ExpressValueType.Bql);
                String sql_qc = "SELECT " +
						"  max( ID ) AS id  " +
						" FROM " +
						"  DGMOMPTDGFGMCOMPONENT  " +
						" WHERE " +
						"  ISDELETE = 0  " +
						"  AND SEQNO = '0'  " +
						"  AND DRAWING = '"+ssbjdhhd+"'  " +
						" GROUP BY " +
						"  SSBJDH, " +
						"  SSBJBB ";
                BqlConditionValue bal_qc = new BqlConditionValue(null, sql_qc);
                filterCondition_qc.setCustomConditionValue(bal_qc);
                filter.getFilterConditions().add(0, filterCondition_qc);
                lookupQueryParam.setFilter(filter);
            }

        }


    }
}
