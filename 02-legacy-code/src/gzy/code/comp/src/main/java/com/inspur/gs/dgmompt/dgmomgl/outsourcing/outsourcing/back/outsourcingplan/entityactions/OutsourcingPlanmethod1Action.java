package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outsourcingplan.entityactions;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.RootAbstractAction;
import com.inspur.edp.bef.spi.action.AbstractAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

public class OutsourcingPlanmethod1Action extends RootAbstractAction<VoidActionResult> {
	public OutsourcingPlanmethod1Action(IBENodeEntityContext beContext) {
		super(beContext);
	}


	@Override
	public  void execute() {
	}
	private IEntityData getData() {
		return (IEntityData)getBEContext().getCurrentData();
	}
}