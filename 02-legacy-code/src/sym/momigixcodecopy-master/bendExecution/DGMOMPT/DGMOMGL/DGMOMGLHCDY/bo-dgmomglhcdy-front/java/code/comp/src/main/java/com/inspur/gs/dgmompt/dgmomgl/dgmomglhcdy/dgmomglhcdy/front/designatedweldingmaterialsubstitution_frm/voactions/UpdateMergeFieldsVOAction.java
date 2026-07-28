package com.inspur.gs.dgmompt.dgmomgl.dgmomglhcdy.dgmomglhcdy.front.designatedweldingmaterialsubstitution_frm.voactions;

import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import org.springframework.transaction.annotation.Transactional;

/**
 * 更新主表合并字段
 */
public class UpdateMergeFieldsVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;

    public UpdateMergeFieldsVOAction(String mainId) {

        this.mainId = mainId;
    }

    @Transactional
    @Override
    public void execute() {
        if (mainId == null || "".equals(mainId)) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "参数不能为空！", null,
                    ExceptionLevel.Warning, true);
        }
        if (mainId.contains("/")) {
            String mId = mainId.split("/")[0];
            String canshu = mainId.split("/")[1];
            ModifyChangeDetail detail = new ModifyChangeDetail(mId);
            detail.getPropertyChanges().put("MomConcat", canshu);
            this.getLcp().modify(detail);
            this.getLcp().save();
        }
    }
}
