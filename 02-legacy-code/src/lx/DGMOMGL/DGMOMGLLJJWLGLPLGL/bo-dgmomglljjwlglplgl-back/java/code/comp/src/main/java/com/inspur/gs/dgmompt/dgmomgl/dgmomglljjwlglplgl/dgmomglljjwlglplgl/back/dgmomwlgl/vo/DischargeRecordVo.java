package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

public class DischargeRecordVo {
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String momcomponentdrawingno;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 是否生成生产订单(0:否，1: 是)
     */
    private String momisgenerateorder;
    /**
     * 是否生成订单分批(0:否，1: 是)
     */
    private String momisgenerateorderbatch;
    /**
     * 是否生成派工单(0:否，1: 是)
     */
    private String momisgeneratedispatchorder;
    /**
     * 部件计划id
     */
    private String momproductionorderid;
    /**
     * 车间短名
     */
    private String momfactoryshortname;

    /**
     * 审批状态
     * @return
     */
    private String momapprovestatus;

    public String getMomapprovestatus() {
        return momapprovestatus;
    }

    public void setMomapprovestatus(String momapprovestatus) {
        this.momapprovestatus = momapprovestatus;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public Integer getLimitlength() {
        return limitlength;
    }

    public void setLimitlength(Integer limitlength) {
        this.limitlength = limitlength;
    }

    public Integer getStartpage() {
        return startpage;
    }

    public void setStartpage(Integer startpage) {
        this.startpage = startpage;
    }

    public String getMomisgenerateorder() {
        return momisgenerateorder;
    }

    public void setMomisgenerateorder(String momisgenerateorder) {
        this.momisgenerateorder = momisgenerateorder;
    }

    public String getMomisgenerateorderbatch() {
        return momisgenerateorderbatch;
    }

    public void setMomisgenerateorderbatch(String momisgenerateorderbatch) {
        this.momisgenerateorderbatch = momisgenerateorderbatch;
    }

    public String getMomisgeneratedispatchorder() {
        return momisgeneratedispatchorder;
    }

    public void setMomisgeneratedispatchorder(String momisgeneratedispatchorder) {
        this.momisgeneratedispatchorder = momisgeneratedispatchorder;
    }

    public String getMomproductionorderid() {
        return momproductionorderid;
    }

    public void setMomproductionorderid(String momproductionorderid) {
        this.momproductionorderid = momproductionorderid;
    }

    public String getMomfactoryshortname() {
        return momfactoryshortname;
    }

    public void setMomfactoryshortname(String momfactoryshortname) {
        this.momfactoryshortname = momfactoryshortname;
    }
}
