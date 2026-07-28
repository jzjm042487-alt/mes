package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/17$
 * @see
 */
@Data
public class FixedWeldingDetail {
    private String JOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件图号
    private String PROCESSNAME;//工序
    private String MOMPROCESSNAME;//工步
    private String MOMDIAMETER;//外径
    private String MOMTHICK;//壁厚
    private String MOMLONG;//长度
    private  BigDecimal MOMCOMPWELDQTY;//完成焊口数
    private BigDecimal MOMCOMPMERITSQTY;
    private String MOMTIME;//报工时间
}
