package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;
import cn.hutool.http.HttpRequest;
import com.inspur.edp.bff.spi.action.retrievedefault.AfterRetrieveDefaultAction;
import com.inspur.edp.bff.api.manager.context.RetrieveDefaultContext;

public class AddAfterVOAction extends AfterRetrieveDefaultAction {

	public AddAfterVOAction(RetrieveDefaultContext context) {
		super(context);
	}
	@Override
	public void execute() {
		String url = "http://localhost:5200/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertMenuQty/HBZXmenu/1";
		String str = HttpRequest
				.get(url)
				.header("Content-Type", "application/json")
				.header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
				.header("Accept-Language", "zh-CHS")
				.header("X-ECC-Current-Tenant", "921184")
				.header("Connection", "keep-alive")
				.header("Accept-Encoding", "gzip,deflate,br")
				.header("Accept", "*/*")
				.execute()
				.body();
	}
}
