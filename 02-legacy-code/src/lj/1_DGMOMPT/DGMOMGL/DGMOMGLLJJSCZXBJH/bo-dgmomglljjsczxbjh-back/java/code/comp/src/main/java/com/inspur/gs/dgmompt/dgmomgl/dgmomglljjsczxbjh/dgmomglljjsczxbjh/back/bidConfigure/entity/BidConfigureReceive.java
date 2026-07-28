package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/17$
 * @see
 */
@Data
public class BidConfigureReceive {
  private String rfqitemid;
  private String materialname;
  private BigDecimal bidquantity;
  private BigDecimal conbidprice;
  private BigDecimal taxrate;
  private BigDecimal bidvalue;
  private String customfield5;
  private String customfield1;
}
