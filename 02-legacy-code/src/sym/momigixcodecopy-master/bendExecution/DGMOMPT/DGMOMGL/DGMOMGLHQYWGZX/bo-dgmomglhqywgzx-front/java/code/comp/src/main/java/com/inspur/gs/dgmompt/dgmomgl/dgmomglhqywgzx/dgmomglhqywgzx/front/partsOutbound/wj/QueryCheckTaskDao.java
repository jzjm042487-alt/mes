package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.wj;

import java.math.BigDecimal;

public class QueryCheckTaskDao {

    private String PDRWID; //盘点任务ID
    private String RWBH;   //任务编号
    private String PDZT;   //盘点状态
    private String CKID;   //仓库ID
    private String CKMZ;   //库存明细ID
    private String PDJD;   //盘点进度
    private String CZRYID; //操作人员ID
    private String CZRYMC; //操作人员名称
    private String SJ;     //时间
    private BigDecimal RN;
    private String total;

    public String getPDRWID() {
        return PDRWID;
    }

    public void setPDRWID(String PDRWID) {
        this.PDRWID = PDRWID;
    }

    public String getRWBH() {
        return RWBH;
    }

    public void setRWBH(String RWBH) {
        this.RWBH = RWBH;
    }

    public String getPDZT() {
        return PDZT;
    }

    public void setPDZT(String PDZT) {
        this.PDZT = PDZT;
    }

    public String getCKID() {
        return CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getCKMZ() {
        return CKMZ;
    }

    public void setCKMZ(String CKMZ) {
        this.CKMZ = CKMZ;
    }

    public String getPDJD() {
        return PDJD;
    }

    public void setPDJD(String PDJD) {
        this.PDJD = PDJD;
    }

    public String getCZRYID() {
        return CZRYID;
    }

    public void setCZRYID(String CZRYID) {
        this.CZRYID = CZRYID;
    }

    public String getCZRYMC() {
        return CZRYMC;
    }

    public void setCZRYMC(String CZRYMC) {
        this.CZRYMC = CZRYMC;
    }

    public String getSJ() {
        return SJ;
    }

    public void setSJ(String SJ) {
        this.SJ = SJ;
    }

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }
}
