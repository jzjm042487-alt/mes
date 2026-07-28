package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存
 * @date 2024年04月09日 20:08
 */
@Data
public class Baking {
    /**
     * 装炉量
     */
    private BigDecimal stoveLoadingNum;
    /**
     * 库存id
     */
    private String inventoryId;
    /**
     * 货位ID
     */
    private String positionId;
    /**
     * 库区ID
     */
    private String reservoirAreaId;
    /**
     * 烘焙设备ID
     */
    private String dryingMachineId;

}
