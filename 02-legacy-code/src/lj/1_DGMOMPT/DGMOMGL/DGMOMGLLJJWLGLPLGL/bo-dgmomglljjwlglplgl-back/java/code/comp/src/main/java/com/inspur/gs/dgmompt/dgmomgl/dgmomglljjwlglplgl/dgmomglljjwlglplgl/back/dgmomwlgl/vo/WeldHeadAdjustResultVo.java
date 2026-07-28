package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 固定焊头数调整返回结果
 *
 * @author System
 * @date 2026/5/19
 */
@Data
public class WeldHeadAdjustResultVo {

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
     * 部件下的零件焊缝信息列表
     */
    private List<ComponentWeldVo> componentList;
}
