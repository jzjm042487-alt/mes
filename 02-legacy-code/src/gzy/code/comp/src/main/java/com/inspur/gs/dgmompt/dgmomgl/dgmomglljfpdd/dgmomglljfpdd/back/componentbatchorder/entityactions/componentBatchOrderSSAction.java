package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentbatchorder.entityactions;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.RootAbstractAction;
import com.inspur.edp.bef.spi.action.AbstractAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

public class componentBatchOrderSSAction extends RootAbstractAction<VoidActionResult> {
	public componentBatchOrderSSAction(IBENodeEntityContext beContext) {
		super(beContext);
	}


	@Override
	public  void execute() {
	}
	private IEntityData getData() {
		return (IEntityData)getBEContext().getCurrentData();
	}
}