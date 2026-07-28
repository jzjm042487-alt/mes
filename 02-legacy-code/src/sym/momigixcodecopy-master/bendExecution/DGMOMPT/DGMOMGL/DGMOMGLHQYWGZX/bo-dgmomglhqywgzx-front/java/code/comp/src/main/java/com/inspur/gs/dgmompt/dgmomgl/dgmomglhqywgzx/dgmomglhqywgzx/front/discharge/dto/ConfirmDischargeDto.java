package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name ConfirmDischargeDto
 * @title null.java
 * @Date 2024:12:11 12:12:04
 **/
@Data
public class ConfirmDischargeDto {
    //工号
    private String jobNumber;
    //部件订单IDs
    private List<String> productOrderIds;
}
