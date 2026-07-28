package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name SaveRKDataEntity
 * @title null.java
 * @Date 2024:07:08 16:50:57
 **/
@Data
public class SaveRKDataMainEntity {
    //厂商
    private String momManufacturers;
    //仓库ID
    private String momWarehouseId;
    //生产计划ID
    private String momProductionPlan;
    //班组ID
    private String momTeamId;
    //工号
    private String momJobNumber;
    //部件号
    private String momPartDrawingNo;
    private String momBJGUID;
    //入库时间
    private String momDocumentTime;
    //接收人
    private String employeeId;
    private String momNotes;
    private List<SaveRKDataChildEntity> childList;
}
