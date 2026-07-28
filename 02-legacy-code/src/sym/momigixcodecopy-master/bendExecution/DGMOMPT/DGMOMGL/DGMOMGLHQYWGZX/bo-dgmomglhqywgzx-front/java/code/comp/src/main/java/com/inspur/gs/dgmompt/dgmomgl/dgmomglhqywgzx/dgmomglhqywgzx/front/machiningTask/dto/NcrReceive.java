package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import lombok.Data;

/**
 * @Title: NcrReceive.java
 * @Description:
 * @author: sym
 * @date: 2026/3/2 16:15
 */
@Data
public class NcrReceive {
    //任务id
    private String taskID;
    //分批号（小号）
    private String batch;
    //NCR编号
    private String ncrCode;
    //NCR编号
    private String ncrId;
    //处理意见
    private String handMsg;
}
