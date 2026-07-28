package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

/**
 * 接收加工完成物料并且入库
 *
 * @Title: ReceiveMaterialsForStorage.java
 * @Description:
 * @author: sym
 * @date: 2025/12/16 17:06
 */
@Data
public class ReceiveMaterialsForStorage {

    /**
     * 物料ID
     */
    @ApiModelProperty(value = "物料ID", example = "MAT20251216001")
    private String materialId;

    /**
     * 工号
     */
    @ApiModelProperty(value = "工号", example = "W2025001")
    private String workNo;

    /**
     * 项目名称
     */
    @ApiModelProperty(value = "项目名称", example = "核电主设备加工项目")
    private String projectName;

    /**
     * 部件图号
     */
    @ApiModelProperty(value = "部件图号", example = "ASSY-2025-001")
    private String assemblyDrawingNo;

    /**
     * 部件名称
     */
    @ApiModelProperty(value = "部件名称", example = "主减速器壳体")
    private String assemblyName;

    /**
     * 零件图号
     */
    @ApiModelProperty(value = "零件图号", example = "PART-2025-001")
    private String partDrawingNo;

    /**
     * 零件名称（必填）
     */
    @NotBlank(message = "零件名称不能为空")
    @ApiModelProperty(value = "零件名称", required = true, example = "输入轴")
    private String partName;

    /**
     * 材质（必填）
     */
    @NotBlank(message = "材质不能为空")
    @ApiModelProperty(value = "材质", required = true, example = "45#钢")
    private String material;

    /**
     * 规格（必填）
     */
    @NotBlank(message = "规格不能为空")
    @ApiModelProperty(value = "规格", required = true, example = "Φ50×200")
    private String specification;

    /**
     * 外径（必填）
     */
    @NotBlank(message = "外径不能为空")
    @ApiModelProperty(value = "外径", required = true, example = "50mm")
    private String outerDiameter;

    /**
     * 壁厚（必填）
     */
    @NotBlank(message = "壁厚不能为空")
    @ApiModelProperty(value = "壁厚", required = true, example = "5mm")
    private String wallThickness;

    /**
     * 单重（必填）
     */
    @NotBlank(message = "单重不能为空")
    @ApiModelProperty(value = "单重", required = true, example = "2.5kg")
    private String unitWeight;

    /**
     * 数量
     */
    @PositiveOrZero(message = "数量不能为负数")
    @ApiModelProperty(value = "数量", example = "100")
    private BigDecimal quantity;

    /**
     * 小号（必填）
     */
    @NotBlank(message = "小号不能为空")
    @ApiModelProperty(value = "小号", required = true, example = "49.98mm")
    private String smallSize;
}
