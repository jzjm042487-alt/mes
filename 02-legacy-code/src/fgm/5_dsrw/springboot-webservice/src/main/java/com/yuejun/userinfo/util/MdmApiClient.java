package com.yuejun.userinfo.util;

import com.alibaba.fastjson2.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * MDM 接口调用客户端
 */
@Component
public class MdmApiClient {

    private static final Logger log = LoggerFactory.getLogger(MdmApiClient.class);

    private static final int CONNECT_TIMEOUT = 10000;
    private static final int READ_TIMEOUT = 30000;
    private static final int WRITE_TIMEOUT = 30000;

    /** 人员接口：不含 pageNum、pageSize 的 MDM 基础 URL，分页由 queryParams 动态拼接 */
    private static final String MDM_BASE_URL = "http://10.81.201.80:9292/com.dec.basic.mdm.api_bsc.query?sysCode=DGHT&serviceCode=MDMRYRYSEIDGHT";

    /** 组织机构接口：同上，serviceCode 为组织机构 */
    private static final String MDM_ORG_BASE_URL = "http://10.81.201.80:9292/com.dec.basic.mdm.api_bsc.query?sysCode=DGHT&serviceCode=MDMJBORGSEIDGHT";

    /**
     * 调用 MDM 接口（人员）
     *
     * @param pathParams  路径参数（key 为占位符名）
     * @param bodyParams  请求体内容，如 {"Parameters":{"CREATE_TIME":{...}}}，将原样序列化为 POST body
     * @param queryParams 查询参数，用于 URL，需包含 pageNum、pageSize（动态分页）
     * @return 响应 JSON 字符串
     */
    public String callMdmApi(Map<String, String> pathParams,
                             Map<String, Object> bodyParams,
                             Map<String, Object> queryParams) {
        try {
            return callMdmApiWithBaseUrl(MDM_BASE_URL, pathParams, bodyParams, queryParams);
        } catch (Exception e) {
            log.error("【MDM 请求】调用失败: {}", e.getMessage(), e);
            throw new RuntimeException("调用 MDM 接口失败: " + e.getMessage(), e);
        }
    }

    /**
     * 调用 MDM 组织机构接口（使用组织机构专用 baseUrl）
     */
    public String callMdmApiForOrg(Map<String, String> pathParams,
                                   Map<String, Object> bodyParams,
                                   Map<String, Object> queryParams) {
        return callMdmApiWithBaseUrl(MDM_ORG_BASE_URL, pathParams, bodyParams, queryParams);
    }

    /**
     * 指定 baseUrl 调用 MDM 接口
     */
    public String callMdmApiWithBaseUrl(String baseUrl,
                                       Map<String, String> pathParams,
                                       Map<String, Object> bodyParams,
                                       Map<String, Object> queryParams) {
        try {
            Map<String, Object> safeQuery = queryParams != null ? queryParams : new java.util.HashMap<>();
            Map<String, Object> safeBody = bodyParams != null ? bodyParams : new java.util.HashMap<>();
            String urlStr = buildUrlWithQuery(baseUrl, pathParams != null ? pathParams : new java.util.HashMap<>(), safeQuery);
            String requestBody = buildRequestBody(safeBody);
            log.info("【MDM 请求】URL 查询参数 queryParams={}", safeQuery);
            log.info("【MDM 请求】完整 URL: {}", urlStr);
            log.info("【MDM 请求】请求体 body: {}", requestBody);
            String response = doHttpPost(urlStr, requestBody);
            log.debug("【MDM 响应】长度: {} 字符", response != null ? response.length() : 0);
            return response;
        } catch (Exception e) {
            log.error("【MDM 请求】调用失败: {}", e.getMessage(), e);
            throw new RuntimeException("调用 MDM 接口失败: " + e.getMessage(), e);
        }
    }

//    private String getMdmBaseUrl() {
//        try {
//            String url = System.getProperty("mdm.api.baseUrl");
//            if (url != null && !url.isEmpty()) {
//                return url;
//            }
//        } catch (Exception ignored) {
//        }
//        return "http://localhost:8080/mdm/api";
//    }

    private boolean isPathParameter(String urlTemplate, String paramName) {
        return urlTemplate != null && urlTemplate.contains("{" + paramName + "}");
    }

    private Object getParamValue(Map<String, String> pathParams, Map<String, Object> queryParams) {
        if (pathParams != null && !pathParams.isEmpty()) {
            for (Object v : pathParams.values()) {
                if (v != null) return v;
            }
        }
        if (queryParams != null && !queryParams.isEmpty()) {
            for (Object v : queryParams.values()) {
                if (v != null) return v;
            }
        }
        return null;
    }

    /** 将 baseUrl 与 queryParams（如 pageNum、pageSize）拼成完整 URL */
    private String buildUrlWithQuery(String baseUrl, Map<String, String> pathParams, Map<String, Object> queryParams) throws java.io.UnsupportedEncodingException {
        String url = baseUrl;
        if (pathParams != null) {
            for (Map.Entry<String, String> e : pathParams.entrySet()) {
                url = url.replace("{" + e.getKey() + "}", e.getValue() != null ? e.getValue() : "");
            }
        }
        if (queryParams != null && !queryParams.isEmpty()) {
            StringBuilder sb = new StringBuilder(url);
            for (Map.Entry<String, Object> e : queryParams.entrySet()) {
                if (e.getKey() == null) continue;
                String val = e.getValue() != null ? e.getValue().toString() : "";
                sb.append(sb.indexOf("?") >= 0 ? "&" : "?").append(e.getKey()).append("=").append(java.net.URLEncoder.encode(val, StandardCharsets.UTF_8.name()));
            }
            return sb.toString();
        }
        return url;
    }

    /**
     * 将 bodyParams 序列化为请求体 JSON，如 {"Parameters":{"CREATE_TIME":{"value":[...],"type":"7"}}}
     */
    private String buildRequestBody(Map<String, Object> bodyParams) {
        JSONObject root = new JSONObject();
        for (Map.Entry<String, Object> e : bodyParams.entrySet()) {
            root.put(e.getKey(), e.getValue());
        }
        return root.toJSONString();
    }

    private JSONObject buildParameterObject(String name, Object value, Map<String, String> pathParams, Map<String, Object> queryParams) {
        JSONObject obj = new JSONObject();
        obj.put(name, value);
        return obj;
    }

    private String doHttpPost(String urlStr, String requestBody) throws Exception {
        log.debug("【MDM 请求】POST 开始, url 长度={}, body 长度={}", urlStr != null ? urlStr.length() : 0, requestBody != null ? requestBody.length() : 0);
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setConnectTimeout(CONNECT_TIMEOUT);
        conn.setReadTimeout(READ_TIMEOUT);
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        byte[] bytes = requestBody != null ? requestBody.getBytes(StandardCharsets.UTF_8) : new byte[0];
        conn.setFixedLengthStreamingMode(bytes.length);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(bytes);
        }
        int code = conn.getResponseCode();
        log.info("【MDM 响应】HTTP 状态码: {}", code);
        try (InputStream is = code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream()) {
            if (is == null) {
                log.warn("【MDM 响应】无响应体");
                return "{\"code\":500,\"message\":\"无响应体\"}";
            }
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] arr = new byte[4096];
            int n;
            while ((n = is.read(arr)) != -1) {
                buffer.write(arr, 0, n);
            }
            String response = new String(buffer.toByteArray(), StandardCharsets.UTF_8);
            if (code >= 200 && code < 300) {
                log.debug("【MDM 响应】成功，响应体长度: {} 字符", response.length());
            } else {
                log.warn("【MDM 响应】非 2xx，状态码={}, 响应体(前500字符): {}", code, response.length() > 500 ? response.substring(0, 500) + "..." : response);
            }
            return response;
        }
    }
}
