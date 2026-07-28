package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class WeeklyPlan {
    private String id;
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momPartName;//部件名称
    private String momCompSerialNumber;//零件序号
    private String momCompDrawNo;//零件图号
    private String momCompName;//零件名称
    private BigDecimal momPlanQty;//计划数量
    //已下发数
    private BigDecimal momIssuedQty;
    private String momPlanTime;//计划时间
    private String momWeek;//周次
    private String momCompOrderId;//零件订单id
    private String momBatchOrderId;//批次订单id
    //作业组
    private String momTeam;
    private String componentGid;//零件清单id
    private String momWorkShopId;//车间
    //本次下发量
    private BigDecimal momIssuedQtyNew;
    private BigDecimal momCompleteQty;
    /**
     * 作业组名称
     */
    private String momTeamName;
    //项目名称
    private String momProjectName ;
    //年度
    private String momPlanYear;
    //月度
    private String momPlanMonthly;
    //总重
    private String momSumWeight;
    //部件订单id
    private String momPartOrderId;
    //班计划内容
    private String momPlanContent;
    //计划结束时间
    private String momPlanEndTime;
    //序号
    private String momSerialNumber;
    //备注
    private String momRemark;
    //零件数量
    private BigDecimal momPartQty;
    //零件完成数量
    private BigDecimal momPartCompleteQty;
    //装配件任务量
    private BigDecimal momAssemblyQty;
    //装配件完成任务量
    private BigDecimal momAssemblyCompleteQty;
    //零件图号
    private String drawing;
}
