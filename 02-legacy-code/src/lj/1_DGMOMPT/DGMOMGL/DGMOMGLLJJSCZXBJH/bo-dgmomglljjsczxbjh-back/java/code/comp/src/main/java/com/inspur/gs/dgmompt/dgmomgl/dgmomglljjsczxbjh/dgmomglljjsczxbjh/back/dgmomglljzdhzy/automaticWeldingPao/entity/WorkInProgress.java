package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/5/10$
 * @see
 */
@Data
public class WorkInProgress {
    private String ID;//线边库id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String MOMCOMPONENTDRAWINGNO;//零件图号
    private BigDecimal MOMLENGTH;//长度
    private String EXTENSIONFORM;//接长形式
    private BigDecimal MOMNUMBER;//数量
    private String MOMTUBECOILTOPCODE;//头码
    private String MOMTUBECOILTAILCODE;//尾码
}
