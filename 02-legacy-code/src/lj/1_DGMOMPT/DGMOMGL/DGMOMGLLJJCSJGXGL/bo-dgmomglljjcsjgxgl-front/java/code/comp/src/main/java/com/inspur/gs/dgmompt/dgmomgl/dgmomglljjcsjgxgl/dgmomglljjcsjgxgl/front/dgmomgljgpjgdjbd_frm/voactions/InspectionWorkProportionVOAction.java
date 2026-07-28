package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomgljgpjgdjbd_frm.voactions;
import com.inspur.edp.bff.spi.action.save.BeforeSaveAction;
import com.inspur.edp.bff.api.manager.context.SaveContext;

public class InspectionWorkProportionVOAction extends BeforeSaveAction {

	public InspectionWorkProportionVOAction(SaveContext context) {
		super(context);
	}
	@Override
	public void execute() {
		getContext();
	}
}
