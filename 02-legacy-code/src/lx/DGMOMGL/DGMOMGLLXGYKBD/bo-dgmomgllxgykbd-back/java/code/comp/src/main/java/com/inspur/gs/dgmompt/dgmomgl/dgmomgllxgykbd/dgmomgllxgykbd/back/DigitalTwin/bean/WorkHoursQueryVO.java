package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.bean;

import lombok.Data;

@Data
public class WorkHoursQueryVO {
    /**
     * 查询开始时间（可选，默认当天0点），格式：yyyy-MM-dd HH:mm:ss
     */
    private String startTime;

    /**
     * 查询结束时间（可选，默认当前时间），格式：yyyy-MM-dd HH:mm:ss
     */
    private String endTime;
}
