package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class DispatchAndWeldQo {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 焊缝编号(多个用逗号隔开)
     */
    private String weldNos;
    /**
     * 是否探伤
     */
    private Boolean hasTs = false;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 104焊缝配置ids
     */
    private String weldModelConfigIds;
}
