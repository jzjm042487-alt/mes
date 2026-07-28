package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity;

import lombok.Data;

/**
 * 问题台账附件明细
 */
@Data
public class ProblemLedgerDetail {
    private String id;
    /** 附件ID */
    private String momAttachmentId;
    private String momDataState;
    private String parentId;
}
