package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name LockForDedicatedDto
 * @title null.java
 * @Date 2025:06:05 16:06:52
 **/
@Data
public class LockForDedicatedDto {
    //    库存明细Id
    private String kcMxId;
    //    物料Id
    private String wlId;
    //    库区Id
    private String kqId;
    //    货位Id
    private String hwId;
    //    仓库Id
    private String ckId;
    //    库存数
    private BigDecimal number;
    //    工号
    private String momJobNumber;
    //    部件号
    private String momPartNo;
    //    检验编码
    private String momInspectionCode;
    //    有效期
    private String momPeriodValidity;
    //    烘焙次数
    private BigDecimal momBakingCount;
    //是否专用-0: 否,1: 是,
    private String momIsSpecialUse;
    //是否可下发-0: 否,1: 是,
    private String momIsGrant;
}
