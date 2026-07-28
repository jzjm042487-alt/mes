package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.listener.CustomBigDecimalConverter;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class InventoryImportDto {
    //实物库存
    @ExcelProperty("")
    private BigDecimal MomPhysicalInventory;
    //库区
    @ExcelProperty("库区")
    @NotBlank(message = "库区不能为空！")
    private String MomReservoirAreaId;
    //仓库
    @ExcelProperty("仓库")
    private String MomWareHouseId;
    //货位
    @ExcelProperty("货位")
    @NotBlank(message = "货位不能为空！")
    private String MomGoodSalLocationId;
    //工具id
    @ExcelProperty("")
    private String MomToolinaId;
    //车间
    @ExcelProperty("车间")
    private String MomWorkShopId;
    //物料名称
    @ExcelProperty("名称")
    @NotBlank(message = "物料名称不能为空！")
    private String MomMaterialName;
    //物料编码
    @ExcelProperty("物料编码")
    @NotBlank(message = "物料编码不能为空！")
    private String MomMaterialCode;
    //规格
    @ExcelProperty("规格")
    private String MomSpecification;
    //规格
    @ExcelProperty("分类")
    @NotBlank(message = "分类不能为空！")
    private String MomType;
    //数量
    @ExcelProperty(value = "入库数量", converter = CustomBigDecimalConverter.class)
    @NotNull(message = "入库数量不能为空！")
    private BigDecimal MomNumber;
    //类型（1:唯一编号 、 2：库存）
    @ExcelProperty("类型")
    private String flag;

    @ExcelProperty("唯一编号")
    private String MomUniqueNumber;

}
