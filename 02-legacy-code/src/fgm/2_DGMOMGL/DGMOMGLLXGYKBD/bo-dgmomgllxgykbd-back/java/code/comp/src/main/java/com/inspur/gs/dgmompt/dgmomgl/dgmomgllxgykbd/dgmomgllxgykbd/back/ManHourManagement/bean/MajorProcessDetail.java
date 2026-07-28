package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 工序明细
 */
@Data
public class MajorProcessDetail {
    private String id;
    /**
     * 工序编码
     */
    private String gxbm;
    /**
     * 工序名称
     */
    private String gxmc;
    /**
     * 单件工时
     */
    private String djgs;
    /**
     * 合计工时
     */
    private String hjgs;
    /**
     * 工作量
     */
    private String gzl;
    /**
     * 分配比例
     */
    private BigDecimal distributionratio;
}
