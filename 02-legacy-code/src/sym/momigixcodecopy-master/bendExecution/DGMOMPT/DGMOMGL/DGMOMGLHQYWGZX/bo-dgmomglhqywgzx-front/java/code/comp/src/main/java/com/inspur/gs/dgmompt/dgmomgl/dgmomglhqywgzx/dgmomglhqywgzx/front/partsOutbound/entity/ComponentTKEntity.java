package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2024:01:16 17:13:31
 **/
public class ComponentTKEntity {

    //主表id
    private String mainId;
    //子表id
    private String childId;
    //出库数量
    private Integer MOMNUMBER;
    //可出库数量
    private Integer RETURNABLEINVENTORYQUANTITY;
    //退库数量
    private Integer RETURNABLEINVENTORYNUMBER;
    //生产订单id
    private String PRODUCTIONORDERID;
    //班组id
    private String TEAMID;
    //零件清单id
    private String MOMPARTLIST;


    public String getMainId() {
        return mainId;
    }

    public void setMainId(String mainId) {
        this.mainId = mainId;
    }

    public String getChildId() {
        return childId;
    }

    public void setChildId(String childId) {
        this.childId = childId;
    }

    public Integer getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(Integer MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public Integer getRETURNABLEINVENTORYQUANTITY() {
        return RETURNABLEINVENTORYQUANTITY;
    }

    public void setRETURNABLEINVENTORYQUANTITY(Integer RETURNABLEINVENTORYQUANTITY) {
        this.RETURNABLEINVENTORYQUANTITY = RETURNABLEINVENTORYQUANTITY;
    }

    public Integer getRETURNABLEINVENTORYNUMBER() {
        return RETURNABLEINVENTORYNUMBER;
    }

    public void setRETURNABLEINVENTORYNUMBER(Integer RETURNABLEINVENTORYNUMBER) {
        this.RETURNABLEINVENTORYNUMBER = RETURNABLEINVENTORYNUMBER;
    }

    public String getPRODUCTIONORDERID() {
        return PRODUCTIONORDERID;
    }

    public void setPRODUCTIONORDERID(String PRODUCTIONORDERID) {
        this.PRODUCTIONORDERID = PRODUCTIONORDERID;
    }

    public String getTEAMID() {
        return TEAMID;
    }

    public void setTEAMID(String TEAMID) {
        this.TEAMID = TEAMID;
    }

    public String getMOMPARTLIST() {
        return MOMPARTLIST;
    }

    public void setMOMPARTLIST(String MOMPARTLIST) {
        this.MOMPARTLIST = MOMPARTLIST;
    }
}
