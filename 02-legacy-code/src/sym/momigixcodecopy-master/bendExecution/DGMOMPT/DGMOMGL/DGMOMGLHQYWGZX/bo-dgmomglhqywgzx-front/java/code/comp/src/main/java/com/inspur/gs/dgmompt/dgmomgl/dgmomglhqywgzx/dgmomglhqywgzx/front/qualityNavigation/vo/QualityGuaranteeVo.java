package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 质量保证书
 *
 * @Author sym
 * @name QualityGuaranteeVo
 * @title null.java
 * @Date 2025:01:22 15:37:18
 **/
@Data
public class QualityGuaranteeVo {
    //工号
    private String jobnumber;
    //部件号
    private String partdrawing;
    //部件名称
    private String partname;
    //技术条件
    private String qcname;
    //材质
    private String mrl;
    //规格
    private String spec;
    //类型0：母材 1：检验编码
    private BigDecimal type;
    //代用单号
    private String dydh;
    //0：质量证明书材料 1：光谱分析报告
    private String momType;
    //检验编码
    private String qcnos;
    //零件名称
    private String compName;
    //材质类型 0：合金钢 1：非合金钢 ----查询出来为空，保存的时候给null
    private String materialType;
}
