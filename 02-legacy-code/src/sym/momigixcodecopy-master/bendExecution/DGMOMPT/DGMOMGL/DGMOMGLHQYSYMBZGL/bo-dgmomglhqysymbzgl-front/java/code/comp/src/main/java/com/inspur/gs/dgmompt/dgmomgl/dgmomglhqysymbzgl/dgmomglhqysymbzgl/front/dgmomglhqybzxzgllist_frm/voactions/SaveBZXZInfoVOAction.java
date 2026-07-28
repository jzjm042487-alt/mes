package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

/**
 * 保存小组的班组信息
 */
public class SaveBZXZInfoVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] mainIds;
    private String teamId;

    public SaveBZXZInfoVOAction(String[] mainIds, String teamId) {

        this.mainIds = mainIds;
        this.teamId = teamId;
    }

    @Override
    public void execute() {
        if (mainIds.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要保存的数据!", null,
                    ExceptionLevel.Warning, true);
        }
        for (String mainId : mainIds) {
            ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("MomTeamGroupId",teamId);
            detail.getPropertyChanges().put("MomTeamGroupId",associationInfo);
            getLcp().modify(detail);
        }
        getLcp().save();
    }
}
