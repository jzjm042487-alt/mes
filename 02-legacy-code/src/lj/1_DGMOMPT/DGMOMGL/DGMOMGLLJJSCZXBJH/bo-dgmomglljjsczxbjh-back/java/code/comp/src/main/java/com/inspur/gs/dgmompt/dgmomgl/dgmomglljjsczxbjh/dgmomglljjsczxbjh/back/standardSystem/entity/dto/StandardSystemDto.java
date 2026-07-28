package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/3/12$
 * @see
 */
@Data
public class StandardSystemDto {
    /**
     * ids
     */
    private String ids;
    /**
     * 标准体系
     */
    private String bztx;
    /**
     * 分厂名称
     */
    private String fcmc;
    /**
     * 标准编号(,隔开)
     */
    private String xmdhs;
    /**
     * 页码
     */
    private Integer pageSize;

    /**
     * 当前页
     */
    private Integer currentPage;
}
