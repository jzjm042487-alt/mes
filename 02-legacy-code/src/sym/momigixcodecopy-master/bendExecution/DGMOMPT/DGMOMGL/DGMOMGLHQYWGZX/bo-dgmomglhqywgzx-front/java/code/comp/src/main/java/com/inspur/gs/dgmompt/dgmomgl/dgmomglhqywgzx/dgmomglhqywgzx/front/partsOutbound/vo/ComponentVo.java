package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2024:01:04 14:07:34
 **/
public class ComponentVo {

    //报表id
    private String ID;
    //零件清单id
    private String MOMPARTLIST;
    //零件名称
    private String COMPNAME;
    //零件图号
    private String DRAWING;
    //材质
    private String MRL;
    //规格
    private String PLMGUIGE;
    //工艺路线
    private String ROUTELINE;
    //当前库存
    private BigDecimal CURRENTINVENTORY;
    //数量
    private String QTY;
    //已申请数量
    private BigDecimal MOMAPPLYNUMBER;
    //库区
    private String  MOMRESERVOIRAREANAME;
    //货位
    private String MOMGOODSALLOCATION;


    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getPLMGUIGE() {
        return PLMGUIGE;
    }

    public void setPLMGUIGE(String PLMGUIGE) {
        this.PLMGUIGE = PLMGUIGE;
    }

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public BigDecimal getCURRENTINVENTORY() {
        return CURRENTINVENTORY;
    }

    public void setCURRENTINVENTORY(BigDecimal CURRENTINVENTORY) {
        this.CURRENTINVENTORY = CURRENTINVENTORY;
    }

    public String getMOMPARTLIST() {
        return MOMPARTLIST;
    }

    public void setMOMPARTLIST(String MOMPARTLIST) {
        this.MOMPARTLIST = MOMPARTLIST;
    }

    public String getQTY() {
        return QTY;
    }

    public void setQTY(String QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getMOMAPPLYNUMBER() {
        return MOMAPPLYNUMBER;
    }

    public void setMOMAPPLYNUMBER(BigDecimal MOMAPPLYNUMBER) {
        this.MOMAPPLYNUMBER = MOMAPPLYNUMBER;
    }

    public String getMOMRESERVOIRAREANAME() {
        return MOMRESERVOIRAREANAME;
    }

    public void setMOMRESERVOIRAREANAME(String MOMRESERVOIRAREANAME) {
        this.MOMRESERVOIRAREANAME = MOMRESERVOIRAREANAME;
    }

    public String getMOMGOODSALLOCATION() {
        return MOMGOODSALLOCATION;
    }

    public void setMOMGOODSALLOCATION(String MOMGOODSALLOCATION) {
        this.MOMGOODSALLOCATION = MOMGOODSALLOCATION;
    }
}
