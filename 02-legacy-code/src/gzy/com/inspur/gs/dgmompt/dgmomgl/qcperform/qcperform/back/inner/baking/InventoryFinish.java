package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import lombok.Data;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存开炉
 * @date 2024年04月09日 20:08
 */
@Data
public class InventoryFinish {
    /**
     * 库存id
     */
    private String inventoryId;
    /**
     * 原库存id
     */
    private String oldInventoryId;
}
