package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name WithdrawReportWorkVo
 * @title null.java
 * @Date 2024:02:23 17:10:20
 **/
public class WithdrawReportWorkVo {

    private String MOMDISPATCHORDERDETAIL;

    private String MOMDISPATCHORDER;

    private String MOMPARTORDER;

    private String MOMCOMPONENTORDERID;

    //未开始工序数量
    private BigDecimal COUNTONE;

    //所有工序数量
    private BigDecimal COUNTTWO;

    public String getMOMDISPATCHORDERDETAIL() {
        return MOMDISPATCHORDERDETAIL;
    }

    public void setMOMDISPATCHORDERDETAIL(String MOMDISPATCHORDERDETAIL) {
        this.MOMDISPATCHORDERDETAIL = MOMDISPATCHORDERDETAIL;
    }

    public String getMOMDISPATCHORDER() {
        return MOMDISPATCHORDER;
    }

    public void setMOMDISPATCHORDER(String MOMDISPATCHORDER) {
        this.MOMDISPATCHORDER = MOMDISPATCHORDER;
    }

    public String getMOMPARTORDER() {
        return MOMPARTORDER;
    }

    public void setMOMPARTORDER(String MOMPARTORDER) {
        this.MOMPARTORDER = MOMPARTORDER;
    }

    public String getMOMCOMPONENTORDERID() {
        return MOMCOMPONENTORDERID;
    }

    public void setMOMCOMPONENTORDERID(String MOMCOMPONENTORDERID) {
        this.MOMCOMPONENTORDERID = MOMCOMPONENTORDERID;
    }

    public BigDecimal getCOUNTONE() {
        return COUNTONE;
    }

    public void setCOUNTONE(BigDecimal COUNTONE) {
        this.COUNTONE = COUNTONE;
    }

    public BigDecimal getCOUNTTWO() {
        return COUNTTWO;
    }

    public void setCOUNTTWO(BigDecimal COUNTTWO) {
        this.COUNTTWO = COUNTTWO;
    }
}
