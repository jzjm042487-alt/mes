package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.dgmomglhqybzgl.determinations;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.spi.action.determination.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.spi.action.determination.AbstractDetermination;
import com.inspur.edp.bef.api.action.determination.IDeterminationContext;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.bef.api.action.determination.IBeforeRetrieveDtmContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.List;

public class DGMOMGLHQYBZGLVerificationTeamNameBeforeSaveDetermination extends AbstractB4SaveDetermination {
	public DGMOMGLHQYBZGLVerificationTeamNameBeforeSaveDetermination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {

		/*IEntityData data = this.getData();
		//取到页面的填的班组名称和所属工厂，工作中心
		String id = data.getValue("ID").toString();
		String momTeamName = data.getValue("MomTeamName").toString();
		String momAffFactory = data.getValue("MomAssociatedFactory").toString();
		String momAffWorkCenter = data.getValue("MomAssociatedWorkCenter").toString();
		List<IEntityData> res;
		//按新增的逻辑去判断
		if (id==null){
			res = queryData(momTeamName, momAffFactory,momAffWorkCenter);
			if (res.size()!=0){
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "工厂下有相同的班组名称！", null,
						ExceptionLevel.Warning, true);
			}
		}
		//按修改的逻辑去判断
		else {
			res = queryData(momTeamName, momAffFactory,momAffWorkCenter);
			if (res.size()!=0){
				IEntityData iEntityData = res.get(0);
				String ID = (String)iEntityData.getValue("ID");
				if (!id.equals(ID)){
					throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "工厂下有相同的班组名称！", null,
							ExceptionLevel.Warning, true);
				}
			}
		}
	}

	public List<IEntityData> queryData(String momTeamName,String momAffFactory,String momAffWorkCenter){
		//==========================班组管理ConfigID
		IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYBZGL");
		//拼装过滤条件
		EntityFilter filter= new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition  filterCondition = new FilterCondition(0, "MomTeamName", ExpressCompareType.Equal, momTeamName, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition  filterCondition1 = new FilterCondition(0, "MomAssociatedFactory", ExpressCompareType.Equal, momAffFactory, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition  filterCondition2 = new FilterCondition(0, "MomAssociatedWorkCenter", ExpressCompareType.Equal, momAffWorkCenter, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition  filterCondition3 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, String.valueOf(0), 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		list.add(filterCondition1);
		list.add(filterCondition2);
		list.add(filterCondition3);
		filter.addFilterConditions(list);
		//获取数据
		List<IEntityData> res = lcp.query(filter);
		return res;*/
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}