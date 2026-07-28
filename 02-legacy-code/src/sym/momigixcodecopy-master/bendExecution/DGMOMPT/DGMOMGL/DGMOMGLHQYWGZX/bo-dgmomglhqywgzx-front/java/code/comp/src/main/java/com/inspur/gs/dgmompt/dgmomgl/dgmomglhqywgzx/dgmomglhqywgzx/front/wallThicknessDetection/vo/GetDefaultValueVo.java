package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo;

import lombok.Data;

/**
 *  查询默认值
 *
 * @Author sym
 * @name GetDefaultValueVo
 * @title null.java
 * @Date 2024:11:21 17:40:52
 **/
@Data
public class GetDefaultValueVo {
    //默认比例
    private String MRBL;
    //上限值
    private String JCSX;
    //下限值
    private String JCXX ;
    //补偿值
    private String BCZ ;
    //材质
    private String MRL ;
    //材质
    private String MOMMATERIALQUALITY ;
    //一体化材质
    private String MOMYTHMATERIAL ;
    //工号
    private String MOMJOBNUMBER ;
    //部件号
    private String MOMPARTSDRAWINGNUMBER ;
}
