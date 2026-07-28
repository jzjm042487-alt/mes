package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 焊缝校验结果VO
 *
 * @author System
 * @date 2026/5/20
 */
@Data
public class WeldCheckResultVo {

    /**
     * 焊缝总数（MOMDATASTATE为0）
     */
    private BigDecimal totalCount;

    /**
     * 已占用焊缝数（MOMISOCCUPY为1）
     */
    private BigDecimal occupyCount;
}
