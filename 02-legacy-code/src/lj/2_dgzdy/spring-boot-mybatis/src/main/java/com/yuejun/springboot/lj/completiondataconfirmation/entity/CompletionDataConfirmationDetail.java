package com.yuejun.springboot.lj.completiondataconfirmation.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/24$
 * @see
 */
@Data
public class CompletionDataConfirmationDetail {
    /**
     * 主键
     */
    private String id;
    /**
     * 焊材出入库明细id
     */
    private String momInOrOutDetailId;
    /**
     * 工号
     */
    private String momJobNumber;

    /**
     * 部件图号
     */
    private String momPartDrawNo;

    /**
     * 零件图号
     */
    private String momCompDrawNo;

    /**
     * 流程号
     */
    private String momProcessNumber;

    /**
     * 焊接部位
     */
    private String momWeldedParts;

    /**
     * 钢印号
     */
    private String momSteelSealNumber;

    /**
     * 申请人
     */
    private String momApplicant;

    /**
     * 审核人
     */
    private String momReviewer;

    /**
     * 发放人
     */
    private String momHandledBy;

    /**
     * 焊材名称
     */
    private String momMaterialName;

    /**
     * 牌号
     */
    private String momMark;

    /**
     * 规格
     */
    private String momSpecifications;

    /**
     * 检验编码
     */
    private String momInspectionCode;

    /**
     * 申请数量
     */
    private BigDecimal momApplyQuantity;

    /**
     * 出入库数量
     */
    private BigDecimal momQuantity;

    /**
     * 退库数量
     */
    private BigDecimal momReturnQuantity;

    /**
     * 备注
     */
    private String momNotes;

    /**
     * 出入库时间
     */
    private String momDocumentTime;

    /**
     * 数据所属车间
     */
    private String workshopId;

}
