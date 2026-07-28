package com.wechatpay;



/**
 * 常量
 */
public class WXPayConstants {

    public static final String DOMAIN_API = "https://api.mch.weixin.qq.com/v3";

    public static final String PAY_TRANSACTIONS_APP = "/pay/transactions/jsapi";


    public static final String FAIL     = "FAIL";
    public static final String SUCCESS  = "SUCCESS";
    public static final Object RESOURCE_NOT_EXISTS = "RESOURCE_NOT_EXISTS";
    public static final Object USER_ACCOUNT_ABNORMAL = "USER_ACCOUNT_ABNORMAL";
    public static final String RSA = "RSA";


    //jsapi下单
    public static final String JSAPI_TRANSACTIONS_APP = "/pay/transactions/jsapi";


    //申请退款
    public static final String REFUND_DOMESTIC_REFUNDS = "/refund/domestic/refunds";

    //jsapi微信支付回调
    public static final String WECHAT_PAY_NOTIFY_URL = "https://xxx.xxx.top/xxx/applet/api/appOrderPay/weChatPayNotify";


    //jspi微信退款回调
    public static final String WECHAT_REFUNDS_NOTIFY_URL = "https://xxx.xxx.top/xxx/applet/api/appOrderPay/weChatPayRefundsNotify";

}
