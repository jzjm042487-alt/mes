package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.OutSourcingDetail;
import lombok.Data;

import java.util.List;

@Data
public class PrintBalanceSheetVo {
    List<OutSourcingDetail> dataList;
    /**
     * 编制
     */
    private String compiler;
    /**
     * 审核
     */
    private String reviewer;
    /**
     * 批准
     */
    private String approver;
    /**
     *
     */
    private String momcreateedit_createdon;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 签收人
     */
    private String recipientnames;
    /**
     * 说明
     */
    private String description;
    /**
     * 领导审批
     */
    private String leaderapprover;
    private String plantype;
}
