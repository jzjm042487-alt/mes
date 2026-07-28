package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
@ApiModel(
        description = "库存查询出参"
)
public class PartOutputDao {
    @ApiModelProperty("零件名称")
    private String COMPNAME;
    @ApiModelProperty("零件编号")
    private String COMPCODE;
    @ApiModelProperty("零件图号")
    private String DRAWING;
    @ApiModelProperty("材质")
    private String MRL;
    @ApiModelProperty("单重")
    private String SINGLEWEIGHT;
    @ApiModelProperty("壁厚")
    private String WALLTHICK;
    @ApiModelProperty("直径")
    private String DIAMETER;
    @ApiModelProperty("高度")
    private String HEIGHT;
    @ApiModelProperty("宽度")
    private String WIDTH;
    @ApiModelProperty("厚度")
    private String THICK;
    @ApiModelProperty("长度")
    private String LEN;
    @ApiModelProperty("出厂车间")
    private String FARM;
    @ApiModelProperty("工艺路线")
    private String ROUTELINE;
    @ApiModelProperty("当前库存")
    private BigDecimal DQKC;
    @ApiModelProperty("零件id")
    private String ID;
    @ApiModelProperty("仓库id")
    private String CKID;
    @ApiModelProperty("仓库名称")
    private String CKMC;

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getCOMPCODE() {
        return COMPCODE;
    }

    public void setCOMPCODE(String COMPCODE) {
        this.COMPCODE = COMPCODE;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getSINGLEWEIGHT() {
        return SINGLEWEIGHT;
    }

    public void setSINGLEWEIGHT(String SINGLEWEIGHT) {
        this.SINGLEWEIGHT = SINGLEWEIGHT;
    }

    public String getWALLTHICK() {
        return WALLTHICK;
    }

    public void setWALLTHICK(String WALLTHICK) {
        this.WALLTHICK = WALLTHICK;
    }

    public String getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(String DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getHEIGHT() {
        return HEIGHT;
    }

    public void setHEIGHT(String HEIGHT) {
        this.HEIGHT = HEIGHT;
    }

    public String getWIDTH() {
        return WIDTH;
    }

    public void setWIDTH(String WIDTH) {
        this.WIDTH = WIDTH;
    }

    public String getTHICK() {
        return THICK;
    }

    public void setTHICK(String THICK) {
        this.THICK = THICK;
    }

    public String getLEN() {
        return LEN;
    }

    public void setLEN(String LEN) {
        this.LEN = LEN;
    }

    public String getFARM() {
        return FARM;
    }

    public void setFARM(String FARM) {
        this.FARM = FARM;
    }

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public BigDecimal getDQKC() {
        return DQKC;
    }

    public void setDQKC(BigDecimal DQKC) {
        this.DQKC = DQKC;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCKID() {
        return CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getCKMC() {
        return CKMC;
    }

    public void setCKMC(String CKMC) {
        this.CKMC = CKMC;
    }
}
