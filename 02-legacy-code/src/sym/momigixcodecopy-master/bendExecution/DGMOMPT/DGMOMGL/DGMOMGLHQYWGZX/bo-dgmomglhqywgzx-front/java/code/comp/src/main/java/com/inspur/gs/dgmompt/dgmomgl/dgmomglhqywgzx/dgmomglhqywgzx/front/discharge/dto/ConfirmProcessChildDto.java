package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

import java.util.List;

/**
 * 零件对应的工号部件号信息
 *
 * @Author sym
 * @name ConfirmProcessChildDto
 * @title null.java
 * @Date 2024:12:06 13:06:55
 **/
@Data
public class ConfirmProcessChildDto {

    //工号
    private String jobNumber;
    //部件号（选中的零件对应的）
    private String partsDrawingNumber;
    //部件名称（选中的零件对应的）
    private String partsDrawingName;
    //部件订单ID（选中的零件对应的）
    private String scglId;

    //零件id
    private String compId;
    //零件图号
    private String drawing;
    //零件名称
    private String compName;
    //材质
    private String mrl;
    //规格
    private String specifications;
    //零件类别
    private String ljlb;

    //零件分批id
    private String batchId;

    //筒节数据
    private List<TubeDto> tjData;

}
