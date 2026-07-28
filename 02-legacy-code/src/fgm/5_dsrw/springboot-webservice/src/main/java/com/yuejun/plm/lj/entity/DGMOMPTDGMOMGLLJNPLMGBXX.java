package com.yuejun.plm.lj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * null
 */
@Data
@TableName("DGMOMPTDGMOMGLLJNPLMGBXX")
public class DGMOMPTDGMOMGLLJNPLMGBXX {

    private static final long serialVersionUID = 1L;

    /**
     * null
     */
    private String id;

    /**
     * 部件图号
     */
    private String bjth;

    /**
     * 单件工时
     */
    private String djgs;

    /**
     * 合计工时
     */
    private String hjgs;

    /**
     * 是否人工判断
     */
    private String labour;

    /**
     * 数据状态
     */
    private String momdatastate="0";

    /**
     * 工序ID
     */
    private String processid;

    /**
     * 工步内容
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
     * 工步版本
     */
    private String processstepversion;

    /**
     * 工序版本
     */
    private String processversion;

    /**
     * 实动单件
     */
    private String sddj;

    /**
     * 实动合计
     */
    private String sdhj;

    /**
     * 实动准结
     */
    private String sdzj;

    /**
     * 所属部件所属版本
     */
    private String ssbjbb;

    /**
     * 所属部件guid
     */
    private String ssbjguid;

    /**
     * 版本
     */
    private Date version=new Date();

    /**
     * 工种
     */
    private String worktype;

    /**
     * 准结工时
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
