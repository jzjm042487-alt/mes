package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableName;

import javax.xml.bind.annotation.XmlRootElement;


/**
 * @author fgm
 * @create 2022-08-24 20:14
 * 物料的库存信息
 * 对应可用库存总量
 */
@TableName(value = "MOM_MATERIAL_INVENTORY_INFO")
@XmlRootElement(name = "SINITSTOCK")
public class MaterialInventory extends YBase{

    /**
     * 主键
     */
    private String MATERIAL_INVENTORY_ID;
    /**
     * 集团号
     */
    private String MANDT;
    /**
     * 物料号
     */
    private String FITEMNO;
    /**
     * 库存地点
     */
    private String FSTOCKNO;
    /**
     * 非限制库存
     */
    private String FQTY;
    /**
     * 计量单位
     */
    private String FUNITNAME;
    /**
     * 物料描述
     */
    private String FITEMDESC;
    /**
     * 仓储地点描述
     */
    private String LGOBE;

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

    public String getMANDT() {
        return MANDT;
    }

    public void setMANDT(String MANDT) {
        this.MANDT = MANDT;
    }

    public String getFITEMNO() {
        return FITEMNO;
    }

    public void setFITEMNO(String FITEMNO) {
        this.FITEMNO = FITEMNO;
    }

    public String getFSTOCKNO() {
        return FSTOCKNO;
    }

    public void setFSTOCKNO(String FSTOCKNO) {
        this.FSTOCKNO = FSTOCKNO;
    }

    public String getFQTY() {
        return FQTY;
    }

    public void setFQTY(String FQTY) {
        this.FQTY = FQTY;
    }

    public String getFUNITNAME() {
        return FUNITNAME;
    }

    public void setFUNITNAME(String FUNITNAME) {
        this.FUNITNAME = FUNITNAME;
    }

    public String getFITEMDESC() {
        return FITEMDESC;
    }

    public void setFITEMDESC(String FITEMDESC) {
        this.FITEMDESC = FITEMDESC;
    }

    public String getLGOBE() {
        return LGOBE;
    }

    public void setLGOBE(String LGOBE) {
        this.LGOBE = LGOBE;
    }

    public String getMATERIAL_INVENTORY_ID() {
        return MATERIAL_INVENTORY_ID;
    }

    public void setMATERIAL_INVENTORY_ID(String MATERIAL_INVENTORY_ID) {
        this.MATERIAL_INVENTORY_ID = MATERIAL_INVENTORY_ID;
    }

    @Override
    public String toString() {
        return "MaterialInventory{" +
                "MANDT='" + MANDT + '\'' +
                ", FITEMNO='" + FITEMNO + '\'' +
                ", FSTOCKNO='" + FSTOCKNO + '\'' +
                ", FQTY='" + FQTY + '\'' +
                ", FUNITNAME='" + FUNITNAME + '\'' +
                ", FITEMDESC='" + FITEMDESC + '\'' +
                ", LGOBE='" + LGOBE + '\'' +
                '}';
    }
}
