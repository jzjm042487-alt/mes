package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

/**
 * 管子工艺主表
 *
 * @Author sym
 * @name PipeTechnologyMain
 * @title null.java
 * @Date 2024:08:19 10:59:57
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLSYMNPLMGZGY")
public class PipeTechnologyMain extends Common {

    //主表ID
    private String idoftheprimarytable;
    //文件名
    private String filename;
    //零件清单图号
    private String ljqdth;
    //部件名称
    private String partname;
    //车间
    private String workshop;
    //所属部件
    private String bepart;
    //工艺卡版本
    private String craftcardversion;
    //工艺卡修订号
    private String craftcardrevisionnumber;
    //部件类型
    private String bjtype;
    //子表集合
    @TableField(exist = false)
    private List<PipeTechnologyChild> gzysjb;
}
