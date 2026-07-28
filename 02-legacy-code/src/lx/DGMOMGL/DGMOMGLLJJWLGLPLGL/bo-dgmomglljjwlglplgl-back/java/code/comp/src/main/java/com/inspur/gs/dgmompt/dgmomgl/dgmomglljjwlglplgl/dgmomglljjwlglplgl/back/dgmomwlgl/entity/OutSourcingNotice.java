package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

@Data
public class OutSourcingNotice {
    private String id;
    /**
     * 反馈时间
     */
    private String feedbacktime;
    private String feedback;
    /**
     * 外协厂商名称
     */
    private String outsourcingfactory;
    private String balanceorderno;
    private String hasread;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String ids;
    private String hasprocess;
}
