package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class UpdateDispatchOrderWeldConfig {
    /**
     * 派工单
     */
    private String id;
    /**
     * 焊缝编号
     */
    private String weldNo;
    /**
     * 104焊缝配置ids
     */
    private String weldModelConfigIds;
}
