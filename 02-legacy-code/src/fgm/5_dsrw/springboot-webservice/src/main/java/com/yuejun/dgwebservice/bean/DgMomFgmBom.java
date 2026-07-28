package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author fgm
 * @create 2023-06-14 16:54
 */
@Data
@TableName(value = "DGMOMPTDGFGMBOM")
public class DgMomFgmBom {

    private static final long serialVersionUID = 1L;

    private String GYLJQDID;
    private String WLID;

    private String MOMBATCHQUANTITY;

    private String MOMLOTQUANTITY;

    /**
     *
     */
    private String MOMSSBJGUID;

    /**
     *
     */
    private Date VERSION;

    /**
     *
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *
     */
    private String MOMCOMPONENTPID;

    /**
     *
     */
    private String MOMCOMPONENTGID;

    /**
     *
     */
    private String MOMBOMID;

    /**
     *
     */
    private String MOMDATASTATE;

    /**
     *
     */
    private String MOMBY5;

    /**
     *
     */
    private String MOMLEVELCODE;

    /**
     *
     */
    private String ID;

    /**
     *
     */
    private String MOMPBOMID;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *
     */
    private String MOMBY9;

    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     *
     */
    private String MOMBY10;

    /**
     *
     */
    private String MOMBY1;

    /**
     *
     */
    private String MOMBY7;

    /**
     *
     */
    private String MOMBY2;

    /**
     *
     */
    private String MOMVERSIONNUMBER;

    /**
     *
     */
    private String MOMWORKSHOPID;

    /**
     *
     */
    private String MOMCOMPONENTID;

    /**
     *
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *
     */
    private String MOMPROCESSROUTEID;

    /**
     *
     */
    private String MOMBY4;

    /**
     *
     */
    private Double MOMCONVERSIONQUANTITY;

    /**
     *
     */
    private String MOMBY3;

    /**
     *
     */
    private String MOMBY8;

    /**
     *
     */
    private String MOMPROCESSROUTEDETAILID;

    /**
     *
     */
    private String MOMBY6;

    /**
     *
     */
    private String MOMBJGUID;

    @TableField(exist = false)
    private String DRAWING;

    @TableField(exist = false)
    private String SEQNO;

    @TableField(exist = false)
    private String SSBJDH;


    @TableField(exist = false)
    private String MRL;


    @TableField(exist = false)
    private String DIAMETER;


    @TableField(exist = false)
    private String WALLTHICK;



}
