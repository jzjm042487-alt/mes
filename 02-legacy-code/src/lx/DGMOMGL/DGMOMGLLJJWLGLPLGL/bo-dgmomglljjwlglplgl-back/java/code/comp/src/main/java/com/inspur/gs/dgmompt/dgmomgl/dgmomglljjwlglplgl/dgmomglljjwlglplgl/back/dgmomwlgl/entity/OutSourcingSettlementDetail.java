package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class OutSourcingSettlementDetail {
    private String id;
    private String parentid;
//    /**
//     * 工号
//     */
//    private String momjobnumber;
//    /**
//     * 部件图号
//     */
//    private String mompartdrawingnumber;
//    /**
//     * 部件名称
//     */
//    private String mompartname;
//    /**
//     * 零件图号
//     */
//    private String momcomponentdrawingno;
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
     * 结算状态 0：未结算  1：结算中  2：已结算  3：暂存 4：驳回  5；实际结算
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
    private String mombidnumber;
    /**
     * 厂商id
     */
    private String factoryid;
    /**
     * 工厂名称
     */
    private String factoryname;
    /**
     * 设备编码
     */
    private String momdevicecode;
    /**
     * 结算单位
     */
    private String momsettlementunit;
    /**
     * 备注
     */
    private String momremark;
    /**
     * 发起结算量(结算维度为面积、重量)
     */
    private BigDecimal settlementnumber;
    /**
     * 零件编码
     */
    private String compcode;
    /**
     * T5零件代号
     */
    private String t5ljdh;
    /**
     * 工序内容
     */
    private String processcontext;
    /**
     * 顺序号
     */
    private String seqno;
    /**
     * 产品类型
     */
    private String producttype;
    /**
     * 单位
     */
    private String unit;
    private String settlementType;
    /**
     * 签收人
     */
    private String recipientnames;
    /**
     * 车间
     */
    private String workshop;
    /**
     * 材质
     */
    private String material;
    /**
     * 规格
     */
    private String specification;
    /**
     * 下料尺寸
     */
    private String blankingsize;
    /**
     * 工艺路线
     */
    private String processroute;
    private String hjgs;
    /**
     * pdf
     */
    private String pdf;
    /**
     * pdfId
     */
    private String pdfId;
    /**
     * 零件类别
     */
    private String ljlb;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 是否临改  0：否  1：是
     */
    private String suddenchange;
    /**
     * 关联临改Id
     */
    private String relatedId;
    /**
     * 税率
     */
    private BigDecimal taxRate;
    private String remark;
    /**
     * 系数
     */
    private BigDecimal coefficient;

    /**
     * 定额
     */
    private String de;
    /**
     * 总重
     */
    private String sumweight;
    /**
     * 规格
     */
    private String plmguige;
}
