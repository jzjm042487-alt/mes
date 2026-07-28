package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 结算审批表
 */
@Data
public class DgMomptDgmomglLxJsspb {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 版本号
     */
    private Date Version;

    /**
     * 合同编号
     */
    private String ContractNo;

    /**
     * 标书编号
     */
    private String BidNumber;

    /**
     * 名称
     */
    private String Name;

    /**
     * 总价
     */
    private BigDecimal TotalPrice;

    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;

    /**
     * 接收人名称
     */
    private String RecipientNames;

    /**
     * 明细数据列表
     */
    private List<DgMomptDgmomglLxJsspmx> detailList;
}
