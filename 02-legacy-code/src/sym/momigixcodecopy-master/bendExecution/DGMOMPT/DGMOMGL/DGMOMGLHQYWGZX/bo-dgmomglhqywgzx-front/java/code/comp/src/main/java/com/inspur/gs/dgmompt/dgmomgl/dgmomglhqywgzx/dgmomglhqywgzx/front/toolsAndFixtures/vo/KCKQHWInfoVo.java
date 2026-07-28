package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name KCKQHWInfoVo
 * @title null.java
 * @Date 2024:08:16 14:41:23
 **/
@Data
public class KCKQHWInfoVo {
    //库区ID
    private String KQID;
    //库存ID
    private String KCID;
    //库区
    private String MOMRESERVOIRAREANAME;
    //货位ID
    private String HWID;
    //货位
    private String MOMGOODSALLOCATION;
    //库存
    private BigDecimal MOMPHYSICALINVENTORY;
}
