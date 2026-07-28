package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name SaveJYDataMainEntity
 * @title null.java
 * @Date 2024:07:09 14:56:08
 **/
@Data
public class SaveJYDataMainEntity {
    //仓库ID
    private String momWarehouseId;
    //借出生产计划ID
    private String momJCProductionPlan;
    //借出工号
    private String momJCJobNumber;
    //借出部件号
    private String momJCPartDrawingNo;
    //班组ID
    private String momTeamId;
    //借用人
    private String employeeId;
    //借用生产计划ID
    private String momJYProductionPlan;
    //借用工号
    private String momJYJobNumber;
    //借用的ssbjguid
    private String momJYSSBJGUID;
    //借用部件号
    private String momJYPartDrawingNo;
    //原报表ID
    private String momOldBBID;
    //单据时间
    private String momDocumentTime;
    //子表
    private List<SaveJYDataChildEntity> childList;
}
















