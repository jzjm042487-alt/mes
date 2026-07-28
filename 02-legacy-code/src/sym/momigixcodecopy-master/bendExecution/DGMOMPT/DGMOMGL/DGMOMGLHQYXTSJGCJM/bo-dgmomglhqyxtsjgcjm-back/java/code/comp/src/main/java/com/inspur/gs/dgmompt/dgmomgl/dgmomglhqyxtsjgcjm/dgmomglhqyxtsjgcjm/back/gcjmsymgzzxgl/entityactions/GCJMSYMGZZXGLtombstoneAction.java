package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmsymgzzxgl.entityactions;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.RootAbstractAction;
import com.inspur.edp.bef.spi.action.AbstractAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

public class GCJMSYMGZZXGLtombstoneAction extends RootAbstractAction<String> {
	private String flag;
	public GCJMSYMGZZXGLtombstoneAction(IBENodeEntityContext beContext, String flag) {
		super(beContext);
		this.flag = flag;
	}


	@Override
	public  void execute() {
	}
	private IEntityData getData() {
		return (IEntityData)getBEContext().getCurrentData();
	}
}