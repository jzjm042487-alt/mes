package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2024/7/8$
 * @see
 */
@Data
public class ReportWorksMPM {
    private String TaskID;//任务id
    private String MachineID;//设备id
    private Integer NUM;//完成数量
    private String BarcodCode;// 接长线上料条码（多条）
    private String TeamPlanID;//班组:早班、晚班
    private String Workers;//操作人员名字
    private String EndDT;//完成时间
    private String WorkCenterID;//产线id
    private String plan_id;//计划id
}
