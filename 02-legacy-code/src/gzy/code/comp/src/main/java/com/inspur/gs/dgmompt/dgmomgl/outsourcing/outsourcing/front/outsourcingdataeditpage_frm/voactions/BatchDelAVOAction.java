package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingdataeditpage_frm.voactions;

import com.inspur.edp.bff.spi.action.multidelete.AfterMultiDeleteAction;
import com.inspur.edp.bff.api.manager.context.DeleteContext;

public class BatchDelAVOAction extends AfterMultiDeleteAction {

    public BatchDelAVOAction(DeleteContext context) {
        super(context);
    }

    @Override
    public void execute() {
        System.out.println();
    }
}
