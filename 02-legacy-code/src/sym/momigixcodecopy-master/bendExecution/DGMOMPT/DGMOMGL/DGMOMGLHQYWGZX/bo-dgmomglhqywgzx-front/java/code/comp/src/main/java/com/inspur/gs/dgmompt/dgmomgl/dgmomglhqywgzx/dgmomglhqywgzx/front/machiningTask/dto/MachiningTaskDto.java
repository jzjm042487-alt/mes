package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MachiningTaskDto {
    //主键ID
    private String ID;
    //程序号
    private String MomProgramNumber;
    //加工车间
    private String WorkshopId;
    //设备类型
    private String MomDeviceType;
    //加工设备
    private String ProcessingEquipment;
    //材料牌号
    private String MaterialGrade;
    //毛坯种类
    private String RoughMaterialTypes;
    //毛坯尺寸
    private String RoughMaterialSize;
    //刀具
    private String knife;
    //工装
    private String workwear;
    //零件图号
    private String compDrawing;
    //零件名称
    private String compName;
    //标准工序id
    private String StandardProcessId;
    //附件id
    private String AttachmentID;
    //附件名称
    private String AttachmentName;
    //简图上传地址id
    private String SimplifiedDiagramURLId;
    //任务状态(0:待编制 1：已编制 2：待审核)
    private String MomTaskStatus;
    //工序编码
    private String ProcessCode;
    //工序名称
    private String ProcessName;
    //工序内容
    private String ProcessContent;
    //零件数量
    private BigDecimal MomNumber;
    //附件类型后缀
    private String AttachmentSuffixType;
    //备注
    private String MomNotes;
}
