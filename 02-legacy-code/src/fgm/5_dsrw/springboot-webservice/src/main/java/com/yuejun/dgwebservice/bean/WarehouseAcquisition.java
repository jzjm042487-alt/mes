package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author fgm
 * @create 2022-09-19 10:49
 * 领料出库主表
 */
@Data
@TableName(value = "MOM_OUT_ORDER")
@XmlRootElement(name = "header")
@XmlAccessorType(XmlAccessType.FIELD)
public class WarehouseAcquisition extends BasePL {

    /**
     * 出库单ID
     */
    private String ORDER_NO_ID;
    /**
     * 出库单单号
     */
    @XmlElement(name = "orderNo")
    private String ORDER_NO;

    /**
     * 工厂ID
     */
    @XmlElement(name = "customerId")
    private String CUSTOMER_ID;

    /**
     * 仓库ID
     */
    @XmlElement(name = "warehouseId")
    private String WAREHOUSE_ID;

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








}
