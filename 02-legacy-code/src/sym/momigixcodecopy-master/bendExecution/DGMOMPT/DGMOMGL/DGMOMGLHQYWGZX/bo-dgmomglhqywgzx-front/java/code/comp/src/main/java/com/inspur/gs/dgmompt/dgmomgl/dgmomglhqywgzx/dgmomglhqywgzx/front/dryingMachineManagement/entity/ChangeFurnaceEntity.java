package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity;

import lombok.Data;

/**
 * @Author sym 换炉实体接收对象
 * @name ChangeFurnaceEntity
 * @title null.java
 * @Date 2024:04:24 15:12:27
 **/
@Data
public class ChangeFurnaceEntity {
    //烘机Id
    private String hjId;
    //库存明细Id
    private String ID;
    //物料ID
    private String momMaterialId;
    //仓库ID
    private String momWarehouseId;
    //库区ID
    private String kqId;
    //原库区id
    private String oldKQId;
    //货位ID
    private String hwId;
    //烘焙次数
    private String momBakingCount;
    //换炉数量
    private String momNumber;
    //检验编码
    private String momInspectionCode;
    //有效期
    private String MomPeriodValidity;
    //工号
    private String momJobNumber;
    //部件号
    private String momPartNo;
    //是否可下发-0: 否,1: 是,
    private String momIsGrant;
    //是否专用-0: 否,1: 是,
    private String momIsSpecialUse;

}
