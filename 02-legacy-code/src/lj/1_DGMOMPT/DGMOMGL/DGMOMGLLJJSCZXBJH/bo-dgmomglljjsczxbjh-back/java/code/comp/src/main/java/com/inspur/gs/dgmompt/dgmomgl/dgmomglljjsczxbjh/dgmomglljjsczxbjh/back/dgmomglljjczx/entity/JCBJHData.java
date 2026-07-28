package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/12/20$
 * @see
 */
public class JCBJHData {
    private String MOMPRODUCTIONORDERID;//生产订单id
    private String MOMSPELLINGID;//拼法id
    private String MOMDISPATCHINGDETAILORDERID;//派工单明细id
    private BigDecimal MOMPLANQUANTITY;//数量
    private String MOMISFULLTURN;//是否整圈
    private BigDecimal MOMCOMPLETEQUANTITY;//完成量

    public BigDecimal getMOMCOMPLETEQUANTITY() {
        return MOMCOMPLETEQUANTITY;
    }

    public void setMOMCOMPLETEQUANTITY(BigDecimal MOMCOMPLETEQUANTITY) {
        this.MOMCOMPLETEQUANTITY = MOMCOMPLETEQUANTITY;
    }
    public String getMOMISFULLTURN() {
        return MOMISFULLTURN;
    }

    public void setMOMISFULLTURN(String MOMISFULLTURN) {
        this.MOMISFULLTURN = MOMISFULLTURN;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
    }

    public String getMOMSPELLINGID() {
        return MOMSPELLINGID;
    }

    public void setMOMSPELLINGID(String MOMSPELLINGID) {
        this.MOMSPELLINGID = MOMSPELLINGID;
    }

    public String getMOMDISPATCHINGDETAILORDERID() {
        return MOMDISPATCHINGDETAILORDERID;
    }

    public void setMOMDISPATCHINGDETAILORDERID(String MOMDISPATCHINGDETAILORDERID) {
        this.MOMDISPATCHINGDETAILORDERID = MOMDISPATCHINGDETAILORDERID;
    }

    public BigDecimal getMOMPLANQUANTITY() {
        return MOMPLANQUANTITY;
    }

    public void setMOMPLANQUANTITY(BigDecimal MOMPLANQUANTITY) {
        this.MOMPLANQUANTITY = MOMPLANQUANTITY;
    }
}
