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
public class BallDiameterQc {
    /**
     * id
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 状态 0:未完成 1:已完成
     */
    private String reportStatus = "0";
    /**
     * 总数
     */
    private Integer total;
    /**
     * 已检总数
     */
    private Integer checkedTotal = 0;
}
