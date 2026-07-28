package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * 现库存钢板信息
 */
public class Steelplate {
    private Integer id;

    /**
     * 钢板编号(取样钢板才有数据)
     */
    @JSONField(name = "plate_no")
    private String plateNo;

    /**
     * 钢板长度
     */
    @JSONField(name = "plate_length")
    private String plateLength;

    /**
     * 钢板宽度
     */
    @JSONField(name = "plate_width")
    private String plateWidth;

    /**
     * 钢板厚度
     */
    @JSONField(name = "plate_thickness")
    private String plateThickness;

    /**
     * 钢板张数
     */
    @JSONField(name = "plate_Num")
    private Integer plateNum;

    /**
     * 钢板材质
     */
    @JSONField(name = "plate_texture")
    private String plateTexture;

    /**
     * 检验编号
     */
    @JSONField(name = "plate_QsNo")
    private String plateQsNo;

    /**
     * 炉批号
     */
    @JSONField(name = "plate_FBatchNo")
    private String plateFBatchNo;

    /**
     * 工号
     */
    @JSONField(name = "plate_WorkerNo")
    private String plateWorkerNo;

    /**
     * 取样口离钢板南边的距离
     */
    @JSONField(name = "sampling_gap1")
    private String samplingGap1;

    /**
     * 取样口检测长度(南北向)
     */
    @JSONField(name = "sampling_length1")
    private String samplingLength1;

    /**
     * 取样口检测宽度(深度)
     */
    @JSONField(name = "sampling_width1")
    private String samplingWidth1;

    /**
     * 无取样就0，否则1=东，2=西
     */
    @JSONField(name = "sampling_position1")
    private String samplingPosition1;

    /**
     * 取样口离钢板南边的距离
     */
    @JSONField(name = "sampling_gap2")
    private String samplingGap2;

    /**
     * 取样口检测长度(南北向)
     */
    @JSONField(name = "sampling_length2")
    private String samplingLength2;

    /**
     * 取样口检测宽度(深度)
     */
    @JSONField(name = "sampling_width2")
    private String samplingWidth2;

    /**
     * 无取样就0，否则1=东，2=西
     */
    @JSONField(name = "sampling_position2")
    private String samplingPosition2;

    /**
     * CAD文件
     */
    @JSONField(name = "file_cad")
    private String fileCad;

    /**
     * 入库时间（无数据）
     */
    @JSONField(name = "plate_InDateTime")
    private Long plateInDateTime;

    /**
     * 库区（改成库存备注）
     */
    @JSONField(name = "plate_location")
    private String plateLocation;

    /**
     * 层（无数据）(改成占用数量)
     */
    @JSONField(name = "plate_Layer")
    private String plateLayer;

    /**
     * 坐标（无数据）
     */
    @JSONField(name = "plate_locationX")
    private String plateLocationX;

    // --- Getter / Setter ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlateNo() {
        return plateNo;
    }

    public void setPlateNo(String plateNo) {
        this.plateNo = plateNo;
    }

    public String getPlateLength() {
        return plateLength;
    }

    public void setPlateLength(String plateLength) {
        this.plateLength = plateLength;
    }

    public String getPlateWidth() {
        return plateWidth;
    }

    public void setPlateWidth(String plateWidth) {
        this.plateWidth = plateWidth;
    }

    public String getPlateThickness() {
        return plateThickness;
    }

    public void setPlateThickness(String plateThickness) {
        this.plateThickness = plateThickness;
    }

    public Integer getPlateNum() {
        return plateNum;
    }

    public void setPlateNum(Integer plateNum) {
        this.plateNum = plateNum;
    }

    public String getPlateTexture() {
        return plateTexture;
    }

    public void setPlateTexture(String plateTexture) {
        this.plateTexture = plateTexture;
    }

    public String getPlateQsNo() {
        return plateQsNo;
    }

    public void setPlateQsNo(String plateQsNo) {
        this.plateQsNo = plateQsNo;
    }

    public String getPlateFBatchNo() {
        return plateFBatchNo;
    }

    public void setPlateFBatchNo(String plateFBatchNo) {
        this.plateFBatchNo = plateFBatchNo;
    }

    public String getPlateWorkerNo() {
        return plateWorkerNo;
    }

    public void setPlateWorkerNo(String plateWorkerNo) {
        this.plateWorkerNo = plateWorkerNo;
    }

    public String getSamplingGap1() {
        return samplingGap1;
    }

    public void setSamplingGap1(String samplingGap1) {
        this.samplingGap1 = samplingGap1;
    }

    public String getSamplingLength1() {
        return samplingLength1;
    }

    public void setSamplingLength1(String samplingLength1) {
        this.samplingLength1 = samplingLength1;
    }

    public String getSamplingWidth1() {
        return samplingWidth1;
    }

    public void setSamplingWidth1(String samplingWidth1) {
        this.samplingWidth1 = samplingWidth1;
    }

    public String getSamplingPosition1() {
        return samplingPosition1;
    }

    public void setSamplingPosition1(String samplingPosition1) {
        this.samplingPosition1 = samplingPosition1;
    }

    public String getSamplingGap2() {
        return samplingGap2;
    }

    public void setSamplingGap2(String samplingGap2) {
        this.samplingGap2 = samplingGap2;
    }

    public String getSamplingLength2() {
        return samplingLength2;
    }

    public void setSamplingLength2(String samplingLength2) {
        this.samplingLength2 = samplingLength2;
    }

    public String getSamplingWidth2() {
        return samplingWidth2;
    }

    public void setSamplingWidth2(String samplingWidth2) {
        this.samplingWidth2 = samplingWidth2;
    }

    public String getSamplingPosition2() {
        return samplingPosition2;
    }

    public void setSamplingPosition2(String samplingPosition2) {
        this.samplingPosition2 = samplingPosition2;
    }

    public String getFileCad() {
        return fileCad;
    }

    public void setFileCad(String fileCad) {
        this.fileCad = fileCad;
    }

    public Long getPlateInDateTime() {
        return plateInDateTime;
    }

    public void setPlateInDateTime(Long plateInDateTime) {
        this.plateInDateTime = plateInDateTime;
    }

    public String getPlateLocation() {
        return plateLocation;
    }

    public void setPlateLocation(String plateLocation) {
        this.plateLocation = plateLocation;
    }

    public String getPlateLayer() {
        return plateLayer;
    }

    public void setPlateLayer(String plateLayer) {
        this.plateLayer = plateLayer;
    }

    public String getPlateLocationX() {
        return plateLocationX;
    }

    public void setPlateLocationX(String plateLocationX) {
        this.plateLocationX = plateLocationX;
    }
}