package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

/**
 * 问题台账导出
 */
@Data
public class ProblemLedgerExport {
    @ExcelIgnore
    private String id;

    @ExcelProperty(value = "问题分类", index = 0)
    @ColumnWidth(16)
    private String momCategory;

    @ExcelProperty(value = "提问时间", index = 1)
    @ColumnWidth(20)
    private String momQuestionTime;

    @ExcelProperty(value = "提问班组", index = 2)
    @ColumnWidth(16)
    private String momTeamName;

    @ExcelProperty(value = "问题描述", index = 3)
    @ColumnWidth(40)
    private String momDescription;

    @ExcelProperty(value = "状态", index = 4)
    @ColumnWidth(12)
    private String momStatus;

    @ExcelProperty(value = "关闭时间", index = 5)
    @ColumnWidth(20)
    private String momCloseTime;

    @ExcelProperty(value = "关闭人", index = 6)
    @ColumnWidth(14)
    private String momClosePersonName;

    @ExcelProperty(value = "关闭班组", index = 7)
    @ColumnWidth(16)
    private String momCloseTeamName;
}
