package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 工序物料消耗表
 */
@Data
@TableName(value = "DGMOMPTDGMOMGLFGMJCSJWLXH")
public class DgMomPtFgmJcsjwlxh {

    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    private String ID;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段3
     */
    private String MOMBY3;

    /**
     * 备用字段4
     */
    private String MOMBY4;

    /**
     * 备用字段5
     */
    private String MOMBY5;

    /**
     * 备用字段6
     */
    private String MOMBY6;

    /**
     * 备用字段7
     */
    private String MOMBY7;

    /**
     * 备用字段8
     */
    private String MOMBY8;

    /**
     * 备用字段9
     */
    private String MOMBY9;

    /**
     * 零件清单ID
     */
    private String MOMCOMPONENTID;

    /**
     * null
     */
    private String MOMCREATEEDIT;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 工艺路线明细ID
     */
    private String MOMPROCESSROUTEDETAILID;

    /**
     * 单件消耗数量
     */
    private String MOMSINGLENUMBER;

    /**
     * 总消耗数量
     */
    private String MOMTOTALNUMBER;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPID;

    /**
     * 编码
     */
    private String MOMCODE;

    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 部件号
     */
    private String MOMPARTSDRAWINGNUMBER;



    @TableField(exist = false)
    private String MOMPROCEDURECODE;
    @TableField(exist = false)
    private String MOMPROCEDURECONTENT;
    @TableField(exist = false)
    private String MOMSSBJGUID;
    @TableField(exist = false)
    private String MOMCOMPONENTGID;
    @TableField(exist = false)
    private String MOMLEVELCODE;


    @TableField(exist = false)
    private String COMPCODE;
    @TableField(exist = false)
    private String COMPNAME;
    @TableField(exist = false)
    private String DRAWING;
    @TableField(exist = false)
    private String SSBJDH;





}
