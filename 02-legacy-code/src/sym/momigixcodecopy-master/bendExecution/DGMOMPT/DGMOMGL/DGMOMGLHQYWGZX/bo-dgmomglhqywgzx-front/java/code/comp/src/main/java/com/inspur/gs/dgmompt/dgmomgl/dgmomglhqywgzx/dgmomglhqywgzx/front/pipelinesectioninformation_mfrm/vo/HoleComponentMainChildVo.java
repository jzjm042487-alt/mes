package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * 热处理计划列表子表
 * @name HoleComponentMainChildVo
 * @title null.java
 * @Date 2024:03:27 10:30:28
 **/
@Data
public class HoleComponentMainChildVo {
    private String PARTORDERPLANID;
    private String COMPONENTORDERID;
    private String COMPONENTBATCHORDERID;
    private String COMPONENTDRAWINGNAME;
    private String COMPONENTDRAWINGNUMBER;
    private String BATCHNO;
    private String MOMDISTRIBUTIONSTATUS;
    private BigDecimal MOMNUMBER;
}
