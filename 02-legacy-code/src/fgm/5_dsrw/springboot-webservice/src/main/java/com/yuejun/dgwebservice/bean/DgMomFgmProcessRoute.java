package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author fgm
 * @create 2023-06-19 10:45
 * 工艺路线主表
 */
@Data
@TableName(value = "DGMOMPTDGFGMPROCESSROUTE")
public class DgMomFgmProcessRoute {

    private static final long serialVersionUID = 1L;


    /**
     *
     */
    private String MOMBY2;

    /**
     *
     */
    private String MOMWORKSHOP;

    /**
     *
     */
    private String MOMCOMPONENTGID;

    /**
     *
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *
     */
    private String MOMVERSIONNUMBER;

    /**
     *
     */
    private String ID;

    /**
     * 存放BOMID
     */
    private String MOMBY10;

    /**
     *
     */
    private String MOMFILENUMBERS;

    /**
     *
     */
    private String MOMBY1;

    /**
     *
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *
     */
    private String MOMDATASTATE;

    /**
     *
     */
    private String MOMPROCESSROUTENAME;

    /**
     *
     */
    private String MOMBY6;

    /**
     *
     */
    private String MOMBY3;

    /**
     *
     */
    private String MOMBY9;

    /**
     *
     */
    private String MOMBY5;

    /**
     *
     */
    private String MOMBY8;

    /**
     *
     */
    private String MOMBY4;

    /**
     *
     */
    private String MOMCOMPONENTID;

    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     *
     */
    private String MOMBY7;

    /**
     *
     */
    private Date VERSION;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBY;


    @TableField(exist = false)
    private String SSBJGUID;

    @TableField(exist = false)
    private String MOMBOMID;

    @TableField(exist = false)
    private String GID;

    @TableField(exist = false)
    private String DRAWING;

    @TableField(exist = false)
    private String SEQNO;

    @TableField(exist = false)
    private String FILENAME;

    @TableField(exist = false)
    private String GYBZ;

    @TableField(exist = false)
    private String MOMLEVELCODE;

    @TableField(exist = false)
    private String SSBJDH;

    @TableField(exist = false)
    private String WJH101;

    @TableField(exist = false)
    private String WJH102;

    @TableField(exist = false)
    private String WJH103;

    @TableField(exist = false)
    private String WJH104;

    @TableField(exist = false)
    private String WJH106;

    @TableField(exist = false)
    private String WJH201;

    @TableField(exist = false)
    private String MOMSSBJGUID;

    @TableField(exist = false)
    private String COMPCODE;

    @TableField(exist = false)
    private String COMPNAME;

    @TableField(exist = false)
    private String FARM;


}
