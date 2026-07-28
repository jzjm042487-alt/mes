package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.vo;

import lombok.Data;

/**
 * @Author sym
 * @name BatchSynVo
 * @title null.java
 * @Date 2025:07:15 13:52:42
 **/
@Data
public class BatchSynVo {
    //问题清单号
    private String problemNumber;
    //部件图号
    private String partNumber;
    //部件名称
    private String partName;
    //问题
    private String question;
    //问题描述
    private String description;
    //建议处理方式
    private String suggestedMethod;
    //提出车间
    private String workshop;
    //提出人
    private String proposer;
    //时间
    private String proposeTime;
}
