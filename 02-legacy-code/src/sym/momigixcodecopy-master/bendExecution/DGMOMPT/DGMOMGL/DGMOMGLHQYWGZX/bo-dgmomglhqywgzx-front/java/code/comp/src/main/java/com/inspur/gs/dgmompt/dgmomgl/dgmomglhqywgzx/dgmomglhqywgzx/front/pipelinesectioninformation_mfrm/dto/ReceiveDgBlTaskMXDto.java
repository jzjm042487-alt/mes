package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name ReceiveDgBlTaskMXDto
 * @title null.java
 * @Date 2024:12:24 15:34:58
 **/
@Data
public class ReceiveDgBlTaskMXDto {
    //工号
    private String part_no;
    //部件图号
    private String part_drawing_no;
    //零件图号
    private String component_no;
    //理论长度
    private BigDecimal material_length;
    //材质
    private String material_quality;
    //外径
    private BigDecimal outside_diameter;
    //壁厚
    private BigDecimal wall_thickness;
    //左坡口
    private String broove_1;
    //右坡口
    private String broove_2;
    //数量
    private Integer material_number;
    //管段号
    private BigDecimal MOMPIPESEGNUM;
}
