package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.dgmomglhqysbcn_frm.voactions;

import com.inspur.edp.bef.api.parameter.retrieve.RetrieveParam;
import com.inspur.edp.bff.api.manager.context.RetrieveContext;
import com.inspur.edp.bff.spi.action.retrieve.BeforeRetrieveAction;

public class SearchhqyVOAction extends BeforeRetrieveAction {

    public SearchhqyVOAction(RetrieveContext context) {
        super(context);
    }

    @Override
    public void execute() {
        RetrieveParam param = getRetrieveContext().getParam();
        if (null == param) {
            param = new RetrieveParam();
        }
        param.setForceFromRepository(true);
        getRetrieveContext().setParam(param);
    }
}
