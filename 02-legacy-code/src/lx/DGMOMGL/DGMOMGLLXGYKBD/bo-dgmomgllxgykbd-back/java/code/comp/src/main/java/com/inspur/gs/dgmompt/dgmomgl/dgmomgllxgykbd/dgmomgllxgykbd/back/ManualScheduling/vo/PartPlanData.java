package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManualScheduling.vo;

import lombok.Data;

@Data
public class PartPlanData {
    private String id;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartsdrawingnumber;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 零件图号
     */
    private String componentdrawingname;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
}
