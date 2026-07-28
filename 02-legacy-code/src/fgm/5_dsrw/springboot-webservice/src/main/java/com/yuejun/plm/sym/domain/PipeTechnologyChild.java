package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;





/**
 * @Author sym
 * @name PipeTechnologyChild
 * @title null.java
 * @Date 2024:08:19 11:23:37
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLSYMNPLMGZGYMX")
public class PipeTechnologyChild extends ChildCommon{

    //主表ID
    private String idoftheprimarytable;
    //子表ID
    private String theidofthesubtable;
    //编号
    private String serialnumber;
    //序号
    private String seqno;
    //图号
    private String cadcode;
    //名称
    private String name;
    //材料规格
    private String materielsize;
    //材料牌号
    private String clph;
    //数量
    private String num;
    //焊口
    private String hk;
    //零件类别
    private String ljlb;
    //子表集合
    @TableField(exist = false)
    private List<PipeTechnologyInfo> piptinfo;
}
