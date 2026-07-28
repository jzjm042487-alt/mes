package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: GJKWLDataVo.java
 * @Description:
 * @author: sym
 * @date: 2026/4/14 10:09
 */
@Data
public class GJKWLDataVo {
    /**
     * 转送单号
     * SQL: MOMTRANSFERNUMBER
     */
    @JsonProperty("momTransferNumber")
    private String momTransferNumber;

    /**
     * 子表ID
     * SQL: CHILDID
     */
    @JsonProperty("childId")
    private String childId;

    /**
     * 发货人
     * SQL: MOMSHIPPER
     */
    @JsonProperty("momShipper")
    private String momShipper;

    /**
     * 收货人
     * SQL: MOMCONSIGNEE
     */
    @JsonProperty("momConsignee")
    private String momConsignee;

    /**
     * 调度人
     * SQL: MOMDISPATCHER
     */
    @JsonProperty("momDispatcher")
    private String momDispatcher;

    /**
     * 调度人ID
     * SQL: MOMDISPATCHERID
     */
    @JsonProperty("momDispatcherId")
    private String momDispatcherId;

    /**
     * 收货人ID
     * SQL: MOMCONSIGNEEID
     */
    @JsonProperty("momConsigneeId")
    private String momConsigneeId;

    /**
     * 工单号
     * SQL: MOMJOBNUMBER
     */
    @JsonProperty("momJobNumber")
    private String momJobNumber;

    /**
     * 零件图号
     * SQL: MOMPARTDRAWINGNUMBER
     */
    @JsonProperty("momPartDrawingNumber")
    private String momPartDrawingNumber;

    /**
     * 部件图号
     * SQL: MOMCOMPONENTDRAWING
     */
    @JsonProperty("momComponentDrawing")
    private String momComponentDrawing;

    /**
     * 零件名称
     * SQL: MOMPARTNAME
     */
    @JsonProperty("momPartName")
    private String momPartName;

    /**
     * 数量
     * SQL: MOMNUMBER
     */
    @JsonProperty("momNumber")
    private BigDecimal momNumber;
}
