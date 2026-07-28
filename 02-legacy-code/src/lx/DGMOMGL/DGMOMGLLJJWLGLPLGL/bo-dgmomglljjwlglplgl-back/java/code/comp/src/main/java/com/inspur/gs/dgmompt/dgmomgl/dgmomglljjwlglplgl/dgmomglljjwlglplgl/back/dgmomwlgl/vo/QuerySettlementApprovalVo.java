package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 结算审批单查询参数
 */
@Data
public class QuerySettlementApprovalVo {
    /**
     * 当前页
     */
    private Integer currentPage;

    /**
     * 每页条数
     */
    private Integer pageSize;

    /**
     * 合同编号
     */
    private String contractNo;

    /**
     * 标书编号
     */
    private String bidNumber;

    /**
     * 名称
     */
    private String name;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 接收人名称
     */
    private String recipientNames;

    /**
     * 平衡单号（主表字段）
     */
    private String balanceOrderNo;

    /**
     * 工号（明细表DGMOMPTDGMOMGLLXWXWWJSMX字段）
     */
    private String jobNumber;

    /**
     * 部件图号（明细表DGMOMPTDGMOMGLLXWXWWJSMX字段）
     */
    private String componentDrawing;

    /**
     * 零件图号（明细表DGMOMPTDGMOMGLLXWXWWJSMX字段）
     */
    private String partsDrawingNumber;
}
