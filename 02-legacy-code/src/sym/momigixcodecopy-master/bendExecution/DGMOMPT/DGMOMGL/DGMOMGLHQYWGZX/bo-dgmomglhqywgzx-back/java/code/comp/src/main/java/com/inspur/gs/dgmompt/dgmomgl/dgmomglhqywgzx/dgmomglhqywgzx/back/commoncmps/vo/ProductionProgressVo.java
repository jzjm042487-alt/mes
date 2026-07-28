package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps.vo;

import lombok.Data;

@Data
public class ProductionProgressVo {

    //任务id
    private String taskId;
    //工号
    private String jobNumber;
    //部件图号
    private String partNumber;
    //部件名称
    private String partName;
    //生产状态
    private String progressStatus;
}
