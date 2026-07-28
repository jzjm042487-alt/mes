package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/6/25$
 * @see
 */
@Data
public class DischargeImportQF {
    /**
     * null
     */
    private String ID;

    /**
     * 长度1
     */
    private BigDecimal MOMLENGTH1;

    /**
     * 长度2
     */
    private BigDecimal MOMLENGTH2;

    /**
     * 长度3
     */
    private BigDecimal MOMLENGTH3;

    /**
     * 长度4
     */
    private BigDecimal MOMLENGTH4;

    /**
     * 材质
     */
    private String MOMMATERIAL;

    /**
     * 数量1
     */
    private BigDecimal MOMNUMBER1;

    /**
     * 数量2
     */
    private BigDecimal MOMNUMBER2;

    /**
     * 数量3
     */
    private BigDecimal MOMNUMBER3;

    /**
     * 数量4
     */
    private BigDecimal MOMNUMBER4;

    /**
     * 余料
     */
    private BigDecimal MOMODDMENTS;
    /**
     * 余料
     */
    private BigDecimal MOMREALODDMENTS;
    /**
     * 原料长度
     */
    private BigDecimal MOMRAWLENGTH;

    /**
     * 原料数量
     */
    private BigDecimal MOMRAWNUMBER;

    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;

    /**
     * null
     */
    private String PARENTID;
    //段数
    private String detail;
    //校验
    private BigDecimal check;

    private String MOMQFDETAIL;

    private String MOMQFREALDETAIL;

    private String MOMPLJLBLD;

    private String MOMPARTPLANIDS;
    //用途
    private String momPurpose;
}
