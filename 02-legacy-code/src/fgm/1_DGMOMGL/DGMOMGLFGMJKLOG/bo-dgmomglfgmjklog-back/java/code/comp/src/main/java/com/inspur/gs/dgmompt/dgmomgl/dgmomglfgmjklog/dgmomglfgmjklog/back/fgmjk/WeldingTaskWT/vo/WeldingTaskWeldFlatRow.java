package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.vo;

import java.math.BigDecimal;

/**
 * 焊缝父子结构查询中间行对象
 */
public class WeldingTaskWeldFlatRow {

    private String WELDQCTASKID;
    private String WELDTYPENAME;
    private String PDRAWINGNUMBER;
    private String MOMBY2;
    private String BASEMETAL;
    private String BASEMETALDIAMETER;
    private String BASEMETALTHICKNESS;
    private String SONMETAL;
    private String SONMETALDIAMETER;
    private String SONMETALTHICKNESS;
    private String FLAWNODE;
    private String FLAWTYPE;
    private String QCFORMTEMPLATENAME;
    private String QCSTANDARDNAME;
    private String WELDINGMETHOD;
    /**
     * 弯曲角度（DGMOMPTWELDQCTASK.PACKAGENO）
     */
    private String PACKAGENO;
    /**
     * 抽检比例（DGMOMPTWELDQCTASK.SAMPLINGPROPORTION）
     */
    private BigDecimal SAMPLINGPROPORTION;
    /**
     * 焊缝委托是否下发（DELEGATEISSUE：0 未下发，1 已下发）
     */
    private String DELEGATEISSUE;
    private String MOMWELDCODE;
    private String GROOVE;
    private String QUALIFIED;

    public String getWELDQCTASKID() {
        return WELDQCTASKID;
    }

    public void setWELDQCTASKID(String WELDQCTASKID) {
        this.WELDQCTASKID = WELDQCTASKID;
    }

    public String getWELDTYPENAME() {
        return WELDTYPENAME;
    }

    public void setWELDTYPENAME(String WELDTYPENAME) {
        this.WELDTYPENAME = WELDTYPENAME;
    }

    public String getPDRAWINGNUMBER() {
        return PDRAWINGNUMBER;
    }

    public void setPDRAWINGNUMBER(String PDRAWINGNUMBER) {
        this.PDRAWINGNUMBER = PDRAWINGNUMBER;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getBASEMETAL() {
        return BASEMETAL;
    }

    public void setBASEMETAL(String BASEMETAL) {
        this.BASEMETAL = BASEMETAL;
    }

    public String getBASEMETALDIAMETER() {
        return BASEMETALDIAMETER;
    }

    public void setBASEMETALDIAMETER(String BASEMETALDIAMETER) {
        this.BASEMETALDIAMETER = BASEMETALDIAMETER;
    }

    public String getBASEMETALTHICKNESS() {
        return BASEMETALTHICKNESS;
    }

    public void setBASEMETALTHICKNESS(String BASEMETALTHICKNESS) {
        this.BASEMETALTHICKNESS = BASEMETALTHICKNESS;
    }

    public String getSONMETAL() {
        return SONMETAL;
    }

    public void setSONMETAL(String SONMETAL) {
        this.SONMETAL = SONMETAL;
    }

    public String getSONMETALDIAMETER() {
        return SONMETALDIAMETER;
    }

    public void setSONMETALDIAMETER(String SONMETALDIAMETER) {
        this.SONMETALDIAMETER = SONMETALDIAMETER;
    }

    public String getSONMETALTHICKNESS() {
        return SONMETALTHICKNESS;
    }

    public void setSONMETALTHICKNESS(String SONMETALTHICKNESS) {
        this.SONMETALTHICKNESS = SONMETALTHICKNESS;
    }

    public String getFLAWNODE() {
        return FLAWNODE;
    }

    public void setFLAWNODE(String FLAWNODE) {
        this.FLAWNODE = FLAWNODE;
    }

    public String getFLAWTYPE() {
        return FLAWTYPE;
    }

    public void setFLAWTYPE(String FLAWTYPE) {
        this.FLAWTYPE = FLAWTYPE;
    }

    public String getQCFORMTEMPLATENAME() {
        return QCFORMTEMPLATENAME;
    }

    public void setQCFORMTEMPLATENAME(String QCFORMTEMPLATENAME) {
        this.QCFORMTEMPLATENAME = QCFORMTEMPLATENAME;
    }

    public String getQCSTANDARDNAME() {
        return QCSTANDARDNAME;
    }

    public void setQCSTANDARDNAME(String QCSTANDARDNAME) {
        this.QCSTANDARDNAME = QCSTANDARDNAME;
    }

    public String getWELDINGMETHOD() {
        return WELDINGMETHOD;
    }

    public void setWELDINGMETHOD(String WELDINGMETHOD) {
        this.WELDINGMETHOD = WELDINGMETHOD;
    }

    public String getPACKAGENO() {
        return PACKAGENO;
    }

    public void setPACKAGENO(String PACKAGENO) {
        this.PACKAGENO = PACKAGENO;
    }

    public BigDecimal getSAMPLINGPROPORTION() {
        return SAMPLINGPROPORTION;
    }

    public void setSAMPLINGPROPORTION(BigDecimal SAMPLINGPROPORTION) {
        this.SAMPLINGPROPORTION = SAMPLINGPROPORTION;
    }

    public String getDELEGATEISSUE() {
        return DELEGATEISSUE;
    }

    public void setDELEGATEISSUE(String DELEGATEISSUE) {
        this.DELEGATEISSUE = DELEGATEISSUE;
    }

    public String getMOMWELDCODE() {
        return MOMWELDCODE;
    }

    public void setMOMWELDCODE(String MOMWELDCODE) {
        this.MOMWELDCODE = MOMWELDCODE;
    }

    public String getGROOVE() {
        return GROOVE;
    }

    public void setGROOVE(String GROOVE) {
        this.GROOVE = GROOVE;
    }

    public String getQUALIFIED() {
        return QUALIFIED;
    }

    public void setQUALIFIED(String QUALIFIED) {
        this.QUALIFIED = QUALIFIED;
    }
}
