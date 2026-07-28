package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 弯管标准库
 */
@Data
public class WgStandardLibrary {
    /**
     * 弯管id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 弯管图号
     */
    private String mombenddrawingno;
    /**
     * 管子长度
     */
    private BigDecimal momrequiredlength;
    /**
     * 上(A)端
     */
    private String momupperend;
    /**
     * 下(B)端
     */
    private String momlowerend;
    /**
     * 弯曲半径R1
     */
    private String mombendingradiusr1;
    /**
     * 弯曲半径R2
     */
    private String mombendingradiusr2;
    /**
     * 弯管头数量
     */
    private BigDecimal momelbowheadnumber;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 余量上
     */
    private BigDecimal momupperstraightlength;
    /**
     * 余量下
     */
    private BigDecimal momlowerstraightlength;
    /**
     * 余量左
     */
    private BigDecimal momleftstraightlength;
    /**
     * 余量右
     */
    private BigDecimal momrightstraightlength;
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
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 零件名称
     */
    private String mompartname;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 0:标准库   1:零件清单
     */
    private Integer type;
    /**
     * 正反各半
     */
    private String momhalffrontandback;
    private String ssbjguid;
    /**
     * 单根弯管头数量
     */
    private BigDecimal momsingleelbowheadnumber;
    /**
     * 直段长度1
     */
    private String momstraightlength1;
    /**
     * 直段长度2
     */
    private String momstraightlength2;
    /**
     * 直段长度3
     */
    private String momstraightlength3;
    /**
     * 直段长度4
     */
    private String momstraightlength4;
    /**
     * C端长度
     */
    private String momcend;
    /**
     * L1端长度
     */
    private BigDecimal moml1length;
    /**
     * L2长度
     */
    private BigDecimal moml2length;
    /**
     * L3长度
     */
    private BigDecimal moml3length;
    /**
     * L4长度
     */
    private BigDecimal moml4length;
    /**
     * X长度
     */
    private BigDecimal momxlength;
    /**
     * Y长度
     */
    private BigDecimal momylength;
    /**
     * Z长度
     */
    private BigDecimal momzlength;
    /**
     * 孔组件编号
     */
    private String momholeassemblyno;
    /**
     * 弯管图号2
     */
    private String mombenddrawingno2;
    /**
     * 修改人
     */
    private String momcreateedit_lastchangedby;
    /**
     * 修改时间
     */
    private Date momcreateedit_lastchangedon;
}
