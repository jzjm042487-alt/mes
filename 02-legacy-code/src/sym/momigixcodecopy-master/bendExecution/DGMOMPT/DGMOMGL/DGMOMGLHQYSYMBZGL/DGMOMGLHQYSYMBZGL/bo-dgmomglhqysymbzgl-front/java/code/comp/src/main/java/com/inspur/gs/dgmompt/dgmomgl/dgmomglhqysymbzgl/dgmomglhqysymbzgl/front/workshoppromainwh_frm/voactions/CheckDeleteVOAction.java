package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.workshoppromainwh_frm.voactions;

import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;

import java.util.List;

/**
 * 删除前校验
 */
public class CheckDeleteVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] mainIds;

    public CheckDeleteVOAction(String[] mainIds) {

        this.mainIds = mainIds;
    }

    @Override
    public void execute() {
        if (mainIds.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要删除的主表是数据！", null,
                    ExceptionLevel.Warning, true);
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (String mainId : mainIds){
                EntityFilter filter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(condition);
                List<IEntityData> dgmomglcjgxwhs = this.getLcp().query("DGMOMGLCJGXWHS", filter);
                if (dgmomglcjgxwhs.size() > 0){
                    throw  new Exception("主表下存在子表数据，请先删除子表数据再试！");
                }else {
                    ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                    detail.getPropertyChanges().put("MomDataState",true);
                    this.getLcp().modify(detail);
                }
            }
            this.getLcp().save();
            tran.commit();
        }catch (Throwable e){
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }

    }
}
