package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class LineAndDateParam {
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 开始日期(yyyy-MM-dd)
     */
    private Date beginDate;
    /**
     * 结束日期(yyyy-MM-dd)
     */
    private Date endDate;
}
