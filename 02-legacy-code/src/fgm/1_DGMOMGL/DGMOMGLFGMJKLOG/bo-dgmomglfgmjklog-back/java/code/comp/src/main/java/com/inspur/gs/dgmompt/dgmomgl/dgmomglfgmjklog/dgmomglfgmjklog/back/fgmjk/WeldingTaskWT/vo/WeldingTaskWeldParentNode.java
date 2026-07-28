package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.vo;

import java.util.ArrayList;
import java.util.List;

/**
 * 焊缝父子结构-父节点（按零件图号分组）
 */
public class WeldingTaskWeldParentNode {

    /**
     * 零件图号
     */
    private String PDRAWINGNUMBER;

    /**
     * 批次号
     */
    private String MOMBY2;

    /**
     * 母材材质
     */
    private String BASEMETAL;

    /**
     * 母材外径
     */
    private String BASEMETALDIAMETER;

    /**
     * 母材壁厚
     */
    private String BASEMETALTHICKNESS;

    /**
     * 子材材质
     */
    private String SONMETAL;

    /**
     * 子材外径
     */
    private String SONMETALDIAMETER;

    /**
     * 子材壁厚
     */
    private String SONMETALTHICKNESS;

    /**
     * 探伤方点
     */
    private String FLAWNODE;

    /**
     * 探伤方法
     */
    private String FLAWTYPE;

    /**
     * 探伤表单
     */
    private String QCFORMTEMPLATENAME;

    /**
     * 检验标准
     */
    private String QCSTANDARDNAME;

    /**
     * 焊接方法
     */
    private String WELDINGMETHOD;

    /**
     * 弯曲角度（DGMOMPTWELDQCTASK.PACKAGENO）
     */
    private String PACKAGENO;

    /**
     * 焊缝委托是否下发（DELEGATEISSUE：0 未下发，1 已下发）
     */
    private String DELEGATEISSUE;

    /**
     * 总焊缝数
     */
    private Integer WELDCOUNT;

    /**
     * 子节点列表
     */
    private List<WeldingTaskWeldChildNode> CHILDREN = new ArrayList<WeldingTaskWeldChildNode>();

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

    public String getDELEGATEISSUE() {
        return DELEGATEISSUE;
    }

    public void setDELEGATEISSUE(String DELEGATEISSUE) {
        this.DELEGATEISSUE = DELEGATEISSUE;
    }

    public Integer getWELDCOUNT() {
        return WELDCOUNT;
    }

    public void setWELDCOUNT(Integer WELDCOUNT) {
        this.WELDCOUNT = WELDCOUNT;
    }

    public List<WeldingTaskWeldChildNode> getCHILDREN() {
        return CHILDREN;
    }

    public void setCHILDREN(List<WeldingTaskWeldChildNode> CHILDREN) {
        this.CHILDREN = CHILDREN;
    }
}
