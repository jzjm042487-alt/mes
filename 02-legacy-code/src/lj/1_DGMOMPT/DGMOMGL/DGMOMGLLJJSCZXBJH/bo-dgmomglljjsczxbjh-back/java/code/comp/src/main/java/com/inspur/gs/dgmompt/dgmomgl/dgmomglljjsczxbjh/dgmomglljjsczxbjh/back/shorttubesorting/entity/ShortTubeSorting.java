package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/17$
 * @see
 */
@Data
public class ShortTubeSorting {
    //接长id
    private String momJCId;
    //接长形式
    private String momSpellingDetail;
    //左倒角
    private String momLeftChamfer;
    //右倒角
    private String momRightChamfer;
    //材质
    private String momMaterial;
    //长度
    private BigDecimal momLenth;
    // 规格
    private String momSpecifications;
    //编号
    private BigDecimal momPipeSegNum;

}
