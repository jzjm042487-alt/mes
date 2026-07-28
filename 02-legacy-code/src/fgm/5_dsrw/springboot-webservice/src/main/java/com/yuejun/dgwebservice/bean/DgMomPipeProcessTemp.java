package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

/**
 * 管子工艺流程卡临时表
 */

@Data
@TableName(value = "DGMOMPTDGMOMPIPEPROCESSTEMP")
@XmlRootElement(name = "ROW")
public class DgMomPipeProcessTemp extends BaseP {

    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    private String ID;

    /**
     * 
     */
    private String BB;

    /**
     * 
     */
    private String BJGUID;

    /**
     * 
     */
    private String CAPPREVISION;

    /**
     * 
     */
    private String CD;

    /**
     * 
     */
    private String CJ;

    /**
     * 
     */
    private String CLGG;

    /**
     * 
     */
    private String CLPH;

    /**
     * 
     */
    private String CODE;

    /**
     * 
     */
    private String CPGZH;

    /**
     * 
     */
    private String CPMC;

    /**
     * 
     */
    private Date CREATEDATE;

    /**
     * 
     */
    private String CREATEID;

    /**
     * 
     */
    private String DATAROLE;

    /**
     * 
     */
    private String DATAROLE1;

    /**
     * 
     */
    private String DATAROLE2;

    /**
     * 
     */
    private String DELETED;

    /**
     * 
     */
    private String DJGS;

    /**
     * 
     */
    private String DW;

    /**
     * 
     */
    private String FILEGUID;

    /**
     * 
     */
    private String FILEID;

    /**
     * 
     */
    private String GXBM;

    /**
     * 
     */
    private String GXMC;

    /**
     * 
     */
    private String GZ;

    /**
     * 
     */
    private String GZL;

    /**
     * 
     */
    private String GZTH;

    /**
     * 
     */
    private String HJGS;

    /**
     * 
     */
    private String HK;

    /**
     * 
     */
    private Integer ISACTIVE;

    /**
     * 
     */
    private Integer ISDELETE;

    /**
     * 
     */
    private String JH;

    /**
     * 
     */
    private String JLXH;

    /**
     * 
     */
    private String KZD;

    /**
     * 
     */
    private String LJMC;

    /**
     * 
     */
    private String LJQDTH;

    /**
     * 
     */
    private Date MODIFYDATE;

    /**
     * 
     */
    private String MODIFYID;

    /**
     * 
     */
    private String R1;

    /**
     * 
     */
    private String R2;

    /**
     * 
     */
    private String R3;

    /**
     * 
     */
    private String SB;

    /**
     * 
     */
    private String SL;

    /**
     * 
     */
    private String SSBJBB;

    /**
     * 
     */
    private String SSBJDH;

    /**
     * 
     */
    private String SSBJGUID;

    /**
     * 
     */
    private String SSLJBB;

    /**
     * 
     */
    private String SSLJDH;

    /**
     * 
     */
    private String SSLJGUID;

    /**
     * 
     */
    private String UDA1;

    /**
     * 
     */
    private String UDA10;

    /**
     * 
     */
    private String UDA1C;

    /**
     * 
     */
    private String UDA1N;

    /**
     * 
     */
    private String UDA2;

    /**
     * 
     */
    private String UDA2C;

    /**
     * 
     */
    private String UDA2N;

    /**
     * 
     */
    private String UDA3;

    /**
     * 
     */
    private String UDA3C;

    /**
     * 
     */
    private String UDA3N;

    /**
     * 
     */
    private String UDA4;

    /**
     * 
     */
    private String UDA4C;

    /**
     * 
     */
    private String UDA4N;

    /**
     * 
     */
    private String UDA5;

    /**
     * 
     */
    private String UDA5C;

    /**
     * 
     */
    private String UDA5N;

    /**
     * 
     */
    private String UDA6;

    /**
     * 
     */
    private String UDA7;

    /**
     * 
     */
    private String UDA8;

    /**
     * 
     */
    private String UDA9;

    /**
     * 
     */
    private Date VERSION;

    /**
     * 
     */
    private String WJMC;

    /**
     * 
     */
    private String XDH;

    /**
     * 
     */
    private String XH;

    /**
     * 
     */
    private String Y1;

    /**
     * 
     */
    private String Y2;

    /**
     * 
     */
    private String Y3;

    /**
     * 
     */
    private String ZCWJHJHC;

    /**
     * 
     */
    private String ZJGS;

    /**
     *
     */
    @TableField(exist = false)
    private String JLXH1;

    @TableField(exist = false)
    private String XH1;


}
