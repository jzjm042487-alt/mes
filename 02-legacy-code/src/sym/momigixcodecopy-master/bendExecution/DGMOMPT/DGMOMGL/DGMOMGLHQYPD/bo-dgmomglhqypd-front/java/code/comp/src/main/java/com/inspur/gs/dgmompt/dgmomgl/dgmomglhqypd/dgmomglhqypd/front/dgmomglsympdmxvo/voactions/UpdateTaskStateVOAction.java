package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdmxvo.voactions;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;

/**
 * 盘点之后更新盘点任务的状态
 */
public class UpdateTaskStateVOAction extends AbstractFSAction<VoidActionResult> {

	//是否需要更改主表状态 1:需要更改为盘点中
	private String flag;
	//主表任务id
	private String mainId;
	public UpdateTaskStateVOAction(String flag,String mainId) {

		this.flag = flag;
		this.mainId = mainId;
	}
	@Override
	public void execute() {
		if (flag.equals("1")){
			ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
			mainChange.getPropertyChanges().put("MomInventoryState", "1");
			this.getLcp().modify(mainChange);
			this.getLcp().save();
		}
	}
}
