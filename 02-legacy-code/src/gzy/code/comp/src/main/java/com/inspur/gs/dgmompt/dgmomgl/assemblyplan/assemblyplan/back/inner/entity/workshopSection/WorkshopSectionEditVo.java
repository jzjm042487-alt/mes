package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection;

import lombok.Data;

/**
 * @author guozy
 * @title: Hk
 * @projectName code
 * @Description TODO
 * @date 2023年12月28日 11:33
 */
@Data
public class WorkshopSectionEditVo {
    /**
     * 分批订单ID
     */
    private String id;
    /**
     * 1：已下发
     */
    private String assemblyIssued;
    /**
     * 工段计划ID
     */
    private String wsId;
    /**
     * 工号
     */
    private String jobNumber;
    private String batchNo;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 班组ID
     */
    private String workGroupId;
    /**
     * 管屏等级ID
     */
    private String tubePanelLv;
    /**
     * 部件类型ID
     */
    private String partTypeId;
    /**
     * 价值占比
     */
    private String valueRatio;
    /**
     * 工段计划状态(0:未计划,1:已计划)
     */
    private String sectionStatus;
    /**
     * 项目计划时间
     */
    private String projectPlan;
    /**
     * 派工单下发
     */
    private String hasIssued;
}
