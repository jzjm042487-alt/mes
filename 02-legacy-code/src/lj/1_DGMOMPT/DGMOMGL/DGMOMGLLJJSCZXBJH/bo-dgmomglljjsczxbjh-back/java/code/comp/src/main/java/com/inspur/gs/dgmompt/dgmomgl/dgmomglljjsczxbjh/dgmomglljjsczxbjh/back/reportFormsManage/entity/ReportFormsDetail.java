package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/5/23$
 * @see
 */

@Data
public class ReportFormsDetail {
   private String momManufacturer;
   private String jobNumber;
   private String componentDrawing;
   private BigDecimal momWinningBidAmount;
   private String momProportion;
   private BigDecimal momSettlementAmount;
   private BigDecimal momRealProportion;
}
