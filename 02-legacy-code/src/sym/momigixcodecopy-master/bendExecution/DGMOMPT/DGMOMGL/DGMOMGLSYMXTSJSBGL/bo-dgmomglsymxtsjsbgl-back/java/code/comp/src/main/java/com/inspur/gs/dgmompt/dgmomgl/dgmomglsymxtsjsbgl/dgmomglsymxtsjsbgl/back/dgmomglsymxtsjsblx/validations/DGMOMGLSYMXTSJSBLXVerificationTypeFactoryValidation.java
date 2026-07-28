package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.dgmomglsymxtsjsblx.validations;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.bef.spi.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.spi.action.validation.AbstractValidation;
import com.inspur.edp.bef.api.action.validation.IValidationContext;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DGMOMGLSYMXTSJSBLXVerificationTypeFactoryValidation extends AbstractValidation {
	public DGMOMGLSYMXTSJSBLXVerificationTypeFactoryValidation(IValidationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		IEntityData data = this.getData();
		String id = (String)data.getValue("ID");
		String momCategoryName = (String)data.getValue("MomCategoryName");
		String momFactory = (String)data.getValue("MomFactory");
		List<IEntityData> res;
		//按新增的逻辑去判断
		if (id==null){
			res = queryData(momCategoryName, momFactory);
			if (res.size()!=0){
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "工厂下有相同的设备类型！", null,
						ExceptionLevel.Warning, true);
			}
		}
		//按修改的逻辑去判断
		else {
			res = queryData(momCategoryName, momFactory);
			if (res.size()!=0){
				IEntityData iEntityData = res.get(0);
				String ID = (String)iEntityData.getValue("ID");
				if (!id.equals(ID)){
					throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "工厂下有相同的设备类型！", null,
							ExceptionLevel.Warning, true);
				}
			}
		}
	}


	public List<IEntityData> queryData(String momCategoryName,String momFactory){
		//==========================设备类型ConfigID
		IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.DGMOMGLSYMXTSJSBLX");
		//拼装过滤条件
		EntityFilter filter= new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<>();
		FilterCondition  filterCondition = new FilterCondition(0, "MomCategoryName", ExpressCompareType.Equal, momCategoryName, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition  filterCondition1 = new FilterCondition(0, "MomFactory", ExpressCompareType.Equal, momFactory, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition  filterCondition2 = new FilterCondition(0, "MomDataStatus", ExpressCompareType.Equal, String.valueOf(0), 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(filterCondition);
		list.add(filterCondition1);
		list.add(filterCondition2);
		filter.addFilterConditions(list);
		//获取数据
		List<IEntityData> res = lcp.query(filter);
		return res;
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}