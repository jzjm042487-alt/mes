package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@Data
public class MaterialsData {
    private String ID;

    /**
     * 材质
     */
    private String MOMMATERIAL;

    /**
     * 部件图号
     */
    private String MOMPARTDRAWNO;
    /**
     * 部件图号
     */
    private String MOMCOMPDRAWNO;

    /**
     * 工序
     */
    private String MOMPROCESS;
    /**
     * 工号
     */
    private String MOMJOBNUMBER;
    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;
    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;
    /**
     * 接长形式
     */
    private String MOMFORM;
    /**
     * 左倒角
     */
    private String MOMLEFTCHAMFER;
    /**
     * 右倒角
     */
    private String MOMRIGHTCHAMFER;
    /**
     * 转序
     */
    private String MOMCONVERSIONSEQ1;
    /**
     * 转序数量
     */
    private BigDecimal MOMCONVERQTY;
    /**
     * 已转数
     */
    private BigDecimal MOMHASCONVERQTY;
    /**
     * 待转数
     */
    private BigDecimal MOMUNCONVERQTY;
    /**
     * 库存数
     */
    private BigDecimal MOMSTOCKQTY;
    /**
     * 任务数
     */
    private BigDecimal QTY;
    private String IDS;
    private BigDecimal R;
}
