package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo;

import lombok.Data;

@Data
public class QueryTypeWorkVo {
    private String searchValue;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
}
