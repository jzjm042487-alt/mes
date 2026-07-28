package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;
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

public class CheckHJStatusVOAction extends AbstractFSAction<VoidActionResult> {

	private String ckId;
	private String[] kqId;
	public CheckHJStatusVOAction(String ckId,String[] kqId) {

		this.ckId = ckId;
		this.kqId = kqId;
	}
	@Override
	public void execute() {
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//烘机管理的beId
		IStandardLcp hjglLcp = iLcpFactory.createLcpByBEId("cc20122f-bf7c-4be9-8773-c98af8288d9f");
		EntityFilter hjFilter = new EntityFilter();
		FilterCondition condition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition2 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.In, Arrays.asList(kqId), 0, ExpressRelationType.And, ExpressValueType.Value);
		FilterCondition condition3 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, String.valueOf(0), 0, ExpressRelationType.Empty, ExpressValueType.Value);
		hjFilter.addFilterCondition(condition1);
		hjFilter.addFilterCondition(condition2);
		hjFilter.addFilterCondition(condition3);
		List<IEntityData> hjDatas = hjglLcp.query(hjFilter);
		if (hjDatas.size() > 0) {
			for (IEntityData data : hjDatas){
				if (!data.getValue("MomDryingMachineStatus").equals("0")){
					throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "该库区下的烘机不在空闲中，暂不支持移库！", null,
							ExceptionLevel.Warning, true);
				}
			}
		}
	}
}
