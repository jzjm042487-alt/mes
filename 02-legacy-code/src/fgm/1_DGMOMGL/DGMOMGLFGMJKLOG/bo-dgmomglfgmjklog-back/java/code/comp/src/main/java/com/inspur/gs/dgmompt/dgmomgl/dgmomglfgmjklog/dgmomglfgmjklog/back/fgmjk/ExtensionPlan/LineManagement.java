package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan;

public class LineManagement {

    /**
     * 产线id
     */
    private String id;
    /**
     * 当前日期
     */
    private String currentdate;

    /**
     * 流水号
     */
    private String serialnumber;

    private String momlinecode;


    private String url;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCurrentdate() {
        return currentdate;
    }

    public void setCurrentdate(String currentdate) {
        this.currentdate = currentdate;
    }

    public String getSerialnumber() {
        return serialnumber;
    }

    public void setSerialnumber(String serialnumber) {
        this.serialnumber = serialnumber;
    }

    public String getMomlinecode() {
        return momlinecode;
    }

    public void setMomlinecode(String momlinecode) {
        this.momlinecode = momlinecode;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
