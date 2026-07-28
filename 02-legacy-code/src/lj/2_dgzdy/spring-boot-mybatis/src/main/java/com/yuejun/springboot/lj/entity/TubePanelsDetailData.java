package com.yuejun.springboot.lj.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/12$
 * @see
 */
public class TubePanelsDetailData {
    private String ID;
    private String TUBEPANELSDRAWINGNO;//管屏图号
    private String EXTENSIONFORM;//接长形式
    private BigDecimal TUBELENGTH;//管子长度
    private BigDecimal TUBENUM;//管子根量
    private BigDecimal INVENTORYQTY;//库存数
    private BigDecimal  AVAILABLEQTY;//可用库存
    private String SPELLSCREENFORM;//拼屏形式
    private BigDecimal PLANQTY;//计划数
    private BigDecimal COMPLETEQTY;//完成数
    private String COMPLETED;//已完成
    private Integer hasChildren;

    public Integer getHasChildren() {
        return hasChildren;
    }

    public void setHasChildren(Integer hasChildren) {
        this.hasChildren = hasChildren;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTUBEPANELSDRAWINGNO() {
        return TUBEPANELSDRAWINGNO;
    }

    public void setTUBEPANELSDRAWINGNO(String TUBEPANELSDRAWINGNO) {
        this.TUBEPANELSDRAWINGNO = TUBEPANELSDRAWINGNO;
    }

    public String getEXTENSIONFORM() {
        return EXTENSIONFORM;
    }

    public void setEXTENSIONFORM(String EXTENSIONFORM) {
        this.EXTENSIONFORM = EXTENSIONFORM;
    }

    public BigDecimal getTUBELENGTH() {
        return TUBELENGTH;
    }

    public void setTUBELENGTH(BigDecimal TUBELENGTH) {
        this.TUBELENGTH = TUBELENGTH;
    }

    public BigDecimal getTUBENUM() {
        return TUBENUM;
    }

    public void setTUBENUM(BigDecimal TUBENUM) {
        this.TUBENUM = TUBENUM;
    }

    public BigDecimal getINVENTORYQTY() {
        return INVENTORYQTY;
    }

    public void setINVENTORYQTY(BigDecimal INVENTORYQTY) {
        this.INVENTORYQTY = INVENTORYQTY;
    }

    public BigDecimal getAVAILABLEQTY() {
        return AVAILABLEQTY;
    }

    public void setAVAILABLEQTY(BigDecimal AVAILABLEQTY) {
        this.AVAILABLEQTY = AVAILABLEQTY;
    }

    public String getSPELLSCREENFORM() {
        return SPELLSCREENFORM;
    }

    public void setSPELLSCREENFORM(String SPELLSCREENFORM) {
        this.SPELLSCREENFORM = SPELLSCREENFORM;
    }

    public BigDecimal getPLANQTY() {
        return PLANQTY;
    }

    public void setPLANQTY(BigDecimal PLANQTY) {
        this.PLANQTY = PLANQTY;
    }

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public String getCOMPLETED() {
        return COMPLETED;
    }

    public void setCOMPLETED(String COMPLETED) {
        this.COMPLETED = COMPLETED;
    }
}
