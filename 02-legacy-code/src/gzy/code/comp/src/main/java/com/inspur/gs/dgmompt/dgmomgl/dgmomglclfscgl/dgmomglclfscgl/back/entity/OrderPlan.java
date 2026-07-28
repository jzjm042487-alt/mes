package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author guozy
 * @title: OrderPlan
 * @projectName code
 * @date 2023年09月26日 14:33
 */
@Data
public class OrderPlan implements Serializable {
    private String jobNumber;
    private String partsDrawingNumber;
    private String projectName;
    private String partsDrawingName;
    private String projectPlan;
    private String towerDate;
    private String workshop;
    //1:新增 2:更新
    private Integer type;
    private String oldProjectPlan;
    private String virtualware;
    private String areaFactory;
}
