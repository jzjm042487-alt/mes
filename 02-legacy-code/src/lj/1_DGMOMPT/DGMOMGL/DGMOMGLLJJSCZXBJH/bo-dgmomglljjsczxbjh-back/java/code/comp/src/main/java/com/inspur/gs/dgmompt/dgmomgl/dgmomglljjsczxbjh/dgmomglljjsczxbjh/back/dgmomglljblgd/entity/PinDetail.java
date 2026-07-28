package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/12/15$
 * @see
 */
public class PinDetail {
    private String CID;//零件订单id
    private String BID;//分批id
    private String MATERIALQUALITY;//材质
    private BigDecimal DIAMETER;//直径
    private BigDecimal LENGTH;//长度
    private BigDecimal QTY;//焊钉总数
    private BigDecimal UNCOMPLETEQTY;//未完成数
    private BigDecimal FINISHQTY;//完成数量
    private BigDecimal MOMTOTALNUMBER;//报工总数
    private String COMPONENTDRAWINGNAME;//零件名称
    private List<ReportWorkData> reportWorkData;
    private String CompProgress;//完成进度

    public String getCID() {
        return CID;
    }

    public void setCID(String CID) {
        this.CID = CID;
    }

    public BigDecimal getFINISHQTY() {
        return FINISHQTY;
    }

    public void setFINISHQTY(BigDecimal FINISHQTY) {
        this.FINISHQTY = FINISHQTY;
    }

    public String getCompProgress() {
        return CompProgress;
    }

    public void setCompProgress(String compProgress) {
        CompProgress = compProgress;
    }

    public BigDecimal getMOMTOTALNUMBER() {
        return MOMTOTALNUMBER;
    }

    public void setMOMTOTALNUMBER(BigDecimal MOMTOTALNUMBER) {
        this.MOMTOTALNUMBER = MOMTOTALNUMBER;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public List<ReportWorkData> getReportWorkData() {
        return reportWorkData;
    }

    public void setReportWorkData(List<ReportWorkData> reportWorkData) {
        this.reportWorkData = reportWorkData;
    }

    public String getMATERIALQUALITY() {
        return MATERIALQUALITY;
    }

    public void setMATERIALQUALITY(String MATERIALQUALITY) {
        this.MATERIALQUALITY = MATERIALQUALITY;
    }

    public BigDecimal getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(BigDecimal DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public BigDecimal getLENGTH() {
        return LENGTH;
    }

    public void setLENGTH(BigDecimal LENGTH) {
        this.LENGTH = LENGTH;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getUNCOMPLETEQTY() {
        return UNCOMPLETEQTY;
    }

    public void setUNCOMPLETEQTY(BigDecimal UNCOMPLETEQTY) {
        this.UNCOMPLETEQTY = UNCOMPLETEQTY;
    }


    public String getCOMPONENTDRAWINGNAME() {
        return COMPONENTDRAWINGNAME;
    }

    public void setCOMPONENTDRAWINGNAME(String COMPONENTDRAWINGNAME) {
        this.COMPONENTDRAWINGNAME = COMPONENTDRAWINGNAME;
    }
}
