package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


/**
 * 焊材汇总明细表
 *
 * @Author sym
 * @name WeldingMaterialsSummaryChild
 * @title null.java
 * @Date 2024:08:15 11:40:32
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLNPLMHCHZMXB")
public class WeldingMaterialsSummaryChild extends ChildCommon{

    //焊材汇总主表ID
    private String hchzzbid;
    //焊材汇总子表ID
    private String guid;
    //材料名称
    private String materielname;
    //材料规格
    private String materielsize;
    //材料牌号
    private String clph;
    //技术条件
    private String jstj;
    //消耗定额
    private String consumptionquota;
    //车间
    private String workshop;
    //MDM编码
    private String mdmumber;
}
