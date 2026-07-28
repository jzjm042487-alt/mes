package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo;

import lombok.Data;

/**
 * 壁厚检测主列表对象
 *
 * @Author sym
 * @name WallThicknessMainVo
 * @title null.java
 * @Date 2024:11:18 11:36:49
 **/
@Data
public class WallThicknessMainVo {

    //壁厚检测ID
    private String ID;
    //线边库ID
    private String XBKID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //流程号
    private String MOMBATCHNO;
    //零件图号
    private String MOMPARTDRAWINGNUMBER;
    //零件分批ID
    private String MOMBATCHPRODUCTIONORDERID;
    //材质规格
    private String MRL;

}


