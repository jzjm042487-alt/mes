package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.issuereporting_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.issuereporting_frm.dto.IssueReporting;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod.PublicMethod;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;
import java.util.HashMap;

public class InsOrUpdateDataVOAction extends AbstractFSAction<IEntityData> {
    //    private static final String DGMOMGLLJWTSB = "com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJWTSB";
    private IssueReporting issueReporting;

    public InsOrUpdateDataVOAction(IssueReporting issueReporting) {

        this.issueReporting = issueReporting;
    }

    @Override
    public void execute() {
        PublicMethod.executeInTransaction(() -> {
            IStandardLcp slLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJWTSB.getValue());
//            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            ModifyChangeDetail detail = null;
            if (StringUtils.isNotEmpty(issueReporting.getId())) {
                detail = new ModifyChangeDetail(issueReporting.getId());
            } else {
                IEntityData mainData = slLcp.retrieveDefault();
                detail = new ModifyChangeDetail(mainData.getID());
            }
            HashMap<String, Object> changes = detail.getPropertyChanges();
//		AssociationInfo info = new AssociationInfo();
//		info.setValue("Workshopld", issueReporting.getWorkshopld());
            changes.put("Workshopld", issueReporting.getWorkshopld());
            changes.put("MomIssueStatus", issueReporting.getMomIssueStatus());
            changes.put("MomQuestionNumber", issueReporting.getMomQuestionNumber());
            changes.put("MomProblemDescription", issueReporting.getMomProblemDescription());
            AssociationInfo momProposer = new AssociationInfo();
            momProposer.setValue("MomProposer", issueReporting.getMomProposer());
            changes.put("MomProposer", momProposer);
            changes.put("MomAcceptanceComments", issueReporting.getMomAcceptanceComments());
            AssociationInfo momAssignee = new AssociationInfo();
            momAssignee.setValue("MomAssignee", issueReporting.getMomAssignee());
            changes.put("MomAssignee", momAssignee);
            if (ObjectUtils.isNotEmpty(issueReporting.getMomAcceptanceTime()))
                changes.put("MomAcceptanceTime", issueReporting.getMomAcceptanceTime());
            if (ObjectUtils.isNotEmpty(issueReporting.getMomAllocateTime()))
                changes.put("MomAllocateTime", issueReporting.getMomAllocateTime());
            changes.put("MomDataState", false);
            if (ObjectUtils.isNotEmpty(issueReporting.getMomSubmitTime()))
                changes.put("MomSubmitTime", issueReporting.getMomSubmitTime());
            AssociationInfo momSubmitter = new AssociationInfo();
            momSubmitter.setValue("MomSubmitter", issueReporting.getMomProposer());
            changes.put("MomSubmitter", momSubmitter);
            AssociationInfo momRespondent = new AssociationInfo();
            momRespondent.setValue("MomRespondent", issueReporting.getMomRespondent());
            changes.put("MomRespondent", momRespondent);
            if (ObjectUtils.isNotEmpty(issueReporting.getMomReplyContent()))
                changes.put("MomReplyTime", issueReporting.getMomReplyTime());
            changes.put("MomReplyContent", issueReporting.getMomReplyContent());
            AssociationInfo momInspector = new AssociationInfo();
            momInspector.setValue("MomInspector", issueReporting.getMomInspector());
            changes.put("MomInspector", momInspector);
            ValueObjModifyChangeDetail FilesInfoChange = new ValueObjModifyChangeDetail();
            FilesInfoChange.getPropertyChanges().put("AttachmentId", issueReporting.getAttachmentId());
            FilesInfoChange.getPropertyChanges().put("FileName", issueReporting.getFileName());
            FilesInfoChange.getPropertyChanges().put("FileSize", issueReporting.getFileSize());
            FilesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());
            changes.put("MomAttachment", FilesInfoChange);
            slLcp.modify(detail);
            slLcp.save();
        });

    }
}
