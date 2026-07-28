package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity.dto;

import lombok.Data;

/**
 * 问题台账查询参数
 */
@Data
public class ProblemLedgerDto {
    private String id;
    /** 问题分类 */
    private String momCategory;
    /** 状态：0-待处理，1-已处理，空为全部 */
    private String momStatus;
    /** 提问时间起 */
    private String momQuestionTimeStart;
    /** 提问时间止 */
    private String momQuestionTimeEnd;
    /** 提问班组ID */
    private String momTeamId;
    /** 删除id，逗号分隔 */
    private String ids;
    private Integer pageSize;
    private Integer currentPage;
}
