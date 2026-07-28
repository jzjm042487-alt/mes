package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.issuereporting_frm.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author LJ
 * @DESC 问题管理实体类
 * @date 2025/11/10$
 * @see
 */
@Data
public class IssueReporting {

    /**
     * 主键
     */
    private String id;


    /**
     * 问题状态
     */
    private String momIssueStatus;

    /**
     * 问题编号
     */
    private String momQuestionNumber;

    /**
     * 问题描述
     */
    private String momProblemDescription;

    /**
     * 提出人
     */
    private String momProposer;

    /**
     * 提报人
     */
    private String momSubmitter;

    /**
     * 提报时间
     */
    private Date momSubmitTime;

    /**
     * 分配人
     */
    private String momAssignee;

    /**
     * 分配时间
     */
    private Date momAllocateTime;

    /**
     * 回复内容
     */
    private String momReplyContent;

    /**
     * 回复人
     */
    private String momRespondent;

    /**
     * 回复时间
     */
    private Date momReplyTime;

    /**
     * 验收意见
     */
    private String momAcceptanceComments;

    /**
     * 验收人
     */
    private String momInspector;

    /**
     * 验收时间
     */
    private Date momAcceptanceTime;

    /**
     * 附件
     */
    private String momAttachment;

    /**
     * 数据新增和更新的人和时间
     */
    private String momCreateEdit;


    /**
     * 数据状态(0:有效，1:无效)
     */
    private Boolean momDataState;

    /**
     * 数据所属车间
     */
    private String workshopld;

    /**
     * 文件id
     */
    private String attachmentId;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 文件大小
     */
    private BigDecimal FileSize;
}