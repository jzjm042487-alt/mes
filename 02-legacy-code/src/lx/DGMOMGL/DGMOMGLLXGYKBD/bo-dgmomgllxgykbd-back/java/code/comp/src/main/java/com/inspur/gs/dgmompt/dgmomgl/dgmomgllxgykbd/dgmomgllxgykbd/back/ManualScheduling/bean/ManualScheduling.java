package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.bean;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ManualScheduling {

    private String id;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 部件计划id
     */
    private String momPartOrderPlanId;
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawingNo;
    /**
     * 部件类型名称
     */
    private String momPartTypeName;
    /**
     * 部件计划
     */
    private String momProjectPlan;
    /**
     * 大工序id
     */
    private String momProcessId;
    /**
     * 大工序id
     */
    private String momSerialNumber;
    /**
     * 大工序名称
     */
    private String momProcessName;
    /**
     * 理论生产周期
     */
    private BigDecimal momProductionTime;
    /**
     * 实际生产周期
     */
    private BigDecimal practicalProductionTime;
    /**
     * 理论开始时间
     */
    private Date beginDate;
    /**
     * 理论结束时间
     */
    private Date endDate;
    /**
     * 实际开始时间
     */
    private Date practicalBeginDate;
    /**
     * 实际结束时间
     */
    private Date practicalEndDate;
    /**
     * 物料齐套提醒
     */
    private BigDecimal momKittingReminder;
    /**
     * 理论开始时间
     */
    private String planBeginDate;
    /**
     * 理论结束时间
     */
    private String planEndDate;
    /**
     * 实际开始时间
     */
    private String practicalBeginDateStr;
    /**
     * 实际结束时间
     */
    private String practicalEndDateStr;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件订单id
     */
    private String componentorderId;
    /**
     * 开始工序编码
     */
    private String startgxbm;
    /**
     * 结束工序编码
     */
    private String endgxbm;
    /**
     * 派工单状态
     */
    private String productionStatus;
}
