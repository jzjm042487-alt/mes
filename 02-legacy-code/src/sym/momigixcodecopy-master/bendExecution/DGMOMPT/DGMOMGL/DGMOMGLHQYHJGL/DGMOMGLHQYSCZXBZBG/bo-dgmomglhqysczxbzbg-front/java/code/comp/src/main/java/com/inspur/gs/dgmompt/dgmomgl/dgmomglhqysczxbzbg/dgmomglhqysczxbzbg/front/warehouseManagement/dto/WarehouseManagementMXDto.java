package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.dto;

import java.math.BigDecimal;

/**
 * @Author sym 仓储管理明细表
 * @Date 2023:12:20 13:55:27
 **/
public class WarehouseManagementMXDto {

    //出库单号
    private String orderNo;

    //出库单行号
    private String orderLineNo;

    //sap单号
    private String sapOrderNo;

    //sap单行号
    private String sapOrderLineNo;

    //发运时间
    private String shipTime;

    //出库库存地点
    private String lgort;

    //物料编码
    private String sku;

    //物料描述
    private String skuDescr;

    //检验标号
    private String qcNo;

    //sap批次
    private String sapBatch;

    //炉批次号
    private String batchNo;

    //管件号
    private String pipeNo;

    //领料单位
    private String consumeBranch;

    //运输车号
    private String vehicleNo;

    //支数
    private Object branchQty;

    //长度
    private Object length;

    //宽度
    private Object width;

    //壁厚
    private Object thickness;

    //总重
    private Object weight;

    //工号
    private String jobNo;

    //图号
    private String figureNo;

    //领料人
    private String consumeWho;

    //保管
    private String keepWho;

    //制单人
    private String preparerWho;

    //预留字段01  供应商名称
    private String udf01;

    //预留字段02  包数
    private String udf02;

    //预留字段03  生产厂家
    private String udf03;

    //预留字段04 焊材有效期yyyy-MM-dd
    private String udf04;

    //预留字段05
    private String udf05;

    //是否专用
    private String zylxx;

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getOrderLineNo() {
        return orderLineNo;
    }

    public void setOrderLineNo(String orderLineNo) {
        this.orderLineNo = orderLineNo;
    }

    public String getSapOrderNo() {
        return sapOrderNo;
    }

    public void setSapOrderNo(String sapOrderNo) {
        this.sapOrderNo = sapOrderNo;
    }

    public String getSapOrderLineNo() {
        return sapOrderLineNo;
    }

    public void setSapOrderLineNo(String sapOrderLineNo) {
        this.sapOrderLineNo = sapOrderLineNo;
    }

    public String getShipTime() {
        return shipTime;
    }

    public void setShipTime(String shipTime) {
        this.shipTime = shipTime;
    }

    public String getLgort() {
        return lgort;
    }

    public void setLgort(String lgort) {
        this.lgort = lgort;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getSkuDescr() {
        return skuDescr;
    }

    public void setSkuDescr(String skuDescr) {
        this.skuDescr = skuDescr;
    }

    public String getQcNo() {
        return qcNo;
    }

    public void setQcNo(String qcNo) {
        this.qcNo = qcNo;
    }

    public String getSapBatch() {
        return sapBatch;
    }

    public void setSapBatch(String sapBatch) {
        this.sapBatch = sapBatch;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getPipeNo() {
        return pipeNo;
    }

    public void setPipeNo(String pipeNo) {
        this.pipeNo = pipeNo;
    }

    public String getConsumeBranch() {
        return consumeBranch;
    }

    public void setConsumeBranch(String consumeBranch) {
        this.consumeBranch = consumeBranch;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public Object getBranchQty() {
        return branchQty;
    }

    public void setBranchQty(Object branchQty) {
        this.branchQty = branchQty;
    }

    public Object getLength() {
        return length;
    }

    public void setLength(Object length) {
        this.length = length;
    }

    public Object getWidth() {
        return width;
    }

    public void setWidth(Object width) {
        this.width = width;
    }

    public Object getThickness() {
        return thickness;
    }

    public void setThickness(Object thickness) {
        this.thickness = thickness;
    }

    public Object getWeight() {
        return weight;
    }

    public void setWeight(Object weight) {
        this.weight = weight;
    }

    public String getJobNo() {
        return jobNo;
    }

    public void setJobNo(String jobNo) {
        this.jobNo = jobNo;
    }

    public String getFigureNo() {
        return figureNo;
    }

    public void setFigureNo(String figureNo) {
        this.figureNo = figureNo;
    }

    public String getConsumeWho() {
        return consumeWho;
    }

    public void setConsumeWho(String consumeWho) {
        this.consumeWho = consumeWho;
    }

    public String getKeepWho() {
        return keepWho;
    }

    public void setKeepWho(String keepWho) {
        this.keepWho = keepWho;
    }

    public String getPreparerWho() {
        return preparerWho;
    }

    public void setPreparerWho(String preparerWho) {
        this.preparerWho = preparerWho;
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

    public String getUdf04() {
        return udf04;
    }

    public void setUdf04(String udf04) {
        this.udf04 = udf04;
    }

    public String getUdf05() {
        return udf05;
    }

    public void setUdf05(String udf05) {
        this.udf05 = udf05;
    }

    public String getZylxx() {
        return zylxx;
    }

    public void setZylxx(String zylxx) {
        this.zylxx = zylxx;
    }
}
