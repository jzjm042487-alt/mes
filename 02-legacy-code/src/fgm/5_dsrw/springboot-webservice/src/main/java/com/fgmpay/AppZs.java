package com.fgmpay;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ijpay.core.IJPayHttpResponse;
import com.ijpay.core.enums.RequestMethodEnum;
import com.ijpay.wxpay.WxPayApi;
import com.ijpay.wxpay.enums.WxDomainEnum;
import com.ijpay.wxpay.enums.v3.OtherApiEnum;

public class AppZs {

    public static void main(String[] args) {
       new WxPayUtils().downLoadCertificates();
//        // 获取平台证书列表
//        try {
//            IJPayHttpResponse response = WxPayApi.v3(
//                    RequestMethodEnum.GET,
//                    WxDomainEnum.CHINA.toString(),
//                    OtherApiEnum.GET_CERTIFICATES.toString(),
//                    "1707555465",
//                    "5114E35BCA8DAB89B68BFE4FAF98F29115D1C73C",
//                    null,
//                    "C:/upload/files/wx_key.pem",
//                    ""
//            );
//            String body = response.getBody();
//            int status = response.getStatus();
//            int isOk = 200;
//            if (status == isOk) {
//                JSONObject jsonObject = JSONObject.from(JSONUtil.parseObj(body));
//                JSONArray dataArray = jsonObject.getJSONArray("data");
//                // 默认认为只有一个平台证书
//                JSONObject encryptObject = dataArray.getJSONObject(0);
//                System.out.println(encryptObject);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }


    }
}
