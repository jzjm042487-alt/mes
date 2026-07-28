package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

/**
 * @Author sym
 * @name ToolBaseDataDto
 * @title null.java
 * @Date 2024:08:14 15:14:15
 **/
@Data
public class ToolBaseDataDto {
    //编码
    private String momMaterialCode;
    //名称
    private String momMaterialName;
    //类型
    private String momMaterialType;
    //模型号
    private String momModelNumber;
    //规格
    private String momSpecification;
    //分类
    private String momType;
    //单位
    private String momUnit;
    //备注
    private String momRemark;
    //类型（0：工具工装 1：劳保）
    private String momTypeNew;
    //车间ID
    private String cjId;
}
