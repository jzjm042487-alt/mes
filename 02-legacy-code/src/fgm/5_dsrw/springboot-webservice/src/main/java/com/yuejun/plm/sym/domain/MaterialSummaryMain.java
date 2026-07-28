package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name MaterialSummaryMain
 * @title null.java
 * @Date 2024:08:19 10:32:52
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLLJJNPLMCLHZB")
public class MaterialSummaryMain extends Common{

    //接收的主表ID
    private String theidofthemastertable;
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
    //部件号
    private String bepart;

    //子表集合
    @TableField(exist = false)
    private List<MaterialSummaryChild> clhzb;
}
