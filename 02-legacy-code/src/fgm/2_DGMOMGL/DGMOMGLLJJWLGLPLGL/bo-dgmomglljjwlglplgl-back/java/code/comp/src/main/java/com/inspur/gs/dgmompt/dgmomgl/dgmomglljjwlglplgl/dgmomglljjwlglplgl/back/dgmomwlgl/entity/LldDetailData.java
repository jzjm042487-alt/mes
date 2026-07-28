package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/9/26$
 * @see
 */
@Data
public class LldDetailData {
    //落料单id
    private String id;
    //零件图号
    private String momcomponentdrawingno;
    //材质
    private String mommaterial;
    //规格
    private String momspecification;
    //设计长度
    private BigDecimal momdesignlength;
    //落料长度
    private BigDecimal momblankinglength;
    //数量
    private BigDecimal momdesignnumber;
    //余量上下
    private String margin1;
    //余量左右
    private String margin2;
    //转序1
    private String momconversionseq1;
    //转序数量1
    private BigDecimal momconversionseqnumber1;
    //转序2
    private String momconversionseq2;
    //转序数量2
    private BigDecimal momconversionseqnumber2;
    //简图编号
    private String momsketchno;
    //屏数
    private BigDecimal momscreennumber;
    //拼屏形式
    private String momsplicingscreenform;
    //拼屏组
    private String momsplicingscreengroup;
    //拼屏顺序
    private BigDecimal momsplicingscreenorder;
    //扁钢长度
    private BigDecimal momflatsteellength;
    //扁钢位置
    private String momflatsteelposition;
    private BigDecimal r;
}
