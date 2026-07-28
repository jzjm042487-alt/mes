package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Data
public class ProcessDataDetail {
    private BigDecimal MOMPROCEDURENUMBER;//工序序号
    private String MOMPROCEDURECODE;//工序编码
    private String MOMPROCEDURENAME;//工序名称
    private String MOMPROCEDURECONTENT;//工序内容
    private String MOMZCWJANDHC;//支撑文件及焊材
    private String MOMGZ;//工装
    private String MOMSB;//设备
    private String MOMQUALITYPOINT;//控制点
    private String MOMDJMANHOUR;//单件工时
    private String MOMZJMANHOUR;//准结工时
    private String MOMHJMANHOUR;//合计工时
}
