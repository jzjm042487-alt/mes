package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author fgm
 * @create 2022-08-24 20:14 批次库存表(冯老师接口)
 */
@TableName(value = "MOM_BATCH_INVENTORY_STATEMENT")
@XmlRootElement(name = "MC_MOM")
public class BatchInventoryStatement extends YBase{

    /**
     * 批次库存记录ID
     */
    private String STOCK_RECORD_ID;
    /**
     * 物料号
     */
    private String MATNR;
    /**
     * 物料描述（短文本）
     */
    private String MAKTX;
    /**
     * 库存地点
     */
    private String LGORT;
    /**
     * 批号
     */
    private String CHARG;
    /**
     * 仓储地点的描述
     */
    private String LGOBE;
    /**
     * 非限制使用的估价的库存
     */
    private String CLABS;
    /**
     * 基本计量单位
     */
    private String MEINS;
    /**
     * 部件id
     */
    private String PARTPLANID;
    /**
     * 项目id
     */
    private String PROPLANID;


    public String getSTOCK_RECORD_ID() {
        return STOCK_RECORD_ID;
    }

    public void setSTOCK_RECORD_ID(String STOCK_RECORD_ID) {
        this.STOCK_RECORD_ID = STOCK_RECORD_ID;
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

    public String getLGOBE() {
        return LGOBE;
    }

    public void setLGOBE(String LGOBE) {
        this.LGOBE = LGOBE;
    }

    public String getCLABS() {
        return CLABS;
    }

    public void setCLABS(String CLABS) {
        this.CLABS = CLABS;
    }

    public String getMEINS() {
        return MEINS;
    }

    public void setMEINS(String MEINS) {
        this.MEINS = MEINS;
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
}
