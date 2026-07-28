package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2023:09:23 10:30:21
 **/
@Data
public class BendReportingDataVo {
    //================================================弯管任务==============================================================
    //弯管计划id
    private String ID;
    //工号
    private String JOBNUMBER;
    //计划数量（需求数量）
    private BigDecimal MOMDEMANDQTY;
    //部件号
    private String PARTSDRAWINGNUMBER;
    //零件订单id
    private String MOMCOMPONENTORDERID;
    //派发班组
    private String MOMDISPATCHINGGROUP;
    //工序名称
    private String PROCESSNAME;
    //材质
    private String MOMMATERIAL;
    //规格
    private String MOMSPECIFICATION;
    //年
    private String MOMPLANYEAR;
    //月
    private String MOMPLANMONTHLY;
    //=================================================弯管任务主页===========================================================
    //弯管报工数量
    private Integer benNumber;
    //完成数量
    private BigDecimal MOMCOMPLETEQTY;
    //派发数量
    private  BigDecimal MOMDISTRIBUTIONQTY;
    //派工单明细id
    private String MOMDISPATCHINGDETAILORDERID;
    //零件图号
    private String COMPONENTDRAWINGNUMBER;
    //弯管图号
    private String ELBOWDRAWINGNUMBER;
    //落料长度
    private BigDecimal MOMBLANKINGLENGTH;
    //需求数量
    private BigDecimal MOMREQUIREDNUMBER;
    //单根弯头数
    private BigDecimal SINGLEELBOWNUMBER;
    //总弯头数
    private BigDecimal TOTALBENDSNUMBER;
    //弯管头数量
    private BigDecimal MOMELBOWHEADNUMBER;
    //计划数量
    private BigDecimal DISPATCHNUMBER;
    //已报数量
    private BigDecimal REPORTQTY;
    //弯管id
    private String ELBOWID;
    //零件图号
    private String MOMCOMPONENTDRAWINGNO;
    //弯管图号
    private String MOMBENDDRAWINGNO;
    //材料
    private String MATERIAL;
    //弯曲半径
    private String MOMBENDINGRADIUS;
    //弯管长度
    private BigDecimal MOMREQUIREDLENGTH;
    //划线数量
    private BigDecimal LINEATIONNUM;
    //划线完成量
    private BigDecimal LINEATIONFINSHNUM;
    //划线派工单明细id
    private String LINEATIONID;
    //标识 （0：未完成 1：已完成）
    private String flag;

}
