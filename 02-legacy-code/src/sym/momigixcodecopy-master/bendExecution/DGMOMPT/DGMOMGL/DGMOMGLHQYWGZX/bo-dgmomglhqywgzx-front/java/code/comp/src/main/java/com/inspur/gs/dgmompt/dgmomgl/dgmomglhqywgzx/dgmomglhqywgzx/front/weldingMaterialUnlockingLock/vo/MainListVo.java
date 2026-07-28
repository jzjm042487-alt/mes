package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name MainListVo
 * @title null.java
 * @Date 2025:06:05 15:14:40
 **/
@Data
public class MainListVo {
    //物料id
    private String WLID;
    //物料名称
    private String MOMMATERIALNAME;
    //物料编码
    private String MOMMATERIALCODE;
    //牌号
    private String MOMMARK;
    //规格
    private String MOMSPECIFICATIONS;
    //实物库存
    private BigDecimal MOMPHYSICALLNVENTORY;
    //专用料数量
    private BigDecimal zylNumber;
}
