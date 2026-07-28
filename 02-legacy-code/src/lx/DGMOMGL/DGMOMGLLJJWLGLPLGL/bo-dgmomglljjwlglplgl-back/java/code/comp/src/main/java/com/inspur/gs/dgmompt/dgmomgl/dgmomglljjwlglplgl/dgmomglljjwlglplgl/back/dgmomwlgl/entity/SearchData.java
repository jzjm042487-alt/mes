package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SearchData {
    /**
     * 部件计划id
     */
    private String partorderplanid;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 项目名称
     */
    private String projectname;
    /**
     * 父级部件图号
     */
    private String parentdrawing;
    /**
     * 父级部件名称
     */
    private String parentdrawingname;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 部件名称
     */
    private String partsdrawingname;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 零件名称
     */
    private String componentdrawingname;
    /**
     * 工艺文件号
     */
    private String craftfilenumber;
    private String id;
    private BigDecimal zjlxh;
    /**
     * 零件订单id
     */
    private String orderId;
    private String materialCode;
}
