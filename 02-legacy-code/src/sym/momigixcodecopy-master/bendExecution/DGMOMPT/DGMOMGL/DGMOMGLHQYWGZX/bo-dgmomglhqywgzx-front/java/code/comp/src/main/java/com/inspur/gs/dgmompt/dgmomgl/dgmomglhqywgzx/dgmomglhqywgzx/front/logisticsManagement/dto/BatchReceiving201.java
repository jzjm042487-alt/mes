package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Title: BatchReceiving201.java
 * @Description:
 * @author: sym
 * @date: 2026/6/11 11:40
 */
@Data
public class BatchReceiving201 {
    //转运单号
    @JsonProperty("momTransferNumber")
    private String momTransferNumber;

    //收货人
    @JsonProperty("momConsigneeUser")
    private String momConsigneeUser;

    //收货人编码
    @JsonProperty("momConsigneeUserCode")
    private String momConsigneeUserCode;

    //收货人
    @JsonProperty("momConsigneeUserId")
    private String momConsigneeUserId;
}
