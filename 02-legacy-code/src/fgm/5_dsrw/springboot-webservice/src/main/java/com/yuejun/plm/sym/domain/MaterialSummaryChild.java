package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Author sym
 * @name MaterialSummaryChild
 * @title null.java
 * @Date 2024:08:19 10:34:32
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLNPLMCLHZMXB")
public class MaterialSummaryChild extends ChildCommon{

    //材汇主表ID
    private String theidofthemastertable;
    //材汇子表ID
    private String theidofthematerialsinksubtable;
    //来源
    private String source;
    //材料名称
    private String materielname;
    //材料规格
    private String materielsize;
    //材料牌号
    private String clph;
    //技术条件
    private String jstj;
    //单位
    private String unit;
    //消耗定额
    private String consumptionquota;
    //车间
    private String workshop;
    //MDM编码
    private String mdmumber;

}
