package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

/**
 * @Author sym
 * @name MaterialQuotaDatas
 * @title null.java
 * @Date 2024:04:07 11:07:26
 **/
@Data
@TableName(value = "DGMOMPTDGMOMGLFGMMATERSUM")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ROW")
public class MaterialQuotaData extends Base {

    private String ID;
    //文件名称
    @XmlElement(name = "WJMC")
    @TableField("MOMFILENAME")
    private String WJMC;

    //零件清单图号
    @XmlElement(name = "LJQDTH")
    @TableField("MOMPARTSDRAWINGNUMBER")
    private String LJQDTH;

    //版本
    @XmlElement(name = "BB")
    @TableField("BB")
    private String BB;

    //修订号
    @XmlElement(name = "XDH")
    @TableField("MOMREVISENUM")
    private String XDH;

    //序号
    @XmlElement(name = "XH")
    @TableField("")
    private String XH;

    //来源
    @XmlElement(name = "LY")
    @TableField("LY")
    private String LY;

    //材料名称
    @XmlElement(name = "CLMC")
    @TableField("MOMMRLNAME")
    private String CLMC;

    //材料规格
    @XmlElement(name = "CLGG")
    @TableField("MOMMRLSPEC")
    private String CLGG;

    //材料牌号
    @XmlElement(name = "CLPH")
    @TableField("MOMMRLRAW")
    private String CLPH;

    //物料编码
    @XmlElement(name = "WLBM")
    @TableField("MOMMRLCODE")
    private String WLBM;

    //技术条件
    @XmlElement(name = "JSTJ")
    @TableField("JSTJ")
    private String JSTJ;

    //单位
    @XmlElement(name = "DW")
    @TableField("DW")
    private String DW;

    //消耗定额
    @XmlElement(name = "XHDE")
    @TableField("QUOTA")
    private String XHDE;

    //车间
    @XmlElement(name = "CJ")
    @TableField("MOMFARM")
    private String CJ;

    //计量单位1
    @XmlElement(name = "JLDW1")
    @TableField("MOMLON")
    private String JLDW1;

    //计量单位2
    @XmlElement(name = "JLDW2")
    @TableField("MOMKILO")
    private String JLDW2;

    //消耗定额1
    @XmlElement(name = "XHDE1")
    @TableField("MOMQUOTA1")
    private String XHDE1;

    //消耗定额2
    @XmlElement(name = "XHDE2")
    @TableField("MOMQUOTA2")
    private String XHDE2;

}
