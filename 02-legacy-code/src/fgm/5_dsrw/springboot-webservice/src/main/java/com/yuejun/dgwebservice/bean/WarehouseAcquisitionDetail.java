package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

/**
 * @author fgm
 * @create 2022-09-19 10:49
 * 领料出库明细
 */
@Data
@TableName(value = "MOM_OUT_ORDER_DETAIL")
@XmlRootElement(name = "details")
@XmlAccessorType(XmlAccessType.FIELD)
public class WarehouseAcquisitionDetail extends BasePL {

    /**
     * 出库单明细
     */
    private String ORDER_NO_DETAIL_ID;

    /**
     * 出库单ID
     */
    private String ORDER_NO_ID;

    /**
     * 出库单号
     */
    @XmlElement(name = "orderNo")
    private String ORDER_NO;

    /**
     * 出库单行号
     */
    @XmlElement(name = "orderLineNo")
    private String ORDER_LINE_NO;

    /**
     * sap单号
     */
    @XmlElement(name = "sapOrderNo")
    private String SAP_ORDER_NO;

    /**
     * sap单行号
     */
    @XmlElement(name = "sapOrderLineNo")
    private String SAP_ORDER_LINE_NO;

    /**
     * 发运时间
     */
    @XmlElement(name = "shipTime")
    private Date SHIP_TIME;

    /**
     * 出库库存地点
     */
    @XmlElement(name = "lgort")
    private String LGORT;

    /**
     * 物料编码
     */
    @XmlElement(name = "sku")
    private String SKU;

    /**
     * 物料描述
     */
    @XmlElement(name = "skuDescr")
    private String SKU_DESCR;

    /**
     * 检验标号
     */
    @XmlElement(name = "qcNo")
    private String QC_NO;

    /**
     * sap批次
     */
    @XmlElement(name = "sapBatch")
    private String SAP_BATCH;

    /**
     * 炉批次号
     */
    @XmlElement(name = "batchNo")
    private String BATCH_NO;

    /**
     * 管件号
     */
    @XmlElement(name = "pipeNo")
    private String PIPE_NO;

    /**
     * 领料单位
     */
    @XmlElement(name = "consumeBranch")
    private String CONSUME_BRANCH;

    /**
     * 运输车号
     */
    @XmlElement(name = "vehicleNo")
    private String VEHICLE_NO;


    /**
     * 支数
     */
    @XmlElement(name = "branchQty")
    private Double BRANCH_QTY;

    /**
     * 长度
     */
    @XmlElement(name = "length")
    private Double LENGTH;

    /**
     * 宽度
     */
    @XmlElement(name = "width")
    private Double WIDTH;

    /**
     * 壁厚
     */
    @XmlElement(name = "thickness")
    private Double THICKNESS;

    /**
     * 总重
     */
    @XmlElement(name = "weight")
    private Double WEIGHT;

    /**
     * 工号
     */
    @XmlElement(name = "jobNo")
    private String JOB_NO;

    /**
     * 图号
     */
    @XmlElement(name = "figureNo")
    private String FIGURE_NO;

    /**
     * 领料人
     */
    @XmlElement(name = "consumeWho")
    private String CONSUME_WHO;

    /**
     * 保管
     */
    @XmlElement(name = "keepWho")
    private String KEEP_WHO;

    /**
     * 制单人
     */
    @XmlElement(name = "preparerWho")
    private String PREPARER_WHO;


    /**
     * 预留字段01
     */
    @XmlElement(name = "udf01")
    private String UDF01;

    /**
     * 预留字段02
     */
    @XmlElement(name = "udf02")
    private String UDF02;

    /**
     * 预留字段03
     */
    @XmlElement(name = "udf03")
    private String UDF03;

    /**
     * 预留字段04
     */
    @XmlElement(name = "udf04")
    private String UDF04;

    /**
     * 预留字段05
     */
    @XmlElement(name = "udf05")
    private String UDF05;

    /**
     * 预留字段06
     */
    @XmlElement(name = "udf06")
    private String UDF06;

}
