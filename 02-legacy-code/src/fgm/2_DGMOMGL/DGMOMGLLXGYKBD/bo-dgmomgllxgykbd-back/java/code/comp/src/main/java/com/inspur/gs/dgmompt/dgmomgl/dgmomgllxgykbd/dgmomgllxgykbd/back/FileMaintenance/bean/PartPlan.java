package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PartPlan {

    /**
     * 部件计划id
     */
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
     * 文件维护数
     */
    private BigDecimal documentcount;
    private List<FileMaintenance> fileList;
    private String momprojectplan;
    /**
     * 项目名称
     */
    private String momprojectname;
    /**
     * 是否生成文件
     */
    private String isgeneratefile;
    /**
     * 质量证明文件id
     */
    private String qualitycertificateid;

}
