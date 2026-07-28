package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name GetPlInfo
 * @title null.java
 * @Date 2024:12:13 15:54:35
 **/
@Data
public class GetPlInfoVo {

    private String PFID;
    private String PFMXID;
    private BigDecimal MOMWIDTH;
    private BigDecimal MOMLENGT;
    private BigDecimal ZFNUMBER;
    private String MOMTUBESECTIONNUMBER;

    // 筒节长度 (右侧长度)
    private BigDecimal MOMRIGHTTUBELEN;
    // 锥节宽度
    private BigDecimal MOMCONEJOINTWIDTH;
}
