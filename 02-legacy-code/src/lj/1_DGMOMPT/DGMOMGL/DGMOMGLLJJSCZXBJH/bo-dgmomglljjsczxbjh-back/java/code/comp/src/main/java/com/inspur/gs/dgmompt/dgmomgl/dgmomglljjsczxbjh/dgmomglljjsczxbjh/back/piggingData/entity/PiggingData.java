package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/5/16$
 * @see
 */
@Data
public class PiggingData {
    private String id;

    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momPartDrawName;//部件名称
    private String momPartOrderId;//部件id
    private String momWaterTemperature;//水压
    private String momHoldingTime;//保压时间
    private String momTestPressure;//试验压力
    private String momWorkPressure;//工作压力
    private String momProjectPlan;//项目时间
    private List<MaterialSpe> materialSpes;
    private String momWorkShopId;
    private BigDecimal total;

}
