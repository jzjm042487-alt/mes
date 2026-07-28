package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/1/20$
 * @see
 */
@Data
public class SyncCompleteSetDto {
    private String id;// 主键
    private String jobNumber;//工号
    private String componentDrawingNumber;//零件图号
    private String componentDrawingCode;//零件code
    private BigDecimal qty;// 数量
    private String materialId;// 物料ID
    private String processType;// 工序类型
}
