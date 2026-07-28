package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 机加计划编制实体
 */
@Data
public class MachiningPlanDto {
    //主键ID
    private String ID;
    //生产管理ID
    private String ProductionOrderId;
    //项目名称
    private String projectName;
    //工号
    private String MomJobNumber;
    //部件号
    private String MomPartDrawingNumber;
    //部件名称
    private String MomPartName;
    //任务来源（0：常规 1：核电）
    private String TaskSource;
    //零件图号
    private String compDrawing;
    //零件名称
    private String compName;
    //零件编码
    private String compCode;
    //零件ID
    private String compId;
    //物料ID
    private String wlId;
    //材质
    private String materialId;
    //规格
    private String specifications;
    //外径
    private BigDecimal outerDiameter;
    //壁厚
    private BigDecimal wallThickness;
    //单重
    private BigDecimal singleWeight;
    //计划数量
    private BigDecimal MomNumber;
    //小号
    private String trumpet;
    //工序序号
    private String processSerialNumber;
    //工序编码
    private String processCode;
    //下道工序编码
    private String nextProcessCode;
    //工序名称
    private String processName;
    //工序内容
    private String processContent;
    //准结工时
    private String zjHours;
    //单件工时
    private String djHours;
    //合计工时
    private String hjHours;
    //设备ID
    private String equipmentId;
    //班组ID
    private String teamId;
    //人员ID
    private String employeeId;
    //人员名称
    private String employeeNames;
    //ssbjguid
    private String ssbjguid;
    //派工单ID（不用传参）
    private String dispatcherOrderId;
    //加工区域
    private String processingArea;
    //加工程序ID
    private String baseId;
    //计划下发状态
    private String planStatus;
    //图纸预览ID
    private String drawingPreviewId;
    //附件下载地址url的Id
    private String fileInfoUrlId;
    //计划完成时间
    private String planCompleteTime;
    //计划开始时间
    private String planStartTime;
    //车间Id
    private String workShopId;
    //工艺路线明细Id
    private String gyLineMxId;
    //质检点类型
    private String qcPointTYPE;
    //实动准结工时
    private String sdZjHours;
    //实动单件工时
    private String sdDjHours;
    //实动合计工时
    private String sdHjHours;
    //人员编码codes
    private String employeeCodes;

}
