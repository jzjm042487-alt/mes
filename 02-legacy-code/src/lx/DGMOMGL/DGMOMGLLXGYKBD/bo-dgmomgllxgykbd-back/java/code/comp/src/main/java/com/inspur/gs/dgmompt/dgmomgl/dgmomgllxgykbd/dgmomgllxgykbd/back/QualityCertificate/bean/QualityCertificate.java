package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.bean;

import lombok.Data;

import java.util.Date;

/**
 * 质量证明书
 */
@Data
public class QualityCertificate {
    private String id;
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
    private String mompartdrawingno;
    /**
     * 部件名称
     */
    private String mompartdrawingname;
    /**
     * 项目名称
     */
    private String momprojectname;
    /**
     * 项目
     */
    private String momitem;
    /**
     * 是否生成文件
     */
    private String momisgeneratefile;
    /**
     * 生成人
     */
    private String momgenerator;
    /**
     * 生成时间
     */
    private String momgenerationtime;
    /**
     * 文件id
     */
    private String momfileid;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 订货单位
     */
    private String momorderingunit;
    /**
     * 最终用户
     */
    private String momfinaluser;
    /**
     * 生成时间
     */
    private Date momgenerationdate;
    /**
     * 序号
     */
    private String momserialnumber;
    /**
     * 质量文件id
     */
    private String qualitycertificateid;

}
