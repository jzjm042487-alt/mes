package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.issuereporting_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod.PublicMethod;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;

import java.util.Arrays;

public class deleteDataVOAction extends AbstractFSAction<IEntityData> {

    private String[] ids;

    public deleteDataVOAction(String[] ids) {

        this.ids = ids;
    }

    @Override
    public void execute() {
        PublicMethod.executeInTransaction(() -> {
            IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJWTSB.getValue());
            lcp1.delete(Arrays.asList(ids));
            lcp1.save();
        });
    }
}
