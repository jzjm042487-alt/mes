package com.yuejun.dgwebservice.bean;


/**
 * @author fgm
 * @create 2022-08-24 19:37
 */
public class OrderInfo {
    /**
     * 订单号
     */
    private String AUFNR;
    /**
     * 项目编号
     */
    private String PROJN;
    /**
     * 部件图号
     */
    private String MATNR;

    public String getAUFNR() {
        return AUFNR;
    }

    public void setAUFNR(String AUFNR) {
        this.AUFNR = AUFNR;
    }

    public String getPROJN() {
        return PROJN;
    }

    public void setPROJN(String PROJN) {
        this.PROJN = PROJN;
    }

    public String getMATNR() {
        return MATNR;
    }

    public void setMATNR(String MATNR) {
        this.MATNR = MATNR;
    }

    @Override
    public String toString() {
        return "OrderInfo{" +
                "AUFNR='" + AUFNR + '\'' +
                ", PROJN='" + PROJN + '\'' +
                ", MATNR='" + MATNR + '\'' +
                '}';
    }
}
