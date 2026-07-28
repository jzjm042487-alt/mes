package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao;

import java.math.BigDecimal;

public class ContainerNumberDao {

    private String ID;
    private String houseId;
    private String goodsAllocationId;
    private String MOMRESERVOIRAREA;
    private String MOMPARTLIST;
    private String MOMBOXNO;
    private String MOMPRODUCTIONPLAN;
    private BigDecimal CURRENTINVENTORY;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getHouseId() {
        return houseId;
    }

    public void setHouseId(String houseId) {
        this.houseId = houseId;
    }

    public String getGoodsAllocationId() {
        return goodsAllocationId;
    }

    public void setGoodsAllocationId(String goodsAllocationId) {
        this.goodsAllocationId = goodsAllocationId;
    }

    public String getMOMRESERVOIRAREA() {
        return MOMRESERVOIRAREA;
    }

    public void setMOMRESERVOIRAREA(String MOMRESERVOIRAREA) {
        this.MOMRESERVOIRAREA = MOMRESERVOIRAREA;
    }

    public String getMOMPARTLIST() {
        return MOMPARTLIST;
    }

    public void setMOMPARTLIST(String MOMPARTLIST) {
        this.MOMPARTLIST = MOMPARTLIST;
    }

    public String getMOMBOXNO() {
        return MOMBOXNO;
    }

    public void setMOMBOXNO(String MOMBOXNO) {
        this.MOMBOXNO = MOMBOXNO;
    }

    public String getMOMPRODUCTIONPLAN() {
        return MOMPRODUCTIONPLAN;
    }

    public void setMOMPRODUCTIONPLAN(String MOMPRODUCTIONPLAN) {
        this.MOMPRODUCTIONPLAN = MOMPRODUCTIONPLAN;
    }

    public BigDecimal getCURRENTINVENTORY() {
        return CURRENTINVENTORY;
    }

    public void setCURRENTINVENTORY(BigDecimal CURRENTINVENTORY) {
        this.CURRENTINVENTORY = CURRENTINVENTORY;
    }
}
