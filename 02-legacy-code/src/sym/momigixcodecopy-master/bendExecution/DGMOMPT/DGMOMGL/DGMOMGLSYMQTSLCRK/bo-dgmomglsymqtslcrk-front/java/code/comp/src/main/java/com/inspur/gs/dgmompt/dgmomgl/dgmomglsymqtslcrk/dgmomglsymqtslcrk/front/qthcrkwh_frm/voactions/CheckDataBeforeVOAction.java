package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import com.inspur.edp.bef.api.parameter.retrieve.RetrieveParam;
import com.inspur.edp.bff.api.manager.context.RetrieveContext;
import com.inspur.edp.bff.spi.action.retrieve.BeforeRetrieveAction;

public class CheckDataBeforeVOAction extends BeforeRetrieveAction {

    public CheckDataBeforeVOAction(RetrieveContext context) {
        super(context);
    }

    @Override
    public void execute() {
        //0:复制数据
        String isCopy = (String) getContext().getVariableData().getValue("iscopy");
        if (isCopy != null && isCopy.equals("0")) {
            return;
        }
        RetrieveParam param = new RetrieveParam();
        param.setForceFromRepository(true);
        this.getRetrieveContext().setParam(param);
    }
}
