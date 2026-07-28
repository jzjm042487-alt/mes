package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

/**
 * @Author sym
 * @Date 2023:09:21 15:49:56
 **/
@Data
public class ReportUsers {
    //数据id
    private String ID;
    //班组id
    private String  TEANID;
    //班组
    private String MOMDISPATCHINGGROUP;
    //人员id
    private String  EMPLOYEEID;
    //人员名称
    private String  EMPLOYEENAME;
    //完工数量（百分比）
    private String  MOMCOMPLETEDQUANTNO;
    //报工时间
    private String MOMENDTIME;
    //工序名称
    private String PROCESSNAME;
    //工序名称
    private String JOBNUMBER;
    //部件号
    private String PARTSDRAWINGNUMBER;
    //流程号
    private String MOMCODENUMBER;
}
