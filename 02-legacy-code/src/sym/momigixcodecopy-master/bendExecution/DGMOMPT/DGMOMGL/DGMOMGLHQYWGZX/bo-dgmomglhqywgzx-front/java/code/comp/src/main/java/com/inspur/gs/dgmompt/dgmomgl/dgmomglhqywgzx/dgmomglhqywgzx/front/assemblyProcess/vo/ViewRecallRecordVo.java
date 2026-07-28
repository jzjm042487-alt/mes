package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import lombok.Data;

/**
 * @Author sym
 * @name ViewRecallRecordVo
 * @title null.java
 * @Date 2024:03:28 19:22:33
 **/
@Data
public class ViewRecallRecordVo {
    //工序名称
    private String PROCESSNAME;
    //操作人
    private String USERNAME;
    //撤回
    private String RECALLTIME;
    //工号
    private String JOBNUMBER;
    //部件号
    private String PARTSDRAWINGNUMBER;
}
