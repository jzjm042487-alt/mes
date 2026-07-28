package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 落料单自动焊
 */
@Data
public class ZdhCopy {
    /**
     * 所需长度
     */
    private BigDecimal momrequiredlength;
    /**
     * 行号
     */
    private BigDecimal momlinenumber;
    /**
     * 列号
     */
    private BigDecimal momcolumnnumber;
    /**
     * 旋转
     */
    private BigDecimal rotate;
    /**
     *  图形是否翻转
     */
    private String flip;
    /**
     * 备注
     */
    private String comments;
    /**
     * 向（左/右）偏移
     */
    private String momoffsetdirection;
    /**
     * 间距值标记侧（左/右）
     */
    private String momspacingside;
    /**
     * 编组编号
     */
    private String momformationnumber;
    /**
     * 编组编码
     */
    private String momformationcode;
    /**
     * 创建时间
     */
    private String create_date;
    /**
     * 图形数据
     */
    private String momgraphdata;
    /**
     * 是否共用段
     */
    private String iscommonsection;
    /**
     * 部件计划ID
     */
    private String mompartorderplanid;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 借用部件计划id
     */
    private String borrowweldid;
    /**
     * 借用零件图号
     */
    private String momby5;
    private String id;
    private String isborrow;
}
