package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.SqlUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.MeetingMinutesSql;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto.MeetingMinutes;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto.MeetingMinutesDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.service.MeetingMinutesService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.ProcessInspectionAttachment;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/28$
 * @see
 */
@Service
@Slf4j
public class MeetingMinutesServiceImpl extends BaseService implements MeetingMinutesService {

    @Override
    public Result<?> updateMeetingMinutes(List<MeetingMinutes> minutesList) {
        return SessionUtils.executeMethod(() -> {
            final String DGMOMGLLJDJHYJYFJ = "DGMOMGLLJDJHYJYFJ";
            final String DGMOMGLDJHYJYMXB = "DGMOMGLDJHYJYMXB";
            IStandardLcp jyLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJDJHYJY.getNameSpace());
            for (MeetingMinutes minutes : minutesList) {
                IEntityData data = jyLcp.retrieve(minutes.getParentId()).getData();
                ModifyChangeDetail change = new ModifyChangeDetail(data.getID());
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(minutes.getId());
                changeDetail.getPropertyChanges().put("MomContentSummary", minutes.getMomContentSummary());
                changeDetail.getPropertyChanges().put("MomResolutionConclusion", minutes.getMomResolutionConclusion());
                //附件上传
                if (CollectionUtil.isNotEmpty(minutes.getAttachmentList())) {
                    for (ProcessInspectionAttachment attachment : minutes.getAttachmentList()) {
                        ModifyChangeDetail changeAttachment = null;
                        if (StringUtils.isNotEmpty(attachment.getId()))
                            changeAttachment = new ModifyChangeDetail(attachment.getId());
                        else {
                            IEntityData entityData = jyLcp.retrieveDefaultChild(Arrays.asList(DGMOMGLLJDJHYJYFJ), Arrays.asList(change.getID()));
                            changeAttachment = new ModifyChangeDetail(entityData.getID());
                        }
                        HashMap<String, Object> propertyAttachmentChanges = changeAttachment.getPropertyChanges();
                        propertyAttachmentChanges.put("MomDetailId", changeDetail.getID());
                        propertyAttachmentChanges.put("MomAttachmentId", attachment.getMomAttachmentId());
                        ValueObjModifyChangeDetail filesInfoChange = new ValueObjModifyChangeDetail();
                        filesInfoChange.getPropertyChanges().put("AttachmentId", attachment.getMomAttachmentId());
                        filesInfoChange.getPropertyChanges().put("FileName", attachment.getFileName());
                        filesInfoChange.getPropertyChanges().put("FileSize", new BigDecimal(StringUtils.isEmpty( attachment.getFileSize())? "0":attachment.getFileSize()));
                        filesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());
                        propertyAttachmentChanges.put("MomAttachment", filesInfoChange);
                        change.addChildChangeSet(DGMOMGLLJDJHYJYFJ, changeAttachment);
                        jyLcp.modify(change);
                    }
                }
                change.addChildChangeSet(DGMOMGLDJHYJYMXB, changeDetail);
                jyLcp.modify(change);
            }
            jyLcp.save();
            return Result.OK("修改数据成功!!!");
        });
    }

    @Override
    public Result<?> queryMeetingMinutes(MeetingMinutesDto dto) {
        return SessionUtils.executeMethod(() -> {
            CafSession curSession = CAFContext.current.getCurrentSession();
            List<MeetingMinutes> minutesList = sqlQuery(SqlUtils.replaceSqlPlaceholders(MeetingMinutesSql.queryMeetingMinutesData(dto),
                    curSession.getUserId()), new BaseConvertToList<MeetingMinutes>() {
            });
             if (CollectionUtil.isNotEmpty(minutesList)) {
                for (MeetingMinutes minutes : minutesList) {
                    List<ProcessInspectionAttachment> attachmentList = sqlQuery(SqlUtils.replaceSqlPlaceholders(MeetingMinutesSql.queryAttachmentSql,minutes.getId()),
                    new BaseConvertToList<ProcessInspectionAttachment>() {
                    });
                     minutes.setAttachmentList(attachmentList);
                }
             }
            return Result.OK(minutesList, "查询数据成功!!!", CollectionUtil.isNotEmpty(minutesList) ? minutesList.get(0).getTotal().intValue() : 0);
        });
    }
}
