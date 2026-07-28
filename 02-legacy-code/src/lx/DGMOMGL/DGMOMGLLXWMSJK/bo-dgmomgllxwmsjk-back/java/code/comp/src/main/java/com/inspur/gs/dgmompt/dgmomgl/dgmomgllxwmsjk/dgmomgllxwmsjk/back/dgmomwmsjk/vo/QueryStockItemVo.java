package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.vo;

import lombok.Data;

@Data
public class QueryStockItemVo {
    /**
     * 物料标识编码
     */
    private String itemNo;
    /**
     * 仓库编码
     */
    private String wareCode;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 查询关键字
     */
    private String searchValue;
    /**
     * 长度
     */
    private String momlength;
}
