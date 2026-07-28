package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 结算公式配置(JSGSPZ)查询结果
 */
@Data
public class JsgspzInfo {
    /**
     * 主键
     */
    private String id;
    /**
     * 零件类型
     */
    private String componentType;
    /**
     * 结算公式
     */
    private String formula;
    /**
     * 系数
     */
    private BigDecimal cofficient;
}
