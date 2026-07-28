package com.yuejun.util;

import okhttp3.*;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * @author fgm
 * @create 2022-08-25 9:43
 */
public class RequestEsb {

    //String timeStr1= LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    //String timeStr2=LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));

    /**
     * ESB的基本信息
     */
//    private static String url = "http://172.21.21.21:7080/esbStandard";
      private static String url = "http://192.168.11.95:7080/esbStandard";

    public static String momRequestEsb(String Xmlparam,String ServiceID,String SourceSysID){
        //请求参数
        //流水号，业务系统根据位数组合19位生成不重复流水号，如下所示为2018年8月9日8点00分10秒钟第00001个请求；
        String SerialNO = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"))+"00";
        //请求服务号，ESB管理员提供，不同的服务号，表示访问不同的接口
        //String ServiceID = "15001000000005";
        //请求时间，获取系统时间，如下格式2018年8月9日10点33分
        String ServiceTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        //请求方系统号,调用方系统号，该号由ESB管理员提供,09002表示请求方系统号为QIS
        //String SourceSysID = "15006";
        //ESB要求的固定报文格式 ，直接引用该部分即可
        String requestbody = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:impl=\"http://impl.webservcice.eis.com/\">" +
                "<soapenv:Header/>" +
                " <soapenv:Body>" +
                "  <impl:esbServiceOperation>" +
                "  <arg0>" +
                "    <Service>" +
                "      <Route>" +
                "         <SerialNO>" + SerialNO + "</SerialNO>" +
                "         <ServiceID>" + ServiceID + "</ServiceID>" +
                "         <ServiceTime>" + ServiceTime + "</ServiceTime>" +
                "         <SourceSysID>" + SourceSysID + "</SourceSysID>" +
                "      </Route>" +
                "       <Data>" +
                "          <Control/>" +
                "          <Request>"+Xmlparam+"</Request>" +
                "        </Data>" +
                "     </Service>" +
                "    </arg0>" +
                " </impl:esbServiceOperation>" +
                "</soapenv:Body>" +
                "</soapenv:Envelope>";
        System.out.println("===============================请求体Body:"+requestbody);
        HttpClient httpClient = HttpClients.createDefault();
        //url为ESB的访问地址
        HttpPost httppost = new HttpPost(url);
        HttpEntity he = new StringEntity(requestbody, "UTF-8");
        httppost.setHeader("Content-Type", "text/xml;charset=UTF-8");
        httppost.setEntity(he);
        String responseStr = "";
        try {
            HttpResponse response = httpClient.execute(httppost);
            responseStr = EntityUtils.toString(response.getEntity());
            System.out.println("==================================" + responseStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return responseStr;
    }



    public static String momRequestNewEsb(String clientid, String operationcode, String url, String requestJson) throws IOException {
        System.out.println("=========================请求参数:"+requestJson);
        String returnDate = null;
        OkHttpClient client = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, requestJson);
        Request request = new Request.Builder()
                .url(url)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("ClientId", clientid)
                .addHeader("OperationCode", operationcode)
                .build();
        Response response = client.newCall(request).execute();
        returnDate = response.body().string() + "";
        System.out.println("=========================返回结果:"+returnDate);
        return returnDate;
    }
}

