package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.userconnectcard_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.data.position.Position;
import io.iec.edp.caf.sysmanager.api.manager.user.UserPositionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SaveEmployeeInfoVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String[] employees;

    public SaveEmployeeInfoVOAction(String mainId, String[] employees) {

        this.mainId = mainId;
        this.employees = employees;
    }

    @Override
    public void execute() {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            UserPositionManager positionManager = SpringBeanUtils.getBean(UserPositionManager.class);
            IStandardLcp bzLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
            IStandardLcp bzjlLcp = iLcpFactory.createLcpByBEId("d5885d7f-045a-4faf-a08e-022677892a08");
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            ArrayList<String> codes = new ArrayList<String>();
            codes.add("AboutUsers");
            ArrayList<String> parentIds = new ArrayList<>();
            parentIds.add(this.mainId);
            for (String employeeId : employees) {
                EntityFilter filter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition1 = new FilterCondition(0, "MomEmployeeID", ExpressCompareType.Equal, employeeId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(condition);
                filter.addFilterCondition(condition1);
                List<IEntityData> aboutUsers = bzLcp.query("AboutUsers", filter);
                if (!aboutUsers.isEmpty()) {
                    throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "此班组下已存在相同用户不可重复添加！", null,
                            ExceptionLevel.Warning, true);
                }
                List<Position> positions = positionManager.getPositionsByUserId(employeeId);
                String res = "";
                if (positions != null && !positions.isEmpty()) {
                    res = positions.stream().map(Position::getName).collect(Collectors.joining(","));
                }
                IEntityData data = bzLcp.retrieveDefaultChild(codes, parentIds);
                ModifyChangeDetail childChange = new ModifyChangeDetail(data.getID());
                AssociationInfo associationInfo = new AssociationInfo();
                associationInfo.setValue("MomEmployeeID", employeeId);
                childChange.getPropertyChanges().put("MomEmployeeID", associationInfo);
                childChange.getPropertyChanges().put("MomPostName", res);
                mainChange.addChildChangeSet("AboutUsers", childChange);
                bzLcp.modify(mainChange);
                IEntityData bzjlData = bzjlLcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(bzjlData.getID());
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomTeamID", mainId);
                detail.getPropertyChanges().put("MomTeamID", ass);
                detail.getPropertyChanges().put("MomType", "0");
                detail.getPropertyChanges().put("MomEmployeeID", associationInfo);
                bzjlLcp.modify(detail);
            }
            bzLcp.save();
            bzjlLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }

    }
}
