package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.Association;
import lombok.Data;

import java.io.Serializable;

/**
 * @author guozy
 * @title: ComponentOrder
 * @projectName code
 * @Description 零件订单BE
 * @date 2023年06月16日 16:24
 */
@Data
public class BatchComponentOrderBe implements Serializable {
    private String MomWorkshopLd;
    /**
     * 主键
     */
    private String id;
    /**
     * 批次号
     */
    private String batchNo;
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
    @Association
    private String componentOrderId;
    /**
     * 分批合批
     */
    private String batchOrCombined;
    /**
     * 部件计划ID
     */
    @Association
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
    @Association
    private String materialId;
    /**
     * 零件父ID
     */
    private String componentPgid;
    /**
     * 零件ID
     */
    @Association
    private String componentGid;
    /**
     * 文件号
     */
    private String craftFileNumber;
}
