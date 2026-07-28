package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name PartsInventoryManagementVo
 * @title null.java
 * @Date 2024:07:08 15:36:07
 **/
@Data
public class PartsInventoryManagementVo {
    //零件清单ID
    private String ID;
    //报表ID
    private String BBID;
    private String CKID;
    private String KQID;
    private String MOMGOODSALLOCATION;
    private String GOODSALLOCATIONNAME;
    private String MOMWAREHOUSENAME;
    private String MOMRESERVOIRAREANAME;
    private String MOMJOBNUMBER;
    private String MOMPARTDRAWINGNO;
    private String SEQNO;
    private String DRAWING;
    private String COMPNAME;
    private String COMPCODE;
    private String ROUTELINE;
    private String PLMGUIGE;
    private String MRL;
    private String SINGLEWEIGHT;
    private String SSBJGUID;
    private String QTY;
    private BigDecimal CURRENTINVENTORY;
    //累计入库数量
    private BigDecimal TOTAL;
    //借用数量
    private BigDecimal JYNUMBER;
    //物ID
    private String MOMMATERIALID;
    //生产管理id
    private String MOMPRODUCTIONPLAN;
    //厂商信息
    private String MomManufacturers;
    //借用工号部件号信息
    private String MomBorrowInfo;
    //借用人时间数量信息
    private String MomUserInfo;
    //出库领用人时间数量信息
    private String MomCKUserInfo;
}
