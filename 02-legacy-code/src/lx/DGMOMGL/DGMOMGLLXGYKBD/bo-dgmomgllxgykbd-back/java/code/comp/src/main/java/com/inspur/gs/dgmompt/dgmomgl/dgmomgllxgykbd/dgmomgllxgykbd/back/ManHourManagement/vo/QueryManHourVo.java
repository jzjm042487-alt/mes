package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class QueryManHourVo {
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    private String id;
    private String ids;
    /**
     * 班组id
     */
    private String momteamid;
    /**
     * 分配工序id
     */
    private String momallocateprocessid;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 大工序id
     */
    private String processid;
    /**
     * 大工序名称
     */
    private String processesname;
    private List<AllocationVo> allocationList;
    /**
     * 分配总工时
     */
    private BigDecimal momtotalallocatedmanhour;
    /**
     * 分配月份
     */
    private String momallocationmonth;
    /**
     * 人员id
     */
    private String momuserid;
    /**
     * 比例
     */
    private BigDecimal momproportion;
}
