package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils;

import okhttp3.*;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.servlet.http.Cookie;
public class OkHttpUtils {
    // 超时设置：连接超时30秒，读取超时60秒，写入超时60秒
    private static final int CONNECT_TIMEOUT = 30;
    private static final int READ_TIMEOUT = 60;
    private static final int WRITE_TIMEOUT = 60;
    
    // 创建带超时设置的OkHttpClient
    private static OkHttpClient createClient() {
        return new OkHttpClient.Builder()
                .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
                .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
                .build();
    }
    public static String caf_web_session(){
        String caf_web_session = "";
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = servletRequestAttributes.getRequest();
        javax.servlet.http.Cookie[] cookies = request.getCookies();
        if (cookies != null && cookies.length > 0) {
            for (Cookie value : cookies) {
                if ("caf_web_session".equals(value.getName())) {
                    caf_web_session = value.getValue();
                }
            }
        }
        return caf_web_session;
    }
    public static String post(String url, String param) throws IOException {
        OkHttpClient client = createClient();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, param);
        Request request = new Request.Builder()
                .url(url)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .build();
        Response response = client.newCall(request).execute();

        return response.body().string();
    }

    public static String postFormData(String url, RequestBody body) throws IOException {
        OkHttpClient client = createClient();
        MediaType mediaType = MediaType.parse("text/plain");
        Request request = new Request.Builder()
                .url(url)
                .method("POST", body)
                .build();
        Response response = client.newCall(request).execute();

        return response.body().string();
    }

    public static String postFormData2(String url, MultipartBody body) throws IOException {
        OkHttpClient client = createClient();
        MediaType mediaType = MediaType.parse("text/plain");
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();
        Response response = client.newCall(request).execute();

        return response.body().string();
    }
    public static String get(String url, String param) throws IOException {
        OkHttpClient client = createClient();
        Request request = new Request.Builder()
                .url(url)
                .method("GET", null)
                .addHeader("Cookie", "JSESSIONID=null")
                .build();
        Response response = client.newCall(request).execute();
        return response.body().string();
    }


    public  static void main(String []  args) throws IOException {
        Map<String, Object> sendMap = new HashMap<>();
//        //设置消息类型 txt文本
//        sendMap.put("msgtype", "text");
//        Map<String, String> contentMap = new HashMap<>();
//        contentMap.put("content", "test");
//        sendMap.put("text", contentMap);
//        //设置消息类型 markdown文本
//        sendMap.put("msgtype", "markdown");
//        Map<String, String> contentMap = new HashMap<>();
//        contentMap.put("content", "JCccc,您的账户余额已到账<font color=\\\"warning\\\">15000元</font>。\\\n" +
//                "         >付款方:<font color=\\\"comment\\\">111</font>");
//        sendMap.put("markdown", contentMap);
//
//        String url = "https://qyapi.weixin.qq.com/cgi-bin/webhook/send?key=25ef098d-7204-43f0-aadd-c4ca171b81fd";
//        String result = post(url,JsonUtils.map2Json(sendMap));
//        System.out.println(result);

        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("headCode","1700634245695")
                .addFormDataPart("line","c196d078-5904-4528-8bbe-63153fa1f29e")
                .build();

        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("text/plain");
        Request request = new Request.Builder()
                .url("http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/Material/queryWeldData")
                .addHeader("Authorization","Bearer 547160f6-b1c3-b2ba-c404-8cf118de5288")
                .addHeader("X-ECC-Current-Tenant","921184")
                .method("POST", body)
                .build();
        Response response = client.newCall(request).execute();
        System.out.println(response.body().string());
    }

    public static Map analysisResult(String result) {

        Map<String, Object> resultMap = new HashMap<String, Object>();

        try {

            if (result.startsWith("\"")) {

                result = result.substring(1, result.length());

            }

            if (result.endsWith("\"")) {

                result = result.substring(0, result.length() - 1);

            }
            System.out.println(result);
            String newResult = result.replaceAll("\\\\","");
            System.out.println(newResult);

//            resultMap = JsonUtils.readJson2ObjectFormat(newResult,
//                    Map.class, DateUtils.DATE_TIME_FORMAT);

        } catch (Exception e) {
            System.out.println("解析异常：" + e.getMessage());
        }

        return resultMap;
    }

    public static Map analysisWeChatResult(String result) {

        Map<String, Object> resultMap = new HashMap<String, Object>();

        try {

//            resultMap = JsonUtils.readJson2ObjectFormat(result,
//                    Map.class, DateUtils.DATE_TIME_FORMAT);

        } catch (Exception e) {
            System.out.println("解析异常：" + e.getMessage());
        }

        return resultMap;
    }
}
