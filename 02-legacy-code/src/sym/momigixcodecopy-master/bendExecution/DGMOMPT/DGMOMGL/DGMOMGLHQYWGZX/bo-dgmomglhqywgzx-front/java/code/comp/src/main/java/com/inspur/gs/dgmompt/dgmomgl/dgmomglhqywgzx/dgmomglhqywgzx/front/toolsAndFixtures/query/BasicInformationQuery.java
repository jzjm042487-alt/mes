package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.query;

import lombok.Data;

/**
 * @Author sym
 * @name BasicInformationQuery
 * @title null.java
 * @Date 2024:08:02 10:08:40
 **/
@Data
public class BasicInformationQuery {
    //工具工装ID
    private String id;
    //车间ID
    private String cjId;
    //工具编号
    private String momMaterialCode;
    //工具名称
    private String momMaterialName;
    //工具类型
    private String momMaterialType;
    //工具型号
    private String momModelNumber;
    //工具类型（0：工具工装 1：劳保）
    private String momTypeNew;
    //规格
    private String momSpecification;
    //分类
    private String momType;
    //单位
    private String momUnit;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
}
