package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 确认排料
 *
 * @Author sym
 * @name ConfirmDischargeVo
 * @title null.java
 * @Date 2024:12:11 14:02:16
 **/
@Data
public class ConfirmDischargeVo {

    //拼法ID
    private String PFID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTDRAWINGNO;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //生产订单ID
    private String MOMPRODUCTIONORDERID;
    //零件订单ID
    private String COMPONENTORDERID;
    //零件分批ID
    private String MOMCOMPONENTBATCHID;
    //零件图号
    private String MOMCOMPONENTDRAWINGNO;
    //车间ID
    private String WORKSHOPID;
    //排料记录表ID
    private String MOMPLJLBID;
    //零件ID
    private String LJID;
    //零件编码
    private String CODE;
    //零件名称
    private String COMPNAME;
    //零件规格
    private String PLMGUIGE;
    //零件材质
    private String MRL;
    //零件类别
    private String LJLB;
    //拼法明细ID
    private String PFMXID;
    //材质
    private String MOMMATERIAL;
    //规格
    private String MOMSPECIFICATION;
    //工序模板明细ID
    private String GXMBMXID;
    //工序名称
    private String PROCESSNAME;
    //工序编码
    private String PROCESSNO;
    //工序内容
    private String PROCESSCONTENT;
    //合计工时
    private String MOMWORKINGHOURS;
    //派工单ID
    private String ID;
    //工序序号
    private String PROCESSSERIALNUMBER;
    //准结工时
    private BigDecimal QUASIMANHOUR;
    //单件工时
    private BigDecimal SINGLEMANHOUR;
    //合计工时(分钟)
    private BigDecimal BASETOTALMANHOUR;
    // 筒节编号
    private String MOMTUBESECTIONNUMBER;
    // 纵缝数量
    private BigDecimal ZFNUMBER;
    // 筒节宽度
    private BigDecimal MOMWIDTH;
    // 筒节长度
    private BigDecimal MOMLENGTH;
}
