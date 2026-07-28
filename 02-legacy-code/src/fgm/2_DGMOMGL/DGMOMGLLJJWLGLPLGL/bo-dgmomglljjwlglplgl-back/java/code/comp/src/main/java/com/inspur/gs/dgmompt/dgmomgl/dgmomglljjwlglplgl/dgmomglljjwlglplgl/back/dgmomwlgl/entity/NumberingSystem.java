package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 编号编制
 */
@Data
public class NumberingSystem {
    private String id;
    /**
     * 工厂id
     */
    private String factoryid;
    /**
     * 是否匹配（0：否 1：是）
     */
    private String mommatchrornot;
    /**
     * 生产订单id
     */
    private String productionorderid;
    /**
     * 版本
     */
    private Date version;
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
}
