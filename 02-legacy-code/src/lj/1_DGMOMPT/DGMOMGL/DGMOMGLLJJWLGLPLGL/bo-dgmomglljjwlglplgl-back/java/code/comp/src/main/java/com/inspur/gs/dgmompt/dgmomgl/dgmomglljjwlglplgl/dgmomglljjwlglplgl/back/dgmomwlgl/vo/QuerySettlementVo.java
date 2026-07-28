package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

@Data
public class QuerySettlementVo {
    /**
     * 厂商名称
     */
    private String factoryname;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 结算状态 0：未结算  1：结算中  2：已结算  3：待结算
     */
    private String momsettlementstatus;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String ids;
    private String rejectreason;
    private String componentname;
    private String isApprove;
    /**
     * 标书号
     */
    private String BidNumber;
    private String id;
    private String settlementType;
    /**
     * 结算单号
     */
    private String settlementorderno;
    private String parentid;
    /**
     * 零件图号
     */
    private String componentdrawing;
    private String momsettlementdimension;
}
