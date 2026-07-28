package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

/**
 * 确认工序信息
 *
 * @Author sym
 * @name ConfirmProcessDto
 * @title null.java
 * @Date 2024:12:04 12:18:58
 **/
@Data
public class ConfirmProcessDto {
    //排料工序信息表ID
    private String plxxId;
    //工序模板ID
    private String momProcessTemplateId;
    //生产管理ID----部件ID
    private String momScglId;
    //零件分批ID
    private String momCompBatchId;
    //工序模板明细ID
    private String momProcessTemplateMxId;
    //工时
    private String momWorkingHours;
    //数据状态
    private Boolean momDataState;
}
