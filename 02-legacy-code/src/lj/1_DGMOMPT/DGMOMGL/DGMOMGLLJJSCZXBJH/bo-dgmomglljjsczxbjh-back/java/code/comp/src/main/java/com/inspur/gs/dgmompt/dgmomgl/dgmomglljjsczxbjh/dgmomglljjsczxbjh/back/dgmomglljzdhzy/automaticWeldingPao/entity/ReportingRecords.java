package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/24$
 * @see
 */
public class ReportingRecords {
    private String ID;
    private String BID;
    private String JID;
    private String REPORTWORKER;//报工人
    private String REPORTTEAM;//报工班组
    private String REPORTTIME;//报工时间
    private String SPELLINGS;//小屏形式
    private String momComponentDrawingNo;//管屏图号
    private BigDecimal tubeLength;//长度
    private String SPECIFICATIONS;//规格材质
    private BigDecimal COMPQTY;

    public String getMomComponentDrawingNo() {
        return momComponentDrawingNo;
    }

    public void setMomComponentDrawingNo(String momComponentDrawingNo) {
        this.momComponentDrawingNo = momComponentDrawingNo;
    }

    public BigDecimal getTubeLength() {
        return tubeLength;
    }

    public void setTubeLength(BigDecimal tubeLength) {
        this.tubeLength = tubeLength;
    }

    public BigDecimal getCOMPQTY() {
        return COMPQTY;
    }

    public void setCOMPQTY(BigDecimal COMPQTY) {
        this.COMPQTY = COMPQTY;
    }

    public String getJID() {
        return JID;
    }

    public void setJID(String JID) {
        this.JID = JID;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public String getSPECIFICATIONS() {
        return SPECIFICATIONS;
    }

    public void setSPECIFICATIONS(String SPECIFICATIONS) {
        this.SPECIFICATIONS = SPECIFICATIONS;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getREPORTWORKER() {
        return REPORTWORKER;
    }

    public void setREPORTWORKER(String REPORTWORKER) {
        this.REPORTWORKER = REPORTWORKER;
    }

    public String getREPORTTEAM() {
        return REPORTTEAM;
    }

    public void setREPORTTEAM(String REPORTTEAM) {
        this.REPORTTEAM = REPORTTEAM;
    }

    public String getREPORTTIME() {
        return REPORTTIME;
    }

    public void setREPORTTIME(String REPORTTIME) {
        this.REPORTTIME = REPORTTIME;
    }

    public String getSPELLINGS() {
        return SPELLINGS;
    }

    public void setSPELLINGS(String SPELLINGS) {
        this.SPELLINGS = SPELLINGS;
    }
}
