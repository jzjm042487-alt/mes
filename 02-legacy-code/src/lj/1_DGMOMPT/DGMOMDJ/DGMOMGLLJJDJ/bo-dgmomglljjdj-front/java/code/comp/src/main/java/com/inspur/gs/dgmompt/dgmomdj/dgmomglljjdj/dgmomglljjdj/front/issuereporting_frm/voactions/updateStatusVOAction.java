package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.issuereporting_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod.PublicMethod;

public class updateStatusVOAction extends AbstractFSAction<VoidActionResult> {
//    private  static final String DGMOMGLLJWTSB="com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJWTSB";
    private String[] ids;
    private String status;

    public updateStatusVOAction(String[] ids, String status) {

        this.ids = ids;
        this.status = status;
    }

    @Override
    public void execute() {
        PublicMethod.executeInTransaction(() -> {
            IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJWTSB.getValue());
            for (int i=0;i< ids.length;i++){
//            getEntity(ids[i].toString()).retrieve().getData().setValue("MomIssueStatus",status);
                ModifyChangeDetail changeDetail=new ModifyChangeDetail(ids[i]);
                changeDetail.setItem("MomIssueStatus",status);
                lcp1.modify(changeDetail);
            }
            lcp1.save();
        });

    }

}
