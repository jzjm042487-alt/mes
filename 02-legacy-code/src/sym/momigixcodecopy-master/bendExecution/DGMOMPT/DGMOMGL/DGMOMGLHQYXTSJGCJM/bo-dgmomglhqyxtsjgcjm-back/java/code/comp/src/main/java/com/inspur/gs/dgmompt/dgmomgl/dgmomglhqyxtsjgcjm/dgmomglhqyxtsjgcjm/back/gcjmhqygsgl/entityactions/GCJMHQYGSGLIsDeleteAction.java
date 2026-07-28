package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmhqygsgl.entityactions;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.RootAbstractAction;
import com.inspur.edp.bef.spi.action.AbstractAction;
import com.inspur.edp.cef.entity.entity.IEntityData;

public class GCJMHQYGSGLIsDeleteAction extends RootAbstractAction<String> {
	private String flag;
	public GCJMHQYGSGLIsDeleteAction(IBENodeEntityContext beContext, String flag) {
		super(beContext);
		this.flag = flag;
	}


	@Override
	public  void execute() {
		IEntityData data=this.getData();
		if(flag.equals("1")){
			data.setValue("MomDataState",1);
		}
	}
	private IEntityData getData() {
		return (IEntityData)getBEContext().getCurrentData();
	}
}