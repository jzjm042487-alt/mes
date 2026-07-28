package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglsymbzglglyhform_frm.voactions;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import com.inspur.edp.commonmodel.engine.api.data.AssociationInfo;
import lombok.SneakyThrows;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AddEmployeesVOAction extends AbstractFSAction<String> {

	private String employeeIds;
	private String actId;
	public AddEmployeesVOAction(String employeeIds,String actId) {
		this.employeeIds = employeeIds;
		this.actId = actId;
	}
	@SneakyThrows
	@Override
	public void execute() {
		if (actId==null){
			throw new Exception("请选中主表数据后再操作！");
		}
		//获取用户BE的Lcp
		IStandardLcp lcpGspUser = LcpFactoryManagerUtils.createLcp("GspUser");
		//GspUser为系统用户BE的javaconfigid
		//获取活动管理BE的Lcp，createLcp参数为自己BE的javaconfigid
		IStandardLcp LcpAct = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYBZGL");
		//组织过滤条件，查询选择的活动参与者的人员信息
		EntityFilter filter = new EntityFilter();
		ArrayList<FilterCondition> conditions = new ArrayList<>();
		String userids2 = null;
		if (employeeIds!=null){
			userids2 = employeeIds.trim().replace(",", "\r\n");
		}
		FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, userids2, 0, ExpressRelationType.Empty, ExpressValueType.Value);
		conditions.add(condition);
		filter.addFilterConditions(conditions);
		//根据id取到用户相关信息
		List<IEntityData> employeeList = lcpGspUser.query(filter);
		//根据班组管理主表数据id下的子表信息
		Iterator<IEntityData> testActArrayEmpIterator = LcpAct.retrieve(this.actId).getData().getChilds().get("AboutUsers").iterator();
		List<String> idList = new ArrayList<>();
		while (testActArrayEmpIterator.hasNext()) {
			IEntityData item = testActArrayEmpIterator.next();
			//MomEmployeeID为子表关联人员字段
			idList.add(((AssociationInfo) (item.getValue("MomEmployeeID"))).getValue("MomEmployeeID").toString());
		}
		for (IEntityData item : employeeList) {
			boolean containsUser = idList.contains(item.getID());
			if (containsUser) continue;
			//组织retrieveDefaultChild方法所需要的参数;
			ArrayList<String> codes = new ArrayList<String>();
			//ActEmployee为BE子对象（活动参与者）的编号，子对象编号参数
			codes.add("AboutUsers");
			ArrayList<String> parentIds = new ArrayList<>();//父级id参数
			parentIds.add(this.actId);
			//新增一条子表数据
			IEntityData subdetail = LcpAct.retrieveDefaultChild(codes, parentIds);
			//新增后通过变更集进行子表字段的赋值处理
			ModifyChangeDetail change = new ModifyChangeDetail(actId);
			//处理子表变更
			ModifyChangeDetail childChange = new ModifyChangeDetail(subdetail.getID());//子表变更集
			//子表中的关联字段处理和赋值
			AssoInfoBase employeeInfo = (AssoInfoBase) ((IValuesContainer) subdetail).createValue("MomEmployeeID");
			employeeInfo.setValue("MomEmployeeID", item.getValue("ID"));
			employeeInfo.setValue("MomEmployeeID_Name", item.getValue("Name"));
			employeeInfo.setValue("MomEmployeeID_Code", item.getValue("Code"));
			childChange.getPropertyChanges().put("MomEmployeeID", employeeInfo);
			change.addChildChangeSet("AboutUsers", childChange);
			LcpAct.modify(change);
			//LcpAct.save();
			// 如果需要提交变更集，直接存到数据库，则save,因为是子表新增，表单上还需要点保存按钮，此处不做save处理
		}
	}
}
