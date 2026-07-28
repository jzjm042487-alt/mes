package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * 工艺流转卡
 */
@Data
@TableName(value = "MOM_ROUTE_FLOW_IF_JK")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ROW")
public class CraftFlowCart extends Base {

    @TableField("WJMC")
    @XmlElement(name = "WJMC")
    private String WJMC;

    @TableField("LJTH")
    @XmlElement(name = "LJTH")
    private String LJTH;

    @TableField("LJBM")
    @XmlElement(name = "LJBM")
    private String LJBM;

    @TableField("LJMC")
    @XmlElement(name = "LJMC")
    private String LJMC;

    @TableField("BB")
    @XmlElement(name = "BB")
    private String BB;

    @TableField("XDH")
    @XmlElement(name = "XDH")
    private String XDH;

    @TableField("JH")
    @XmlElement(name = "JH")
    private String JH;

    @TableField("XH")
    @XmlElement(name = "XH")
    private String XH;

    @TableField("GXBM")
    @XmlElement(name = "GXBM")
    private String GXBM;

    @TableField("GXMC")
    @XmlElement(name = "GXMC")
    private String GXMC;

    @TableField("GXNR")
    @XmlElement(name = "GXNR")
    private String GXNR;

    @TableField("SB")
    @XmlElement(name = "SB")
    private String SB;

    @TableField("GZ")
    @XmlElement(name = "GZ")
    private String GZ;

    @TableField("GZTH")
    @XmlElement(name = "GZTH")
    private String GZTH;

    @TableField("KZD1")
    @XmlElement(name = "KZD1")
    private String KZD1;

    @TableField("KZD2")
    @XmlElement(name = "KZD2")
    private String KZD2;

    @TableField("KZD3")
    @XmlElement(name = "KZD3")
    private String KZD3;

    @TableField("DJGS")
    @XmlElement(name = "DJGS")
    private String DJGS;

    @TableField("HJGS")
    @XmlElement(name = "HJGS")
    private String HJGS;

    @TableField("ZJGS")
    @XmlElement(name = "ZJGS")
    private String ZJGS;

    @TableField("XLCC")
    @XmlElement(name = "XLCC")
    private String XLCC;

    @TableField("JLXH")
    @XmlElement(name = "JLXH")
    private String JLXH;

    @TableField("CJ")
    @XmlElement(name = "CJ")
    private String CJ;

    @TableField("SL")
    @XmlElement(name = "SL")
    private String SL;

    @TableField("CLPH")
    @XmlElement(name = "CLPH")
    private String CLPH;

    @TableField("CLGG")
    @XmlElement(name = "CLGG")
    private String CLGG;

    @TableField("BJMC")
    @XmlElement(name = "BJMC")
    private String BJMC;

    @TableField("ZCMJ")
    @XmlElement(name = "ZCWJ")
    private String ZCMJ;

    @TableField("SDDJ")
    @XmlElement(name = "SDDJ")
    private String SDDJ;

    @TableField("SDHJ")
    @XmlElement(name = "SDHJ")
    private String SDHJ;

    @TableField("SDZJ")
    @XmlElement(name = "SDZJ")
    private String SDZJ;

    @TableField("IS_ACTIVE")
    private Integer ISACTIVE;

    @TableField("CARDNAME")
    private String CARDNAME;

    @TableField("YTHGXXH")
    private String YTHGXXH;

    @TableField("CONTROLQAQC")
    private String CONTROLQAQC;
}
