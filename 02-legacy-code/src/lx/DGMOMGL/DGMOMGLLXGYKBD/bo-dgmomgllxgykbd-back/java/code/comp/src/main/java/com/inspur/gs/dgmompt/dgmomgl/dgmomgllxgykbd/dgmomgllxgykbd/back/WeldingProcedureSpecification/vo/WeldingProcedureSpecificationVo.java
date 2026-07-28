package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo;

import lombok.Data;

@Data
public class WeldingProcedureSpecificationVo {

    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * WPS号
     */
    private String wpsnumber;
    private String id;
    private String ids;
}
