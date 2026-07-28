package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo;

/**
 * @author LJ
 * @date 2023/10/3$
 * @see
 */
public class InventoryDetails {
    private String status;
    private String WORKINPROGRESSCHARACTERISTICS;//在制品特征
    private Integer DEMANDQUANTITY;//需求数量
    private Integer INVENTORYQUANTITY;//库存量

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getWORKINPROGRESSCHARACTERISTICS() {
        return WORKINPROGRESSCHARACTERISTICS;
    }

    public void setWORKINPROGRESSCHARACTERISTICS(String WORKINPROGRESSCHARACTERISTICS) {
        this.WORKINPROGRESSCHARACTERISTICS = WORKINPROGRESSCHARACTERISTICS;
    }

    public Integer getDEMANDQUANTITY() {
        return DEMANDQUANTITY;
    }

    public void setDEMANDQUANTITY(Integer DEMANDQUANTITY) {
        this.DEMANDQUANTITY = DEMANDQUANTITY;
    }

    public Integer getINVENTORYQUANTITY() {
        return INVENTORYQUANTITY;
    }

    public void setINVENTORYQUANTITY(Integer INVENTORYQUANTITY) {
        this.INVENTORYQUANTITY = INVENTORYQUANTITY;
    }
}
