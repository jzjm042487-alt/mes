package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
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
    /**
     * 派工人ID(关联GspUser : 用户 的ID)
     */
    private String dispatchWorkerId;
    /**
     * 物料规格(来源于物料基础数据表)(关联DgFgmBzComponent : 物料管理实体 的ID)
     */
    private String materialspecification;
    /**
     * 班组id
     */
    private String teamid;
    /**
     * 报工数量
     */
    private BigDecimal reportqty;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 焊接方法
     */
    private String weldingMethod;
    /**
     * 主焊工
     */
    private String mainWelder;
    /**
     * 辅助焊工
     */
    private String auxiliaryWelder;
    private String partorderplanid;//部件计划id
    private String batchComponentorderId;//零件订单分批ID
    /**
     * 合计工时
     */
    private BigDecimal basetotalmanhour;
    private BigDecimal finishednum;//已报数量
    private BigDecimal qty;//库存
    private String processserialnumber;//工序序号
    /**
     * 派工单明细数量
     */
    private BigDecimal plannumber;
    /**
     * 班次id
     */
    private String teamclasses;
    /**
     * 派工备注
     */
    private String dispatchRemark;
    /**
     * 执行人员
     */
    private String executor;
    /**
     * 派工单明细备注
     */
    private String momby2;
}
