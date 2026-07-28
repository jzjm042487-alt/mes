package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto;

import lombok.Data;

import java.util.List;

/**
 * 保存数据第二层实体对象 壁厚检测明细表
 *
 * @Author sym
 * @name AddCheckChildDataDto
 * @title null.java
 * @Date 2024:11:19 11:41:40
 **/
@Data
public class AddCheckChildDataDto {
    //壁厚检测明细id
    private String id;
    //检测部位
    private String momDetectingLocation;
    //结果表数据集合
    private List<AddCheckEndDataDto> childList;

    //是否删除 false ： 否   true ： 是
    private Boolean momDataState;

}
