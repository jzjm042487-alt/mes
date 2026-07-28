package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo;

import lombok.Data;

@Data
public class QueryUserVo {
    /**
     * 编码
     */
    private String code;
    /**
     * 姓名
     */
    private String name;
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
