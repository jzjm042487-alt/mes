package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;

import java.util.Map;

public class SendHttpUtil {

    /**
     * 发送 HTTP POST 请求
     *
     * @param url     请求的 URL
     * @param data    请求体数据，可以是任何类型
     * @param cookies 请求的 Cookie（可选）
     * @param headers 请求头参数（可选）
     * @param <T>     泛型类型，表示请求体数据的类型
     * @return 响应的 JSON 字符串
     */
    public static <T> String sendHttpPost(String url, T data, String cookies, Map<String, String> headers) {
//        cookies = "caf_web_session=NGM2NTdjNTktMTM1OC00NWE2LWE0NjEtYjhjMGI1YjI3N2Vh";
        HttpRequest request = HttpRequest.post(url)
                .header("Content-Type", "application/json")
                .header("Cookie", cookies);
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                request.header(entry.getKey(), entry.getValue());
            }
        }
        String response = request.body(JSONObject.toJSONString(data))
                .execute()
                .body();
        return response;
    }
}
