package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym
 * @name OriginalDataVo
 * @title null.java
 * @Date 2024:11:13 17:22:40
 **/
@Data
public class OriginalDataVo {

    //ID
    private String id;
    //材质表ID
    private String momCZGLID;
    //工号
    private String momJobNumber;
    //车间ID
    private String momWorkshop;
    //上限
    private BigDecimal momHardnessTop;
    //下限
    private BigDecimal momHardnessBot;
    //补偿值
    private BigDecimal momHardnessBc;
    //外径
    private BigDecimal momOutsideDiameter;
    //壁厚
    private BigDecimal momWallThickness;
    //数据状态 false：未删除  true：删除
    private Boolean momDataState;
    //子表数据数组
    private List<OriginalDataChildVo> list;
}
