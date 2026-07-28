package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: RenewDto.java
 * @Description:
 * @author: sym
 * @date: 2026/5/22 11:53
 */
@Data
public class RenewDto {
    //工具id
    private String jid;
    //出入库明细id
    private String mxid;
    //操作类型 0：更换 1：归还 2：报废 3：续借
    private String momReplaceReturnState;
    //库存id
    private String kcid;
    //库存明细id
    private String kcmxid;
    //货位id
    private String momGoodSalLocationId;
    //库区id
    private String momReservoirAreaId;
    //续借数量
    private BigDecimal momNumber;
    //车间id
    private String MomWorkShopId;
}
