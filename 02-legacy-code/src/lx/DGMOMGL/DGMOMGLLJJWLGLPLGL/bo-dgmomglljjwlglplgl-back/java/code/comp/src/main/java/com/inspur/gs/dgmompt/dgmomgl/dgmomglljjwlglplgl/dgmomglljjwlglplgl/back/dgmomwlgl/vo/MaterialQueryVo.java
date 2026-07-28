package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

public class MaterialQueryVo {
    /**
     * 部件计划id
     */
    private String partplanid;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partdrawingno;
    /**
     * 部件名称
     */
    private String partdrawingname;
    /**
     * 所属部件guid
     */
    private String ssbjguid;
    private String id;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 直径
     */
    private String momdiameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    private String mommaterialclasses;
    private String momcomponentname;
    private String momrawbatch;

    public String getPartplanid() {
        return partplanid;
    }

    public void setPartplanid(String partplanid) {
        this.partplanid = partplanid;
    }

    public String getJobnumber() {
        return jobnumber;
    }

    public void setJobnumber(String jobnumber) {
        this.jobnumber = jobnumber;
    }

    public String getPartdrawingno() {
        return partdrawingno;
    }

    public void setPartdrawingno(String partdrawingno) {
        this.partdrawingno = partdrawingno;
    }

    public String getSsbjguid() {
        return ssbjguid;
    }

    public void setSsbjguid(String ssbjguid) {
        this.ssbjguid = ssbjguid;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
    }

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public String getMommaterialclasses() {
        return mommaterialclasses;
    }

    public void setMommaterialclasses(String mommaterialclasses) {
        this.mommaterialclasses = mommaterialclasses;
    }

    public String getMomcomponentname() {
        return momcomponentname;
    }

    public void setMomcomponentname(String momcomponentname) {
        this.momcomponentname = momcomponentname;
    }

    public String getPartdrawingname() {
        return partdrawingname;
    }

    public void setPartdrawingname(String partdrawingname) {
        this.partdrawingname = partdrawingname;
    }

    public String getMomrawbatch() {
        return momrawbatch;
    }

    public void setMomrawbatch(String momrawbatch) {
        this.momrawbatch = momrawbatch;
    }
}
