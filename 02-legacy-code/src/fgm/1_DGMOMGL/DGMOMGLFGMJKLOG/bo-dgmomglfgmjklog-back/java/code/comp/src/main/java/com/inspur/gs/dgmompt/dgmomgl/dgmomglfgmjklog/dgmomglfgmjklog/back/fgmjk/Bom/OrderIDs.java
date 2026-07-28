package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom;

/**
 * 用于接收，零件订单分批表ID和零件清单ID
 */
public class OrderIDs {

    private String ID; //零件订单分批表ID


    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public OrderIDs() {
    }
    public OrderIDs(String ID) {
        this.ID = ID;
    }
}
