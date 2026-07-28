package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomglljgpjgdjgl_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

import java.util.ArrayList;

public class batchdeleteVOAction extends AbstractFSAction<VoidActionResult> {

	private String id;
	private String[] ids;
	public batchdeleteVOAction(String id,String[] ids) {

		this.id = id;
		this.ids = ids;
	}
	@Override
	public void execute() {
		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGPJGDJ");
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("DGMOMGLLJJCSJJGDJMX");
		ArrayList<String> list2= new ArrayList<>();
		list2.add(id);
		ArrayList<String> list3 = new ArrayList<>();
		for (String cid:ids){
			list3.add(cid);
		}
		lcp1.deleteChild(list1,list2,list3);
		lcp1.save();
	}
}
