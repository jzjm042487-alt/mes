package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name SaveDataChildEntity
 * @title null.java
 * @Date 2024:07:03 11:17:45
 **/
@Data
public class SaveDataChildEntity {
    //子表ID
    private String ID;
    //物料ID
    private String MomMaterialId;
    //出入库数量
    private String MomQuantity;
    //货位
    private String MomGoodsAllocation;
    //库区
    private String MomReservoirArea;
    //备注
    private String MomWorkOrderRemarks;
    //货位名称
    private String MomGoodsAllocationName;
    //库区名称
    private String MomReservoirAreaName;
    //检验编码
    private String MomInspectionCode;
    //有效期
    private String MomPeriodValidity;
    //是否可下发-0: 否,1: 是,
    private String MomIsGrant;
    //是否专用（0：否，1：是）
    private String MomIsSpecialUse;
    //烘焙次数
    private String MomBakingCount;
    //工号
    private String MomJobNumber;
    //部件号
    private String MomComponentDrawing;
    //备注
    private String MomNotes;
    //库存明细id
    private String kcMxId;

}
