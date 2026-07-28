package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

/**
 * 集控进度
 */
@Data
public class BatchOrder {
    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    private String line_name;
    private String classes;
    private String date;
}
