package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.jzdjdybd_frm.voactions;
import com.inspur.edp.bff.spi.action.save.BeforeSaveAction;
import com.inspur.edp.bff.api.manager.context.SaveContext;

public class saveVOAction extends BeforeSaveAction {

	public saveVOAction(SaveContext context) {
		super(context);
	}
	@Override
	public void execute() {
		  getContext().getVariableData();
	}
}
