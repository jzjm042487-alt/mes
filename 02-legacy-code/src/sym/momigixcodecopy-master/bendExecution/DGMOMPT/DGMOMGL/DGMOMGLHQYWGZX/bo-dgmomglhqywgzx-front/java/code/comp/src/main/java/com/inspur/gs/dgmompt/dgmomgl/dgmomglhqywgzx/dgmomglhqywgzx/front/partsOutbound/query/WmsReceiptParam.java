package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.query;

import lombok.Data;

/**
 * 推送给WMS的收货单参数实体
 */
@Data
public class WmsReceiptParam {

    /**
     * MOM 工单号
     */
    private String momJobNumber;

    /**
     * MOM 部件图号
     */
    private String momPartsDrawingNumber;

    /**
     * MOM 零件图号
     */
    private String momPartDrawingNumber;

    /**
     * MOM 工艺路线
     */
    private String momProcessRoute;

    /**
     * 零件编码
     */
    private String componentDrawingCode;

    /**
     * 标题
     */
    private String title;
}