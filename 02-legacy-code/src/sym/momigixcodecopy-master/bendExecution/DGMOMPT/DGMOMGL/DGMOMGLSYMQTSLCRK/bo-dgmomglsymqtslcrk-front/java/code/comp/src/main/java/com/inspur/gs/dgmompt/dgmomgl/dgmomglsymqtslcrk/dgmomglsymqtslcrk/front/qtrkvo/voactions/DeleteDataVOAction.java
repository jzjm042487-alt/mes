package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qtrkvo.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.DeleteChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DeleteDataVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] mainIds;

    public DeleteDataVOAction(String[] mainIds) {

        this.mainIds = mainIds;
    }

    @Override
    public void execute() {
        if (mainIds == null || mainIds.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要删除的数据!", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp slLcp = iLcpFactory.createLcpByBEId("e9f11515-8d28-41c0-b152-5ae1d87826cf");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> mainList = Arrays.stream(mainIds).distinct().collect(Collectors.toList());
            for (String mainId : mainList) {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                mainChange.getPropertyChanges().put("MomDataState", true);
                IEntityData mainData = slLcp.retrieve(mainId).getData();
                for (IEntityData child : mainData.getChilds().get("LJSLCRKMX")) {
                    ModifyChangeDetail detail = new ModifyChangeDetail(child.getID());
                    detail.getPropertyChanges().put("MomDataState", "1");
                    mainChange.addChildChangeSet("LJSLCRKMX", detail);
                }
                slLcp.modify(mainChange);
            }
            slLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "删除失败!" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
