package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 外协外委计划
 */
@Data
public class OutSourcingPlanVo {
    private String id;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 完成状态
     */
    private String execstatus;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 零件图号
     */
    private String componentdrawing;
    private String startdate;
    private String enddate;
    private String type;
    /**
     * 协作单位
     */
    private String outsourcingfactory;
    private String settlementType;
    private String pdf;
}
