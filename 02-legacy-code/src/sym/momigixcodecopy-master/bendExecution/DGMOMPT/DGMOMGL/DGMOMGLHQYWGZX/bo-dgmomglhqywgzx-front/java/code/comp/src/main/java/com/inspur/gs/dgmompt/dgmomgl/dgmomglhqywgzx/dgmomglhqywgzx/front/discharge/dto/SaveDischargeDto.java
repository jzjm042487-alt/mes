package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

import java.util.List;

/**
 * 保存排料
 * @Author sym
 * @name SaveDischargeDto
 * @title null.java
 * @Date 2025:02:27 16:13:52
 **/
@Data
public class SaveDischargeDto {
    //工号
    private String jobNumber;
    //部件订单ID
    private String scglId;
    //分批订单ID
    private List<String> batchIds;
}
