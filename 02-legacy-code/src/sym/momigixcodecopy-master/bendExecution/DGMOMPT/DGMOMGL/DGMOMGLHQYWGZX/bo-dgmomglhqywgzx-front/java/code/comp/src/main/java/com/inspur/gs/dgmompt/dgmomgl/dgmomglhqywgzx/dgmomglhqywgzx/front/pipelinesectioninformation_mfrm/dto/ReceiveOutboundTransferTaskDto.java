package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name ReceiveOutboundTransferTaskDto
 * @title null.java
 * @Date 2024:10:23 10:54:34
 **/
@Data
public class ReceiveOutboundTransferTaskDto {

    //任务 ID(正在执行的转跨任务 ID)
    private Integer TaskID;
    //任务状态，0:未完成,1:完成
    private Integer State;
    //停靠点(南:A,B)(北:B)
    private Integer stops;
    //工号
    private String part_no;
    //部件号
    private String part_drawing_no;
    //材质
    private String material_quality;
    //外径
    private BigDecimal outside_diameter;
    //壁厚
    private BigDecimal wall_thickness;
    //理论长度 mm
    private BigDecimal material_length;
    //实际长度 mm
    private BigDecimal material_reallength;
    //接长形式
    private String splicing;
    //坡口(左:0，1)
    private Integer broove_1;
    //坡口(右:0，1)
    private Integer broove_2;
    //管子数量
    private Integer material_number;
    //需求数量
    private Integer demandqty;
    //返库数
    private Integer returnqty;
    //接长计划ID
    private String jcid;
    //备料任务ID
    private String momBLTaskId;
    //物料名称
    private String materialname;
    //转跨任务ID
    private String momzkid;

}
