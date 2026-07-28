package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.dto;

import java.util.List;

/**
 * @Author sym 仓储管理主表
 * @Date 2023:12:20 13:52:23
 **/
public class WarehouseManagementDto {

    //工厂ID
    private String customerId;

    //出库单单号
    private String orderNo;

    //仓库ID
    private String warehouseId;

    //预留字段01
    private String udf01;

    //预留字段02
    private String udf02;

    //预留字段03
    private String udf03;

    //明细信息
    private List<WarehouseManagementMXDto> details;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getUdf01() {
        return udf01;
    }

    public void setUdf01(String udf01) {
        this.udf01 = udf01;
    }

    public String getUdf02() {
        return udf02;
    }

    public void setUdf02(String udf02) {
        this.udf02 = udf02;
    }

    public String getUdf03() {
        return udf03;
    }

    public void setUdf03(String udf03) {
        this.udf03 = udf03;
    }

    public List<WarehouseManagementMXDto> getDetails() {
        return details;
    }

    public void setDetails(List<WarehouseManagementMXDto> details) {
        this.details = details;
    }
}
