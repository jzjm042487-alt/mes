package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 部件焊缝统计VO
 * 用于封装每个部件下的零件焊缝信息
 *
 * @author System
 * @date 2026/5/22
 */
@Data
public class ComponentWeldVo {

    /**
     * 部件订单计划ID
     */
    private String momPartOrderPlanId;

    /**
     * 工号
     */
    private String momJobNumber;

    /**
     * 部件图号
     */
    private String momPartDrawingNo;

    /**
     * 部件名称
     */
    private String momPartDrawingName;

    /**
     * 零件图号
     */
    private String momComponentDrawingNo;

    /**
     * 汇总后的孔数量
     */
    private BigDecimal momHoleCount;

    /**
     * 对接焊缝数量（取去重后其中一条的TOTALBUTTWELDS值）
     */
    private BigDecimal totalButtWelds;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
}
