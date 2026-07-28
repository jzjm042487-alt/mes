package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

/**
 * 焊材汇总表
 *
 * @Author sym
 * @name WeldingMaterialsSummaryMain
 * @title null.java
 * @Date 2024:08:15 11:40:14
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLSYMNPLMHCHZB")
public class WeldingMaterialsSummaryMain extends Common{

    //焊材汇总主表ID
    private String hchzzbid;
    //文件名
    private String filename;
    //零件清单图号
    private String ljqdth;
    //部件名称
    private String partname;
    //工艺卡版本
    private String craftcardversion;
    //工艺卡修订号
    private String craftcardrevisionnumber;

    //子表集合
    @TableField(exist = false)
    private List<WeldingMaterialsSummaryChild> hchz;

}
