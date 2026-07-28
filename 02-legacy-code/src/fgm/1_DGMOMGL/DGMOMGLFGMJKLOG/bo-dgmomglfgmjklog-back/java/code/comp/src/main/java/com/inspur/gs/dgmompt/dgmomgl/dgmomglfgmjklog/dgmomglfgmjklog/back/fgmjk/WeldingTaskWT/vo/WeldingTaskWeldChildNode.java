package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.vo;

/**
 * 焊缝父子结构-子节点
 */
public class WeldingTaskWeldChildNode {

    /**
     * 探伤任务ID（DGMOMPTWELDQCTASK.ID）
     */
    private String WELDQCTASKID;

    /**
     * 序号（组内从 1 开始）
     */
    private Integer XH;

    /**
     * 焊缝编号
     */
    private String MOMWELDCODE;

    /**
     * 坡口形式
     */
    private String GROOVE;

    /**
     * 检验结果
     */
    private String QUALIFIED;

    public String getWELDQCTASKID() {
        return WELDQCTASKID;
    }

    public void setWELDQCTASKID(String WELDQCTASKID) {
        this.WELDQCTASKID = WELDQCTASKID;
    }

    public Integer getXH() {
        return XH;
    }

    public void setXH(Integer XH) {
        this.XH = XH;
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
