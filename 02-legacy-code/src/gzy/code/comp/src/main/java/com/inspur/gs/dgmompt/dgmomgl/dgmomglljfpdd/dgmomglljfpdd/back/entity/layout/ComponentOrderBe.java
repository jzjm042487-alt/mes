package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.layout;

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
public class ComponentOrderBe implements Serializable {
    private String MomWorkshopLd;
    /**
     * 主键
     */
    private String id;
    /**
     * 部件计划ID
     */

    private String partOrderPlanId;
    /**
     * 工艺文件号
     */
    private String craftFileNumber;
    /**
     * bomId
     */
    private String bomId;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 零件code
     */
    private String componentDrawingCode;
    /**
     * 层级码
     */
    private String levelCode;
    /**
     * 所属部件GUID
     */
    private String ssbjGuid;
    /**
     * 物料ID
     */
    private String materialId;
    /**
     * 零件父ID
     */
    private String componentPgid;
    /**
     * 零件ID
     */
    private String componentGid;
    /**
     * 计划数量
     */
    private Integer qty;
    /**
     * 计划开始时间
     */
    private String planBeginDate;
    /**
     * 计划结束时间
     */
    private String planEndDate;
    /**
     * 完工数量
     */
    private Integer finishQty;
    /**
     * 废品数量
     */
    private Integer wasteQty;
    /**
     * 订单状态
     */
    private String orderStatus;
    /**
     * 生产类型
     */
    private String orderType;
    /**
     * 零件订单生产方式
     */
    private String orderGenerateType;
    /**
     * 层级码(ERP对接备用)
     */
    private String levelCodeNum;

    private Integer tubeNum;
    private Integer tubeLength;
    private String componentOrderPid;
    private String componentType;
    private String pfStyle;
    private String pfId;
    private String weldingBlankingId;
}
