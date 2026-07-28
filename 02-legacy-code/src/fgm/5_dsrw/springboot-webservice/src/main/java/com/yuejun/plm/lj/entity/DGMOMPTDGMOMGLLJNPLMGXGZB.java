package com.yuejun.plm.lj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * null
 */
@TableName("DGMOMPTDGMOMGLLJNPLMGXGZB")
@Data
public class DGMOMPTDGMOMGLLJNPLMGXGZB {

    private static final long serialVersionUID = 1L;

    /**
     * null
     */
    private String id;

    /**
     * null
     */
    private String bjcode;

    /**
     * null
     */
    private String bjid;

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
    private String momdatastate="0";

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
    private String toolingtype;

    /**
     * null
     */
    private Date version=new Date();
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
