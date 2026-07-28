package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * 班次管理
 */
@Data
public class ClassManage {
    private String id;
    /**
     * 班次编码
     */
    private String momclassescode;
    /**
     * 班次名称
     */
    private String momclassesname;
    /**
     * 考勤开始时间
     */
    private String momkqstarttime;
    /**
     * 考勤结束时间
     */
    private String momkqendtime;

}
