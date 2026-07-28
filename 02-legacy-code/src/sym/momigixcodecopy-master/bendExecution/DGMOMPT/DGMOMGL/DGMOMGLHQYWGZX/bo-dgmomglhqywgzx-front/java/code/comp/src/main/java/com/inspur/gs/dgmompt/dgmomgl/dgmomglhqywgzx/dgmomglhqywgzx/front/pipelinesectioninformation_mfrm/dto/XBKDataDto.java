package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name XBKDataDto
 * @title null.java
 * @Date 2024:04:09 17:42:17
 **/
@Data
public class XBKDataDto {

    //派工单Id
    private String DISPATCHERORDERID;
    //工序编码
    private String PROCESSNO;
    //派工单明细Id
    private String DISPATCHERDETAILID;
    //线边库Id
    private String ID;
    //工号
    private String MOMJOBNUMBER;
    //零件图号
    private String MOMPARTDRAWINGNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //批次号
    private String MOMBATCHNO;
    //库存
    private BigDecimal MOMNUMBER;
    //材质
    private String MOMMATERIALQUALITY;
    //规格
    private String MOMSPECIFICATIONS;
    //在制品形式
    private String MOMMATERIALFORM;
    //是否合格（0：不合格 1：合格）
    private String QUALIFIED;

    //质检任务表单ID
    private String MOMQCTASKID;
    //模板ID
    private String QCFORMTEMPLATEID;
    //表单名称
    private String QCFORMTEMPLATENAME;
    //序号（前端不用管）
    private String XH;
}
