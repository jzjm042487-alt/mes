package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class SharedSegment {
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 排料主表id
     */
    private String mompljlbid;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partdrawingno;
    /**
     * 零件图号
     */
    private String componentdrawingno;
    /**
     * 元件图号
     */
    private String elementdrawingno;
    /**
     * 段号
     */
    private String continuoussegmentnumber;
    /**
     * 材质
     */
    private String material;
    /**
     * 规格
     */
    private String specification;
    /**
     * 长度
     */
    private String blankinglength;
    /**
     * 左倒角
     */
    private String momleftchamfer;
    /**
     * 右倒角
     */
    private String momrightchamfer;
    /**
     * 左磨光
     */
    private String momleftpolish;
    /**
     * 左磨光
     */
    private String momrightpolish;
    /**
     * 左内镗
     */
    private String momleftinsideboring;
    /**
     * 右内镗
     */
    private String momrightinsideboring;
    /**
     * 左焊口
     */
    private String momleftweld;
    /**
     * 右焊口
     */
    private String momrightweld;
    /**
     * 弯管头
     */
    private BigDecimal mombendnumber;
    /**
     * 挤压数
     */
    private BigDecimal momextrusionnumber;
    /**
     * 弯管半径
     */
    private String mombendradius;
    /**
     * 焊口壁厚
     */
    private String momweldwallthickness;
    /**
     * 设计数量
     */
    private BigDecimal momdesignquantity;
    /**
     * 共用段设计数量
     */
    private BigDecimal momshareddesignquantity;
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
}
