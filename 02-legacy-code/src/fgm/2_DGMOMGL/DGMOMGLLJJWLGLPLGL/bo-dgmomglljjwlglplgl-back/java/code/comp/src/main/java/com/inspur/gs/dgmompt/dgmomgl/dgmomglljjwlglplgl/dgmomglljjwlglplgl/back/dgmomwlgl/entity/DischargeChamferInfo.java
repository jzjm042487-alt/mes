package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class DischargeChamferInfo {
    /**
     * id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 零件长度
     */
    private BigDecimal momblankinglength;
    /**
     * 左倒角
     */
    private String momleftchamfer;
    /**
     * 右倒角
     */
    private String momrightchamfer;
    /**
     * 数量
     */
    private BigDecimal momnumber;
    /**
     * 完成数量
     */
    private BigDecimal momfinishnumber;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 零件图号
     */
    private String momcompdrawingno;
}
