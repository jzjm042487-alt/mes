package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.aboutuserslist_frm.voactions;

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

public class cancleConnectVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String[] childIds;

    public cancleConnectVOAction(String mainId, String[] childIds) {

        this.mainId = mainId;
        this.childIds = childIds;
    }

    @Override
    public void execute() {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp bzLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
            IStandardLcp bzjlLcp = iLcpFactory.createLcpByBEId("d5885d7f-045a-4faf-a08e-022677892a08");
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            ArrayList<String> codes = new ArrayList<String>();
            codes.add("AboutUsers");
            ArrayList<String> parentIds = new ArrayList<>();
            parentIds.add(this.mainId);
            for (String str : childIds) {
                String mxId = str.split(",")[0];
                String employeeId = str.split(",")[1];
                ModifyChangeDetail childChange = new ModifyChangeDetail(mxId);
                childChange.getPropertyChanges().put("MomDataState", true);
                mainChange.addChildChangeSet("AboutUsers", childChange);
                bzLcp.modify(mainChange);
                IEntityData bzjlData = bzjlLcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(bzjlData.getID());
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomTeamID", mainId);
                detail.getPropertyChanges().put("MomTeamID", ass);
                detail.getPropertyChanges().put("MomType", "1");
                AssociationInfo associationInfo = new AssociationInfo();
                associationInfo.setValue("MomEmployeeID", employeeId);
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
