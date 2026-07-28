package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

/**
 * @Author sym
 * @name ConfirmProcessMainDto
 * @title null.java
 * @Date 2024:12:06 12:58:56
 **/
@Data
public class ConfirmProcessMainDto {

    //排料记录表
    private String id;
    //工号
    private String jobNumber;
    //部件号
    private String partsDrawingNumber;
    //部件名称
    private String partsDrawingName;
    //部件订单ID
    private String scglId;
    //车间ID
    private String workshopId;
    //零件数据
    private ConfirmProcessChildDto childData;

}
