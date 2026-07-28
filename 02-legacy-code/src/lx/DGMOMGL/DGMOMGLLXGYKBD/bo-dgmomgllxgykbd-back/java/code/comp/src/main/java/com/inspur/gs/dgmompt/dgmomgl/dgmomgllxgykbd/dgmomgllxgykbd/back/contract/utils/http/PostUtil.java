package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.http;

import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Singleton;
import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.net.url.UrlBuilder;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.Method;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.config.ConfigUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.crypto.HmacSha1Util;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.log.DebugUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.BaseResp;

/**
 * @author pjw
 * @date 2023/9/13/0013
 */
public class PostUtil extends HttpRequest {

    public static String status = "status";
    public static ConfigUtil configUtil = Singleton.get(ConfigUtil.class);

    public PostUtil(UrlBuilder url) {
        super(url);
    }

    public static JSONObject toPost(String baseUrl, String url, String req) {
        PostUtil postUtil = new PostUtil(UrlBuilder.of(baseUrl + url));
        return postUtil.sendPost(req);
    }

    public JSONObject sendPost(String req) {
        ConfigUtil configUtil = Singleton.get(ConfigUtil.class);

        this.setMethod(Method.POST);
        this.header("Content-Signature", "HMAC-SHA1 " + HmacSha1Util.getSignature(req, configUtil.getServiceKye() + configUtil.getServiceCode()));
        this.header("appId", configUtil.getAppId());
        this.header("serviceCode", configUtil.getServiceCode());
        this.header("Accept", "application/json; charset=utf-8");
        this.header("companyUUID", configUtil.getCompanyUuid());
        this.contentType("application/json;charset=UTF-8");
        this.body(req);

        Console.log("sendPostUrl: {}", this.getUrl());
        Console.log("header: {}", JSONUtil.parse(this.headers));
        Console.log("request: {}", DebugUtils.reduce(JSONUtil.parseObj(req)));

        String response = this.execute().body();

        JSONObject responseJson = null;
        try {
            responseJson = JSONUtil.parseObj(response);
        } catch (Exception e) {
            Console.log("response: {}", response);
        }
        Console.log("response: {}", DebugUtils.reduce(responseJson));

        return responseJson;
    }

    public JSONObject sendPost(String req, String appId, String appSecret, String serviceCode) {
        ConfigUtil configUtil = Singleton.get(ConfigUtil.class);

        this.setMethod(Method.POST);
        this.header("Content-Signature", "HMAC-SHA1 " + HmacSha1Util.getSignature(req, appSecret + serviceCode));
        this.header("appId", appId);
        this.header("serviceCode", serviceCode);
        this.header("Accept", "application/json; charset=utf-8");
        this.header("companyUUID", configUtil.getCompanyUuid());
        this.contentType("application/json;charset=UTF-8");
        this.body(req);

        Console.log("sendPostUrl: {}", this.getUrl());
        Console.log("header: {}", JSONUtil.parse(this.headers));
        Console.log("request: {}", DebugUtils.reduce(JSONUtil.parseObj(req)));

        String response = this.execute().body();

        JSONObject responseJson = null;
        try {
            responseJson = JSONUtil.parseObj(response);
        } catch (Exception e) {
            Console.log("response: {}", response);
        }
        Console.log("response: {}", DebugUtils.reduce(responseJson));

        return responseJson;
    }

    public static <T> BaseResp<T> sendPost(String url, JSONObject requestJson, T t) {
        JSONObject responseJson = sendPost(configUtil.getBaseUrl(), url, requestJson);
        BaseResp<T> tBaseResp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<T>>() {}, false);
        Object o = JSONUtil.toBean(JSONUtil.parseObj(tBaseResp.getData()), t.getClass());
        t = (T) o;
        tBaseResp.setData(t);
        return tBaseResp;
    }

    public static JSONObject sendPost(String baseUrl, String url, JSONObject requestJson) {
        return toPost(baseUrl, url, requestJson.toString());
    }

    public static Boolean isOk(JSONObject responseJson) {
        return responseJson.getInt(status) == 1;
    }

    public static Boolean isOk(BaseResp<?> resp) {
        return resp.getCode() == 0;
    }


}
