package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 零件订单
 */
@Data
public class ComponentBatchOrder {

    private String id;
    private String partorderplanid;
    private String material;
    private String specification;

    private String leftPolish;
    private String leftChamfer;
    private String leftInsideBoring;
    private String leftWeld;
    private String leftNecking;
    private String rightPolish;
    private String rightChamfer;
    private String rightInsideBoring;
    private String rightWeld;
    private String rightNecking;
    private BigDecimal outDiameter;
    private BigDecimal wallThickness;
    private BigDecimal lengthNum;
    private BigDecimal qty;
    private BigDecimal componetOrderQty;
    private String MomWorkshopld;
    private String MomDischargeId;
    private String ljlb;
    private String momStockDemand;
    private BigDecimal finishQty;
    /**
     * 零件订单id
     */
    private String componentOrderId;
    /**
     * 订单状态-0: 未开工,1: 已开工,2: 已完工,
     */
    private String orderStatus;
    /**
     * 开工状态-0: 未开工,1: 已开工,
     */
    private String startStatus;
    /**
     * 材质规格
     */
    private String materialspecifications;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingnumber;
    /**
     * 部件名称
     */
    private String mompartdrawingname;
    /**
     * 零件图号
     */
    private String drawing;
    /**
     * 零件名称
     */
    private String compname;
    /**
     * PLM规格
     */
    private String plmguige;
    /**
     * 批次号
     */
    private String batchno;
    /**
     * 编号
     */
    private String momcodenumber;
    /**
     * 零件id
     */
    private String componentgid;
    private String username;
    /**
     * 零件订单ids
     */
    private String componentOrderIds;
    private String hasdeleted;
    /**
     * 版本
     */
    private Date version;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 流程号主表id
     */
    private String bhid;
    private String componentpgid;
    private String materialid;
    private String batchorcombined;
    private String begindate;
    private String enddate;
    private String layoutstatus;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 是否下发
     */
    private String hasissued;
    /**
     * 派工单生产状态-0: 未开工,1: 执行中,2: 已完工,11: 已暂停,4: 关闭,12: 结束,
     */
    private String productionstatus;
    private String bbid;
    private String logisticsdetailids;
    /**
     * 工艺文件号
     */
    private String craftfilenumber;

    /**
     * 是否已补料
     */
    private String hasReplenishmented;

    /**
     * 是否已同步
     */
    private String hasSynchronized;

    /**
     * 订单类型
     */
    private String orderType;

    /**
     * 原始分批订单ID
     */
    private String rootBatchId;

    /**
     * 物料编码
     */
    private String materialCode;
    private String seqNumber;
    private String ssbjguid;
    private BigDecimal wastEQty;

    /**
     * 是否已拆分
     */
    private String isSplit;
}
