package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/5/20$
 * @see
 */
@Data
public class ReportFormsDto {
    /**
     * 标书id
     */
    private String id;
    /**
     * 标书号
     */
    private String momBidNumber;
    /**
     * 承制厂商
     */
    private String MomManufacturer;
    /**
     * 页码
     */
    private Integer pageSize;
    /**
     * 当前页
     */
    private Integer currentPage;

}
