package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.vo;





import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity.Spelling;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/3/13$
 * @see
 */
public class MachineWeldingVo {
    private String lineId;//产线id
    private String fullTurn;//是否整圈
    private BigDecimal distributionQty;//派发数量
    private List<Spelling> spellings;
    private String LID;//零件订单id
    private String PID;//部件订单id
    private String PFID;//拼法id
    private String WELDTYPE;
    private String MOMMACHINEWELDTYPE;//机焊类型
    private String MOMWELDTYPE;//焊接类型
    private String TUBECOILNO;//元件图号
    private String MOMWORKSHOPLD;
    private String momRepairWeld;//是否补焊

    public String getMomRepairWeld() {
        return momRepairWeld;
    }

    public void setMomRepairWeld(String momRepairWeld) {
        this.momRepairWeld = momRepairWeld;
    }

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getTUBECOILNO() {
        return TUBECOILNO;
    }

    public void setTUBECOILNO(String TUBECOILNO) {
        this.TUBECOILNO = TUBECOILNO;
    }

    public String getMOMWELDTYPE() {
        return MOMWELDTYPE;
    }

    public void setMOMWELDTYPE(String MOMWELDTYPE) {
        this.MOMWELDTYPE = MOMWELDTYPE;
    }

    public String getMOMMACHINEWELDTYPE() {
        return MOMMACHINEWELDTYPE;
    }

    public void setMOMMACHINEWELDTYPE(String MOMMACHINEWELDTYPE) {
        this.MOMMACHINEWELDTYPE = MOMMACHINEWELDTYPE;
    }

    public String getWELDTYPE() {
        return WELDTYPE;
    }

    public void setWELDTYPE(String WELDTYPE) {
        this.WELDTYPE = WELDTYPE;
    }

    public String getPFID() {
        return PFID;
    }

    public void setPFID(String PFID) {
        this.PFID = PFID;
    }

    public String getPID() {
        return PID;
    }

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getLID() {
        return LID;
    }

    public void setLID(String LID) {
        this.LID = LID;
    }

    public String getLineId() {
        return lineId;
    }

    public void setLineId(String lineId) {
        this.lineId = lineId;
    }

    public String getFullTurn() {
        return fullTurn;
    }

    public void setFullTurn(String fullTurn) {
        this.fullTurn = fullTurn;
    }

    public BigDecimal getDistributionQty() {
        return distributionQty;
    }

    public void setDistributionQty(BigDecimal distributionQty) {
        this.distributionQty = distributionQty;
    }

    public List<Spelling> getSpellings() {
        return spellings;
    }

    public void setSpellings(List<Spelling> spellings) {
        this.spellings = spellings;
    }
}
