package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

/**
 * @Author sym
 * @name PLJLMainVo
 * @title null.java
 * @Date 2024:12:06 09:32:33
 **/
@Data
public class PLJLMainVo {

    //排料记录表ID
    private String ID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //部件ID
    private String scId;
    //材质
    private String MRL;
    //规格
    private String SPECIFICATIONS;
    //排料人
    private String MOMDISCHARGER;
    //排料图路径id
    private String MomPltUrlId;
    //排料绘图路径id
    private String MomPlhtUrlId;
    //排料时间
    private String MOMDISCHARGINGTIME;
    //是否排料 0：已排料 1：未排料
    private String MomIsDischarge;
}
