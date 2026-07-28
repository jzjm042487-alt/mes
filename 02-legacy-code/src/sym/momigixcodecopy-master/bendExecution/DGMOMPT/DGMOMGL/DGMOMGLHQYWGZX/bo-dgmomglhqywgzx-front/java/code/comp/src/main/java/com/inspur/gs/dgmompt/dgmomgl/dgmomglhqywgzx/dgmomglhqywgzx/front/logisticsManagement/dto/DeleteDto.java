package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import lombok.Data;

import java.util.List;

/**
 * 删除子表数据
 * @Author sym
 * @name DeleteDto
 * @title null.java
 * @Date 2025:05:09 12:03:47
 **/
@Data
public class DeleteDto {
    //0:主表批量删除 1：子表批量删除
    private String flag;
    //批量删除子表不需要传
    private List<String> mainIds;
    //子表批量时把子表的主表id也传给我，主表批量删除不需要
    private String mainId;
    private List<String> childId;
}
