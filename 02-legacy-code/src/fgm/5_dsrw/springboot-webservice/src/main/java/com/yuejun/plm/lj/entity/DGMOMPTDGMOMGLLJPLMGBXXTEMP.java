package com.yuejun.plm.lj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * null
 */
@Data
@TableName("DGMOMPTDGMOMGLLJPLMGBXXTEMP")
public class DGMOMPTDGMOMGLLJPLMGBXXTEMP {

    private static final long serialVersionUID = 1L;

    /**
     * null
     */
    private String id;

    /**
     * null
     */
    private String bjth;

    /**
     * null
     */
    private String djgs;

    /**
     * null
     */
    private String hjgs;

    /**
     * null
     */
    private String labour;

    /**
     * null
     */
    private String momsync="0";

    /**
     * null
     */
    private String processid;

    /**
     * null
     */
    private String processstepcontent;

    /**
     * null
     */
    private String processstepid;

    /**
     * null
     */
    private String processstepnumber;

    /**
     * null
     */
    private String processstepversion;

    /**
     * null
     */
    private String processversion;

    /**
     * null
     */
    private String sddj;

    /**
     * null
     */
    private String sdhj;

    /**
     * null
     */
    private String sdzj;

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
    private String worktype;

    /**
     * null
     */
    private String zjgs;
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
