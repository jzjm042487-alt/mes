package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 零件订单
 */
@Data
public class ComponentOrder {

    private String id;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件计划id
     */
    private String partorderplanid;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 壁厚WALLTHICK
     */
    private String wallthick;
    /**
     * 外径
     */
    private String diameter;
    /**
     * 长度
     */
    private String len;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 分页使用
     */
    private BigDecimal rn;
    /**
     * 不可焊区域
     */
    private String unweldablearea;
    /**
     * 零件名称
     */
    private String componentdrawingname;
    /**
     * 数量
     */
    private BigDecimal qty;
    /**
     * 上级零件图号
     */
    private String parentdrawingnumber;
    /**
     * 记录序号
     */
    private BigDecimal zjlxh;
    /**
     * 上级记录序号
     */
    private BigDecimal parentzjlxh;
    /**
     * 类别
     */
    private String plmname;
    /**
     * 管屏图号
     */
    private String tubepaneldrawingno;
    /**
     * 已排料数量
     */
    private BigDecimal dischargedqty;
    /**
     * 零件code
     */
    private String componentdrawingcode;
    /**
     * 上级零件订单id
     */
    private String componentorderpid;
    private String seqno;
    private BigDecimal finishQty;
    /**
     * 订单状态-0: 未开工,1: 已开工,2: 已完工,
     */
    private String orderStatus;
}
