package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import lombok.Data;

/**
 * @Author sym
 * @name ReportingWorkRecordVo
 * @title null.java
 * @Date 2024:02:26 19:22:19
 **/
@Data
public class ReportingWorkRecordVo {
    //报工记录id
    private String ID;
    //总工时
    private String TOTALHOURS;
    //工作占比
    private String JOBPROPORTION;
    //工时
    private String WORKHOUR;
    //报工人
    private String REPORTWORKER;
    //班组
    private String MOMTEAMNAME;
    //报工时间
    private String MOMENDTIME;

}
