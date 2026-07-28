package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 接收查询库存的id和实物库存
 */
@Data
public class QueryInventoryVo {
    //id
    private String ID;
    //实物库存
    private BigDecimal MomPhysicalInventory;
    //工具id
    private String MOMTOOLINAID;
}
