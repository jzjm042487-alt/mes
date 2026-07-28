package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.dgmomglhqysbcn_frm.voactions;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

public class CustomSearchChildDataVOAction extends AbstractFSAction<Object> {

	private String mainId;
	public CustomSearchChildDataVOAction(String mainId) {
		this.mainId = mainId;
	}
	@Override
	public void execute() {
		RetrieveParam retrieveParam = new RetrieveParam();
		retrieveParam.setForceFromRepository(true);
		RespectiveRetrieveResult retrieve = getLcp().retrieve(mainId, retrieveParam);
		setResult(retrieve.getData());
	}
}
