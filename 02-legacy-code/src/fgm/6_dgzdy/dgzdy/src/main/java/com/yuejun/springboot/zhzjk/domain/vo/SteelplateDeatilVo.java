package com.yuejun.springboot.zhzjk.domain.vo;

import com.alibaba.fastjson2.annotation.JSONField;

public class SteelplateDeatilVo {

    /**
     * 钢板明细ID(自定义)
     */
    private Integer  zdyID;
    /**
     * 钢板编号(取样钢板才有数据)
     */
    private String plate_no = "";
    /**
     * 钢板长度
     */
    private String plate_length;

    /**
     * 钢板宽度
     */
    private String plate_width;

    /**
     * 钢板厚度
     */
    private String plate_thickness;
    /**
     * 钢板材质
     */
    private String plate_texture;

    /**
     * 取样口1离钢板南边的距离
     */
    private String sampling_gap1;

    /**
     * 取样口1检测长度(南北向)
     */
    private String sampling_length1;

    /**
     * 取样口1检测宽度(深度)
     */
    private String sampling_width1;

    /**
     * 取样口1位置（0=无取样，1=东，2=西）
     */
    private String sampling_position1 ;

    /**
     * 取样口2离钢板南边的距离
     */
    private String sampling_gap2 ;

    /**
     * 取样口2检测长度(南北向)
     */
    private String sampling_length2;

    /**
     * 取样口2检测宽度(深度)
     */
    private String sampling_width2;

    /**
     * 取样口2位置（0=无取样，1=东，2=西）
     */
    private String sampling_position2;

    /**
     * CAD文件
     */
    private String file_cad;
    /**
     * 可用数量
     */
    private Integer UseNumber;
    /**
     * 占用数量
     */
    private Integer OccNumber; //

    public Integer getZdyID() {
        return zdyID;
    }

    public void setZdyID(Integer zdyID) {
        this.zdyID = zdyID;
    }

    public String getPlate_no() {
        return plate_no;
    }

    public void setPlate_no(String plate_no) {
        this.plate_no = plate_no;
    }

    public String getPlate_length() {
        return plate_length;
    }

    public void setPlate_length(String plate_length) {
        this.plate_length = plate_length;
    }

    public String getPlate_width() {
        return plate_width;
    }

    public void setPlate_width(String plate_width) {
        this.plate_width = plate_width;
    }

    public String getPlate_thickness() {
        return plate_thickness;
    }

    public void setPlate_thickness(String plate_thickness) {
        this.plate_thickness = plate_thickness;
    }

    public String getPlate_texture() {
        return plate_texture;
    }

    public void setPlate_texture(String plate_texture) {
        this.plate_texture = plate_texture;
    }

    public String getSampling_gap1() {
        return sampling_gap1;
    }

    public void setSampling_gap1(String sampling_gap1) {
        this.sampling_gap1 = sampling_gap1;
    }

    public String getSampling_length1() {
        return sampling_length1;
    }

    public void setSampling_length1(String sampling_length1) {
        this.sampling_length1 = sampling_length1;
    }

    public String getSampling_width1() {
        return sampling_width1;
    }

    public void setSampling_width1(String sampling_width1) {
        this.sampling_width1 = sampling_width1;
    }

    public String getSampling_position1() {
        return sampling_position1;
    }

    public void setSampling_position1(String sampling_position1) {
        this.sampling_position1 = sampling_position1;
    }

    public String getSampling_gap2() {
        return sampling_gap2;
    }

    public void setSampling_gap2(String sampling_gap2) {
        this.sampling_gap2 = sampling_gap2;
    }

    public String getSampling_length2() {
        return sampling_length2;
    }

    public void setSampling_length2(String sampling_length2) {
        this.sampling_length2 = sampling_length2;
    }

    public String getSampling_width2() {
        return sampling_width2;
    }

    public void setSampling_width2(String sampling_width2) {
        this.sampling_width2 = sampling_width2;
    }

    public String getSampling_position2() {
        return sampling_position2;
    }

    public void setSampling_position2(String sampling_position2) {
        this.sampling_position2 = sampling_position2;
    }

    public String getFile_cad() {
        return file_cad;
    }

    public void setFile_cad(String file_cad) {
        this.file_cad = file_cad;
    }

    public Integer getUseNumber() {
        return UseNumber;
    }

    public void setUseNumber(Integer useNumber) {
        UseNumber = useNumber;
    }

    public Integer getOccNumber() {
        return OccNumber;
    }

    public void setOccNumber(Integer occNumber) {
        OccNumber = occNumber;
    }
}
