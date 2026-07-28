package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.dgmomglclfscgl.entityactions;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.RootAbstractAction;
import com.inspur.edp.bef.spi.action.AbstractAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

public class DGMOMGLCLFSCGLdistributeAction extends RootAbstractAction<String> {
	private String id;
	public DGMOMGLCLFSCGLdistributeAction(IBENodeEntityContext beContext, String id) {
		super(beContext);
		this.id = id;
	}


	@Override
	public  void execute() {
		IEntityData data=this.getData();
		if (!id.equals(null)){
			data.setValue("momOrderStatus","2");
		}
	}
	private IEntityData getData() {
		return (IEntityData)getBEContext().getCurrentData();
	}
}