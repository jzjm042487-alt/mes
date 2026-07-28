package com.yuejun.springboot.lj.manualElbow.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/4/13$
 * @see
 */
@Data
public class ManualElbow {
    /**
     * id
     */
    private String ID;
    /**
     * 工号
     */
    private String MOMJOBNUMBER;//工号
    /**
     * 部件图号
     */
    private String MOMPARTNO;//部件图号
    /**
     * 零件图号
     */
    private String MOMCOMPNO;//零件图号
    /**
     * 数量
     */
    private BigDecimal QTY;
    /**
     * 弯头数
     */
    private BigDecimal MOMBENDNUMBER;//弯头数
    /**
     * 弯管半径
     */
    private String MOMBENDRADIUS;//弯管半径
    /**
     * 完成数
     */
    private BigDecimal COMPQTY;//完成数
    /**
     * 报工数
     */
    private BigDecimal MOMNUMBER;//报工数
    /**
     * 连续段号
     */
    private String NOS;
    /**
     * 左焊口
     */
    private String MOMLEFTWELD;
    /**
     * 右焊口
     */
    private String MOMRIGHTWELD;
    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;//长度
    /**
     * 长度拼接
     */
    private String MOMLENGTHSTR;//长度拼接
}
