package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo;

import lombok.Data;

@Data
public class QueryPlanVo {

    //生产管理ID
    private String ID;
    //工号
    private String MOMJOBNUMBER;
    //部件图号
    private String MOMPARTSDRAWINGNUMBER;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //计划月
    private String MOMPLANMONTHLY;
    //计划年
    private String MOMPLANYEAR;
    //项目计划
    private String MOMPROJECTPLAN;
    //项目名称
    private String MOMPROJECTNAME;
    //ssbjguid
    private String SSBJID;
    //车间ID
    private String MOMWORKSHOPLD;
    //编制状态（0：未编制 1：已编制）
    private String PLANNINGSTATUS;
}
