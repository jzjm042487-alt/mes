package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto;

import lombok.Data;

import java.util.List;

/**
 * @Title: ZLXCLDto.java
 * @Description: 质量宣传栏主表
 * @author: sym
 * @date: 2026/4/3 17:14
 */
@Data
public class ZLXCLDto {
    //主表id
    private String id;
    //标题
    private String momTitle;
    //模块标识
    private String momModelSort;
    //数据状态  默认false   删除给true
    private Boolean momDataState;
    //子表信息
    private List<ZLXCLMXDto> list;
}
