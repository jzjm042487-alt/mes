package com.yuejun.springboot.lj.dgmomglljckglslcrk.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/6/10$
 * @see
 */
@Data
public class MaterialData {
    /**
     * 物料id
     */
    private String momMaterialId;
    /**
     * 牌号
     */
    private String momMark;
    /**
     * 规格
     */
    private String momSpecifications;
    /**
     * 仓库名称
     */
    private String momWareHouseName;
    /**
     * 仓库id
     */
    private String momWarehouseId;
    /**
     * 库存
     */
    private BigDecimal qty;
    /**
     * 分配最大数量
     */
    private String momDistributionQtyMax;
    /**
     * 是否专用料
     */
    private String momIsSpecialUse;
    private List<Alternative> alternativeList;
}
