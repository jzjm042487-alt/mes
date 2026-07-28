package com.yuejun.util;

import com.alibaba.fastjson2.JSONObject;
import com.yuejun.dgwebservice.bean.DgMomFgmScadaToMom;
import okhttp3.*;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.util.Date;
import java.util.UUID;


/**
 * @author fgm
 * @create 2021-08-18 15:39
 */
public class Okhttp3 {
    //SCADA系统请求地址
//    String URL = "https://dfgl.35lz.com/controlApi/api/";

    //String URL = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.";   //测试ESB
      String URL = "http://10.81.201.80:9292/com.dec.mfg.mdc.controlApi.";  //正式ESB
    //post请求
    public DgMomFgmScadaToMom JkRequest(String requestType ,String requestJson, String controlApi,String urlName) {
        System.out.println("=========================请求参数:"+requestJson);
        DgMomFgmScadaToMom dgMomFgmScadaToMom = new DgMomFgmScadaToMom();
        dgMomFgmScadaToMom.setID(UUID.randomUUID().toString());
        dgMomFgmScadaToMom.setMOMDATASTATE(0+"");
        dgMomFgmScadaToMom.setMOMJKPARAM(requestJson);
        dgMomFgmScadaToMom.setMOMBY1(URL + controlApi);
        dgMomFgmScadaToMom.setMOMJKDIRECTION("MOM——>SCADA");
        dgMomFgmScadaToMom.setMOMJKNAME(urlName);
        dgMomFgmScadaToMom.setMOMJKSTAUE("200");
        dgMomFgmScadaToMom.setMOMBY2("请求成功");
        dgMomFgmScadaToMom.setMOMCREATEEDIT_CREATEDON(new Date());
        String returnDate = null;
        OkHttpClient client = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/json");
        try {
            RequestBody body = RequestBody.create(mediaType, requestJson);
            long times = new Date().getTime() / 1000L;
            Request request = new Request.Builder()
                    .url(URL + controlApi)
                    .method(requestType, body)
                    .addHeader("X-App-Key", "controlApi")
                    .addHeader("X-Timestamp",  times+"")
                    .addHeader("X-Access-Token", SM3Util.sm3Digest("controlApi"+"mom"+"0571c586df89b45571c2a9e" + times ))
                    .addHeader("X-Account", "mom")
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.mom")
                    .addHeader("OperationCode", "com.dec.mfg.mdc.controlApi."+controlApi)
                    .build();
            Response response = client.newCall(request).execute();
            returnDate = response.body().string() + "";
            System.out.println("=========================返回结果:"+returnDate);
            dgMomFgmScadaToMom.setMOMJKRETURN(returnDate);
            if(returnDate!=null && !returnDate.equals("") && returnDate.contains(":500,")){
                dgMomFgmScadaToMom.setMOMJKSTAUE("500");
                dgMomFgmScadaToMom.setMOMBY2("请求失败");
                dgMomFgmScadaToMom.setMOMBY3("第三方系统异常");
            }
        } catch (Exception e) {
            dgMomFgmScadaToMom.setMOMJKSTAUE("500");
            dgMomFgmScadaToMom.setMOMBY2("请求失败");
            dgMomFgmScadaToMom.setMOMBY3(e.getLocalizedMessage());
            throw new RuntimeException(e);
        }finally {
            return dgMomFgmScadaToMom;
        }
    }


//    public DgMomFgmScadaToMom esbHttpPost(String requestType ,String requestJson, String controlApi,String urlName){
//        DgMomFgmScadaToMom dgMomFgmScadaToMom = new DgMomFgmScadaToMom();
//        try {
//            HttpPost httpPost = new HttpPost("http://127.0.0.1:8886/com.test.group.usermanager.services.getuser");
//            httpPost.setHeader("ClientId", "com.yefeng.group");
//            httpPost.setHeader("OperationCode", "com.test.group.usermanager.services.getuser");
//            //param参数，可以为param="key1=value1&key2=value2"的一串字符串,或者是jsonObject
//            String param1="key1=value1&key2=value2";
//            JSONObject param2= new JSONObject();
//            param2.put("key1", "value1");
//            param2.put("key2t"," value2");
//            StringEntity stringEntity = new StringEntity(param1,"UTF-8");
//            StringEntity stringEntity2 = new StringEntity(param2.toString(),"UTF-8");
//            stringEntity.setContentType("application/x-www-form-urlencoded");
//            httpPost.setEntity(stringEntity);
//
//            HttpClient client = new DefaultHttpClient();
//            HttpResponse httpResponse = client.execute(httpPost);
//            String result = EntityUtils.toString(httpResponse.getEntity(), HTTP.UTF_8);
//            System.out.println("返回报文===:"+result);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return dgMomFgmScadaToMom;
//    }








//    public static String GetToken(){
//        //URL
//
//        String url = "https://api.yonyouup.com/system/token";
//        //调用方
//
//        String from_account = "m16621068404";
//        //调用方app_key
//
//        String app_key = "opada816777ba179cca";
//        //调用方app_secret
//
//        String app_secret = "2194ddee2b684fc2a7de28c5f3401ea6";
//        url = url+"?from_account="+from_account+"&app_key="+app_key+"&app_secret="+app_secret;
//        String token = Okhttp3.GetToken(url);
//        return token;
//    }


//    public static String GetToken(String url){
//        String token = "";
//        String returndate = "";
//        try {
//            OkHttpClient client = new OkHttpClient();
//            MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
//            Request request = new Request.Builder()
//                    .url(url)
//                    .method("GET", null)
//                    .addHeader("Content-Type", "application/x-www-form-urlencoded")
//                    .build();
//            Response response = client.newCall(request).execute();
//            returndate = response.body().string()+"";
//            Map map1 = (Map) JSON.parse(returndate);
//            if(map1.get("errcode").toString().equals("0")) {
//                returndate = map1.get("token").toString();
//                Map map2 = (Map)JSON.parse(returndate);
//                returndate = map2.get("id").toString();
//                System.out.println("获取token成功!");
//                System.out.println("Token:" + returndate);
//                token = returndate;
//            } else {
//                System.out.println("获取token失败!");
//            }
//            return token;
//        } catch (IOException e) {
//            e.printStackTrace();
//            return token;
//        }
//
//    }


//    public static String GetTradeid(String url){
//        String tradeid = "";
//        String returndate = "";
//        try {
//            OkHttpClient client = new OkHttpClient();
//            MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
//            Request request = new Request.Builder()
//                    .url(url)
//                    .method("GET", null)
//                    .addHeader("Content-Type", "application/x-www-form-urlencoded")
//                    .build();
//            Response response = client.newCall(request).execute();
//            returndate = response.body().string()+"";
//            Map map1 = (Map) JSON.parse(returndate);
//            if(map1.get("errcode").toString().equals("0")) {
//                returndate = map1.get("trade").toString();
//                Map map2 = (Map)JSON.parse(returndate);
//                returndate = map2.get("id").toString();
//                System.out.println("获取Tradeid成功!");
//                System.out.println("Tradeid:" + returndate);
//                tradeid = returndate;
//            } else {
//                System.out.println("获取token失败!");
//            }
//            return tradeid;
//        } catch (IOException e) {
//            e.printStackTrace();
//            return tradeid;
//        }
//
//    }


//    public static String GetTradeidByTOken(String token){
//        //URL
//
//        String url = "https://api.yonyouup.com/system/tradeid";
//        //调用方
//
//        String from_account = "m16621068404";
//        //调用方app_key
//
//        String app_key = "opada816777ba179cca";
//        url = url+"?from_account="+from_account+"&app_key="+app_key+"&token="+token;
//        String tradeid = Okhttp3.GetTradeid(url);
//        if(tradeid!=null && !tradeid.equals("")){
//            System.out.println(tradeid);
//        }else {
//            System.out.println("获取tradeid失败！");
//        }
//        return tradeid;
//    }


//    public static String PostPurchaseinAdd(String url,String param){
//        String id = "";
//        String returndate = "";
//        try {
//            OkHttpClient client = new OkHttpClient();
//            MediaType mediaType = MediaType.parse("application/json");
//            RequestBody body = RequestBody.create(mediaType, param);
//            Request request = new Request.Builder()
//                    .url(url)
//                    .method("POST", body)
//                    .addHeader("Content-Type", "application/json")
//                    .build();
//            Response response = client.newCall(request).execute();
//            returndate = response.body().string()+"";
//            Map map1 = (Map) JSON.parse(returndate);
//            if(map1.containsKey("url")) {
//                returndate = map1.get("url").toString();
//                System.out.println("url:" + returndate);
//                //根据url,再次请求
//
//                Thread.sleep(3000);
//                id = executeUrl(returndate);
//            } else {
//                System.out.println("获取url失败!");
//            }
//            return id;
//        } catch (IOException | InterruptedException e) {
//            e.printStackTrace();
//            return id;
//        }
//
//    }


//    public static String  executeUrl(String url){
//        String id = "";
//        String returndate = "";
//        try {
//            OkHttpClient client = new OkHttpClient();
//            Request request = new Request.Builder()
//                    .url(url)
//                    .method("GET", null)
//                    .build();
//            Response response = client.newCall(request).execute();
//            returndate = response.body().string()+"";
//            Map map1 = (Map) JSON.parse(returndate);
//            if(StringUtil.isNotEmpty(map1.get("errcode"))&&map1.get("errcode").toString().equals("0")) {
//                returndate = map1.get("id").toString();
//                System.out.println("获取id成功!");
//                System.out.println("id:" + returndate);
//                id = returndate;
//            } else {
//                if(StringUtil.isNotEmpty(map1.get("ping_after"))&&map1.get("ping_after").toString().equals("3")) {
//                    id = executeUrl(url);
//                }else{
//                    System.out.println("获取id失败!");
//                }
//
//            }
//            return id;
//        } catch (IOException e) {
//            e.printStackTrace();
//            return id;
//        }
//
//    }


//    public String JkRequest102(String requestType ,String requestJson) {
//        System.out.println("=========================请求参数:"+requestJson);
//        String returnDate = null;
//        OkHttpClient client = new OkHttpClient().newBuilder().build();
//        MediaType mediaType = MediaType.parse("application/json");
//        try {
//            RequestBody body = RequestBody.create(mediaType, requestJson);
//            long times = new Date().getTime() / 1000L;
//            Request request = new Request.Builder()
//                    .url(URL)
//                    .method(requestType, body)
//                    .addHeader("Content-Type", "application/json")
//                    .addHeader("ClientId", "com.dec.mfg.mom")
//                    .addHeader("OperationCode", "")
//                    .build();
//            Response response = client.newCall(request).execute();
//            returnDate = response.body().string() + "";
//            System.out.println("=========================返回结果:"+returnDate);
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//        return returnDate;
//    }






}
