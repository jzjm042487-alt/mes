package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class TopPartsDrawingWeldVo {
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 显示
     */
    private String label;
    /**
     * 子集
     */
    private List<PartsDrawingNumberWeldVo> children;

    public String getLabel() {
        return this.partsDrawingNumber + "【"+ this.partsDrawingName +"】";
    }
}
