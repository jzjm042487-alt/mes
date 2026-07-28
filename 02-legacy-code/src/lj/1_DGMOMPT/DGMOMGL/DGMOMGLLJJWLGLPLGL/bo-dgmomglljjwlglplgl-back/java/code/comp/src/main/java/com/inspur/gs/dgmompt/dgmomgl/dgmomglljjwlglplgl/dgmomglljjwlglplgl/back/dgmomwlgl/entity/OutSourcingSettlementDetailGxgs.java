package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class OutSourcingSettlementDetailGxgs {
    private String id;
    private String parentid;
    /**
     * 数量
     */
    private BigDecimal momnumber;
    /**
     * 单价
     */
    private BigDecimal momunitprice;
    /**
     * 工序序号
     */
    private String processserialnumber;
    /**
     * 工序编号
     */
    private String processcode;
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 工序名称
     */
    private String processcontent;
    /**
     * 单件工时
     */
    private BigDecimal singlemanhour;
    /**
     * 准结工时
     */
    private BigDecimal quasimanhour;
    /**
     * 合计工时
     */
    private BigDecimal basetotalmanhour;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
    /**
     * 单件工时
     */
    private String djgs;
    /**
     * 准结工时
     */
    private String zjgs;
    /**
     * 合计工时
     */
    private String hjgs;
    /**
     * 设备编码
     */
    private String deviceno;
    /**
     * 工种
     */
    private String jobtype;
    /**
     * 工作量
     */
    private BigDecimal workload;
    /**
     * 工作量单位
     */
    private String workloadunit;
    /**
     * 车间
     */
    private String workshop;
    /**
     * 标书id
     */
    private String mombiddocumentid;
    /**
     * 余料扣款
     */
    private BigDecimal momremainingdeduction;
    /**
     * 结算金额
     */
    private BigDecimal momsettlementamount;
    /**
     * 标书号
     */
    private String mombidnumber;
    /**
     * 定额
     */
    private String de;
    /**
     * 总重
     */
    private String sumweight;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String plmguige;
    /**
     * 余料单价
     */
    private BigDecimal surplusmaterialprice;
    /**
     * 物料类型（0:机加 1:冷作 2:其他）
     */
    private String materialtype;
    /**
     * 税率
     */
    private BigDecimal taxRate;

}
