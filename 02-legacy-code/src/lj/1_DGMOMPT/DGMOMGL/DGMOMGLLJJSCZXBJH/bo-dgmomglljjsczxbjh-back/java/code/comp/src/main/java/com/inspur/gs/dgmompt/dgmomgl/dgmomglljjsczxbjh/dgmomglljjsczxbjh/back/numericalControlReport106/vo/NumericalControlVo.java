package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.vo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity.NumericalControlDetail;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Data
public class NumericalControlVo {
    private List<NumericalControlDetail> data;
    private List<String> userIds;
    /**
     * 本次报工量
     */
    private BigDecimal bcQty;
    /**
     * 原材料数量
     */
    private BigDecimal yclPlNumber;
}
