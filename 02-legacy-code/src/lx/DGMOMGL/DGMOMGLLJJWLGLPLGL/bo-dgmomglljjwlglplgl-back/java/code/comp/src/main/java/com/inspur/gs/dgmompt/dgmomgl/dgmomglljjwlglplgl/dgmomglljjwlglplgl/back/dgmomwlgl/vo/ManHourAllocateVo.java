package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 工时分配
 */
@Data
public class ManHourAllocateVo {
    /**
     * 年份
     */
    private String momyear;
    /**
     * 月份
     */
    private String mommonth;
    /**
     * 班组id
     */
    private String momteamid;
    /**
     * 是否分配(0:否，1: 是)-0: 否,1: 是,
     */
    private String momisdistribute;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String parentid;
    private String ids;
}
