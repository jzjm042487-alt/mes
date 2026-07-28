package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto;

import lombok.Data;

/**
 * 保存数据第三层实体对象 壁厚检测结果表
 *
 * @Author sym
 * @name AddCheckEndDataDto
 * @title null.java
 * @Date 2024:11:19 11:44:37
 **/
@Data
public class AddCheckEndDataDto {

    //壁厚检测结果表ID
    private String id;
    //壁厚检测明细ID
    private String momBHJCMXId;
    //数据1
    private String momData1;
    //数据2
    private String momData2;
    //数据3
    private String momData3;
    //数据4
    private String momData4;
    //端盖（左，右）
    private String momEndCap;
    //是否合格 0:不合格 1：合格
    private String momIsQualified;
    //检测时间
    private String momDetectionTime;
    //检测人员ID
    private String momDetectionUser;
    //检测人明文
    private String metectionUser;
    //零件清单ID
    private String momComponentId;
    //材质
    private String momMaterialQuality;
    //规格
    private String momSpecifications;

    //是否删除 false ： 否   true ： 是
    private Boolean momDataState;
    //仪器ID
    private String momYQId;
    //是否端部（0：否 1：是）
    private String momIsEnd;
}
