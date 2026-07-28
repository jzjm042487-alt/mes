package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo;

import lombok.Data;

/**
 * 根据主表ID查询详情
 *
 * @Author sym
 * @name GetDetailByMainIdVo
 * @title null.java
 * @Date 2024:11:19 15:59:52
 **/
@Data
public class GetDetailByMainIdVo {

    //主表ID
    private String ID;
    //结果表ID
    private String JGID;
    //明细表ID
    private String MXID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTNUMBER;
    //零件图号
    private String MOMCOMPONENTNUMBER;
    //批次号
    private String MOMBATCHNO;
    //检验标准
    private String MOMINSPECTIONSTANDARDS;
    //仪器名称
    private String TESTINGINSTRUMNAME;
    //仪器ID
    private String MOMYQID;
    //材质
    private String MOMMATERIALQUALITY;
    //规格
    private String MOMSPECIFICATIONS;
    //检测部位
    private String MOMDETECTINGLOCATION;
    //数据1
    private String MOMDATA1;
    //数据2
    private String MOMDATA2;
    //数据3
    private String MOMDATA3;
    //数据4
    private String MOMDATA4;
    //是否端盖
    private String MOMENDCAP;
    //是否合格
    private String MOMISQUALIFIED;
    //检测时间
    private String MOMDETECTIONTIME;
    //检测人
    private String DETECTIONUSE;
    //零件清单ID
    private String MOMCOMPONENTID;
    //结果表仪器ID
    private String MOMYQID1;
    //结果表仪器名称
    private String TESTINGINSTRUMNAME1;
    //检测形式
    private String MOMCHECKFORM;
    //是否端部（0：否 1：是）
    private String MOMISEND;
    //补偿值
    private String MOMBCZ;
    //排料图
    private String MomMarker;
    //车间Id
    private String MomWorkShopId;
}

