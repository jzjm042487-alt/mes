package com.yuejun.orginfo.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 组织机构实体（MDM 同步）。
 * 表结构：C_ORG_STARTDATE、C_ORG_ENDDATE、CREATETIME、MODIFYDATE 为 DATE 类型；新增 CREATEUSER、MODIFYUSER。
 */
@Data
@TableName(value = "T_ORG")
public class TOrg {

    @TableId(value = "C_ORG_ID", type = IdType.INPUT)
    private String cOrgId;
    @TableField("C_ORG_SEQUENCE")
    private Integer cOrgSequence;
    @TableField("VERSION")
    private Integer version;
    @TableField("STATUS")
    private Integer status;
    @TableField("C_ORG_SIMPLECNAME")
    private String cOrgSimplecname;
    @TableField("C_ORG_FULLCNAME")
    private String cOrgFullcname;
    @TableField("C_ORG_LEVEL")
    private String cOrgLevel;
    @TableField("C_ORG_PARENTID")
    private String cOrgParentid;
    @TableField("C_ORG_CATECODE")
    private String cOrgCatecode;
    @TableField("C_MAIN_FZR")
    private String cMainFzr;
    @TableField("C_OTHER_FZR")
    private String cOtherFzr;
    @TableField("C_ORG_DC_GL")
    private String cOrgDcGl;
    @TableField("C_ORG_STARTDATE")
    private Date cOrgStartdate;
    @TableField("C_ORG_ENDDATE")
    private Date cOrgEnddate;
    @TableField("C_ORG_JGPZ")
    private String cOrgJgpz;
    @TableField("C_ORG_FICTITIOUS")
    private String cOrgFictitious;
    @TableField("C_ORG_JOINTORG")
    private String cOrgJointorg;
    @TableField("CREATEUSER")
    private String createuser;
    @TableField("CREATETIME")
    private Date createtime;
    @TableField("MODIFYUSER")
    private String modifyuser;
    @TableField("MODIFYDATE")
    private Date modifydate;
}
