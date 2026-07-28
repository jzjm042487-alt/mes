package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "DGMOMPTMOMDGFGMPLMSW")
public class SwYthBean {
    private String ID;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;
    /**
     * 所属部件版本
     */
    private String SSBJBB;
    /**
     * 所属部件图号
     */
    private String BJTH;
    /**
     *
     */
    private String OID;
    /**
     *
     */
    private byte[] DATASTR;
    /**
     *
     */
    private String MASTEREDOID;
    /**
     *
     */
    private String BRANCHID;
    /**
     *
     */
    private String VERSION;
    /**
     *
     */
    private String PARTCODE;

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
     * null
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * null
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;
}
