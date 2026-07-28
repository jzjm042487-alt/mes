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
public class UpgradedQo {
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 零件清单ID(最新版)
     */
    private String componentId;
    /**
     * 升版版本号
     */
    private String upGradedVersion;
    /**
     * 当前版本号
     */
    private String curVersion;
}
