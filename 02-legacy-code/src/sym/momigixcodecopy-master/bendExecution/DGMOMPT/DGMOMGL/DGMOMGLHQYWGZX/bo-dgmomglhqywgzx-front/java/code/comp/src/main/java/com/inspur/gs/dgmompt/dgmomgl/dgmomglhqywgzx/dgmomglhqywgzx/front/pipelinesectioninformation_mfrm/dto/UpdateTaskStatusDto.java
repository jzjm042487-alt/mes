package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

/**
 * @Author sym
 * @name UpdateTaskStatusDto
 * @title null.java
 * @Date 2024:11:07 11:22:47
 **/
@Data
public class UpdateTaskStatusDto {
    //任务 ID(正在执行的转跨任务 ID)
    private Integer TaskID;
    //任务状态，0:未完成,1:完成
    private Integer State;
    //备料任务ID
    private String MomBLTaskId;
}
