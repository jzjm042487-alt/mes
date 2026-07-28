package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存
 * @date 2024年04月09日 20:08
 */
@Data
public class BakingRules {
    private BigDecimal bakingTime;
    private BigDecimal bakingTempUpper;
    private BigDecimal lowerLimit;
    private BigDecimal upperLimit;
    private BigDecimal bakingTempLower;

    @Override
    public String toString() {
        return "规则{" +
                "烘焙标准时间=" + bakingTime +
                ", 烘焙温度上限=" + bakingTempUpper +
                ", 烘焙温度下限=" + bakingTempLower +
                ", 烘焙时间下限=" + lowerLimit +
                ", 烘焙时间上限=" + upperLimit +
                '}';
    }
}
