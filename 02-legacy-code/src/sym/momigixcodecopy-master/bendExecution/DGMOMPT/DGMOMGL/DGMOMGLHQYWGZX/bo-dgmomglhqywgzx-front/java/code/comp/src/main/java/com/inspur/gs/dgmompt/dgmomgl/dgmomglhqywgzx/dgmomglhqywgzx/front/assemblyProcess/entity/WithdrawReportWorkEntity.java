package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name WithdrawReportWorkEntity
 * @title null.java
 * @Date 2024:06:07 13:53:05
 **/
@Data
public class WithdrawReportWorkEntity {
    private String dispatcherOrderDetailId;
    private List<String> reportWorkers;
}
