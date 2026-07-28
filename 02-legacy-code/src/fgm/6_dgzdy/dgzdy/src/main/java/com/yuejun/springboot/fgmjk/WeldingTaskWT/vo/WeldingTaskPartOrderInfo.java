package com.yuejun.springboot.fgmjk.WeldingTaskWT.vo;

/**
 * 焊缝探伤任务关联的部件订单信息
 */
public class WeldingTaskPartOrderInfo {

    /**
     * 工号
     */
    private String JOBNUMBER;

    /**
     * 部件号（部件图号）
     */
    private String PARTDRAWINGNUMBER;

    /**
     * 部件订单ID
     */
    private String PARTORDERID;

    /**
     * 部件名称（关联 DGMOMPTDGMOMGLCLFSCGL.MOMPARTSDRAWINGNAME）
     */
    private String MOMPARTSDRAWINGNAME;

    /**
     * 项目名称（关联 DGMOMPTDGMOMGLCLFSCGL.MOMPROJECTNAME）
     */
    private String MOMPROJECTNAME;

    /**
     * 项目时间（关联 DGMOMPTDGMOMGLCLFSCGL.MOMPROJECTPLAN）
     */
    private String MOMPROJECTPLAN;

    /**
     * 批次号（关联 DGMOMPTDGMOMGLLXHFB.MOMBY2）
     */
    private String MOMBY2;

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTDRAWINGNUMBER() {
        return PARTDRAWINGNUMBER;
    }

    public void setPARTDRAWINGNUMBER(String PARTDRAWINGNUMBER) {
        this.PARTDRAWINGNUMBER = PARTDRAWINGNUMBER;
    }

    public String getPARTORDERID() {
        return PARTORDERID;
    }

    public void setPARTORDERID(String PARTORDERID) {
        this.PARTORDERID = PARTORDERID;
    }

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

    public String getMOMPROJECTNAME() {
        return MOMPROJECTNAME;
    }

    public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
        this.MOMPROJECTNAME = MOMPROJECTNAME;
    }

    public String getMOMPROJECTPLAN() {
        return MOMPROJECTPLAN;
    }

    public void setMOMPROJECTPLAN(String MOMPROJECTPLAN) {
        this.MOMPROJECTPLAN = MOMPROJECTPLAN;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }
}
