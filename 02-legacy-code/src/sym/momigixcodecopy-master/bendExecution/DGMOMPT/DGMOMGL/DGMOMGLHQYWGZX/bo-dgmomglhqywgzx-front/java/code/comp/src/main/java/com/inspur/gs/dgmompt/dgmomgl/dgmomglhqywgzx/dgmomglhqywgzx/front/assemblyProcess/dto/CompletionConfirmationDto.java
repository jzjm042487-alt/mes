package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Title: CompletionConfirmation.java
 * @Description:
 * @author: sym
 * @date: 2026/6/22 11:43
 */
@Data
public class CompletionConfirmationDto {
    // 派工单id
    @JsonProperty("dispatcherOrderId")
    private String dispatcherOrderId;

    // 备注
    @JsonProperty("notes")
    private String notes;
}
