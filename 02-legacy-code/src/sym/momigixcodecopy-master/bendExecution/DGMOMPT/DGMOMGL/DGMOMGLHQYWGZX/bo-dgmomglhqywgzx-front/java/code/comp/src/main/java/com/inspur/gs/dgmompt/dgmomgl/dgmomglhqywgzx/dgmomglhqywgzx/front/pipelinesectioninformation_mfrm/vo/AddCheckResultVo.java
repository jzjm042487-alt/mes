package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name AddCheckResultVo
 * @title null.java
 * @Date 2024:05:29 21:31:14
 **/
@Data
public class AddCheckResultVo {
    private String ID;
    //硬度检测明细ID
    private String CHILDID;
    //材质
    private String MRL;
    //规格
    private String SPECIFICATIONS;
    //批次号
    private String MOMBATCHNO;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //零件图号
    private String MOMPARTDRAWINGNUMBER;
    //管屏图号
    private String DRAWING;
    //位置
    private String MOMPOSITION;
    //抽检管屏
    private String MOMSPOTCHECKSCREEN;
    //硬度值上限
    private BigDecimal MOMHARDNESSTOP;
    //硬度值下限
    private BigDecimal MOMHARDNESSBOT;
    //硬度补偿值
    private BigDecimal MOMHARDNESSBC;
}



