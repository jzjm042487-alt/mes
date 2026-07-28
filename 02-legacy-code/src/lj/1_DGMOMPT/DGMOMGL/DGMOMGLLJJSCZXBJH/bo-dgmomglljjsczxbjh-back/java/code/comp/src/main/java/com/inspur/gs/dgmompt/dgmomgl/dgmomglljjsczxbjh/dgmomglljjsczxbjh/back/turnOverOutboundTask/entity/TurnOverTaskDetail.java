package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@Data
public class TurnOverTaskDetail {
    /**
     * null
     */
    private String ID;

    /**
     * 需求量
     */
    private BigDecimal MOMDEMANDQTY;

    /**
     * 接长形式
     */
    private String MOMEXTENSIONFORM;

    /**
     * 左倒角
     */
    private String MOMLEFTCHAMFER;

    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;

    /**
     * 右倒角
     */
    private String MOMRIGHTCHAMFER;

    /**
     * 库存量
     */
    private BigDecimal MOMSTOCKQTY;
    /**
     * 产线
     */
    private String MOMLINENAME;
    /**
     * 任务id
     */
    private String PARENTID;

}
