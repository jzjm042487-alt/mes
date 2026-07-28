package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jodd.util.StringUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

/**
 * @author guozy
 * @title: BaseService
 * @projectName dgmom-boot
 * @Description 访问外部接口baseService
 * @date 2022年09月21日 17:07
 */
public class WsBaseService {
    private final static Log logger = LogFactory.getLog(WsBaseService.class);
    /**
     * 不要修改配置,会有多线程问题
     */
    protected static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
//    private static final String REQUEST_BODY = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:esb=\"http://www.china-soa.com/esb\"><soapenv:Header/><soapenv:Body><esb:esbService><msg><Service><Route><SourceSysID>%s</SourceSysID><ServiceID>%s</ServiceID><SerialNO>%s</SerialNO><ServiceTime>%s</ServiceTime></Route><Data><Control/><Request><arg0>%s</arg0></Request><Response/></Data></Service></msg></esb:esbService></soapenv:Body></soapenv:Envelope>";
    private static final String ESB_BASE_URL = "http://10.81.132.3:9290";
    private static final String REQUEST_BODY = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ser=\"http://service.webservice.dbcmis\"><soapenv:Header/><soapenv:Body><ser:momJszbBj><ser:in0>%s</ser:in0></ser:momJszbBj></soapenv:Body></soapenv:Envelope>";
    private static final String RESPONSE_DATA = "soap:Envelope/soap:Body/ns1:momJszbBjResponse/ns1:out";

    /**
     * 生成esb请求body
     *
     * @param data
     * @return
     */
    public static String getRequestBody(String data){
        String requestbody = String.format(REQUEST_BODY, data);
        return requestbody;
    }

    /**
     * 请求esb
     *
     * @param requestBody
     * @return
     * @throws Exception
     */
    public static String requestEsb(String requestBody,String clientId,String url,String operationCode) throws Exception {
        logger.error(requestBody.replaceAll("\\s*", ""));
        logger.error("esb:" + url);
        HttpClient httpClient = HttpClients.createDefault();
        HttpPost httppost = new HttpPost(url);
        HttpEntity he = new StringEntity(requestBody, "UTF-8");
        buildHeader(httppost,clientId,operationCode);
        httppost.setEntity(he);
        httppost.setConfig(RequestConfig.custom().setConnectionRequestTimeout(50000).setSocketTimeout(50000).setConnectTimeout(50000).build());
        HttpResponse response = httpClient.execute(httppost);
        String responseStrXml = EntityUtils.toString(response.getEntity());
        return responseStrXml;
    }


    private static void buildHeader(HttpPost httppost,String clientId,String operationCode) {
        httppost.setHeader("Content-Type", "text/xml;charset=UTF-8");
        httppost.setHeader("ClientId", clientId);
        httppost.setHeader("OperationCode", operationCode);
    }

    /**
     * 解析esb返回的xml
     *
     * @param esbResponseXml
     * @param typeReference  1、实体bean -> new TypeReference<Result<实体类名>>()
     *                       1、集合实体bean -> new TypeReference<Result<List<实体类名>>>()
     * @return
     * @throws Exception
     */
    public static Object parseEsbXml(String esbResponseXml, TypeReference typeReference) throws Exception {
        logger.error(esbResponseXml.replaceAll("\\s*", ""));
        if (StringUtil.isEmpty(esbResponseXml) || "null".equalsIgnoreCase(esbResponseXml)) {
            return null;
        }
        Object t = null;
        //解析 esb xml
        Document doc = DocumentHelper.parseText(esbResponseXml);
        String responseNode = doc.getRootElement().getStringValue();
        if (StringUtil.isNotEmpty(responseNode)) {
            responseNode = responseNode.replaceAll(" ", "");
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            OBJECT_MAPPER.setDateFormat(dateFormat);
            t = OBJECT_MAPPER.readValue(responseNode, typeReference);
        } else {
            logger.error("请求失败,接口无数据返回！");
        }
        return t;
    }
}
