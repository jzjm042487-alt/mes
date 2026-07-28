package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingdataeditpage_frm.voactions;
import com.inspur.edp.bff.spi.action.delete.AfterDeleteAction;
import com.inspur.edp.bff.api.manager.context.DeleteContext;

public class DelAVOAction extends AfterDeleteAction {

	public DelAVOAction(DeleteContext context) {
		super(context);
	}
	@Override
	public void execute() {
		System.out.println();
	}
}
