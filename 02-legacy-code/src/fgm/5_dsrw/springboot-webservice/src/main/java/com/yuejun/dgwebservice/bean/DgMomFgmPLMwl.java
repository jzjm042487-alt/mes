package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * DGMOMPTMOMDGFGMPLMWL(PLM物料)
 */

@Data
@TableName(value = "DGMOMPTMOMDGFGMPLMWL")
public class DgMomFgmPLMwl {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    /**
     * 部件类型
     */
    private String BJTYPE;

    /**
     * 物料图号
     */
    private String CADCODE;

    /**
     * 卡片类型
     */
    private String CARDTYPE;

    /**
     * 受压件标识
     */
    private String CURISPRESSURE;

    /**
     * 规格
     */
    private String DESCRISPECI;

    /**
     * 设计压力
     */
    private String DESIGNPRESSURE;

    /**
     * 是否水压
     */
    private String IFPRESS;

    /**
     * 制造标准
     */
    private String MANUFACTURINGSTANDARDS;

    /**
     * 材质
     */
    private String MATERIAL;

    /**
     * 物料描述
     */
    private String MDMQC;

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

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 物料ID
     */
    private String PARTID;

    /**
     * 物料名称
     */
    private String PARTNAME;

    /**
     * 物料编码
     */
    private String PARTNUMBER;

    /**
     * 采购标准
     */
    private String STANDARD;

    /**
     * 物料类型
     */
    private String TYPE;

    /**
     * 计量单位
     */
    private String UNIT;

    /**
     * 版本
     */

    @TableField(exist = false)
    private String VERSION;

    /**
     * 版本
     */

    @TableField("VERSION")
    private Date LCVERSION;

    /**
     * 物料版本
     */
    private String WLVERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 所属部件图号
     */
    private String BJTH;

    /**
     * 所属部件版本
     */
    private String SSBJBB;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;

}
