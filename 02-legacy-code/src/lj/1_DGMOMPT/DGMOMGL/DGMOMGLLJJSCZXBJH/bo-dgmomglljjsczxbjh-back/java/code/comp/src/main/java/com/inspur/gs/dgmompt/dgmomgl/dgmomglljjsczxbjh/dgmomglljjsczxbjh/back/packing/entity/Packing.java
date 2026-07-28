package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */
@Data
public class Packing {
    private String ID;//id
    private String XID;//线边库id
    private String DID;//派工单id
    private String MOMPACKAGENO;//包号
    private String MOMJOBNUMBER;//工号
    private String MOMPARTNO;//部件图号
    private String MOMCOMPNO;//零件图号
    private String BATNO;//批次号
    private String MOMTYPE;//类型
    private String MOMISHYDRAULIC;//是否免水压
    private String MOMMATERIALQUALITY;//材质
    private String MOMSPECIFICATIONS;//规格
    private BigDecimal MOMNUMBER;//数量
    private String MOMPACKAGETIME;//报工时间
    private String MOMPACKER;//报工人
    private String MOMWORKSHOPLD;//所属车间
    private BigDecimal QTY;//数量
    private BigDecimal COMPQTY;//完成数量
    private BigDecimal BASETOTALMANHOUR;//工时
    private String PROCESSNO;//工序编码
    private String FORMID;//质检表单id
    private List<PackingDetail> packingDetails;
}
