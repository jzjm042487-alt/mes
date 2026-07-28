package com.yuejun.springboot.lj.manualElbow.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/4/18$
 * @see
 */
@Data
public class ManualElbowVo {
    /**
     * 工号
     */
    private String MOMJOBNUMBER;//工号
    /**
     * 部件图号
     */
    private String MOMPARTNO;//部件图号
    /**
     * 行数
     */
    private BigDecimal MOMROW;//行数
    /**
     * 状态
     */
    private String status;
}
