package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 交接班记录 Excel 导入行
 *
 * @author LJ
 * @date 2026/5/26
 */
@Data
public class ShiftHandoverRecordImport {
    @ExcelProperty(value = "问题", index = 0)
    private String momIssue;
    @ExcelProperty(value = "工号", index = 1)
    private String momJobNumber;
    @ExcelProperty(value = "问题内容", index = 2)
    private String momIssueContent;
    @ExcelProperty(value = "交班日期", index = 3)
    private String momHandoverDate;
    @ExcelProperty(value = "问题回复", index = 4)
    private String momIssueResponse;
    @ExcelProperty(value = "实际情况", index = 5)
    private String momActualSituation;
}
