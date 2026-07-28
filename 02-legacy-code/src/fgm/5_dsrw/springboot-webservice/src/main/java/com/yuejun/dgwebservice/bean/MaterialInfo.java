package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableName;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author fgm
 * @create 2022-08-24 20:14
 * 部件下的物料信息
 * SAUFNRLIST
 * 订单物料BOM
 */
@TableName(value = "MOM_MATERIAL_INFO")
@XmlRootElement(name = "SAUFNRLIST")
public class MaterialInfo extends YBase{
    /**
     * 物料ID
     */
    private String MATERIAL_ID;
    /**
     * 订单号
     */
    private String AUFNR;
    /**
     * 部件图号
     */
    private String BAUGR;
    /**
     * 物料号
     */
    private String MATNR;
    /**
     * 物料描述
     */
    private String MAKTX;
    /**
     * 需求量
     */
    private String BDMNG;
    /**
     * 提货数
     */
    private String ENMNG;
    /**
     * 单位
     */
    private String ERFME;
    /**
     * 文本
     */
    private String POTX1;
    /**
     * 排序顺序
     */
    private String SORTF;
    /**
     * 领料单位（工作中心）
     */
    private String ARBPL;

    /**
     * 预留/相关需求的编号
     */
    private String RSNUM;
    /**
     * 预留/相关需求的项目编号
     */
    private String RSPOS;

    /**
     * 部件id
     */
    private String PARTPLANID;
    /**
     * 项目id
     */
    private String PROPLANID;

    public String getPARTPLANID() {
        return PARTPLANID;
    }

    public void setPARTPLANID(String PARTPLANID) {
        this.PARTPLANID = PARTPLANID;
    }

    public String getPROPLANID() {
        return PROPLANID;
    }

    public void setPROPLANID(String PROPLANID) {
        this.PROPLANID = PROPLANID;
    }

    public String getRSNUM() {
        return RSNUM;
    }

    public void setRSNUM(String RSNUM) {
        this.RSNUM = RSNUM;
    }

    public String getRSPOS() {
        return RSPOS;
    }

    public void setRSPOS(String RSPOS) {
        this.RSPOS = RSPOS;
    }

    public String getAUFNR() {
        return AUFNR;
    }

    public void setAUFNR(String AUFNR) {
        this.AUFNR = AUFNR;
    }

    public String getBAUGR() {
        return BAUGR;
    }

    public void setBAUGR(String BAUGR) {
        this.BAUGR = BAUGR;
    }

    public String getMATNR() {
        return MATNR;
    }

    public void setMATNR(String MATNR) {
        this.MATNR = MATNR;
    }

    public String getMAKTX() {
        return MAKTX;
    }

    public void setMAKTX(String MAKTX) {
        this.MAKTX = MAKTX;
    }

    public String getBDMNG() {
        return BDMNG;
    }

    public void setBDMNG(String BDMNG) {
        this.BDMNG = BDMNG;
    }

    public String getENMNG() {
        return ENMNG;
    }

    public void setENMNG(String ENMNG) {
        this.ENMNG = ENMNG;
    }

    public String getERFME() {
        return ERFME;
    }

    public void setERFME(String ERFME) {
        this.ERFME = ERFME;
    }

    public String getPOTX1() {
        return POTX1;
    }

    public void setPOTX1(String POTX1) {
        this.POTX1 = POTX1;
    }

    public String getSORTF() {
        return SORTF;
    }

    public void setSORTF(String SORTF) {
        this.SORTF = SORTF;
    }

    public String getARBPL() {
        return ARBPL;
    }

    public void setARBPL(String ARBPL) {
        this.ARBPL = ARBPL;
    }

    public String getMATERIAL_ID() {
        return MATERIAL_ID;
    }

    public void setMATERIAL_ID(String MATERIAL_ID) {
        this.MATERIAL_ID = MATERIAL_ID;
    }

    @Override
    public String toString() {
        return "MaterialInfo{" +
                "AUFNR='" + AUFNR + '\'' +
                ", BAUGR='" + BAUGR + '\'' +
                ", MATNR='" + MATNR + '\'' +
                ", MAKTX='" + MAKTX + '\'' +
                ", BDMNG='" + BDMNG + '\'' +
                ", ENMNG='" + ENMNG + '\'' +
                ", ERFME='" + ERFME + '\'' +
                ", POTX1='" + POTX1 + '\'' +
                ", SORTF='" + SORTF + '\'' +
                ", ARBPL='" + ARBPL + '\'' +
                '}';
    }
}
