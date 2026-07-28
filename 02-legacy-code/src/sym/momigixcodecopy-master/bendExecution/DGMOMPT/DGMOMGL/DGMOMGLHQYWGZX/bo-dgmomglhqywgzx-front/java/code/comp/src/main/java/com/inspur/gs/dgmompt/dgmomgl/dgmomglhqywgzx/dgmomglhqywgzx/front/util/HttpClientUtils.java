package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.*;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.UnsupportedEncodingException;
import java.util.*;

public class HttpClientUtils {
    private static Logger logger = LoggerFactory.getLogger(HttpClientUtils.class);

    // 编码格式。发送编码格式统一用UTF-8
    private static final String ENCODING = "UTF-8";

    // 设置连接超时时间，单位毫秒。
    private static final int CONNECT_TIMEOUT = 2000000;

    // 请求获取数据的超时时间(即响应时间)，单位毫秒。
    private static final int SOCKET_TIMEOUT = 2000000;

    /**
     * 1.1 发送get请求；不带请求头和请求参数
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult doGet(String url) throws Exception {
        return doGet(url, null, null);
    }

    /**
     * 1.2 发送get请求；带请求参数
     *
     * @param url    请求地址
     * @param params 请求参数集合
     * @return
     * @throws Exception
     */
    public static HttpClientResult doGet(String url, Map<String, String> params) throws Exception {
        return doGet(url, null, params);
    }

    /**
     * 1.3 发送get请求；带请求头和请求参数
     *
     * @param url     请求地址
     * @param headers 请求头集合
     * @param params  请求参数集合
     * @return
     * @throws Exception
     */
    public static HttpClientResult doGet(String url, Map<String, String> headers, Map<String, String> params) throws Exception {
        // 1.创建httpClient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        // 2.创建访问的地址，设置请求参数
        URIBuilder uriBuilder = new URIBuilder(url);
        if (Objects.nonNull(params)) {
            Set<Map.Entry<String, String>> entrySet = params.entrySet();
            for (Map.Entry<String, String> entry : entrySet) {
                uriBuilder.setParameter(entry.getKey(), entry.getValue());
            }
        }
        // 创建http对象
        HttpGet httpGet = new HttpGet(uriBuilder.build());
        /*
         * setConnectTimeout：设置连接超时时间，单位毫秒。
         * setConnectionRequestTimeout：设置从connect Manager(连接池)获取Connection
         * 超时时间，单位毫秒。这个属性是新加的属性，因为目前版本是可以共享连接池的。
         * setSocketTimeout：请求获取数据的超时时间(即响应时间)，单位毫秒。 如果访问一个接口，多少时间内无法返回数据，就直接放弃此次调用。
         */
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(CONNECT_TIMEOUT)
                .setSocketTimeout(SOCKET_TIMEOUT)
                .build();
        httpGet.setConfig(requestConfig);
        // 3.设置请求头
        packageHeader(headers, httpGet);
        // 创建httpResponse对象
        return getHttpClientResult(httpClient, httpGet);
    }

    /**
     * 2.1 发送post请求；不带请求头和请求参数   APS
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult post(String url, Object body) {
        HttpClientResult httpClientResult = null;
        try {
            httpClientResult = doPost(url, body);
        } catch (Exception e) {
            logger.error("接口异常:{}", e);
            throw new RuntimeException(e);
        }
        logger.error("响应结果:{}", httpClientResult);
        JSONObject parse = (JSONObject) JSON.parse(httpClientResult.getContent());
        if (httpClientResult.getCode() != 200 || !(boolean) parse.get("success")) {
            throw new RuntimeException("接口异常: " + JSON.toJSONString(parse.get("result")));
        }
        return httpClientResult;
    }

    /**
     * 2.1 发送post请求；不带请求头和请求参数  集控
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult post(String url,Map<String,String> headers, Object body) {
        HttpClientResult httpClientResult = null;
        try {
            httpClientResult = doPost(url,headers, body);
        } catch (Exception e) {
            logger.error("接口异常:{}", e);
            throw new RuntimeException(e);
        }
        logger.error("响应结果:{}", httpClientResult);
        JSONObject parse = (JSONObject) JSON.parse(httpClientResult.getContent());
        if (httpClientResult.getCode() != 200) {
            throw new RuntimeException("接口异常: " + JSON.toJSONString(parse.get("content")));
        }
        return httpClientResult;
    }

    /**
     * 2.1 发送post请求；不带请求头和请求参数
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult doPost(String url, Object body) throws Exception {
        return doPost(url, null, body);
    }

    /**
     * 2.2 发送post请求；带请求头
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult doPost(String url, Map<String, String> headers, Object body) throws Exception {
        return doPost(url, headers, null, body);
    }

    /**
     * 2.3 发送post请求；带请求头和请求参数
     *
     * @param url     请求地址
     * @param headers 请求头集合
     * @param params  请求参数集合
     * @return
     * @throws Exception
     */
    public static HttpClientResult doPost(String url, Map<String, String> headers, Map<String, String> params, Object body) throws Exception {
        // 1.创建httpClient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
//        CloseableHttpClient httpClient = SSLClient.getHttpClient(true);
        // 创建http对象
        HttpPost httpPost = new HttpPost(url);
        /*
         * setConnectTimeout：设置连接超时时间，单位毫秒。
         * setConnectionRequestTimeout：设置从connect Manager(连接池)获取Connection
         * 超时时间，单位毫秒。这个属性是新加的属性，因为目前版本是可以共享连接池的。
         * setSocketTimeout：请求获取数据的超时时间(即响应时间)，单位毫秒。 如果访问一个接口，多少时间内无法返回数据，就直接放弃此次调用。
         */
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(CONNECT_TIMEOUT)
                .setSocketTimeout(SOCKET_TIMEOUT)
                .build();
        httpPost.setConfig(requestConfig);
        // 2.设置请求头
		/*httpPost.setHeader("Cookie", "");
		httpPost.setHeader("Connection", "keep-alive");
		httpPost.setHeader("Accept", "application/json");
		httpPost.setHeader("Accept-Language", "zh-CN,zh;q=0.9");
		httpPost.setHeader("Accept-Encoding", "gzip, deflate, br");
		httpPost.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/65.0.3325.181 Safari/537.36");*/
        packageHeader(headers, httpPost);
        // 3.封装请求参数
        packageParam(params, httpPost);
        // 4.设置请求体
//        String jsonBody = JSON.toJSONString(body, SerializerFeature.WriteMapNullValue, SerializerFeature.WriteNullStringAsEmpty);
        String jsonBody = JSON.toJSONStringWithDateFormat(body, "yyyy-MM-dd HH:mm:ss",SerializerFeature.WriteDateUseDateFormat,SerializerFeature.WriteMapNullValue, SerializerFeature.WriteNullStringAsEmpty);
        logger.error("请求路径:{},请求参数：{}",url,jsonBody);
        StringEntity entity = new StringEntity(jsonBody, ContentType.APPLICATION_JSON);
        httpPost.setEntity(entity);
        // 创建httpResponse对象
//        return new HttpClientResult();
        return getHttpClientResult(httpClient, httpPost);
    }

    /**
     * 3.1 发送put请求；不带请求头和请求参数
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult doPut(String url, Object body) throws Exception {
        return doPut(url, null, body);
    }

    /**
     * 3.2 发送put请求；带请求头
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult doPut(String url, Map<String, String> headers, Object body) throws Exception {
        return doPost(url, headers, null, body);
    }

    /**
     * 3.3 发送put请求；带请求参数
     *
     * @param url    请求地址
     * @param params 参数集合
     * @return
     * @throws Exception
     */
    public static HttpClientResult doPut(String url, Map<String, String> headers, Map<String, String> params, Object body) throws Exception {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpPut httpPut = new HttpPut(url);
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(CONNECT_TIMEOUT)
                .setSocketTimeout(SOCKET_TIMEOUT)
                .build();
        httpPut.setConfig(requestConfig);
        //2.添加请求信息
        packageHeader(headers, httpPut);
        // 3.封装请求参数
        packageParam(params, httpPut);
        // 4.设置请求体
        StringEntity entity = new StringEntity(JSON.toJSONString(body), ContentType.APPLICATION_JSON);
        httpPut.setEntity(entity);
        return getHttpClientResult(httpClient, httpPut);
    }

    /**
     * 4.1 发送delete请求；不带请求参数
     *
     * @param url 请求地址
     * @return
     * @throws Exception
     */
    public static HttpClientResult doDelete(String url) throws Exception {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpDelete httpDelete = new HttpDelete(url);
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(CONNECT_TIMEOUT)
                .setSocketTimeout(SOCKET_TIMEOUT)
                .build();
        httpDelete.setConfig(requestConfig);
        return getHttpClientResult(httpClient, httpDelete);
    }

    /**
     * 4.2 发送delete请求；带请求参数
     *
     * @param url    请求地址
     * @param params 参数集合
     * @return
     * @throws Exception
     */
    public static HttpClientResult doDelete(String url, Map<String, String> params) throws Exception {
        if (Objects.isNull(params)) {
            params = new HashMap<>();
        }
        params.put("_method", "delete");
        return doPost(url, params);
    }

    //=========================私有方法=========================//

    /**
     * 1. 封装请求头
     *
     * @param headers
     * @param httpMethod
     */
    private static void packageHeader(Map<String, String> headers, HttpRequestBase httpMethod) {
        // 封装请求头
        if (Objects.nonNull(headers)) {
            Set<Map.Entry<String, String>> entrySet = headers.entrySet();
            for (Map.Entry<String, String> entry : entrySet) {
                // 设置到请求头到HttpRequestBase对象中
                httpMethod.setHeader(entry.getKey(), entry.getValue());
            }
        }
    }

    /**
     * 2. 封装请求参数
     *
     * @param params
     * @param httpMethod
     * @throws UnsupportedEncodingException
     */
    private static void packageParam(Map<String, String> params, HttpEntityEnclosingRequestBase httpMethod)
            throws UnsupportedEncodingException {
        // 封装请求参数
        if (Objects.nonNull(params)) {
            List<NameValuePair> nvps = new ArrayList<>();
            Set<Map.Entry<String, String>> entrySet = params.entrySet();
            for (Map.Entry<String, String> entry : entrySet) {
                nvps.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
            }
            // 设置到请求的http对象中
            httpMethod.setEntity(new UrlEncodedFormEntity(nvps, ENCODING));
        }
    }

    /**
     * 3. 获得响应结果
     *
     * @param httpClient
     * @param httpMethod
     * @return
     * @throws Exception
     */
    private static HttpClientResult getHttpClientResult(CloseableHttpClient httpClient,
                                                        HttpRequestBase httpMethod) throws Exception {
        CloseableHttpResponse httpResponse = null;
        try {
            // 执行请求并获得响应结果
            httpResponse = httpClient.execute(httpMethod);
            // 获取返回结果
            if (Objects.nonNull(httpResponse) && Objects.nonNull(httpResponse.getStatusLine())) {
                String content = "";
                if (Objects.nonNull(httpResponse.getEntity())) {
                    content = EntityUtils.toString(httpResponse.getEntity(), ENCODING);
                }
                return new HttpClientResult(httpResponse.getStatusLine().getStatusCode(), content);
            }
            return new HttpClientResult(HttpStatus.SC_INTERNAL_SERVER_ERROR);
        } finally {
            // 释放资源
            if (Objects.nonNull(httpResponse)) {
                httpResponse.close();
            }
            if (Objects.nonNull(httpClient)) {
                httpClient.close();
            }
        }
    }

}

