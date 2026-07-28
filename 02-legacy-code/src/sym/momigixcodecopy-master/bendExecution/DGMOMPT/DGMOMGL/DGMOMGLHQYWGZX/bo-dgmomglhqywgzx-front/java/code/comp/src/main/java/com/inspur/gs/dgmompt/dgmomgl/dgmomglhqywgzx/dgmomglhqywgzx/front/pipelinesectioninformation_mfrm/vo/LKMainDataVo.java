package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name LKMainDataVo
 * @title null.java
 * @Date 2024:07:16 14:52:09
 **/
@Data
public class LKMainDataVo {
    private String appId;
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
    //管段属性
    private String pipe_property;

    private Integer pageSize;
    private Integer currentPage;

}
