package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/20$
 * @see
 */
@Data
public class AutomaticWeldPao {
    private String ID;//部件订单id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String WORKCENTER;//区域
    private String SPECIFICATIONS;//规格材质
    private String STATUS;//状态
    private BigDecimal R;


}
