package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 排班日历
 */

@Data
@TableName(value = "DGMOMPTDGYJYSCHEDULINGPLAN")
public class DgMomYjySchedulingPlan {
    private static final long serialVersionUID = 1L;

    /**
     *   
     */
    private String ID;

    /**
     *   
     */
    private String MOMAFFILIATEDFACTORY;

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
    private String MOMCLASSES;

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
    private Date MOMENDTIME;

    /**
     *   
     */
    private Date MOMSTARTTIME;

    /**
     *   
     */
    private String MOMTEAM;

    /**
     *   
     */
    private Date VERSION;

    /**
     *   
     */
    private String MOMLINEMANAGEMEN;


    @TableField(exist = false)
    private String MOMLINENAME;


    @TableField(exist = false)
    private String MOMTEAMNAME;


    @TableField(exist = false)
    private String MOMUSERNAME;

    
}
