package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/4/13$
 * @see
 */
@Data
public class ManualElbow {
    private String ID;
    private String MOMJOBNUMBER;//工号
    private String MOMPARTNO;//部件图号
    private String MOMCOMPNO;//零件图号
    private BigDecimal QTY;
    private BigDecimal MOMBENDNUMBER;//弯头数
    private String MOMBENDRADIUS;//弯管半径
    private BigDecimal COMPQTY;//完成数
    private BigDecimal MOMNUMBER;//报工数
    private String NOS;
    private String MOMLEFTWELD;
    private String MOMRIGHTWELD;
    private BigDecimal MOMLENGTH;//长度
    private String MOMLENGTHSTR;//长度拼接
}
