package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 编号编制明细
 */
@Data
public class NumberingSystemDetail {
    private String id;
    /**
     * 上级对象id
     */
    private String parentid;
    /**
     * 零件分批订单id
     */
    private String momcomponentbatchid;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 编号
     */
    private String momcodenumber;
    /**
     * 零件订单id
     */
    private String momcomponentorderid;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
    private BigDecimal momlength;
    /**
     * 生成类型
     */
    private String mombuildtype;
}
