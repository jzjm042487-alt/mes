package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo;

import lombok.Data;

/**
 * 焊接参数查询请求VO
 */
@Data
public class WeldingParamsReqVo {

    /**
     * WPS号
     */
    private String wpsnumber;

    /**
     * 焊材类型
     */
    private String weldingfillermetaltype;

    /**
     * 焊丝直径
     */
    private String fillermetaldiameter;
}
