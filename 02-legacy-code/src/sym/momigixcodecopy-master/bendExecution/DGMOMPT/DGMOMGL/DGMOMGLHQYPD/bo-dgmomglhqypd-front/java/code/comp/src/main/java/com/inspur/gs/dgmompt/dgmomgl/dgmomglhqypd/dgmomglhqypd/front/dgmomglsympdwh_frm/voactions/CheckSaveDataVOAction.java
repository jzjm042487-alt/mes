package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdwh_frm.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.List;
/**
 * 新增盘点任务前校验是否有相同仓库并且未盘点完成的数据
 */
public class CheckSaveDataVOAction extends AbstractFSAction<VoidActionResult> {

	//仓库id
	private String ckId;
	public CheckSaveDataVOAction(String ckId) {

		this.ckId = ckId;
	}
	@Override
	public void execute() {
		EntityFilter filter = new EntityFilter();
		ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
		FilterCondition condition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		list.add(condition1);
		filter.setFilterConditions(list);
		List<IEntityData> pdMainDatas = this.getLcp().query(filter);
		if(pdMainDatas.size()>0){
			for(IEntityData pdData : pdMainDatas){
				if (!pdData.getValue("MomInventoryState").toString().equals("2")){
					throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "此仓库下有未完成的盘点任务，请盘点完再新增!", null,
							ExceptionLevel.Warning, true);
				}
			}
		}
	}
}
