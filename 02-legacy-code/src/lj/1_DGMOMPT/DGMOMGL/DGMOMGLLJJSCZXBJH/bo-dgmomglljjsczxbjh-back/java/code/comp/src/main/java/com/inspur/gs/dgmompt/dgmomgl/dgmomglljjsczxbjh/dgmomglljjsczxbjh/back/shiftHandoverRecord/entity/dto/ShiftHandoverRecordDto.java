package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.entity.dto;

import lombok.Data;

/**
 * 交接班记录查询/删除参数
 *
 * @author LJ
 * @date 2026/5/26
 */
@Data
public class ShiftHandoverRecordDto {
    private String id;
    /** 工号 */
    private String momJobNumber;
    /** 班组 */
    private String momJobGroup;
    /** 班次 */
    private String momShift;
    /** 是否有问题 */
    private String momIssue;
    /** 交接班日期起 */
    private String momHandoverDateStart;
    /** 交接班日期止 */
    private String momHandoverDateEnd;
    /** 删除id，逗号分隔 */
    private String ids;
    /** 页码 */
    private Integer pageSize;
    /** 当前页 */
    private Integer currentPage;
}
