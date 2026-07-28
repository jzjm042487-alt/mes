package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.upgraded;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Association;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Upsert;
import lombok.Data;

/**
 * @author guozy
 * @title: ComponentOrder
 * @projectName code
 * @Description 零件订单BE
 * @date 2023年06月16日 16:24
 */
@Data
public class BatchComponentOrderUpgradedBe  {
    private String MomWorkshopLd;
    /**
     * 主键
     */
    private String id;
    /**
     * 批次号
     */
    private String batchNo;
    private String material;
    private String specification;
    /**
     * 总重
     */
    private String MomBy1;
    /**
     * 工艺路线
     */
    private String MomBy2;
    /**
     * 单重
     */
    private String MomBy3;
    /**
     * 本批次数量
     */
    private Integer qty;
    /**
     * 批次完工量
     */
    private Integer finishQty;
    /**
     * 批次报废量
     */
    private Integer wasteQty;
    /**
     * 零件订单计划数量
     */
    private Integer componetOrderQty;
    /**
     * 计划开始时间
     */
    private String beginDate;
    /**
     * 计划结束时间
     */
    private String endDate;
    /**
     * 生产类型
     */
    private String orderType;
    /**
     * 生产类型
     */
    private String orderStatus;
    /**
     * 是否补料批次
     */
    private String hasReplenishmented;
    /**
     * 零件订单ID
     */
    @TypeConversion(upsert = @Upsert(association = @Association(associationBe = true)))
    private String componentOrderId;
    /**
     * 分批合批
     */
    private String batchOrCombined;
    /**
     * 部件计划ID
     */
    @TypeConversion(upsert = @Upsert(association = @Association(associationBe = true)))
    private String partOrderPlanId;
    /**
     * 零件订单ID
     */
    private String componentOrderIds;
    /**
     * 序号
     */
    private String seqNumber;
    /**
     * 工艺未同步原因
     */
    private String noneSyncReason;
    /**
     * 工艺是否同步
     */
    private String hasSynchronized;
    /**
     * 是否下发
     */
    private String hasIssued;
    /**
     * 所属部件GUID
     */
    private String ssbjGuid;
    /**
     * 物料ID
     */
    @TypeConversion(upsert = @Upsert(association = @Association(associationBe = true)))
    private String materialId;
    /**
     * 零件父ID
     */
    private String componentPgid;
    /**
     * 零件ID
     */
    @TypeConversion(upsert = @Upsert(association = @Association(associationBe = true)))
    private String componentGid;
    /**
     * 文件号
     */
    private String craftFileNumber;
    @TypeConversion(upsert = @Upsert(ignore = true))
    private String baseLevelCode;
}
