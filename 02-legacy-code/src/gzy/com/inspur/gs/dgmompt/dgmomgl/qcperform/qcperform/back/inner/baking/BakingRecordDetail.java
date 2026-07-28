package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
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
public class BakingRecordDetail {
    /**
     * id
     */
    private String id;
    /**
     * 库存ID
     */
    @Association
    private String inventoryId;
    private String oldInventoryId;
    private String dryingMachineId;
    /**
     * 烘焙记录卡ID
     */
    @Association
    private String bakingRecordId;
    /**
     * 库位ID
     */
    @Association
    private String locationId;
    /**
     * 移库任务明细ID
     */
    private String ykrwmxId;
    /**
     * 移库任务ID
     */
    private String ykrwId;
    /**
     * 烘焙量
     */
    private BigDecimal bakingNum;
    /**
     * 发放量
     */
    private BigDecimal provideNum;
    /**
     * 退库量
     */
    private BigDecimal returnNum;

}
