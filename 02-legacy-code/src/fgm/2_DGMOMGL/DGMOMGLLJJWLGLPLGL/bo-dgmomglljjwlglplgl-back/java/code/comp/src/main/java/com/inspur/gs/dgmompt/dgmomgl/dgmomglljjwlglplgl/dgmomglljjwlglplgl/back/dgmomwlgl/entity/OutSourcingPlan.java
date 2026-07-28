package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * 外协外委计划
 */
@Data
public class OutSourcingPlan {
    private String id;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 完成状态
     */
    private String execstatus;
    /**
     * 发起时间
     */
    private String initiationtime;
}
