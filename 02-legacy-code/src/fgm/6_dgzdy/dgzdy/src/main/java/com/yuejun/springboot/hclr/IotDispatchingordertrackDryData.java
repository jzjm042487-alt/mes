package com.yuejun.springboot.hclr;

import java.util.Date;

/**
 * 干燥表
 */
public class IotDispatchingordertrackDryData {

    private String gzcbm;
    private String dispatchingnumber;
    private String productorname;
    private String serialno;
    private String companioname;
    private Long id;
    private Date collect_time;
    private Date create_time;
    private String name;
    private String deviceSn;
    private String inFlag;
    private String outFlag;
    private String inSkipcarno;
    private String outSkipcarno;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getCollect_time() {
        return collect_time;
    }

    public void setCollect_time(Date collect_time) {
        this.collect_time = collect_time;
    }

    public Date getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Date create_time) {
        this.create_time = create_time;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDeviceSn() {
        return deviceSn;
    }

    public void setDeviceSn(String deviceSn) {
        this.deviceSn = deviceSn;
    }

    public String getInFlag() {
        return inFlag;
    }

    public void setInFlag(String inFlag) {
        this.inFlag = inFlag;
    }

    public String getOutFlag() {
        return outFlag;
    }

    public void setOutFlag(String outFlag) {
        this.outFlag = outFlag;
    }

    public String getInSkipcarno() {
        return inSkipcarno;
    }

    public void setInSkipcarno(String inSkipcarno) {
        this.inSkipcarno = inSkipcarno;
    }

    public String getOutSkipcarno() {
        return outSkipcarno;
    }

    public void setOutSkipcarno(String outSkipcarno) {
        this.outSkipcarno = outSkipcarno;
    }



    public String getDispatchingnumber() {
        return dispatchingnumber;
    }

    public void setDispatchingnumber(String dispatchingnumber) {
        this.dispatchingnumber = dispatchingnumber;
    }

    public String getProductorname() {
        return productorname;
    }

    public void setProductorname(String productorname) {
        this.productorname = productorname;
    }

    public String getSerialno() {
        return serialno;
    }

    public void setSerialno(String serialno) {
        this.serialno = serialno;
    }

    public String getCompanioname() {
        return companioname;
    }

    public void setCompanioname(String companioname) {
        this.companioname = companioname;
    }

    public String getGzcbm() {
        return gzcbm;
    }

    public void setGzcbm(String gzcbm) {
        this.gzcbm = gzcbm;
    }
}
