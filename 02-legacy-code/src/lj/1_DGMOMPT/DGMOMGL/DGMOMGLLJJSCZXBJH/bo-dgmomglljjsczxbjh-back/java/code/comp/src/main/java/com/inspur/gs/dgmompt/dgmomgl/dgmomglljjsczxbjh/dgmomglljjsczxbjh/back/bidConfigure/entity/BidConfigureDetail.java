package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class BidConfigureDetail {
    private String id;
    private String parentId;//父级id
    private String momIsNewManufacturer;//是否是新增供货商
    private String momManufacturer; //承制厂商
    private String momProportion;//比例
    private String momDataState; //数据状态
    private String momLsAbandon; //是否弃用
    private String workShopLd;//车间id
    private BigDecimal momWinningBidAmount;//中标金额
//    private String version;//版本
//    private String momCreateEdit_CreatedBy;//创建人
//    private String momCreateEdit_createdOn; //创建时间
//    private String momCreateEdit_lastChangedBy; //最后修改人
//    private String momCreateEdit_lastChangedOn; //最后修改时间
}
