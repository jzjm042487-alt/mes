package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.front.outsourcingcomponentorder_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AfterQueryAction;
import com.inspur.edp.cef.entity.entity.IEntityData;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Iterator;

public class OutsourcingComponentOrderAQVOAction extends AfterQueryAction {

	public OutsourcingComponentOrderAQVOAction(QueryContext context){
		super(context);
	}
	@Override
	public void execute() {
		ArrayList<IEntityData> filteredQueryResult = this.getQueryContext().getQueryResult();
		if (CollectionUtils.isEmpty(filteredQueryResult)) {
			return;
		}
		Iterator<IEntityData> iterator = filteredQueryResult.iterator();
		String wsName = "";
		while (iterator.hasNext()) {
			IEntityData next = iterator.next();
			if (StringUtils.isBlank(wsName)) {
				String wsId = (String)next.getValue("MomWorkshopld");
				RespectiveRetrieveResult retrieve = getLcpC("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL").retrieve(wsId);
				IEntityData data = retrieve.getData();
				wsName = (String) data.getValue("MomFactoryShortName");
			}
			String componentGid = (String)next.getValue("componentGid");
			if (StringUtils.isNotBlank(componentGid)) {
				IStandardLcp dgFgmComponentLcp = getLcpC("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjljqd.dgmomglfgmjcsjljqd.back.DgFgmComponent");
				RespectiveRetrieveResult retrieve = dgFgmComponentLcp.retrieve(componentGid);
				if (retrieve != null) {
					IEntityData data = retrieve.getData();
					if (data != null) {
						next.setValue("unitWeight",data.getValue("SingleWeight"));
						next.setValue("weight",data.getValue("SumWeight"));
					}
				}
			}
			next.setValue("workShopName",wsName);
		}
	}

	public IStandardLcp getLcpC(String nameSpace) {
		IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
		return lcp;
	}

}
