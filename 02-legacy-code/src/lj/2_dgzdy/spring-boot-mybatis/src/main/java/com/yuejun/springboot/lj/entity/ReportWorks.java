package com.yuejun.springboot.lj.entity;

import com.sun.org.apache.xpath.internal.operations.Bool;
import lombok.Data;

/**
 * @author LJ
 * @date 2024/4/18$
 * @see
 */
@Data
public class ReportWorks {
    private String id;
    private String plan_task_id;//任务计划id
    private String TaskID;//任务id
    private String OrderID;//工序id(切法、坡口)
    private Integer NUM;//完成数量
    private Integer CompletedType;//1:切割报工,2:坡口报工,3:完工报工
    private String TeamPlanID;//班组:早班、晚班
    private String Workers;//操作人员名字
    private String endDT;//完成时间
    private String line_id;//产线id
}
