package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.vo;

import lombok.Data;

@Data
public class QueryBindingVo {
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 所属部件id
     */
    private String ssbjid;
    private String ssbjids;
}
