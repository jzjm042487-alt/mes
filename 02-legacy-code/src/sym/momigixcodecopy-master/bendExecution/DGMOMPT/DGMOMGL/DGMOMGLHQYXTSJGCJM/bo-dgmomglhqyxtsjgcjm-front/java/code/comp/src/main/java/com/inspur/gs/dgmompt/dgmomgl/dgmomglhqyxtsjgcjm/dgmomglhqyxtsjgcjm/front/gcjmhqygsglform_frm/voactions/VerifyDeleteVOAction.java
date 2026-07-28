package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.front.gcjmhqygsglform_frm.voactions;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.Arrays;
import java.util.List;

public class VerifyDeleteVOAction extends AbstractFSAction<VoidActionResult> {

	private String[] ids;
	public VerifyDeleteVOAction(String[] ids) {
		this.ids = ids;
	}
	@Override
	public void execute() {
		//取到需要删除的公司数据id
		List<String> ids1 = Arrays.asList(ids);
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//通过beid获取lcp 公司管理com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMHQYGSGL
		IStandardLcp companyLcp = iLcpFactory.createLcpByBEId("5e47bf79-fec3-41fd-a648-d3d536e01f4a");
		//基地的beid
		IStandardLcp jdLcp = iLcpFactory.createLcpByBEId("a8276b13-f1bc-4a36-a414-0ed58429717a");
		for (int i = 0; i < ids1.size(); i++) {
			EntityFilter entityFilter = new EntityFilter();
			FilterCondition condition = new FilterCondition(0, "AssociatedCompony", ExpressCompareType.Equal, ids1.get(i), 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition condition1 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			entityFilter.addFilterCondition(condition);
			entityFilter.addFilterCondition(condition1);
			List<IEntityData> query = jdLcp.query(entityFilter);
			//如果当前公司id没有被基地用就直接删除
			if (query.size()!=0){
				//companyLcp.retrieve(ids1.get(i)).getData().getValue("MomCompanyName").toString()+
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", companyLcp.retrieve(ids1.get(i)).getData().getValue("MomCompanyName").toString()+",有下级数据，不可直接删除!", null,
						ExceptionLevel.Warning, true);

			}
		}
	}

}
