package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.vo;

/**
 * @Author sym
 * @Date 2024:01:05 10:33:50
 **/
public class TaskCancelVo {

    //工号
    private String JOBNUMBER;
    //部件号
    private String PARTSDRAWINGNUMBER;
    //部件名称
    private String PARTSDRAWINGNAME;
    //产线
    private String MOMLINENAME;
    //产线id
    private String PRODUCTIONLINEID;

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

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
    }

    public String getMOMLINENAME() {
        return MOMLINENAME;
    }

    public void setMOMLINENAME(String MOMLINENAME) {
        this.MOMLINENAME = MOMLINENAME;
    }

    public String getPRODUCTIONLINEID() {
        return PRODUCTIONLINEID;
    }

    public void setPRODUCTIONLINEID(String PRODUCTIONLINEID) {
        this.PRODUCTIONLINEID = PRODUCTIONLINEID;
    }
}
