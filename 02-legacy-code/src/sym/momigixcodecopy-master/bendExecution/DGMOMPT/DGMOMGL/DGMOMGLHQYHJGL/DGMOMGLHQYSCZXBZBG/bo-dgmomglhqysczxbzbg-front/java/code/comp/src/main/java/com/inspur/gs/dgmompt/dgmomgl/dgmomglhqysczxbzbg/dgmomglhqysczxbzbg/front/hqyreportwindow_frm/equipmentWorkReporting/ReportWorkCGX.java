package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting;

import lombok.Data;

/**
 * @Author sym
 * @name ReportWorkCGX
 * @title null.java
 * @Date 2024:03:25 10:51:07
 **/

@Data
public class ReportWorkCGX {

    /**
     * 设备id
     */
    private String momDeviceId;
    /**
     * 完工时间（yyyy-MM-dd HH:mm:ss）
     */
    private String momEndTime;
    /**
     * 部件号
     */
    private String componentNo;
    /**
     * 工号
     */
    private String partNo;
    /**
     * 报工人
     */
    private String reportingWorker;

}
