package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Data
public class AssemblyReportDto {
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momCompDrawNo;//零件图号
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
    private String status;//状态
}
