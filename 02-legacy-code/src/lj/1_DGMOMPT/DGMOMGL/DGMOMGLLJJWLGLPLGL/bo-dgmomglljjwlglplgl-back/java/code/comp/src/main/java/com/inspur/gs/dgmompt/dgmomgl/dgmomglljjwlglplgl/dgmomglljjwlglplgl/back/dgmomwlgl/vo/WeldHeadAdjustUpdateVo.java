package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 固定焊头数调整更新请求参数
 *
 * @author System
 * @date 2026/5/19
 */
@Data
public class WeldHeadAdjustUpdateVo {

    /**
     * 部件订单计划ID
     */
    private String momPartOrderPlanId;

    /**
     * 零件图号
     */
    private String momComponentDrawingNo;

    /**
     * 对接焊缝数量（需要更新的值）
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
