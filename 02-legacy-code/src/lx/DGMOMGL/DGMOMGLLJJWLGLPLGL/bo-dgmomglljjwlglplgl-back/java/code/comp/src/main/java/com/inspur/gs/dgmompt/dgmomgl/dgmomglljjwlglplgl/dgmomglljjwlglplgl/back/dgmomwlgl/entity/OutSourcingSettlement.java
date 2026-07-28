package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class OutSourcingSettlement {
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 厂商id
     */
    private String factoryid;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 结算人
     */
    private String momsettler;
    /**
     * 结算人id
     */
    private String momsettlerid;
    /**
     * 发起时间
     */
    private String mominitiationtime;
    /**
     * 完成时间
     */
    private String momcompletiontime;
    /**
     * 外委外协计划id
     */
    private String outsouringplanid;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
    /**
     * 结算明细
     */
    private List<OutSourcingSettlementDetail> detailList;
    /**
     * 结算状态 0：未结算  1：结算中  2：已结算  3：待结算
     */
    private String settlementstatus;
    /**
     * 结算单号
     */
    private String settlementorderno;
    /**
     * 来源
     */
    private String momresource;
    /**
     * 产品类型
     */
    private String producttype;
    /**
     * 供应商账号
     */
    private String account;
    /**
     * 是否确认
     */
    private String hasconfirm;
    private String feedback;
    private String settlementType;
    /**
     * 厂商名称
     */
    private String factoryname;
    /**
     * 专业室
     */
    private String professionalroom;
    /**
     * 工时审核人
     */
    private String workhourauditor;
    /**
     * 部门领导审核时间
     */
    private String leaderaudittime;
}
