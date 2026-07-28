package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/3/12$
 * @see
 */
@Data
public class ProcessDto {
    /**
     * 派工单ids
     */
    private String ids;
    /**
     * 工序编码（多个，隔开）
     */
    private String processCodes;
    /**
     * 页码
     */
    private Integer pageSize;
    /**
     * 当前页
     */
    private Integer currentPage;
}
