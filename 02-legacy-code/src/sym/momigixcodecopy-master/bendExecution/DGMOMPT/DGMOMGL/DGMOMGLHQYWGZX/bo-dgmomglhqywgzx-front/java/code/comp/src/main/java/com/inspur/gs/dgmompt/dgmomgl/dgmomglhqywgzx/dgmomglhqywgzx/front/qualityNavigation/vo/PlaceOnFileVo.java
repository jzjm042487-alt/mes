package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

@Data
/**
 * @Author sym
 * @name PlaceOnFileVo
 * @title null.java
 * @Date 2024:11:13 16:01:25
 **/
public class PlaceOnFileVo {
    //工号
    private String jobNumber;
    //部件号
    private String partDrawing;
    //质检点名称
    private String qcName;
    //0：撤回:1：归档
    private String flag;

}
