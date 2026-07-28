package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.RetrieveFilter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchiving;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchivingAttachment;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchivingDetail;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod.PublicMethod;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import lombok.val;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.*;

public class InsOrUpdateDataVOAction extends AbstractFSAction<IEntityData> {

    private PartBuildArchiving partBuildArchiving;

    public InsOrUpdateDataVOAction(PartBuildArchiving partBuildArchiving) {

        this.partBuildArchiving = partBuildArchiving;
    }

    @Override
    public void execute() {

        PublicMethod.executeInTransaction(() -> {
            IStandardLcp gdLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJGD.getValue());
            if (ObjectUtils.isEmpty(partBuildArchiving)) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "数据为空", null, ExceptionLevel.Warning, true);
            }

            if (StringUtils.isEmpty(partBuildArchiving.getMomStatus()) ||
                    StringUtils.isEmpty(partBuildArchiving.getId())) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "状态字段为空", null, ExceptionLevel.Warning, true);

            }
            // 检索主数据
            IEntityData gdData = gdLcp.retrieve(partBuildArchiving.getId()).getData();
            if (gdData == null) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "主表数据为空", null, ExceptionLevel.Warning, true);

            }

            ModifyChangeDetail changeDetail = new ModifyChangeDetail(gdData.getID());
            HashMap<String, Object> changes = changeDetail.getPropertyChanges();
            changes.put("MomStatus", partBuildArchiving.getMomStatus());

            // 处理明细数据
            processDetailList(partBuildArchiving, gdLcp, changeDetail);

            // 执行修改
//            gdLcp.modify(changeDetail);
            gdLcp.save();

        });
    }

    private void processDetailList(PartBuildArchiving partBuildArchiving,
                                   IStandardLcp gdLcp,
                                   ModifyChangeDetail changeDetail) throws CAFRuntimeException {
        if (CollectionUtils.isEmpty(partBuildArchiving.getDetailList())) {
            return;
        }

        for (PartBuildArchivingDetail detail : partBuildArchiving.getDetailList()) {
            detailChangeDetail(gdLcp, changeDetail, partBuildArchiving.getId(), detail);
        }
    }

    private void detailChangeDetail(IStandardLcp gdLcp, ModifyChangeDetail changeDetail, String pid,
                                    PartBuildArchivingDetail detail) throws CAFRuntimeException {
        if (ObjectUtils.isEmpty(detail))
            return;
        ModifyChangeDetail mxChangeDetail = null;
        if (StringUtils.isEmpty(detail.getId())) {
            IEntityData detailData = gdLcp.retrieveDefaultChild(Arrays.asList("DGMOMGLLJDJGDMX"), Arrays.asList(pid));
            detail.setId(detailData.getID());
            mxChangeDetail = new ModifyChangeDetail(detailData.getID());
        } else {
//            IEntityData detailData = gdLcp.retrieveDefaultChild(Arrays.asList("DGMOMGLLJDJGDMX"), Arrays.asList(pid, detail.getId()));
            mxChangeDetail = new ModifyChangeDetail(detail.getId());
        }

        HashMap<String, Object> mxChanges = mxChangeDetail.getPropertyChanges();

        mxChanges.put("MomMatter", detail.getMomMatter());
        mxChanges.put("MomPartyOrgan", detail.getMomPartyOrgan());
        mxChanges.put("MomMonth", detail.getMomMonth());
        mxChanges.put("MomMark", detail.getMomMark());
        changeDetail.addChildChangeSet("DGMOMGLLJDJGDMX", mxChangeDetail);
        // 处理附件
        if (!CollectionUtils.isEmpty(detail.getArchivingAttachments())) {
//            processAttachments(pid, detail, gdLcp, changeDetail);
        }
        gdLcp.modify(changeDetail);
    }

    private void processAttachments(String pid, PartBuildArchivingDetail detail,
                                    IStandardLcp gdLcp,
                                    ModifyChangeDetail changeDetail) throws CAFRuntimeException {
        for (PartBuildArchivingAttachment attachment : detail.getArchivingAttachments()) {
            ModifyChangeDetail attachmentChangeDetail = null;

            if (StringUtils.isEmpty(attachment.getId())) {
                IEntityData FJData = gdLcp.retrieveDefaultChild(Arrays.asList("DGMOMGLLJDJGDFJB"), Arrays.asList(pid));
                // 如果附件为空，创建新附件
                attachmentChangeDetail = new ModifyChangeDetail(FJData.getID());

            } else {
                attachmentChangeDetail = new ModifyChangeDetail(attachment.getId());
            }
            HashMap<String, Object> attachmentChanges = attachmentChangeDetail.getPropertyChanges();
            attachmentChanges.put("MomAgendaContent", attachment.getMomAgendaContent());
            attachmentChanges.put("MomMark", attachment.getMomMark());
            attachmentChanges.put("MomDetailId", detail.getId());
            ValueObjModifyChangeDetail filesInfoChange = new ValueObjModifyChangeDetail();
            filesInfoChange.getPropertyChanges().put("AttachmentId", attachment.getAttachmentId());
            filesInfoChange.getPropertyChanges().put("FileName", attachment.getFileName());
            filesInfoChange.getPropertyChanges().put("FileSize", attachment.getFileSize());
            filesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());

            attachmentChanges.put("MomAttachment", filesInfoChange);
            changeDetail.addChildChangeSet("DGMOMGLLJDJGDFJB", attachmentChangeDetail);


        }
    }
}
