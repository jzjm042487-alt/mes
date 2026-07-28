package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/4/18$
 * @see
 */
@Data
public class ExtensionForm {
    private String ID;//切法id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String MOMCOMPONENTDRAWINGNO;//零件图号
    private BigDecimal MOMLENGTH;//长度
    private String FORM;//接长形式
    private String MOMNUMBER;//接长数量
}
