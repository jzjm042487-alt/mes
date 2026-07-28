package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/3$
 * @see
 */
@Data
public class ProcessInspectionDetail {
    /**
     * 主键
     */
    private String id;
    /**
     * 修改人
     */
    private String momCreateEditLastChangedBy;
    /**
     * 修改时间
     */
    private String momCreateEditLastChangedOn;
    /**
     * 执行状态
     */
    private String momExecutionStatus;
    /**
     * 检查内容
     */
    private String momInspectionContent;
    /**
     * 检查标准
     */
    private String momInspectionCriteria;
    /**
     * 检查等级
     */
    private String momInspectionLevel;
    /**
     * 检查记录
     */
    private String momInspectionRecord;
    /**
     * 检查标准
     */
    private String momInspectionStandard;
    /**
     * 检查人
     */
    private String momInspector;
    /**
     * 检查人名称
     */
    private String momInspectorName;
    /**
     * 是否合格
     */
    private String momIsQualified;
    /**
     * 工序
     */
    private String momProcess;
    /**
     * 班组
     */
    private String momResponsibleTeam;
    /**
     * 班组名称
     */
    private String momResponsibleTeamName;
    /**
     * 父级ID
     */
    private String parentId;

    private List<ProcessInspectionAttachment> attachmentList;

}
