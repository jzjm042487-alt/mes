package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name InventoryTaskVo
 * @title null.java
 * @Date 2024:09:30 13:39:16
 **/
@Data
public class InventoryTaskVo {
    //主表ID
    private String mainId;
    //物料ID
    private String wlId;
    //检验编码
    private String verifyCode;
    //有效期 年-月-日 00:00:00
    private String periodValidity;
    //仓库id
    private String ckId;
    //货位id
    private String hwId;
    //库区id
    private String kqId;
    //盘点数量
    private BigDecimal momNumber;

}
