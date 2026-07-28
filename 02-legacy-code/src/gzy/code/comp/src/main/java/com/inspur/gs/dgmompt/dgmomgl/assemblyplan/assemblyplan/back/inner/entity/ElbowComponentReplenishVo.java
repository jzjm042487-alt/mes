package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: 弯管计划补报Vo
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowComponentReplenishVo {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 机焊班计划ID
     */
    private String id;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 机焊报工人员
     */
    private String jhReporter;
    /**
     * 机焊报工时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date jhReportTime;
    /**
     * 连续段号
     */
    private String lxdh;
    /**
     * 弯管半径
     */
    private String bj;
    /**
     * 长度
     */
    private BigDecimal blankingLength;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 计划量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    /**
     * 完工量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer finishNum;
    /**
     * 报工量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer reportNum;
}
