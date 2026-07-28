package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Author sym
 * @name PipeTechnologyInfo
 * @title null.java
 * @Date 2024:08:19 11:28:31
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLSYMNPLMGZXX")
public class PipeTechnologyInfo extends ChildCommon{
    //子表ID
    private String theidofthesubtable;
    //管子信息表ID
    private String pipeinformationsheetid;
    //弯曲半径
    private String bendingra;
    //弯曲半径数量
    private String numberofbendradii;
    //样
    private String sample;
}
