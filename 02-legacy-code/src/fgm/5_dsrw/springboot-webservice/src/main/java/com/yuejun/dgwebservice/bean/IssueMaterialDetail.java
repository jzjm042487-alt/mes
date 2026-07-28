package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author fgm
 * @create 2022-08-24 20:14 发料明细记录(冯老师接口)
 */
@TableName(value = "MOM_ISSUE_MATERIAL_DETAIL")
@XmlRootElement(name = "ZMM_MSEG_MOM")
public class IssueMaterialDetail extends YBase{


    /**
     * 发料明细记录
     */
    private String ISSUE_MATERIAL_DETAIL_ID;
    /**
     * 订单号	
     */
    private String AUFNR;
    /**
     * 物料号		
     */
    private String MATNR;
    /**
     * 物料描述			
     */
    private String MAKTX;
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
    /**
     * 库存地点
     */
    private String LGORT;
    /**
     * 批号
     */
    private String CHARG;
    /**
     * 数量
     */
    private String MENGE;
    /**
     * 基本计量单位
     */
    private String MEINS;
    /**
     * 物料号
     */
    private String PLNBEZ;
    /**
     * 仓储地点的描述
     */
    private String LGOBE;
    /**
     * 特性值
     */
    private String  ATWRT;
    /**
     * 凭证中的过帐日期
     */
    private String BUDAT;


    public String getISSUE_MATERIAL_DETAIL_ID() {
        return ISSUE_MATERIAL_DETAIL_ID;
    }

    public void setISSUE_MATERIAL_DETAIL_ID(String ISSUE_MATERIAL_DETAIL_ID) {
        this.ISSUE_MATERIAL_DETAIL_ID = ISSUE_MATERIAL_DETAIL_ID;
    }

    public String getAUFNR() {
        return AUFNR;
    }

    public void setAUFNR(String AUFNR) {
        this.AUFNR = AUFNR;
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

    public String getLGORT() {
        return LGORT;
    }

    public void setLGORT(String LGORT) {
        this.LGORT = LGORT;
    }

    public String getCHARG() {
        return CHARG;
    }

    public void setCHARG(String CHARG) {
        this.CHARG = CHARG;
    }

    public String getMENGE() {
        return MENGE;
    }

    public void setMENGE(String MENGE) {
        this.MENGE = MENGE;
    }

    public String getMEINS() {
        return MEINS;
    }

    public void setMEINS(String MEINS) {
        this.MEINS = MEINS;
    }

    public String getPLNBEZ() {
        return PLNBEZ;
    }

    public void setPLNBEZ(String PLNBEZ) {
        this.PLNBEZ = PLNBEZ;
    }

    public String getLGOBE() {
        return LGOBE;
    }

    public void setLGOBE(String LGOBE) {
        this.LGOBE = LGOBE;
    }

    public String getATWRT() {
        return ATWRT;
    }

    public void setATWRT(String ATWRT) {
        this.ATWRT = ATWRT;
    }

    public String getBUDAT() {
        return BUDAT;
    }

    public void setBUDAT(String BUDAT) {
        this.BUDAT = BUDAT;
    }
}
