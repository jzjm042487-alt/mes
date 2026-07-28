package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ChangeLocationDto {
    //库存id
    private String kcId;
    //仓库id
    private String ckId;
    //库区id
    private String kqId;
    //货位id
    private String hwId;
    //车间id
    private String workShopId;
    //工具id
    private String toolId;
    //更换货位数量
    private BigDecimal number;
}
