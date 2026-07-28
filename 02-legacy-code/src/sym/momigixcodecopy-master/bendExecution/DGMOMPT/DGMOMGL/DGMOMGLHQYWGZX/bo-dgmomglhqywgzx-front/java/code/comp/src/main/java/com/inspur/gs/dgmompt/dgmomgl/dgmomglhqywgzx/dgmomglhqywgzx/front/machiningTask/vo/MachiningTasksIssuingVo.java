package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: MachiningTasksIssuingVo.java
 * @Description:
 * @author: sym
 * @date: 2025/11/25 14:59
 */
@Data
public class MachiningTasksIssuingVo {

    //    @ApiModelProperty(value = "任务ID", required = true, notes = "双方唯一标识")
//    @NotBlank(message = "任务ID（TaskId）不能为空")
    private String taskId;

    //    @ApiModelProperty(value = "生产管理ID", required = true, notes = "工号部件号生成的唯一ID")
//    @NotBlank(message = "生产管理ID（ProductId）不能为空")
    private String productId;

    //    @ApiModelProperty(value = "工号", required = true)
//    @NotBlank(message = "工号（ProcessCode）不能为空")
    private String processCode;

    //    @ApiModelProperty(value = "部件图号", required = true)
//    @NotBlank(message = "部件图号（CompCode）不能为空")
    private String compCode;

    //    @ApiModelProperty(value = "任务类型", required = true, notes = "核电:1,常规:0")
//    @NotBlank(message = "任务类型（TaskType）不能为空")
    private String taskType;

    //    @ApiModelProperty(value = "零件图号", required = true)
//    @NotBlank(message = "零件图号（PartsCode）不能为空")
    private String partsCode;

    //    @ApiModelProperty(value = "零件名称", required = true)
//    @NotBlank(message = "零件名称（PartsName）不能为空")
    private String partsName;

    //    @ApiModelProperty(value = "零件编码", required = true)
//    @NotBlank(message = "零件编码（PartsNum）不能为空")
    private String partsNum;

    //    @ApiModelProperty(value = "零件ID", required = true)
//    @NotBlank(message = "零件ID（PartsId）不能为空")
    private String partsId;

    //    @ApiModelProperty(value = "物料ID", required = true)
//    @NotBlank(message = "物料ID（MaterialId）不能为空")
    private String materialId;

    //    @ApiModelProperty(value = "材质", required = true)
//    @NotBlank(message = "材质（Texture）不能为空")
    private String texture;

    //    @ApiModelProperty(value = "规格", required = true)
//    @NotBlank(message = "规格（Specific）不能为空")
    private String specific;

    //    @ApiModelProperty(value = "外径", required = true, dataType = "Float")
//    @NotNull(message = "外径（OuterDiameter）不能为空")
    private BigDecimal outerDiameter;

    //    @ApiModelProperty(value = "壁厚", required = true, dataType = "Float")
//    @NotNull(message = "壁厚（WallThickness）不能为空")
    private BigDecimal wallThickness;

    //    @ApiModelProperty(value = "小号（核电）", required = true)
//    @NotBlank(message = "小号（Trumpet）不能为空")
    private String trumpet;

    //    @ApiModelProperty(value = "单重", required = true, dataType = "Float")
//    @NotNull(message = "单重（SingleWeight）不能为空")
    private BigDecimal singleWeight;

    //    @ApiModelProperty(value = "重量单位", required = true, notes = "Kg，t")
//    @NotBlank(message = "重量单位（WeightUnit）不能为空")
    private String weightUnit;

    //    @ApiModelProperty(value = "数量", required = true, dataType = "Float", notes = "零件的数量和物料的数量")
//    @NotNull(message = "数量（Quality）不能为空")
    private BigDecimal quality;

    //    @ApiModelProperty(value = "工序序号", required = true, dataType = "Integer")
//    @NotNull(message = "工序序号（ProcessNumber）不能为空")
    private BigDecimal processNumber;

    //    @ApiModelProperty(value = "工序编号", required = true)
//    @NotBlank(message = "工序编号（ProcessId）不能为空")
    private String processId;

    //    @ApiModelProperty(value = "工序名称", required = true, notes = "长度考虑，长一些")
//    @NotBlank(message = "工序名称（ProcessName）不能为空")
    private String processName;

    //    @ApiModelProperty(value = "工序内容", required = true)
//    @NotBlank(message = "工序内容（ProcessDetail）不能为空")
    private String processDetail;

    //    @ApiModelProperty(value = "下道工序编码", required = true)
//    @NotBlank(message = "下道工序编码（NextProcessId）不能为空")
    private String nextProcessId;

    //    @ApiModelProperty(value = "准节工时", required = true, notes = "格式(时:分:秒)")
//    @NotBlank(message = "准节工时（QuasiHours）不能为空")
    private String quasiHours;

    //    @ApiModelProperty(value = "单件工时", required = true, notes = "格式(时:分:秒)")
//    @NotBlank(message = "单件工时（SingleHours）不能为空")
    private String singleHours;

    //    @ApiModelProperty(value = "合计工时", required = true, notes = "格式(时:分:秒)")
//    @NotBlank(message = "合计工时（TotalHours）不能为空")
    private String totalHours;

    //    @ApiModelProperty(value = "设备ID", required = true)
//    @NotBlank(message = "设备ID（DeviceId）不能为空")
    private String deviceId;

    //    @ApiModelProperty(value = "班组ID", required = true)
//    @NotBlank(message = "班组ID（TeamId）不能为空")
    private String teamId;

    //    @ApiModelProperty(value = "人员ID", required = true)
//    @NotBlank(message = "人员ID（PersonId）不能为空")
    private String personId;

    //    @ApiModelProperty(value = "加工区域", required = true)
//    @NotBlank(message = "加工区域（ProcessArea）不能为空")
    private String processArea;

    //    @ApiModelProperty(value = "加工程序ID", required = true)
//    @NotBlank(message = "加工程序ID（ProcessProgramId）不能为空")
    private String processProgramId; // 修正原重复的ProcessId，明确命名为加工程序ID

    //    @ApiModelProperty(value = "图纸ID", required = true)
//    @NotBlank(message = "图纸ID（PaperId）不能为空")
    private String paperId;

//    @ApiModelProperty(value = "下发状态", required = true, notes = "0：有效；1：无效")
//    @NotBlank(message = "下发状态（IssuedStatus）不能为空   数据状态（请求集控撤回） ")
    private String issuedStatus;

//    @ApiModelProperty(value = "数据状态（请求集控撤回）", required = false, notes = "0：有效；1：无效")
//    @NotBlank(message = "数据状态（请求集控撤回）")
    private Boolean momDataStatus;
    //    @ApiModelProperty(value = "用户编码", required = true, notes = "0：有效；1：无效")
//    @NotBlank(message = "用户编码 核电任务撤回用")
    private String userCode;
}
