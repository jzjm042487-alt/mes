package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.ProcessInspectionAttachment;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/28$
 * @see
 */
@Data
public class MeetingMinutes {
    /**
     * 主键
     */
    private String id;
    /**
     * parentId
     */
    private String parentId;
    /**
     * 会议主题
     */
    private String momMeetingTheme;
    /**
     * 会议日期
     */
    private String momMeetingDate;
    /**
     * 会议时间
     */
    private String momMeetingTime;
    /**
     * 状态
     */
    private String momStatus;
    /**
     * 汇报主题
     */
    private String MomReportTopic;
    /**
     * 内容摘要
     */
    private String momContentSummary;
    /**
     * 决议结论
     */
    private String momResolutionConclusion;
    /**
     * 填写时间
     */
    private String createTime;
    /**
     * 填写人员
     */
    private String createPerson;
    //附件
    private List<ProcessInspectionAttachment> attachmentList;
    private BigDecimal total;
}
