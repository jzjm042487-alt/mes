package com.wechatpay;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.wechatpay.util.WeChatPayV3Validator;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        Map<String, Object> map = new HashMap<>();
        //支付总金额
        BigDecimal totalPrice = BigDecimal.ZERO;
        totalPrice = totalPrice.add(BigDecimal.valueOf(600));
        //转换金额保留两位小数点
        Integer money = new BigDecimal(String.valueOf(totalPrice)).movePointRight(2).intValue();
        try {
            //验证证书
            CloseableHttpClient httpClient = WXPaySignatureCertificateUtil.checkSign();
            //app下单
            HttpPost httpPost = new HttpPost(WXPayConstants.DOMAIN_API + WXPayConstants.PAY_TRANSACTIONS_APP);
            httpPost.addHeader("Accept", "application/json");
            httpPost.addHeader("Content-type", "application/json; charset=utf-8");
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode rootNode = objectMapper.createObjectNode();
            rootNode.put("mchid", "1707555465")
                    .put("appid", "wx4db488eed2c88770")
                    .put("out_trade_no", "CS00001")
                    .put("description", "CS产品")
                    .put("notify_url", WXPayConstants.WECHAT_PAY_NOTIFY_URL);
            rootNode.putObject("amount")
                    .put("total", money);
            rootNode.putObject("payer")
                    .put("openid", "88888888888888888888888888888");
            objectMapper.writeValue(bos, rootNode);

            httpPost.setEntity(new StringEntity(bos.toString("UTF-8"), "UTF-8"));
            //完成签名并执行请求
            CloseableHttpResponse response = httpClient.execute(httpPost);
            //获取返回状态
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) { //处理成功
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");
                JSONObject object = JSONObject.parseObject(result);
                //获取预付单
                String prepayId = object.getString("prepay_id");
                //生成签名
                Long timestamp = System.currentTimeMillis() / 1000;
                //随机字符串
                //该方法org.apache.commons.lang3.RandomStringUtils依赖自带随机生成字符串 RandomStringUtils.randomAlphanumeric(32) 代表生成32位
                String nonceStr = "f3e9cf02f2cee581169deb3ee16b697e";
                //RandomStringUtils.randomAlphanumeric(32);
                //生成带签名支付信息
                String paySign = WXPaySignatureCertificateUtil.jsApiPaySign(String.valueOf(timestamp), nonceStr, prepayId);
                Map<String, String> param = new HashMap<>();
                param.put("package", "prepay_id=" + prepayId);
                param.put("noncestr", nonceStr);
                param.put("timestamp", String.valueOf(timestamp));
                param.put("paySign", paySign);
                param.put("signType", "RSA");
                map.put("code", 200);
                map.put("message", "下单成功");
                map.put("data", param);
            }
            System.out.println(map);
//        // 示例参数（需替换为实际回调数据）
//        String body = "{\"prepay_id\":\"wx17153148581480ed46c76cd154941c0000\"}";
//        String signature = "gdOeWp/i86GNvWRUvsD+10Rt6vCfKbF7vyw0me+9pvS/ffkOcMYcKVkpeZXoD7d7pRjuJq9jS/338p3HrwT6vFGiQ+5ldetFdNIxaHskpXQzDEOVkHE6S3uiqsxLatrjarLbzWpmt4nIx90RGg5YixUP/288FsY4bDANDKiXELuot30S3Alq5hOykNp75ztXTmTja5vDSJkJVO1irun2bxB/xivIwKqBSWVILu86Zi53ClTDrmj4xCgnJ+emL/NyAbyZYAoNlwbTxndZsmsNRDuvtLbrY7VnJjKX3Tf1Iaelsj/NILGed1nWwQowj7Yqy36rwpsuQkxeFlTweCbtRQ==";
//        String serialNo = "5114E35BCA8DAB89B68BFE4FAF98F29115D1C73C";
//        String timestamp = "1742196708";
//        String nonce = "f3e9cf02f2cee581169deb3ee16b697e";
//        boolean isValid = WeChatPayV3Validator.verify(body, signature, serialNo, timestamp, nonce);
//        System.out.println("验证结果: " + (isValid ? "成功" : "失败"));
        } catch (JsonMappingException e) {
            throw new RuntimeException(e);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (JsonGenerationException e) {
            throw new RuntimeException(e);
        } catch (ClientProtocolException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}