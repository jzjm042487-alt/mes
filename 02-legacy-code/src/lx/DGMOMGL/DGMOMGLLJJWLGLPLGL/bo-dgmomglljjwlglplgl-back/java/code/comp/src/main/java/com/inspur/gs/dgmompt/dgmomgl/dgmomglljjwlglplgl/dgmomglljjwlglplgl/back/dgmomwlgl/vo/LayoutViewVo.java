package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2023/9/1$
 * @see
 */
@Data
public class LayoutViewVo {
    private String ids;//部件ids
    private List<String> materialspecifications;//材质规格
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
}
