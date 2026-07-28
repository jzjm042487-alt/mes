package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Data
public class Comparison {
  private String  id;
  private String  jobNumber;
  private String  partsdrawingNumber;
  private String  componentdrawingNumber;
  private String  processName;
  private BigDecimal  qty;
  private List<ComparisonDetail> details;
}
