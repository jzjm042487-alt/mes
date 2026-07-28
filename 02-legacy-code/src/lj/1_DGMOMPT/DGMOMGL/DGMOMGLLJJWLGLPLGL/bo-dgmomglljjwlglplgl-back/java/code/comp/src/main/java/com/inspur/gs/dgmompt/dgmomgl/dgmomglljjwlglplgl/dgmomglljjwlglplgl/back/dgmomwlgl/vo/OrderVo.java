package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/4$
 * @see
 */
@Data
public class OrderVo {
    private String id;
    private List<String> momjobnumbers;
    private List<String> mompartsdrawingnumbers;
    private List<String> materialcategorys;
    private List<String> materialspecifications;
    private List<String> layoutstatus;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
}
