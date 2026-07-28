package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: 弯管计划
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowClassPlan {
    /**
     * id 不传
     */
    private String id;
    private String paneDrawing;
    private String isoutRing;
    private String coilSort;
    /**
     * 工号
     */
    private String jobNumber;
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
     * 计划数量
     */
    private Integer qty;
    /**
     * 完工量
     */
    private Integer finishQty = 0;
    /**
     * 落料单号 不传
     */
    private String blankingNo;
    /**
     * 班次ID
     */
    private String classesId;
    /**
     * 班次名称
     */
    private String classesName;
    /**
     * 班组ID
     */
    private String teamId;
    /**
     * 班组名称
     */
    private String teamName;
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 计划排产模式(1:整圈,2:分段)
     */
    private String planMode = "1";
    /**
     * 计划日期开始
     */
    private Date planBeginDate;
    /**
     * 计划日期结束
     */
    private Date planEndDate;
    /**
     * 报工状态(0:未报工,1:已报工,2:已完工)
     */
    private String productionStatus;
    /**
     * 弯管详情
     */
    private String elbowContent;
    private String reverseElbowContent;
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 派工单明细ID
     */
    private String dispatchOrderDetailId;
    private String generateType = "1";
    private String momWorkshopId;
    private String length;
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer serialNumber;
}
