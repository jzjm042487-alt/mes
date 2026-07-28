package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class BidConfigure {
    private String id;
    private String momBidNumber;//标号
    private BigDecimal momBudgetAmount; //预算金额
    private String momDataState; //数据状态
    private BigDecimal momFixedAmount; //定额金额
    private String momLsAbandon; //是否弃用
    private BigDecimal momTotalAmount;//总金额
    private String workShopLd;//车间id
    private List<BidConfigureDetail> details;//子表数据
//   private String momCreateEdit_CreatedBy;//创建人
//   private String momCreateEdit_createdOn; //创建时间
//   private String momCreateEdit_lastChangedBy; //最后修改人
//   private String momCreateEdit_lastChangedOn; //最后修改时间
//   private String version;//版本
}
