package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/15$
 * @see
 */
@Data
public class Alternative {
    private String id;
    private String momjobnumber;
    private String mompartdrawingno;
    private String mommaterialname;//物料名称
    private String momweldingmaterialgrade;//牌号
    private String momspecifications;//规格
    private BigDecimal momquantity;//出入库数量
    private String momsubstitutetype;
    private BigDecimal momavailablestock;
    private String momdistributionqtymax;//最大发放量
    private String momisspecialuse;//是否专用
}
