package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.util.List;

/**
 * 部件计划按照月度汇总;
 */
public class DgMomDwHz {

    private static final long serialVersionUID = 1L;

    /**
     * 月度
     */
    private String MONTHLY;

    /**
     * 总吨位
     */
    private String TOTALTONNAGE;

    /**
     * 合计工时
     */
    private String TOTALHOUR;

    /**
     * 高等级
     */
    private String HEIGHTCLASS;

    /**
     * 低等级
     */
    private String LOWCLASS;


    private List<DgMomPartPlan> dgMomPartPlanList;

    public List<DgMomPartPlan> getDgMomPartPlanList() {
        return dgMomPartPlanList;
    }

    public void setDgMomPartPlanList(List<DgMomPartPlan> dgMomPartPlanList) {
        this.dgMomPartPlanList = dgMomPartPlanList;
    }

    public String getMONTHLY() {
        return MONTHLY;
    }

    public void setMONTHLY(String MONTHLY) {
        this.MONTHLY = MONTHLY;
    }

    public String getTOTALTONNAGE() {
        return TOTALTONNAGE;
    }

    public void setTOTALTONNAGE(String TOTALTONNAGE) {
        this.TOTALTONNAGE = TOTALTONNAGE;
    }

    public String getTOTALHOUR() {
        return TOTALHOUR;
    }

    public void setTOTALHOUR(String TOTALHOUR) {
        this.TOTALHOUR = TOTALHOUR;
    }

    public String getHEIGHTCLASS() {
        return HEIGHTCLASS;
    }

    public void setHEIGHTCLASS(String HEIGHTCLASS) {
        this.HEIGHTCLASS = HEIGHTCLASS;
    }

    public String getLOWCLASS() {
        return LOWCLASS;
    }

    public void setLOWCLASS(String LOWCLASS) {
        this.LOWCLASS = LOWCLASS;
    }
}
