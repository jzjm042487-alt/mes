package com.yuejun.springboot.lj.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name LKMainData
 * @title null.java
 * @Date 2024:07:16 14:52:09
 **/
@Data
public class LKMainData {
    private String WarehouseID;
    private String RackID;
    private BigDecimal wall_thickness;
    private String part_drawing_no;
    private Integer broove_2;
    private Integer broove_1;
    private BigDecimal outside_diameter;
    private String material_quality;
    private String part_no;
    private Integer material_length;
    private Integer material_reallength;
    private Integer material_number;
    private String splicing;
    private String component_no;
    private Integer pageSize;
    private Integer currentPage;
}
