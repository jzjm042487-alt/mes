package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import io.iec.edp.caf.boot.context.CAFContext;

import java.util.HashMap;
import java.util.Map;

public class GetDefaultLoginInfoVOAction extends AbstractFSAction<Object> {

	public GetDefaultLoginInfoVOAction() {

	}
	@Override
	public void execute() {
		String userName = CAFContext.current.getCurrentSession().getUserName();
		String userId = CAFContext.current.getCurrentSession().getUserId();
		Map<String, String> map = new HashMap<>();
		map.put("userId",userId);
		map.put("userName",userName);
		setResult(map);
	}
}
