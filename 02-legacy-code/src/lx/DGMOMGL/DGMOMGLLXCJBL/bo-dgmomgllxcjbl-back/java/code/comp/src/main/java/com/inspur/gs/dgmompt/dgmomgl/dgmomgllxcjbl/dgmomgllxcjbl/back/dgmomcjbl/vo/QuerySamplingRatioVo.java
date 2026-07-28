package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.vo;

import lombok.Data;

@Data
public class QuerySamplingRatioVo {
    private String searchValue;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    private String ids;
}
