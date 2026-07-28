package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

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
public class ElbowClassPlanDto {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 计划数量
     */
    private Integer qty;
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 计划排产模式(1:整圈,2:分段)
     */
    private String planMode;
    /**
     * 计划日期开始
     */
    private Date planBeginDate;
    /**
     * 计划日期结束
     */
    private Date planEndDate;
}
