package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/10$
 * @see
 */
@Data
public class SpellingDetail {
    /**
     * 工号
     */
    private String MOMJOBNUMBER;
    /**
     * 部件图号
     */
    private String MOMPARTDRAWNO;
    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;
    /**
     * 左倒角
     */
    private String MOMLEFTCHAMFER;
    /**
     * 右倒角
     */
    private String MOMRIGHTCHAMFER;
    /**
     * 需求量
     */
    private BigDecimal MOMUSENUMBER;
    /**
     * 材质
     */
    private String MOMMATERIAL;
    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;
}
