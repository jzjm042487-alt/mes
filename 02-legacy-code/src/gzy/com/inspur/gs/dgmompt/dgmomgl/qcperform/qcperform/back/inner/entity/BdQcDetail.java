package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: BallBiameterQc
 * @projectName code
 * @Description TODO
 * @date 2024年12月25日 11:37
 */
@Data
public class BdQcDetail {
    /**
     * 通球检查任务详情ID
     */
    private String id;
    /**
     * 线边库ID
     */
    private String xbkId;
    /**
     * 通球检查任务ID
     */
    private String ballDiameterId;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 分批订单
     */
    private String batchOrderId;
    /**
     * 状态:(0:未检查,1:已检查)
     */
    private String reportStatus = "0";
}
