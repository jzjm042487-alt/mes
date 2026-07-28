package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 保存数据第一层实体对象  壁厚检测主表
 *
 * @Author sym
 * @name AddCheckMainData
 * @title null.java
 * @Date 2024:11:19 11:38:04
 **/
@Data
public class AddCheckMainDataDto {

    //壁厚检测ID
    private String id;
    //线边库ID
    private String momXBKId;
    //仪器ID
    private String momYQId;
    //验收标准
    private String momInspectionStandards;
    //工号
    private String momJobnumber;
    //部件号
    private String momPartNumber;
    //零件图号
    private String momComponentNumber;
    //流程号
    private String momBatchNo;
    //车间ID
    private String momWorkShopId;
    //是否删除 false ： 否   true ： 是
    private Boolean momDataState;
    //执行状态 （0：未执行 1：已执行）
    private String momExecutionStatus;
    //检测形式
    private String momCheckForm;
    //排料图
    private String momMarker;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime momReportTime;

    //子表集合
    private List<AddCheckChildDataDto> list;
}
