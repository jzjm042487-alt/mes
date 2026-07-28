package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 问题台账统计
 */
@Data
public class ProblemLedgerStatistics {
    /** 总问题数 */
    private BigDecimal totalCount;
    /** 待处理数 */
    private BigDecimal pendingCount;
    /** 已处理数 */
    private BigDecimal closedCount;
}
