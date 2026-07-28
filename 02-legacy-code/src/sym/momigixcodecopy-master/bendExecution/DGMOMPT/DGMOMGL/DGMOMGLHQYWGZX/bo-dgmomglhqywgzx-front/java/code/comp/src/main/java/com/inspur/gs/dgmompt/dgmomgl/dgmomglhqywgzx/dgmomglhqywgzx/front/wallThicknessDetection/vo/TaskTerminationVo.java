package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo;

import lombok.Data;

/**
 * @Author sym
 * @name TaskTerminationVo
 * @title null.java
 * @Date 2024:12:20 13:30:28
 **/
@Data
public class TaskTerminationVo {
    //线边库id
    private String XBKID;
    //材质
    private String MRL;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //零件图号
    private String MOMPARTDRAWINGNUMBER;
    //是否需要硬度检测
    private String MOMISYDCHECK;
}
