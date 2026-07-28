package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/10/17$
 * @see
 */
@Data
public class BFData {
    private String id;
    private String momnumber;//编号
    private String momdocumenttime;//单据时间
    private String momwarehousename;//仓库
    private String momstatus;//状态
    private String mommaterialname;//物料名称
    private String mommaterialcode;//物料编码
    private String momweldingmaterialgrade;//牌号
    private String momspecifications;//规格
    private String mominspectioncode;//检验编码
    private String momperiodvalidity;//有效期
    private BigDecimal mombakingcount;//烘培次数
    private String momunit;//
    private BigDecimal mombfqty;//数量
    private String momauthor;//提交人
    private String momsubmissiontime;//提交时间
    private String momreviewer;//审核人
    private String momreviewertime;//审核时间
    private String momremark;//备注
    private String[] times;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private BigDecimal r;
    private String momykcmxid;
    private String momxkcmxid;
    private BigDecimal qty;
}
