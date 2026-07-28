package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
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
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String momNos;
    private String momSpellingId;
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
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    /**
     * 完工量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer finishQty;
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
    private String planMode;
    /**
     * 计划日期开始
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date planBeginDate;
    /**
     * 计划日期结束
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date planEndDate;
    /**
     * 报工状态(0:未报工,1:已报工,2:已完工)
     */
    private String productionStatus;
    /**
     * 弯管详情
     */
    private String elbowContent;
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 派工单明细ID
     */
    private String dispatchOrderDetailId;
}
