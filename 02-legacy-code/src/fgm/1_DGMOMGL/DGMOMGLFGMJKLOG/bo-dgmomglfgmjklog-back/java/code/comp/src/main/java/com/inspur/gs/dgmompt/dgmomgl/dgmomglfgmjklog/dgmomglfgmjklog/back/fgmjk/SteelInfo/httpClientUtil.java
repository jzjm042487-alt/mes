package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;

public class httpClientUtil {

    /**
     * 发送post请求，返回的是String类型的数据
     * @param url 第三方接口访问地址
     * @param json 请求参数
     * @return
     */
    public static String postJson(String url, String json) {
        String resultMsg = "";
        CloseableHttpClient httpClient = null;
        CloseableHttpResponse response = null;
        try {
            //创建HttpClient对象
            httpClient = HttpClients.createDefault();
            //创建请求对象
            HttpPost httpPost = new HttpPost(url);
            //配置请求格式
            StringEntity entity = new StringEntity(json ,"utf-8");
            //数据格式
            entity.setContentType("application/json; charset=UTF-8");
            httpPost.setEntity(entity);
            //发送请求
            response = httpClient.execute(httpPost);
            resultMsg= EntityUtils.toString(response.getEntity(),"utf-8");
            return resultMsg;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if(httpClient!=null){
                    httpClient.close();
                }
                if(response != null){
                    response.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
