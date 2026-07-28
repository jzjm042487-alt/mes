package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting;

import java.util.List;

public class MomDispatchOrderDetail {


    /**
     * 派工单明细id
     */
    private List<String> momdispatchorderdetail;
    /**
     * 报工数量
     */
    private String momcompletedquantno;
    /**
     * 设备id
     */
    private String momdeviceid;
    /**
     * 完工时间（yyyy-MM-dd HH:mm:ss）
     */
    private String momendtime;
    /**
     * 生产订单id
     */
    private String productorderid;
    /**
     * 报工人
     */
    private String peportingworker;

    public List<String> getMomdispatchorderdetail() {
        return momdispatchorderdetail;
    }

    public void setMomdispatchorderdetail(List<String> momdispatchorderdetail) {
        this.momdispatchorderdetail = momdispatchorderdetail;
    }

    public String getMomcompletedquantno() {
        return momcompletedquantno;
    }

    public void setMomcompletedquantno(String momcompletedquantno) {
        this.momcompletedquantno = momcompletedquantno;
    }

    public String getMomdeviceid() {
        return momdeviceid;
    }

    public void setMomdeviceid(String momdeviceid) {
        this.momdeviceid = momdeviceid;
    }

    public String getMomendtime() {
        return momendtime;
    }

    public void setMomendtime(String momendtime) {
        this.momendtime = momendtime;
    }

    public String getProductorderid() {
        return productorderid;
    }

    public void setProductorderid(String productorderid) {
        this.productorderid = productorderid;
    }

    public String getPeportingworker() {
        return peportingworker;
    }

    public void setPeportingworker(String peportingworker) {
        this.peportingworker = peportingworker;
    }

    @Override
    public String toString() {
        return "MomDispatchOrderDetail{" +
                "momdispatchorderdetail='" + momdispatchorderdetail + '\'' +
                ", momcompletedquantno='" + momcompletedquantno + '\'' +
                ", momdeviceid='" + momdeviceid + '\'' +
                ", momendtime='" + momendtime + '\'' +
                ", productorderid='" + productorderid + '\'' +
                ", peportingworker='" + peportingworker + '\'' +
                '}';
    }
}
