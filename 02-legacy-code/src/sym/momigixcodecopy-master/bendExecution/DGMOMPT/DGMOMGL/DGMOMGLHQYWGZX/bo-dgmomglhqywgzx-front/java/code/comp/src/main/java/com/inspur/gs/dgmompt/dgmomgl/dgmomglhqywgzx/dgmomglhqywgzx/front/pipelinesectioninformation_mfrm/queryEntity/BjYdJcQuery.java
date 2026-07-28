package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity;

import lombok.Data;

/**
 * @Author sym
 * @name BjYdJcQuery
 * @title null.java
 * @Date 2024:05:29 15:33:45
 **/
@Data
public class BjYdJcQuery {

    //工号
    private String jobNumber;
    //部件号
    private String partNumber;
    //开始时间
    private String startTime;
    //结束时间
    private String endTime;
    //炉次号
    private String furnaceBatch;

    //执行状态（1：执行中 2：已执行）
    private String momExecutionStatus;

    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;

}
