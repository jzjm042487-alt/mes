package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.vo;

import lombok.Data;

@Data
public class QueryCertificateVo {
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    private String ids;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartsdrawingnumber;
    /**
     * 部件名称
     */
    private String mompartsdrawingname;
    /**
     * 项目计划
     */
    private String momprojectplan;
}
