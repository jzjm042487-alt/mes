package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/22$
 * @see
 */
@Data
public class AutomaticWeldSpellingNew {
    private String ID;//部件订单id
    private String momjobnumber;//工号
    private String mompartsdrawingnumber;//部件图号
    private String specifications;//规格材质
    private String workcenter;//区域
    private String status;//状态
    private BigDecimal total;
}
