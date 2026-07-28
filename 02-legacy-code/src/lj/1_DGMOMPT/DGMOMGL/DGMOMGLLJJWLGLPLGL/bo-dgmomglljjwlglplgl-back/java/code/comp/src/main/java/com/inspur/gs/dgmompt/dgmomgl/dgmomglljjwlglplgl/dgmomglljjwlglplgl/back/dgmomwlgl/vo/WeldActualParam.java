package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 实际焊接参数记录
 */
@Data
public class WeldActualParam {
    /** 实际焊接参数记录ID */
    private String id;
    /** 父ID（关联焊接基础参数表） */
    private String parentId;

    /** 实际预热温度 °C */
    private BigDecimal actualPreheatTemp;
    /** 实际层间温度 °C */
    private BigDecimal actualInterlayerTemp;
    /** 实际焊接电流 A */
    private BigDecimal actualWeldCurrent;
    /** 实际送丝速度 m/h */
    private BigDecimal actualWireFeedSpeed;
    /** 实际焊接速度 m/h */
    private BigDecimal actualWeldSpeed;
    /** 实际焊接电压 V */
    private BigDecimal actualWeldVoltage;
    /** 实际后热温度 °C */
    private BigDecimal actualPostHeatTemp;
    /** 实际后热时间 H */
    private BigDecimal actualPostHeatHour;
    /** 表面质量（0：符合  1：不符合） */
    private String surfaceQuality;
    /** 施焊开始时间 */
    private String weldStartTime;
    /** 施焊结束时间 */
    private String weldEndTime;
    /** 保护气体种类、浓度 */
    private String shieldGasTypeConc;
    /** 焊接类型（0：自动焊  1：手工焊） */
    private String weldType;
}
