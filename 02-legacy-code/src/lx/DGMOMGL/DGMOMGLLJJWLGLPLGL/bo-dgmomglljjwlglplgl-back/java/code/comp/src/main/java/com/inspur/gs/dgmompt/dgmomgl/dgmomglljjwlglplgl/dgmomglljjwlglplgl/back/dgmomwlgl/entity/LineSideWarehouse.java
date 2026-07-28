package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class LineSideWarehouse {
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
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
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
     * 物料形式-默认 2
     */
    private String mommaterialform;
    /**
     * 物料类型-0:原材料,1:在制品，
     */
    private String mommaterialtype;
    /**
     * 数量
     */
    private BigDecimal momnumber;
    /**
     * 零件图号
     */
    private String mompartdrawingnumber;
    /**
     * 零件名称
     */
    private String mompartname;
}
