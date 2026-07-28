package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
@Data
public class ComponentDataReportDto {
    private String id;
    private String componentDrawingNumber;//零件图号
    private String componentDrawingName;//零件名称
    private String mrl;//材质
    private String momJobNumber;//工号
    private String momPartsDrawingNumber;//部件号
    /**
     * 页码
     */
    private Integer pageSize;
    /**
     * 当前页
     */
    private Integer currentPage;
    //状态
    private String status;

    private String pid;
}
