package com.yuejun.userinfo.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 人员信息实体（MDM 同步）
 */
@Data
@TableName(value = "T_EMP")
public class TEmp {

    @TableId(value = "C_EMP_ID", type = IdType.INPUT)
    private String cEmpId;
    @TableField("C_EMP_NAME")
    private String cEmpName;
    @TableField("C_ORG_ID")
    private String cOrgId;
    @TableField("C_PERSG")
    private String cPersg;
    @TableField("C_EMP_GROUP")
    private String cEmpGroup;
    @TableField("C_PERSK")
    private String cPersk;
    @TableField("C_EMP_SUBGROUP")
    private String cEmpSubgroup;
    @TableField("C_EMP_JOBID")
    private String cEmpJobid;
    @TableField("C_EMP_JOBFULLNAME")
    private String cEmpJobfullname;
    @TableField("C_EMP_CARDTYPE")
    private String cEmpCardtype;
    @TableField("C_EMP_CARDENO")
    private String cEmpCardeno;
    @TableField("C_EMP_COUNTRY")
    private String cEmpCountry;
    @TableField("C_EMP_NATION")
    private String cEmpNation;
    @TableField("C_EMP_SEX")
    private String cEmpSex;
    @TableField("C_EMP_BIRTHDAY")
    private Date cEmpBirthday;
    @TableField("C_EMP_POLITICALSTATUS")
    private String cEmpPoliticalstatus;
    @TableField("C_EMP_WORKDATE")
    private Date cEmpWorkdate;
    @TableField("C_EMP_COMPANYDATE")
    private Date cEmpCompanydate;
    @TableField("C_EMP_MOBILENUMBER")
    private String cEmpMobilenumber;
    @TableField("C_EMP_OFFICENUMBER")
    private String cEmpOfficenumber;
    @TableField("C_EMAIL")
    private String cEmail;
    @TableField("C_EMP_DEGREE")
    private String cEmpDegree;
    @TableField("C_EMP_EDUCATION")
    private String cEmpEducation;
    @TableField("C_EMP_PROSKILLSLEVEL")
    private String cEmpProskillslevel;
    @TableField("C_EMP_POSTSERIES")
    private String cEmpPostseries;
    @TableField("C_EMP_POST")
    private String cEmpPost;
    @TableField("C_POSTSERIESNAME")
    private String cPostseriesname;
    @TableField("C_WERKS")
    private String cWerks;
    @TableField("C_WERKSTXT")
    private String cWerkstxt;
    @TableField("CREATEUSER")
    private String createuser;
    @TableField("CREATETIME")
    private Date createtime;
    @TableField("MODIFYUSER")
    private String modifyuser;
    @TableField("MODIFYDATE")
    private Date modifydate;
}
