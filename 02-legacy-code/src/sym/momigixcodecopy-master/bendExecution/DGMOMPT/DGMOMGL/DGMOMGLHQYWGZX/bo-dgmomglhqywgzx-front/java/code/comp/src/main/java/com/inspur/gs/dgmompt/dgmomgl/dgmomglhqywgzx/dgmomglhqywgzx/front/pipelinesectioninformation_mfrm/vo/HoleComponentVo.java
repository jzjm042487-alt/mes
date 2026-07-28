package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @Date 2023:09:21 15:29:40
 **/
@Data
public class HoleComponentVo {

    //年
    private String MOMPLANYEAR;
    //月
    private String MOMPLANMONTHLY;

    //派工单明细id
    private String ID;
    private String MOMDISPATCHINGDETAILORDERID;
    //工号
    private String MOMJOBNUMBER;
    //部件图号
    private String MOMPARTDRAWINGNO;
    //零件订单id
    private String MOMCOMPONENTORDERID;
    //孔组件编号
    //private String MOMHOLEASSEMBLYNO;
    private String HOLEASSEMBLY;
    //班组
    private String MOMDISPATCHINGGROUP;
    //计划完成时间
    private String MOMCOMPLETETIME;
    //零件名称
    private String MOMPARTNAME;
    //零件号
    private String MOMCOMPONENTDRAWINGNO;
    //材质
    private String MOMMATERIAL;
    //规格
    private String MOMSPECIFICATION;
    //计划日期
    private String PLANDATE;
    //报工状态
    private String REPORTSTATUS;
    //工编码序
    private String PROCESSNO;
    //工序名称
    private String PROCESSNAME;
    //工序内容
    private String PROCESSCONTENT;
    //班组
    private String MOMTEAMNAME;
    //派工单明细计划数量
    private String DISPATCHNUMBER;
    //完成进度
    private String PERCENT;
    //报工人员明细
    private List<ReportUsers> reportUsers;

    private String JOBNUMBER;

    private String PARTSDRAWINGNUMBER;

    private String COMPONENTDRAWINGNUMBER;
    //标识
    private String flag;

}