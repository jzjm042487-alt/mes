package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo;

import lombok.Data;

@Data
public class ReportResult {
    private boolean success;
    private String message;

    public ReportResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}