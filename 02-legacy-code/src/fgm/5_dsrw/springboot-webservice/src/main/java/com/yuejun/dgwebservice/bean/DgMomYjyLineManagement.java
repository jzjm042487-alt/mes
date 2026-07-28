package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "DGMOMPTDGYJYLINEMANAGEMENT")
public class DgMomYjyLineManagement {

    private static final long serialVersionUID = 1L;

    /**
     *   
     */
    private String ID;

    /**
     *   
     */
    private String MOMBY1;

    /**
     *   
     */
    private String MOMBY10;

    /**
     *   
     */
    private String MOMBY2;

    /**
     *   
     */
    private String MOMBY3;

    /**
     *   
     */
    private String MOMBY4;

    /**
     *   
     */
    private String MOMBY5;

    /**
     *   
     */
    private String MOMBY6;

    /**
     *   
     */
    private String MOMBY7;

    /**
     *   
     */
    private String MOMBY8;

    /**
     *   
     */
    private String MOMBY9;

    /**
     *   
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *   
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *   
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *   
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     *   
     */
    private String MOMDATASTATE;

    /**
     *   
     */
    private String MOMLINECODE;

    /**
     *   
     */
    private String MOMLINENAME;

    /**
     *   
     */
    private String MOMPRODUCTIONTYPE;

    /**
     *   
     */
    private String MOMWORKCENTERNAME;

    /**
     *   
     */
    private Date VERSION;

    /**
     *   
     */
    private String MOMFACTORYNAME;


    @TableField(exist = false)
    private String GCID;


    @TableField(exist = false)
    private String FACTORYNAME;


    private String MOMLINEMETHOD;



}
