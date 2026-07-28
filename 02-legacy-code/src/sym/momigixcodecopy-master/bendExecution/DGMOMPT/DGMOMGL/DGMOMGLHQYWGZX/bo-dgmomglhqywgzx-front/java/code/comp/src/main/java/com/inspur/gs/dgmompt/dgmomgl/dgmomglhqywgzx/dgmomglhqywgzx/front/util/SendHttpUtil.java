package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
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
//        cookies = "caf_web_session=NmI2ZjFkYzUtYzc4My00YjIyLTg4YjgtMTcxMGUxODM1ODZj";
//        url = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/generateReport";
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

    /**
     * 发送 HTTP POST 请求 带表单类型请求
     *
     * @param url     请求的 URL
     * @param data    请求体数据，可以是任何类型
     * @param cookies 请求的 Cookie（可选）
     * @param headers 请求头参数（可选）
     * @param <T>     泛型类型，表示请求体数据的类型
     * @return 响应的 JSON 字符串
     */
    public static <T> HttpResponse sendHttpPostWithForm(String url, Map<String, Object> formConditions, T data, String cookies, Map<String, String> headers) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("请求URL不能为空");
        }
        HttpRequest request = HttpRequest.post(url);
        // 设置表单参数
        if (formConditions != null) {
            request.form(formConditions);
        } else {
            throw new RuntimeException("form表单参数不能为空！");
        }
        // 设置Cookie
        if (cookies != null && !cookies.trim().isEmpty()) {
            request.header("Cookie", cookies);
        }
        // 设置自定义请求头
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    request.header(entry.getKey(), entry.getValue());
                }
            }
        }
        HttpResponse response = request.execute();
        return response;
    }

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
    public static <T> String sendHttpGet(String url, T data, String cookies, Map<String, String> headers) {
        HttpRequest request = HttpRequest.get(url)
                .header("Content-Type", "application/json");
        if (cookies != null) {
            request.header("Cookie", cookies);
        }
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
