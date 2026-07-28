package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.front.dgmomglcghbgzwh_frm.voactions;
import com.inspur.edp.bff.api.manager.context.RetrieveContext;
import com.inspur.edp.bff.spi.action.retrieve.AfterRetrieveAction;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;

import java.util.ArrayList;

public class AfterRtriveVOAction extends AfterRetrieveAction {

	public AfterRtriveVOAction(RetrieveContext context){
		super(context);
	}
	@Override
	public void execute() {
		//Vo检索结果，该结果是经过数据Mapping转换之后的vo数据结构
		ArrayList<IEntityData> result = getRetrieveContext().getRetrieveResult();
		//获取第一个实体数据
		IEntityData entityData = result.get(0);
		//获取库房明细数据（轮入库点数据）
		IEntityDataCollection mxCollection = entityData.getChilds().get("DGMOMGLLJJHCRJKBWSJ");
		ArrayList<String> arrIds = new ArrayList<>();
		//从库房明细对象中将库点用途为轮出库点的遍历出来赋值给库房明细（虚拟）对象中
		for(IEntityData data : mxCollection){
			String stockProp = (String)data.getValue("MomType");
			if( "1".equals(stockProp)){
				arrIds.add(data.getID());
			}
		}
		//将明细表中的轮出库点移除掉
		for(String id : arrIds){
			mxCollection.remove(id);
		}
	}
}
