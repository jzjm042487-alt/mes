package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/5/6$
 * @see
 */
@Data
public class ResultDetail {
    /**
     * 管屏号
     */
    private String gph;
    /**
     * 正反
     */
    private String zfm;
    /**
     * 数量
     */
    private BigDecimal qcNum;
    /**
     * 缺陷数量
     */
    private BigDecimal defectNum;
    /**
     * 人员
     */
    private String userName;
    /**
     * 时间
     */
    private String feedBackDate;
    /**
     * 结果
     */
    private String feedBackText;
}
