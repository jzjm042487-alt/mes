package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym
 * @Date 2023:12:18 15:59:58
 **/
public class BendMainListVo {
    //工号
    private String JOBNUMBER;
    //部件号
    private String PARTSDRAWINGNUMBER;
    //材质
    private String MOMMATERIAL;
    //规格
    private String MOMSPECIFICATION;
    //计划数量
    private BigDecimal MOMDEMANDQTY;
    //完成数量
    private BigDecimal MOMCOMPLETEQTY;

    private List<BendReportingDataVo> bendReportingDataVoList;

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getMOMMATERIAL() {
        return MOMMATERIAL;
    }

    public void setMOMMATERIAL(String MOMMATERIAL) {
        this.MOMMATERIAL = MOMMATERIAL;
    }

    public String getMOMSPECIFICATION() {
        return MOMSPECIFICATION;
    }

    public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
        this.MOMSPECIFICATION = MOMSPECIFICATION;
    }

    public BigDecimal getMOMDEMANDQTY() {
        return MOMDEMANDQTY;
    }

    public void setMOMDEMANDQTY(BigDecimal MOMDEMANDQTY) {
        this.MOMDEMANDQTY = MOMDEMANDQTY;
    }

    public BigDecimal getMOMCOMPLETEQTY() {
        return MOMCOMPLETEQTY;
    }

    public void setMOMCOMPLETEQTY(BigDecimal MOMCOMPLETEQTY) {
        this.MOMCOMPLETEQTY = MOMCOMPLETEQTY;
    }

    public List<BendReportingDataVo> getBendReportingDataVoList() {
        return bendReportingDataVoList;
    }

    public void setBendReportingDataVoList(List<BendReportingDataVo> bendReportingDataVoList) {
        this.bendReportingDataVoList = bendReportingDataVoList;
    }
}
