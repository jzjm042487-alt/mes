package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglhqypdmxform_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

/**
 * 盘点后更新主表状态为盘点中
 */
public class updateStateVOAction extends AbstractFSAction<VoidActionResult> {

	private String mainId;
	public updateStateVOAction(String mainId) {

		this.mainId = mainId;
	}
	@Override
	public void execute() {
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//库存明细的beId
		IStandardLcp pdLcp = iLcpFactory.createLcpByBEId("835543ac-6e7c-4a1f-8e6e-1b01008eb701");
		if (mainId == null || "".equals(mainId)){
			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "盘点任务id不能为空!", null,
					ExceptionLevel.Warning, true);
		}
		ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
		mainChange.getPropertyChanges().put("MomInventoryState","1");
		pdLcp.modify(mainChange);
		pdLcp.save();
	}
}
