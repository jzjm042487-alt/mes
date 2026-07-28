package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/20$
 * @see
 */
@Data
public class AutomaticWeldSpellingDetail {
    private String EID;//零件订单id
    private String ID;
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String MOMCOMPONENTDRAWINGNO;//零件图号
    private String MOMSPLICINGSCREENGROUP;//拼屏组
    private String MOMSPLICINGSCREENFORM;//拼屏形式
    private String SPECIFICATIONS;//规格材质
    private String STATUS;//状态
    private String BATCHNO;//批次号
    private BigDecimal R;
    private String PLANTIME;
    private BigDecimal TUBELENGTH;//管子长度
    private BigDecimal TUBENUM;//小屏形式


}
