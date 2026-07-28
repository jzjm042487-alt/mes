package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import lombok.Data;

/**
 * @Author sym
 * @name GhBjhLjhDto
 * @title null.java
 * @Date 2025:05:09 11:34:07
 **/
@Data
public class GhBjhLjhDto {
    private String jobNumber;
    private String partNumber;
    //收货状态 0：待收货 1：已收货
    private String status;
}
