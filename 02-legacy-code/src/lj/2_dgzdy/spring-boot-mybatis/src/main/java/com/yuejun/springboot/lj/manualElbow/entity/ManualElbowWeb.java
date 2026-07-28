package com.yuejun.springboot.lj.manualElbow.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
public class ManualElbowWeb {
    /**
     * id
     */
    private String ID;
    /**
     * 拼法id
     */
    private String PFID;//拼法id
    /**
     * 计划时间
     */
    private String PLANTIME;//计划时间
    /**
     * 工作中心
     */
    private String WORKCENTERNAME;
    /**
     * 订单状态
     */
    private String ORDERSTATUS;
    /**
     * 工号
     */
    private String JOBNUMBER;
    /**
     * 部件图号
     */
    private String PARTDRAWINGNO;
    /**
     * 零件图号
     */
    private String COMPDRAWINGNO;
    /**
     * 部件名称
     */
    private String PARTDRAWINGNAME;
    /**
     * 元件图号
     */
    private String TUBECOILNO;//元件图号
    /**
     * 需求量
     */
    private BigDecimal REQUIREMENT;//需求量
    /**
     * 行
     */
    private BigDecimal R;
    /**
     * 创建时间
     */
    private String CREATETIME;//创建时间
    /**
     * 计划量
     */
    private BigDecimal PLANQTY;//计划量
    /**
     * 派发量
     */
    private BigDecimal HASDISPQTY;//派发量
    /**
     * 完成量
     */
    private BigDecimal COMPLETEQTY;//完成量
    /**
     * 机焊类型
     */
    private String MOMMACHINEWELDTYPE;//机焊类型
    /**
     * 所属工厂
     */
    private String MOMWORKSHOPLD;

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getMOMMACHINEWELDTYPE() {
        return MOMMACHINEWELDTYPE;
    }

    public void setMOMMACHINEWELDTYPE(String MOMMACHINEWELDTYPE) {
        this.MOMMACHINEWELDTYPE = MOMMACHINEWELDTYPE;
    }

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public BigDecimal getPLANQTY() {
        return PLANQTY;
    }

    public void setPLANQTY(BigDecimal PLANQTY) {
        this.PLANQTY = PLANQTY;
    }

    public BigDecimal getHASDISPQTY() {
        return HASDISPQTY;
    }

    public void setHASDISPQTY(BigDecimal HASDISPQTY) {
        this.HASDISPQTY = HASDISPQTY;
    }

    public String getCOMPDRAWINGNO() {
        return COMPDRAWINGNO;
    }

    public void setCOMPDRAWINGNO(String COMPDRAWINGNO) {
        this.COMPDRAWINGNO = COMPDRAWINGNO;
    }

    public String getPFID() {
        return PFID;
    }

    public void setPFID(String PFID) {
        this.PFID = PFID;
    }

    public BigDecimal getREQUIREMENT() {
        return REQUIREMENT;
    }

    public void setREQUIREMENT(BigDecimal REQUIREMENT) {
        this.REQUIREMENT = REQUIREMENT;
    }

    public String getCREATETIME() {
        return CREATETIME;
    }

    public void setCREATETIME(String CREATETIME) {
        this.CREATETIME = CREATETIME;
    }

    public String getTUBECOILNO() {
        return TUBECOILNO;
    }

    public void setTUBECOILNO(String TUBECOILNO) {
        this.TUBECOILNO = TUBECOILNO;
    }

    public BigDecimal getR() {
        return R;
    }

    public void setR(BigDecimal r) {
        R = r;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getWORKCENTERNAME() {
        return WORKCENTERNAME;
    }

    public void setWORKCENTERNAME(String WORKCENTERNAME) {
        this.WORKCENTERNAME = WORKCENTERNAME;
    }

    public String getORDERSTATUS() {
        return ORDERSTATUS;
    }

    public void setORDERSTATUS(String ORDERSTATUS) {
        this.ORDERSTATUS = ORDERSTATUS;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTDRAWINGNO() {
        return PARTDRAWINGNO;
    }

    public void setPARTDRAWINGNO(String PARTDRAWINGNO) {
        this.PARTDRAWINGNO = PARTDRAWINGNO;
    }

    public String getPLANTIME() {
        return PLANTIME;
    }

    public void setPLANTIME(String PLANTIME) {
        this.PLANTIME = PLANTIME;
    }

    public String getPARTDRAWINGNAME() {
        return PARTDRAWINGNAME;
    }

    public void setPARTDRAWINGNAME(String PARTDRAWINGNAME) {
        this.PARTDRAWINGNAME = PARTDRAWINGNAME;
    }
}
