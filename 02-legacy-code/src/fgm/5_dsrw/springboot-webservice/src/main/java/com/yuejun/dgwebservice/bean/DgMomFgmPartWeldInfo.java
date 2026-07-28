package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 部件下所有的焊缝信息
 * 部件焊缝信息表
 */
@Data
@TableName(value = "DGMOMPTDGMOMFGMPARTWELD")
public class DgMomFgmPartWeldInfo {

    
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
    private String MOMHFBM;

    /**
     *   
     */
    private String MOMPARENTBOMID1;

    /**
     *   
     */
    private String MOMPARENTBOMID2;

    /**
     *   
     */
    private String MOMPARENTDRAWING1;

    /**
     *   
     */
    private String MOMPARENTDRAWING2;

    /**
     *   
     */
    private String MOMPARENTGROOVEANGLE1;

    /**
     *   
     */
    private String MOMPARENTGROOVEANGLE2;

    /**
     *   
     */
    private String MOMPARENTGROOVETYPE1;

    /**
     *   
     */
    private String MOMPARENTGROOVETYPE2;

    /**
     *   
     */
    private String MOMPARENTMATERIAL1;

    /**
     *   
     */
    private String MOMPARENTMATERIAL2;

    /**
     *   
     */
    private String MOMPARENTOUTDIAMETER1;

    /**
     *   
     */
    private String MOMPARENTOUTDIAMETER2;

    /**
     *   
     */
    private String MOMPARENTWALLTHICKNESS1;

    /**
     *   
     */
    private String MOMPARENTWALLTHICKNESS2;

    /**
     *   
     */
    private String MOMTOPBOMLEVEL;

    /**
     *   
     */
    private String MOMWELDANDPARTTYPEID;

    /**
     *   
     */
    private String MOMWELDTYPENAME;

    /**
     *   
     */
    private String MOMWIID;

    /**
     *   
     */
    private String MOMWPSCODE;

    /**
     *   
     */
    private String MOMWPSID;

    /**
     *   
     */
    private Date VERSION;

    /**
     *   
     */
    private String WORKSHOPLD;


    @TableField(exist = false)
    private String SSBJGUID;

    @TableField(exist = false)
    private String SEQNO;

    @TableField(exist = false)
    private String SEQNO2;


}
