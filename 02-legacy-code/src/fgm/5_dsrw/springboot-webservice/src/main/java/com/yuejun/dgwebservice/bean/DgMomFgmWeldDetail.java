package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 焊缝明细表
 * 记录的是谁和谁焊，用什么焊接方法，用什么焊材信息；
 */

@Data
@TableName(value = "DGMOMPTDGMOMFGMWELDDETAIL")
public class DgMomFgmWeldDetail {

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
    private String MOMWELDINGQUALIFICATION;

    /**
     *    
     */
    private String MOMWELDINGQUALIFICATIONID;

    /**
     *    
     */
    private String MOMWELDMATERIAL;

    /**
     *    
     */
    private String MOMWELDMATERIALGG;

    /**
     *    
     */
    private String MOMWELDMATERIALPH;

    /**
     *    
     */
    private String MOMWELDMATERIALTYPE;

    /**
     *    
     */
    private Double MOMWELDMATERIALYL;

    /**
     *    
     */
    private String MOMWELDMETHODID;

    /**
     *    
     */
    private String MOMWELDMETHODNAME;

    /**
     *    
     */
    private String PARENTID;

    /**
     *    
     */
    private String WORKSHOPID;
    
}
