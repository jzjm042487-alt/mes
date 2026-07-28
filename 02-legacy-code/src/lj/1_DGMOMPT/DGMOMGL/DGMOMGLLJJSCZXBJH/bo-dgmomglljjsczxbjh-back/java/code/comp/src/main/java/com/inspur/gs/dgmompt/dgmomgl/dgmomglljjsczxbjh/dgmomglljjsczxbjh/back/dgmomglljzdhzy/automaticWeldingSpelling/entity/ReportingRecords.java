package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity;

/**
 * @author LJ
 * @date 2024/3/24$
 * @see
 */
public class ReportingRecords {
    private String ID;
    private String BID;
    private String COMPIDS;
    private String REPORTWORKER;
    private String REPORTTEAM;
    private String REPORTTIME;
    private String SPELLINGS;
    private String BATCHNO;//批次号
    private String momComponentDrawingNo;
    private String fullSpellings;
    private String NOS;

    public String getMomComponentDrawingNo() {
        return momComponentDrawingNo;
    }

    public void setMomComponentDrawingNo(String momComponentDrawingNo) {
        this.momComponentDrawingNo = momComponentDrawingNo;
    }

    public String getFullSpellings() {
        return fullSpellings;
    }

    public void setFullSpellings(String fullSpellings) {
        this.fullSpellings = fullSpellings;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public String getCOMPIDS() {
        return COMPIDS;
    }

    public void setCOMPIDS(String COMPIDS) {
        this.COMPIDS = COMPIDS;
    }

    public String getBATCHNO() {
        return BATCHNO;
    }

    public void setBATCHNO(String BATCHNO) {
        this.BATCHNO = BATCHNO;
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
