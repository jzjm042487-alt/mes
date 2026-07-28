package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 厂商线边库
 */
@Data
public class CsLineSideWarehouse {
    private String id;
    /**
     * 批次号
     */
    private String mombatchno;
    /**
     * 生产订单分批ID
     */
    private String mombatchproductionorderid;
    /**
     * 部件图号
     */
    private String momcomponentdrawingno;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 数量
     */
    private BigDecimal momnumber;
    /**
     * 零件图号
     */
    private String mompartdrawingmumber;
    /**
     * 零件名称
     */
    private String mompartname;
    /**
     * 关联工序
     */
    private String momrelatedprocesses;
    /**
     * 报工人
     */
    private String momreportingworkers;
    /**
     * 外协外委计划id
     */
    private String outsourcingplanid;
    /**
     * 发出单位
     */
    private String dispatchingunit;
    /**
     * 收货单位
     */
    private String receivingunit;
    /**
     * 收货数量
     */
    private BigDecimal receivdnumber;
    /**
     * 结算数量
     */
    private BigDecimal settlementnumber;
    /**
     * 完成状态（0：未完成  1：已完成）
     */
    private String completionstatus;
    /**
     * 结算状态（0：未结算 1：已结算）
     */
    private String settlementstatus;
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
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 版本
     */
    private Date version;
    /**
     * 外协外委计划明细id
     */
    private String outsouringplandetailid;
}
