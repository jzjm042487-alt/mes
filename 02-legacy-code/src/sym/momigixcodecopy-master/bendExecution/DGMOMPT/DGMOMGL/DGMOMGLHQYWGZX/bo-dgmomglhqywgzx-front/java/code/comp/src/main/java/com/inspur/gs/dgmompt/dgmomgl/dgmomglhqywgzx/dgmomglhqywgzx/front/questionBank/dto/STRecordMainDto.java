package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto;

import lombok.Data;

import java.util.List;

@Data
public class STRecordMainDto {
    //任务id
    private String id;
    //任务编号
    private String taskNumber;
    //任务状态
    private String taskStatus;
    //刷题人Id
    private String userId;
    //刷题人
    private String stUser;
    //开始刷题时间
    private String startTime;
    //结束刷题时间
    private String endTime;

    //刷题记录明细
    private List<STRecordMXDto> childList;
}
