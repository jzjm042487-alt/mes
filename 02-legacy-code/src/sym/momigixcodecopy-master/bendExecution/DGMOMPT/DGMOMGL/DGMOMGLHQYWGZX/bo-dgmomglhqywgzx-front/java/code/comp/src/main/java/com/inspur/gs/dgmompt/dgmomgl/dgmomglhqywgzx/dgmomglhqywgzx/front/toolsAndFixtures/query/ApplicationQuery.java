package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.query;

import lombok.Data;

/**
 * @Author sym
 * @name ApplicationQuery
 * @title null.java
 * @Date 2024:08:06 13:56:54
 **/
@Data
public class ApplicationQuery {
    //明细ID
    private String mxId;
    //工具名称（借用还回用）
    private String toolName;
    //工具分类（借用还回用）
    private String toolType;
    //工具类型
    private String momMaterialType;
    //工具编码
    private String momMaterialCode;
    //工具名称
    private String momMaterialName;
    //规格
    private String momSpecification;
    //申请人
    private String momApplicant;
    //作业组
    private String teamGroup;
    //单据编号
    private String codeNumber;
    //下发状态（0：待发放 1：部分发放 2：已发放）
    private String docStatus;
    //开始时间
    private String startTime;
    //结束时间
    private String endTime;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
    //申请是否为0 （0：否 1： 是）
    private String isZero;
    //借用状态（1：长借 2：临借）
    private String momBorrowingStatus;
    //唯一编号
    private String momUniqueNumber;
    //归还状态（0：已归还 1：未归还 2：部分归还）
    private String returnStatus;
    //申请原因
    private String momApplicationReason;


}
