package com.yuejun.plm.lj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * null
 */
@Data
@TableName("DGMOMPTDGMOMGLLJPLMGXHFTEMP")
public class DGMOMPTDGMOMGLLJPLMGXHFTEMP  {

    private static final long serialVersionUID = 1L;

    /**
     * null
     */
    private String hfid;

    /**
     * null
     */
    private String id;

    /**
     * null
     */
    private String basemetal1grade;

    /**
     * null
     */
    private String basemetal1name;

    /**
     * null
     */
    private String basemetal1number;

    /**
     * null
     */
    private String basemetal1serialnumber;

    /**
     * null
     */
    private String basemetal1specification;

    /**
     * null
     */
    private String basemetal2grades;

    /**
     * null
     */
    private String basemetal2name;

    /**
     * null
     */
    private String basemetal2number;

    /**
     * null
     */
    private String basemetal2serialnumber;

    /**
     * null
     */
    private String basemetal2specifications;

    /**
     * null
     */
    private String bjth;

    /**
     * null
     */
    private String cardfileid;

    /**
     * null
     */
    private String cardfileversion;

    /**
     * null
     */
    private String hfbm;

    /**
     * null
     */
    private String hflx;

    /**
     * null
     */
    private String hjff;

    /**
     * null
     */
    private String momsync="0";

    /**
     * null
     */
    private String num;

    /**
     * null
     */
    private String parentdrawing1;

    /**
     * null
     */
    private String parentdrawing2;

    /**
     * null
     */
    private String processid;

    /**
     * null
     */
    private String processversion;

    /**
     * null
     */
    private String ssbjbb;

    /**
     * null
     */
    private String ssbjguid;

    /**
     * null
     */
    private Date version=new Date();

    /**
     * null
     */
    private String weldingrecordnumber;

    /**
     * null
     */
    private String winumber;

    /**
     * null
     */
    private String wpsnumber;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon=new Date();

    /**
     * 创建人
     */
    private String momcreateedit_lastchangedby="NPLMTOMOM";

    /**
     * 更新时间
     */
    private Date momcreateedit_lastchangedon=new Date();

    /**
     * 更新人
     */
    private String momcreateedit_createdby="NPLMTOMOM";
}
