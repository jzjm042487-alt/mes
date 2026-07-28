package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2023/7/14$
 * @see
 */
@Data
public class LayoutDetails {

    private String mombendradius;//弯管半径
    private String id;
    private String mompljlbid;//排料记录表id
    private String mompartname;
    private String momdemandquantity;
    private String momproductionorderid;//零件分批id
    private String momproductionorderid1;//零件分批id1
    private String mommaterialquality;//材质
    private String momspecifications;//规格
    private String momblankinglength;//落料长
    private String momdevelopedlength;
    private String mombendnumber;//弯管数量
    private String momcutquantity;//切法数量
    private String mommaterialrate;
    private String momcomponentorderid;
    private String momjobnumber;//工号
    private String momcomponentdrawingno;//部件图号
    private String momoutsidediameter;//外径
    private String momwallthickness;//壁厚
    private String mompartsdrawingnumber;
    private String momcuttingsize;//下料尺寸
    private String momprocessremarks;//工艺备注
    private String mommaterialclasses;//零件类别
    private String momcontainerendgroovefrom;//集箱端坡口形式
    private String momworksiteendgroovefrom;//工地端坡口形式
    private String drawworker;//绘制人
    private String drawtime;//绘制时间
    /**
     * 零件订单id
     */
    private String mompartsorderid;
    /**
     * 左端
     */
    private String leftend;
    /**
     * 右端
     */
    private String rightend;
    /**
     * 备注
     */
    private String momnotes;
}
