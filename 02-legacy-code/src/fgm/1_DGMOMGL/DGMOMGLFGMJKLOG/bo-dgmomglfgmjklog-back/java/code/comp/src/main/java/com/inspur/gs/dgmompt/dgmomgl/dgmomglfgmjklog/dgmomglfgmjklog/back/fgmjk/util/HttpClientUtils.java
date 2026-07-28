package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;

import java.io.IOException;
import java.util.List;

public class HttpClientUtils {

    private static final String HTTP = "http";
    private static final String HTTPS = "https";
    /**
     * httpXmlClient post请求
     * @param url 地址
     * @param xml 参数
     * @return
     */
    public static String postXML(String url,String xml){
        String resultMsg = "";
        CloseableHttpClient client = null;
        CloseableHttpResponse resp = null;
        try{
            HttpPost httpPost = new HttpPost(url);
            httpPost.setHeader("Content-Type", "text/xml; charset=UTF-8");
            httpPost.setHeader("SOAPAction-Type", "http://tempuri.org/Query");
            client = HttpClients.createDefault();
            StringEntity entityParams = new StringEntity(xml,"utf-8");
            httpPost.setEntity(entityParams);
            client = HttpClients.createDefault();
            resp = client.execute(httpPost);
            resultMsg = EntityUtils.toString(resp.getEntity(),"utf-8");
            return resultMsg;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                if(client!=null){
                    client.close();
                }
                if(resp != null){
                    resp.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return resultMsg;
    }

    /**
     * getXmlInfo
     * @param value
     * @return
     */
    public static String getXmlInfo(String value) {
        StringBuilder sb = new StringBuilder();
        sb.append("<soapenv:Envelope xmlns:soapenv='http://schemas.xmlsoap.org/soap/envelope/' xmlns:tem='http://tempuri.org/'>");
        sb.append("<soapenv:Header/>");
        sb.append("<soapenv:Body>");

        sb.append("<tem:Query>");
        sb.append("<tem:value>");
        sb.append(value);
        sb.append("</tem:value>");
        sb.append("</tem:Query>");

        sb.append("</soapenv:Body>");
        sb.append("</soapenv:Envelope>");
        return sb.toString();
    }

    public static String getHttp() {
        return HTTP;
    }

    public static String getHttps() {
        return HTTPS;
    }

    public static String getTargetXmlValue(String xml, String target){
        try {

            // 开始处理
            // xml字符串转document
            Document document = DocumentHelper.parseText(xml);
            // 获取根节点
            Element root = document.getRootElement();
            // 获取当前根节点名称
//			System.out.println("根节点=" + root.getName());
            // 获取根节点下所有子节点
            List<Element> childElement = root.elements();
            List<Element> param = childElement;
            if(param == null){
                System.out.println("解析异常，异常原因：param="+param);
                return null;
            }
            // 解析信息
            String result = analysisElementAggregate(param, target);

            return result;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    /**
     * 解析element集合
     * @param param
     * @param target
     * @return
     * @author 孙奇隆
     * @time 2018年9月27日 下午12:02:15
     */
    public static String analysisElementAggregate(List<Element> param, String target){
        // 返回结果
        String result = "";
        try {
            // 验证参数
            if(param == null){
                System.out.println("解析异常，异常原因：param="+param);
                return null;
            }
            // 进行解析
            for (int i = 0; i < param.size(); i++) {
                Element e = param.get(i);
                // 首先，循环所有子节点，是否有相同的节点名称
                if(e.getName() != null && e.getName().equals(target)){
                    result = e.getTextTrim();
                    break;
                }else{
                    // 如果不相等，则判断下是不是最好一个子节点，如果是，则再获取该节点下的所有子节点循环
                    if(i == (param.size() -1)){
                        return analysisElementAggregate(e.elements(), target);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("解析element集合异常..." + e.getMessage());
        }
        return result;
    }

}
