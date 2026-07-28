package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzwh_frm.entity;

import lombok.Data;

/**
 * @Author sym
 * @name AdjustWorkHoursEntity
 * @title null.java
 * @Date 2024:10:16 13:57:15
 **/
@Data
public class AdjustWorkHoursEntity {
    //派工单Id
    private String MomDispatcherOrderId;
    //原始工时
    private String MomOriginalWorkHours;
    //调整工时
    private String MomActualHour;
    //流程号
    private String MomCodeNumber;
    //编号编制明细Id
    private String MomBhbzMxId;
}
