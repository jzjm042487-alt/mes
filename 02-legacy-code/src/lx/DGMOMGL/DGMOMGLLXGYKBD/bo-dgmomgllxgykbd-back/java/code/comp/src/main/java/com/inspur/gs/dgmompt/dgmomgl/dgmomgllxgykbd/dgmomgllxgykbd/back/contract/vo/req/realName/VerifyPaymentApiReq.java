package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.realName;



/**
 * @author pjw
 * @date 2022/10/27/0027
 */

public class VerifyPaymentApiReq  {

    /**
     * 企业id
     */
    private String enterpriseId;

    /**
     * 银行打款金额
     */
    private String paymentAmount;

    /**
     * 业务流水号
     */
    private String orderNumber;

    private Integer authSource;

    public String getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(String enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(String paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Integer getAuthSource() {
        return authSource;
    }

    public void setAuthSource(Integer authSource) {
        this.authSource = authSource;
    }
}
