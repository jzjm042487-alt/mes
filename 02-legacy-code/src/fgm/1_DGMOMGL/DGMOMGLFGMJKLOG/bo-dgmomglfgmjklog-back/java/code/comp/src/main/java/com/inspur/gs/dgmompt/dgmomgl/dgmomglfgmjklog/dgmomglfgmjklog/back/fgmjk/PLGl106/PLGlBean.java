package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;



/**
 * 排料管理
 * 部件信息
 */
public class PLGlBean {

    /**
     * 部件计划ID
     */
    private String PARTORDERPLANID;


    /**
     * 工厂名称
     */
    private String MOMFACTORYNAME;



    /**
     * 106手动排料计划执行情况
     * 0未做排料
     * 1未做排料
     */
    private String PLSTATUE;

    /**
     * 106是否导入原材料
     * 0未导入
     * 1已导入
     */
    private String YCLSTATUE;


    private String ID;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;
    /**
     * 部件名称
     */
    private String MOMPARTSDRAWINGNAME;
    /**
     * 部件图号
     */
    private String MOMPARTSDRAWINGNUMBER;
    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;
    /**
     * 项目计划
     */
    private String MOMPROJECTPLAN;
    /**
     * 数据所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 搜索月度
     */
    private String SEARCHMONTH;

    /**
     * 搜索年度
     */
    private String SEARCHYEAR;

    public String getPLSTATUE() {
        return PLSTATUE;
    }

    public void setPLSTATUE(String PLSTATUE) {
        this.PLSTATUE = PLSTATUE;
    }

    public String getYCLSTATUE() {
        return YCLSTATUE;
    }

    public void setYCLSTATUE(String YCLSTATUE) {
        this.YCLSTATUE = YCLSTATUE;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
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

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getSEARCHMONTH() {
        return SEARCHMONTH;
    }

    public void setSEARCHMONTH(String SEARCHMONTH) {
        this.SEARCHMONTH = SEARCHMONTH;
    }

    public String getSEARCHYEAR() {
        return SEARCHYEAR;
    }

    public void setSEARCHYEAR(String SEARCHYEAR) {
        this.SEARCHYEAR = SEARCHYEAR;
    }

    public String getMOMFACTORYNAME() {
        return MOMFACTORYNAME;
    }

    public void setMOMFACTORYNAME(String MOMFACTORYNAME) {
        this.MOMFACTORYNAME = MOMFACTORYNAME;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }
}
