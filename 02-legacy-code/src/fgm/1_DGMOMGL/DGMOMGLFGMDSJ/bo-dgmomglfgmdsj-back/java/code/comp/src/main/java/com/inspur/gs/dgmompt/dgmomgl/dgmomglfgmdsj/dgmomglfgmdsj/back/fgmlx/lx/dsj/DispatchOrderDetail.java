package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.lx.dsj;

import lombok.Data;

import java.util.Date;

@Data
public class DispatchOrderDetail {
    private String id;
    /**
     * 派工时间
     */
    private Date dispatchDate;
    /**
     * 派工数量
     */
    private Integer dispatchNumber;
    /**
     * 派工单id
     */
    private String dispatchOrderId;
    /**
     * 派工单生产类型
     */
    private String dispatchType;
    /**
     * 是否已删除
     */
    private String hasDeleted;
    /**
     * 所属车间
     */
    private String momWorkShopLd;
    /**
     * 计划日期
     */
    private Date planDate;
    /**
     * 计划结束时间
     */
    private Date planEndDate;
    /**
     * 版本
     */
    private Date version;
    /**
     * 	开工状态-0: 未开工,1: 已开工,2: 已完工
     */
    private String startStatus;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 创建人员
     */
    private String momcreateedit_createdby;
    /**
     * 在制品id
     */
    private String zzpid;
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawingNo;
    /**
     * 零件图号
     */
    private String momComponentDrawingNo;
    /**
     * NO号
     */
    private String momNoNumber;
    /**
     * 探伤时间
     */
    private String momDetectionTime;
    /**
     * 探伤人员
     */
    private String momDetectionUser;
}
