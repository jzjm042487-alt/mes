package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name HeatTreatmentAppChildDto
 * @title null.java
 * @Date 2024:04:09 15:21:52
 **/
@Data
public class HeatTreatmentAppChildDto {
    //主表id
    private String MAINID;
    //子表id
    private String ID;
    //线边库id
    private String XBKID;
    //层数
    private String MOMLAYERNUMBER;
    //工号
    private String MOMJOBNUMBER;
    //零件号
    private String MOMPARTDRAWINGNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //库存数
    private BigDecimal MOMNUMBER;
    //批次号
    private String MOMBATCHNO;
    //材质
    private String MOMMATERIALQUALITY;
    //规格
    private String MOMSPECIFICATIONS;
    //在制品形式
    private String MOMMATERIALFORM;
    //派工单id
    private String MOMDISPATCHERORDERID;
    //派工单详情Id
    private String DISPATCHERDETAILID;
    //热处理数量
    private String MOMHEATTREATMENTNUM;
    //式样编号
    private String MOMSTYLENUMBER;
    //质检任务ID 自检id
    private String MOMQCTASKID;
    //质检任务ID 专检id
    private String MOMQCTASKIDZJ;
    //质检表单ID
    private String QCFORMTEMPLATEID;
    //质检表单名称
    private String QCFORMTEMPLATENAME;
    //自检表单ID
    private String QCFORMTEMPLATEIDZJ;
    //自检表单名称
    private String QCFORMTEMPLATENAMEZJ;
    //是否合格（0：不合格 1：合格）
    private String ISQUALIFIED;
    //抽检管屏
    private String MOMSPOTCHECKSCREEN;
    //位置
    private String MOMPOSITION;


}
