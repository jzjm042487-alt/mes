package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 外协外委计划明细
 */
@Data
public class OutSourcingDetail {
    private String id;
    private String parentid;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 部件名称
     */
    private String partname;
    /**
     * 零件图号
     */
    private String componentdrawing;
    /**
     * 零件名称
     */
    private String componentname;
    /**
     * 结算维度
     */
    private String momsettlementdimension;
    /**
     * 标书id
     */
    private String mombiddocumentid;
    /**
     * 余料扣款
     */
    private BigDecimal momremainingdeduction;
    /**
     * 单价
     */
    private BigDecimal momunitprice;
    /**
     * 结算金额
     */
    private BigDecimal momsettlementamount;
    /**
     * 外协外委计划明细id
     */
    private String outsouringplandetailid;
    /**
     * 发起结算量
     */
    private BigDecimal initiatedsettlementnumber;
    /**
     * 结算状态 0：未结算  1：结算中  2：已结算  3：暂存 4：驳回 5:实际结算
     */
    private String momsettlementstatus;
    /**
     * 已结算量
     */
    private BigDecimal momsettlednumber;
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
    private String momcreateedit_createdon;
    /**
     * 工序工时列表
     */
    private List<OutSourcingSettlementDetailGxgs> gxgsList;
    private String ids;
    /**
     * 发货量
     */
    private BigDecimal shipnum;
    /**
     * 完工数量
     */
    private BigDecimal finishnum;
    /**
     * 收货量
     */
    private BigDecimal receiptnum;
    /**
     * 发起结算量
     */
    private BigDecimal initiatedsettlementnum;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 外委外协计划id
     */
    private String outsouringplanid;
    /**
     * 计划明细已结算量
     */
    private BigDecimal settlementnum;
    /**
     * 协作单位
     */
    private String outsourcingfactory;
    /**
     * 出产车间
     */
    private String workshop;
    private String factoryid;
    /**
     * 工序内容
     */
    private String processcontext;
    /**
     * 数量
     */
    private BigDecimal qty;
    /**
     * 零件编码
     */
    private String compcode;
    /**
     * 单重
     */
    private BigDecimal unitWeight;
    private String t5ljdh;
    /**
     * 顺序号
     */
    private String seqno;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String spec;
    /**
     * 完成时间
     */
    private String completeddate;
    /**
     * 备注
     */
    private String remark;
    /**
     * 单重
     */
    private BigDecimal weight;
    /**
     * 签收人
     */
    private String recipientnames;
    /**
     * 说明
     */
    private String description;
    /**
     * 单位
     */
    private String unit;
    /**
     * 是否作废:   0(否),1(是)
     */
    private String suddenChangeDel;
    private String plantype;
    private String wl;
    private String routeline;
}
