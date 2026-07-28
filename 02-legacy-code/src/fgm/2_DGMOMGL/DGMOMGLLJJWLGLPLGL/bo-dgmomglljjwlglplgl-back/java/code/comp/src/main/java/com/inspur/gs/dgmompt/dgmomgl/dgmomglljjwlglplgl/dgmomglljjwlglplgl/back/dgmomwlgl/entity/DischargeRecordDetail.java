package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;


import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class DischargeRecordDetail {
    /**
     * id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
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
    private String workshopld;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 需求数量
     */
    private String momdemandquantity;
    /**
     * 展开长度
     */
    private String momdevelopedlength;
    /**
     * 材质
     */
    private String mommaterialquality;
    /**
     * 原材料利用率
     */
    private String mommaterialrate;
    /**
     * 零件名称
     */
    private String mompartname;
    /**
     * 生产订单id
     */
    private String momproductionorderid;
    /**
     * 规格
     */
    private String momspecifications;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 外径
     */
    private String momoutsidediameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 部件图号
     */
    private String mompartsdrawingnumber;
    /**
     * 部件订单id
     */
    private String momcomponentorderid;
    /**
     * 弯管半径
     */
    private String mombendradius;
    /**
     * 弯管数量
     */
    private String mombendnumber;
    /**
     * 落料长度
     */
    private String momblankinglength;
    /**
     * 零件订单id
     */
    private String mompartsorderid;
    /**
     * 已排料数量
     */
    private BigDecimal dischargedqty;
    private BigDecimal qty;
}
