package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name FirstFloorVo
 * @title null.java
 * @Date 2024:10:16 09:25:24
 **/
@Data
public class FirstFloorVo {
    //工号
    private String JOBNUMBER;
    //部件号
    private String PARTDRAWING;
    //项目计划 月
    private String MONTH;
    //年
    private String YEAR;
    //任务总量
    private BigDecimal TOTALQTY;
    //未报工
    private BigDecimal UNREPORT;
    private BigDecimal XFQTY;
    //已报工
    private BigDecimal REPORTED;
    //第一层（0为完检 1为未完检）   第二层（0-已完成，1待完成）  第三层-是否合格（0合格，1不合格，2未检）
    private BigDecimal STATUS;
    //质检点名称
    private String QCNAME;
    //零件图号
    private String DRAWING;
    //管屏批次号
    private String BATCHNO;
    //质检任务ID
    private String ID;
    //当前执行人
    private String REPORTER;
    //炉次号
    private String momfurnacebatch;
    //报工时间
    private String reporttime;
    //结果
    private String result;
    //是否归档 0：否
    private String HASARCHIVE;
}
