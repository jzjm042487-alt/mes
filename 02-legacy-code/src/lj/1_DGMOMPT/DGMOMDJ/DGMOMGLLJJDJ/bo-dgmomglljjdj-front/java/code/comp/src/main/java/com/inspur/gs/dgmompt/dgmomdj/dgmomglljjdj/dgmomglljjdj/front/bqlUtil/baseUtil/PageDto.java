package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/25$
 * @see
 */
@Data
public class PageDto {
    /**
     * 页码
     */
    private Integer pageSize;
    /**
     * 当前页
     */
    private Integer currentPage;
    /**
     * 删除ids
     */
    private List< String> ids;
}
