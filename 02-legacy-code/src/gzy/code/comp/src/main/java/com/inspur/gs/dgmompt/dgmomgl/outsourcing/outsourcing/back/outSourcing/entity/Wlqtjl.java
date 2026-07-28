package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: UpGradedVersionLog
 * @projectName code
 * @Description TODO
 * @date 2025年04月03日 10:28
 */
@Data
public class Wlqtjl {

    private String id;
    /**
     * 图号
     */
    private String drawing;
    /**
     * 物料编码
     */
    private String wlbm;
    /**
     * 齐套状态
     */
    private String qtzt;

    /**
     * 提醒人
     */
    private String txr;
    /**
     * 提醒时间
     */
    private Date txsj;
    /**
     * 提醒信息
     */
    private String txxx;


    /**
     * 回复人
     */
    private String hfr;
    /**
     * 回复时间
     */
    private Date hfsj;
    /**
     * 回复信息
     */
    private String hfxx;

    /**
     * 车间要求时间
     */
    private Date cjyqsj;
    /**
     * 超期未齐套时间
     */
    private Date cqwqtsj = new Date();

    /**
     * 库存量
     */
    private BigDecimal kcl;
    /**
     * 要求量
     */
    private BigDecimal yql;
}
