package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;
import io.iec.edp.caf.commons.utils.CollectionUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author sym
 * @name TestS
 * @title null.java
 * @Date 2025:07:17 16:28:00
 **/
public class TestS {
    public static void main(String[] args) throws Exception {

       List<String> phones = Arrays.asList(
                "15208401086",
                "18628898316",
                "17396924350"
        );
        if (!CollectionUtils.isEmpty(phones)) {
            Map<String, Object> map = new HashMap<>();
            map.put("text", "104工具工装");
            map.put("phones", phones);
            Map<String, Object> urls = new HashMap<>();
            urls.put("详情", "");
            map.put("urls", urls);
            try {
                String body = HttpRequest
                        .post("https://moa.dongfang.com/bot/dum-e/api/v0/bot/enterprise/921184/text?api_key=057c77da-9e77-4cf3-862a-c91ff8186cac")
                        .header("Content-Type", "application/json")
                        .timeout(100000)
                        .body(JSONObject.toJSONString(map))
                        .execute()
                        .body();
                System.out.println(body);
            } catch (Exception e) {
                LogUtil.error(String.format("消息发送失败: %s", e.getMessage()));
            }
        }


       /* List<String> phones = Arrays.asList(
                "15208401086",
                "18628898316",
                "17396924350"
        );
        Map<String, Object> map = new HashMap<>();
        map.put("text", "104工具工装");
        map.put("phones", phones);
        Map<String, Object> urls = new HashMap<>();
        urls.put("详情", "");
        map.put("urls", urls);
//        Map<String, Object> headers = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json; charset=UTF-8");
        headers.put("Accept", "application/json");
        HttpClientResult httpClientResult = HttpClientUtils.post("https://moa.dongfang.com/bot/dum-e/api/v0/bot/enterprise/921184/text?api_key=057c77da-9e77-4cf3-862a-c91ff8186cac",headers, map);
        int code = httpClientResult.getCode();*/
    }
}
