package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan;

import java.math.BigDecimal;

public class DgMomCPML {


    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private String ID;

    /**
     * 物料标识编码
     */
    private String ITEMNO;

    /**
     * 物料名称
     */
    private String ITEMNAME;

    /**
     * 物料类型(原材料：10,管段：21、管圈：22)其他值直接抛弃
     */
    private BigDecimal ITEMTYPE;

    /**
     * 材质，明文
     */
    private String MRL;

    /**
     * 长度(mm)
     */
    private String LENGTH;

    /**
     * 外径(mm)
     */
    private String EXTERNALDIAMETER;

    /**
     * 壁厚(mm)
     */
    private String THICKNESS;

    /**
     * 重量（kg）,保留字段
     */
    private String WEIGHT;

    /**
     * 工号
     */
    private String JOBNUM;

    /**
     * 部件图号
     */
    private String PARTDRAWNUM;

    /**
     * 零件图号
     */
    private String DRAWINGNUM;

    /**
     * 是否已加工
     */
    private BigDecimal FLAGPROCESSED;

    /**
     * 备注
     */
    private String REMARK;

    /**
     * 左倒角(102)
     */
    private String LEFTCHAMFER;

    /**
     * 左内镗(102)
     */
    private String LEFTINSIDEBORING;

    /**
     * 左缩口(102)
     */
    private String LEFTNECKING;

    /**
     * 左磨光(102)
     */
    private String LEFTPOLISH;

    /**
     * 左焊口(102
     */
    private String LEFTWELD;

    /**
     * 右倒角(102)
     */
    private String RIGHTCHAMFER;

    /**
     * 右内镗
     */
    private String RIGHTLNSIDEBORING;

    /**
     * 右缩口(102)
     */
    private String RIGHTNECKING;

    /**
     * 右磨光(102)
     */
    private String RIGHTPOLISH;

    /**
     * 右焊口(102)
     */
    private String RIGHTWELD;

    /**
     * 是否推送(0:未推送;1:已推送)
     */
    private String ISPULL;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getITEMNO() {
        return ITEMNO;
    }

    public void setITEMNO(String ITEMNO) {
        this.ITEMNO = ITEMNO;
    }

    public String getITEMNAME() {
        return ITEMNAME;
    }

    public void setITEMNAME(String ITEMNAME) {
        this.ITEMNAME = ITEMNAME;
    }

    public BigDecimal getITEMTYPE() {
        return ITEMTYPE;
    }

    public void setITEMTYPE(BigDecimal ITEMTYPE) {
        this.ITEMTYPE = ITEMTYPE;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getLENGTH() {
        return LENGTH;
    }

    public void setLENGTH(String LENGTH) {
        this.LENGTH = LENGTH;
    }

    public String getEXTERNALDIAMETER() {
        return EXTERNALDIAMETER;
    }

    public void setEXTERNALDIAMETER(String EXTERNALDIAMETER) {
        this.EXTERNALDIAMETER = EXTERNALDIAMETER;
    }

    public String getTHICKNESS() {
        return THICKNESS;
    }

    public void setTHICKNESS(String THICKNESS) {
        this.THICKNESS = THICKNESS;
    }

    public String getWEIGHT() {
        return WEIGHT;
    }

    public void setWEIGHT(String WEIGHT) {
        this.WEIGHT = WEIGHT;
    }

    public String getJOBNUM() {
        return JOBNUM;
    }

    public void setJOBNUM(String JOBNUM) {
        this.JOBNUM = JOBNUM;
    }

    public String getPARTDRAWNUM() {
        return PARTDRAWNUM;
    }

    public void setPARTDRAWNUM(String PARTDRAWNUM) {
        this.PARTDRAWNUM = PARTDRAWNUM;
    }

    public String getDRAWINGNUM() {
        return DRAWINGNUM;
    }

    public void setDRAWINGNUM(String DRAWINGNUM) {
        this.DRAWINGNUM = DRAWINGNUM;
    }

    public BigDecimal getFLAGPROCESSED() {
        return FLAGPROCESSED;
    }

    public void setFLAGPROCESSED(BigDecimal FLAGPROCESSED) {
        this.FLAGPROCESSED = FLAGPROCESSED;
    }

    public String getREMARK() {
        return REMARK;
    }

    public void setREMARK(String REMARK) {
        this.REMARK = REMARK;
    }

    public String getLEFTCHAMFER() {
        return LEFTCHAMFER;
    }

    public void setLEFTCHAMFER(String LEFTCHAMFER) {
        this.LEFTCHAMFER = LEFTCHAMFER;
    }

    public String getLEFTINSIDEBORING() {
        return LEFTINSIDEBORING;
    }

    public void setLEFTINSIDEBORING(String LEFTINSIDEBORING) {
        this.LEFTINSIDEBORING = LEFTINSIDEBORING;
    }

    public String getLEFTNECKING() {
        return LEFTNECKING;
    }

    public void setLEFTNECKING(String LEFTNECKING) {
        this.LEFTNECKING = LEFTNECKING;
    }

    public String getLEFTPOLISH() {
        return LEFTPOLISH;
    }

    public void setLEFTPOLISH(String LEFTPOLISH) {
        this.LEFTPOLISH = LEFTPOLISH;
    }

    public String getLEFTWELD() {
        return LEFTWELD;
    }

    public void setLEFTWELD(String LEFTWELD) {
        this.LEFTWELD = LEFTWELD;
    }

    public String getRIGHTCHAMFER() {
        return RIGHTCHAMFER;
    }

    public void setRIGHTCHAMFER(String RIGHTCHAMFER) {
        this.RIGHTCHAMFER = RIGHTCHAMFER;
    }

    public String getRIGHTLNSIDEBORING() {
        return RIGHTLNSIDEBORING;
    }

    public void setRIGHTLNSIDEBORING(String RIGHTLNSIDEBORING) {
        this.RIGHTLNSIDEBORING = RIGHTLNSIDEBORING;
    }

    public String getRIGHTNECKING() {
        return RIGHTNECKING;
    }

    public void setRIGHTNECKING(String RIGHTNECKING) {
        this.RIGHTNECKING = RIGHTNECKING;
    }

    public String getRIGHTPOLISH() {
        return RIGHTPOLISH;
    }

    public void setRIGHTPOLISH(String RIGHTPOLISH) {
        this.RIGHTPOLISH = RIGHTPOLISH;
    }

    public String getRIGHTWELD() {
        return RIGHTWELD;
    }

    public void setRIGHTWELD(String RIGHTWELD) {
        this.RIGHTWELD = RIGHTWELD;
    }

    public String getISPULL() {
        return ISPULL;
    }

    public void setISPULL(String ISPULL) {
        this.ISPULL = ISPULL;
    }
}
