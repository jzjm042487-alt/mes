package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/3/20$
 * @see
 */
@Data
public class AutomaticWeldPaoVo {
    private String ID;//部件订单id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String SPECIFICATIONS;//规格材质
    private String STATUS;//状态
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String MOMCOMPONENTDRAWINGNO;//零件图号
    private BigDecimal TUBELENGTH;//长度
    private List<String> PLANTIMES;//计划时间
    private String PLANTIME;//计划时间
    private BigDecimal TUBENUM;//管子数量
    private BigDecimal MOMBLANKINGLENGTH;//落料长
    private String momYear;//年
    private String momMonth;//月
}
