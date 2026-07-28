package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/7/17$
 * @see
 */
@Data
public class FixedWelding {
    private BigDecimal compWeldToTalQTY;//完成焊口数合计
    private BigDecimal meritsWeldTotalQTY;//绩效合计
    private List<FixedWeldingDetail> details;
}
