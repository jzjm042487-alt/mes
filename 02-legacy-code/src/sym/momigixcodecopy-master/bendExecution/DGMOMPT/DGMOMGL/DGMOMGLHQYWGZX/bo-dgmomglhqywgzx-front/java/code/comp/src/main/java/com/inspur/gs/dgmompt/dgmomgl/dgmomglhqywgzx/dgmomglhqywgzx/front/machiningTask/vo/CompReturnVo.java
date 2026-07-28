package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;

/**
 * 机加零件查询接口返回实体
 *
 * @author sym
 * @date 2025-12-16
 */
@Data
@ApiModel(value = "CompReturnVo", description = "机加零件查询接口返回实体")
public class CompReturnVo {

    /**
     * 物料ID
     */
    @NotBlank(message = "物料ID不能为空")
    @ApiModelProperty(value = "物料ID", required = true, example = "MAT001001")
    private String materialId;

    /**
     * 部件图号（查询核心条件）
     */
    @NotBlank(message = "部件图号不能为空")
    @ApiModelProperty(value = "部件图号（查询核心条件）", required = true, example = "ASSY-2025-001")
    private String assemblyDrawingNo;

    /**
     * 部件名称
     */
    @NotBlank(message = "部件名称不能为空")
    @ApiModelProperty(value = "部件名称", required = true, example = "主减速器壳体")
    private String assemblyName;

    /**
     * 零件图号（查询核心条件）
     */
    @ApiModelProperty(value = "零件图号（查询核心条件）", example = "PART-2025-001")
    private String partDrawingNo;

    /**
     * 零件名称
     */
    @NotBlank(message = "零件名称不能为空")
    @ApiModelProperty(value = "零件名称", required = true, example = "输入轴")
    private String partName;

    /**
     * 零件类别
     */
    @NotBlank(message = "零件类别不能为空")
    @ApiModelProperty(value = "零件类别", required = true, example = "轴类")
    private String partCategory;

    /**
     * 工序序号
     */
    @ApiModelProperty(value = "工序序号", example = "005")
    private String processSeq;

    /**
     * 工序编码
     */
    @ApiModelProperty(value = "工序编码", example = "PROC-005")
    private String processCode;

    /**
     * 材质
     */
    @NotBlank(message = "材质不能为空")
    @ApiModelProperty(value = "材质", required = true, example = "45#钢")
    private String material;

    /**
     * 规格
     */
    @NotBlank(message = "规格不能为空")
    @ApiModelProperty(value = "规格", required = true, example = "Φ50×200")
    private String specification;

    /**
     * 外径
     */
    @NotBlank(message = "外径不能为空")
    @ApiModelProperty(value = "外径", required = true, example = "50mm")
    private String outerDiameter;

    /**
     * 小号（外径下偏差）
     */
    @ApiModelProperty(value = "小号（外径下偏差）", example = "49.98mm")
    private String smallSize;

    /**
     * 壁厚
     */
    @ApiModelProperty(value = "壁厚", example = "5mm")
    private String wallThickness;

    /**
     * 单重
     */
    @ApiModelProperty(value = "单重", example = "2.5kg")
    private String unitWeight;

    /**
     * 数量
     */
    @ApiModelProperty(value = "数量", example = "100")
    private BigDecimal quantity;

    /**
     * 任务来源（0：常规 1：核电）
     */
    @Pattern(regexp = "^[01]?$", message = "任务来源只能是0（常规）或1（核电），或为空")
    @ApiModelProperty(value = "任务来源（0：常规 1：核电）", example = "0", allowableValues = "0,1")
    private String taskSource;
}