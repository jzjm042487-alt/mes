package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name PartsInventoryManagementEntity
 * @title null.java
 * @Date 2024:07:08 14:51:55
 **/
@Data
public class PartsInventoryManagementEntity {
    private String ckId;
    //生产管理ID
    private String id;
    private String jobNumber;
    private String partDrawingNumber;
    private String ssBJGUID;
    private String componentDrawingNumber;
    private String componentDrawingName;
    //工艺路线对应的ID
    private String routeLine;
    //是否有库存 0：否 1：是
    private String isHaveKc;
    //借用是否为0  0：否 1：是
    private String isHaveJy;
    //零件类别
    private List<String> compType;
    private Integer currentPage;
    private Integer pageSize;
    private String year;
    private String month;
    private String mrl;
    private String plmguige;

}
