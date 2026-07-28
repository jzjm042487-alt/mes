package com.yuejun.util;

import com.yuejun.dgwebservice.bean.*;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


public class RequestDY {

    public static void main(String[] args) {
        //请求参数
        String Xmlparam = "<SPRJNO>1153021111</SPRJNO>A<IOPTYPE></IOPTYPE><S_BILLNO></S_BILLNO>";
        //流水号，业务系统根据位数组合19位生成不重复流水号，如下所示为2018年8月9日8点00分10秒钟第00001个请求；
        String SerialNO = "2022081715001000000001";
        //请求服务号，ESB管理员提供，不同的服务号，表示访问不同的接口
        String ServiceID = "15001000000005";
        //请求时间，获取系统时间，如下格式2018年8月9日10点33分
        String ServiceTime = "2020028171529001";
        //请求方系统号,调用方系统号，该号由ESB管理员提供,09002表示请求方系统号为QIS
        String SourceSysID = "15006";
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
                "          <Request>" +
                //Xmlparam+
                "           </Request>" +
                "        </Data>" +
                "     </Service>" +
                "    </arg0>" +
                " </impl:esbServiceOperation>" +
                "</soapenv:Body>" +
                "</soapenv:Envelope>";
        HttpClient httpClient = HttpClients.createDefault();
        //url为ESB的访问地址
        String url = "http://172.21.21.21:7080/esbStandard";
        HttpPost httppost = new HttpPost(url);
        HttpEntity he = new StringEntity(requestbody, "UTF-8");
        httppost.setHeader("Content-Type", "text/xml;charset=UTF-8");
        httppost.setEntity(he);
        try {
            HttpResponse response = httpClient.execute(httppost);
            String responseStr = "";
            responseStr = EntityUtils.toString(response.getEntity());
            System.out.println("==================================" + responseStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * 根据工号，获取订单信息；
     *
     * @throws DocumentException
     */
    @Test
    public void Test() {

        List<OrderInfo> orderInfoList = new ArrayList<>();
        try {
            String strxml = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:esb=\"http://www.china-soa.com/esb\"><soapenv:Body><esb:esbServiceResponse><return><Service><Route><SerialNO>2022081715001000000001</SerialNO><ServiceID>15001000000005</ServiceID><ServiceTime>2020028171529001</ServiceTime><SourceSysID>15006</SourceSysID><ServiceResponse><Status>COMPLETE</Status><Code></Code><Desc></Desc></ServiceResponse></Route><Data><Control/><Request/><Response><SRETURN>OK</SRETURN><SAUFNR p_type=\"G\" loop_num=\"1\"><AUFNR>119080.1411</AUFNR><PROJN>00760694</PROJN><MATNR>42.41S1411MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"2\"><AUFNR>119080.1412</AUFNR><PROJN>00760695</PROJN><MATNR>42.41S1412MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"3\"><AUFNR>119080.1413</AUFNR><PROJN>00760696</PROJN><MATNR>42.41S1413MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"4\"><AUFNR>119080.2141</AUFNR><PROJN>00760719</PROJN><MATNR>42.41S2141MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"5\"><AUFNR>119080.2142</AUFNR><PROJN>00760720</PROJN><MATNR>42.41S2142MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"6\"><AUFNR>119080.2143</AUFNR><PROJN>00760721</PROJN><MATNR>42.41S2143MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"7\"><AUFNR>119080.2144</AUFNR><PROJN>00760718</PROJN><MATNR>42.41S2144MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"8\"><AUFNR>119080.2145</AUFNR><PROJN>00760722</PROJN><MATNR>42.41S2145MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"9\"><AUFNR>119080.2146</AUFNR><PROJN>00760723</PROJN><MATNR>42.41S2146MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"10\"><AUFNR>119080.2412</AUFNR><PROJN>00760736</PROJN><MATNR>42.41S2412MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"11\"><AUFNR>119080.9811</AUFNR><PROJN>00760975</PROJN><MATNR>42.41S9811MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"12\"><AUFNR>119080.92</AUFNR><PROJN>00760968</PROJN><MATNR>42.41S92MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"13\"><AUFNR>119080.07</AUFNR><PROJN>00760672</PROJN><MATNR>42.41S07MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"14\"><AUFNR>119080.08</AUFNR><PROJN>00760673</PROJN><MATNR>42.41S08MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"15\"><AUFNR>119080.1111</AUFNR><PROJN>00760677</PROJN><MATNR>42.41S1111MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"16\"><AUFNR>119080.1112</AUFNR><PROJN>00760678</PROJN><MATNR>42.41S1112MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"17\"><AUFNR>119080.1113</AUFNR><PROJN>00760679</PROJN><MATNR>42.41S1113MX</MATNR></SAUFNR><SAUFNR p_type=\"G\" loop_num=\"18\"><AUFNR>119080.1114</AUFNR><PROJN>00760680</PROJN><MATNR>42.41S1114MX</MATNR></SAUFNR></Response></Data></Service></return></esb:esbServiceResponse></soapenv:Body></soapenv:Envelope>";
            Document document = DocumentHelper.parseText(strxml);
            //获取文档根节点
            Element root = document.getRootElement();
            //输出根标签的名字//System.out.println(root.getName());
            Element contactElem = root.element("Body").element("esbServiceResponse").element("return").element("Service");
            Element contactElem1 = contactElem.element("Route").element("ServiceResponse");
            String status = contactElem1.element("Status").getText();
            if (status.equals("COMPLETE")) {
                //请求成功;
                Element contactElem2 = contactElem.element("Data").element("Response");
                String sreturn = contactElem2.element("SRETURN").getText();
                if (sreturn != null && !sreturn.equals("") && sreturn.equals("OK")) {
                    //获取真正的业务数据;
                    List<Element> contactList = contactElem.element("Data").element("Response").elements("SAUFNR");
                    if (contactList != null && contactList.size() > 0) {
                        for (Element element : contactList) {
                            OrderInfo orderInfo = new OrderInfo();
                            orderInfo.setAUFNR(element.element("AUFNR").getText());
                            orderInfo.setPROJN(element.element("PROJN").getText());
                            orderInfo.setMATNR(element.element("MATNR").getText());
                            orderInfoList.add(orderInfo);
                        }
                    }
                } else {
                    System.out.println("接口返回数据异常!");
                }
            } else {
                System.out.println("接口服务请求失败!");
            }
            if (orderInfoList.size() > 0) {
                orderInfoList.forEach(str -> System.out.println(str));
            }
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据订单号,获取材料信息及库存信息；
     *
     * @throws DocumentException
     */
    @Test
    public void Test1() {
        List<MaterialInfo> materialInfoList = new ArrayList<>();
        List<MaterialInventory> materialInventoryList = new ArrayList<>();
        try {
            String strxml = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:esb=\"http://www.china-soa.com/esb\"><soapenv:Body><esb:esbServiceResponse><return><Service><Route><SerialNO>2022081715001000000001</SerialNO><ServiceID>15001000000003</ServiceID><SourceSysID>15006</SourceSysID><ServiceTime>2020028171529001</ServiceTime><ServiceResponse><Status>COMPLETE</Status><Code></Code><Desc></Desc></ServiceResponse></Route><Data><Response><SRETURN>OK</SRETURN><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.321.114.00721</MATNR><MAKTX>圆钢\\20\\φ20</MAKTX><BDMNG>376.000</BDMNG><ENMNG>376.000</ENMNG><ERFME>KG</ERFME><POTX1>359.67</POTX1><SORTF>15</SORTF><ARBPL>K0111</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.321.114.00760</MATNR><MAKTX>圆钢\\20\\φ40</MAKTX><BDMNG>47.700</BDMNG><ENMNG>47.700</ENMNG><ERFME>KG</ERFME><POTX1>7.02</POTX1><SORTF>4.</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.201.168.00045</MATNR><MAKTX>钢管\\15CrMoG\\φ38.1×7</MAKTX><BDMNG>53073.000</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1>52266.64</POTX1><SORTF>98</SORTF><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.201.168.00045</MATNR><MAKTX>钢管\\15CrMoG\\φ38.1×7</MAKTX><BDMNG>635.000</BDMNG><ENMNG>290.000</ENMNG><ERFME>KG</ERFME><POTX1>623</POTX1><SORTF>11</SORTF><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.169.00018</MATNR><MAKTX>钢板\\15CrMoR\\δ12</MAKTX><BDMNG>33.900</BDMNG><ENMNG>34.000</ENMNG><ERFME>KG</ERFME><POTX1>29.04</POTX1><SORTF>0.</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.169.00025</MATNR><MAKTX>钢板\\15CrMoR\\δ20</MAKTX><BDMNG>18.800</BDMNG><ENMNG>19.000</ENMNG><ERFME>KG</ERFME><POTX1>16.16</POTX1><SORTF>0.</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.169.00012</MATNR><MAKTX>钢板\\15CrMoR\\δ6</MAKTX><BDMNG>311.000</BDMNG><ENMNG>311.000</ENMNG><ERFME>KG</ERFME><POTX1>357.28</POTX1><SORTF>6.</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.169.00017</MATNR><MAKTX>钢板\\15CrMoR\\δ10</MAKTX><BDMNG>1486.000</BDMNG><ENMNG>1486.000</ENMNG><ERFME>KG</ERFME><POTX1>1128.25</POTX1><SORTF>18</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.659.00025</MATNR><MAKTX>钢板\\Q245R\\δ20</MAKTX><BDMNG>272.000</BDMNG><ENMNG>272.000</ENMNG><ERFME>KG</ERFME><POTX1>185.22</POTX1><SORTF>1.</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.659.00012</MATNR><MAKTX>钢板\\Q245R\\δ6</MAKTX><BDMNG>531.000</BDMNG><ENMNG>531.000</ENMNG><ERFME>KG</ERFME><POTX1>481.56</POTX1><SORTF>11</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.101.659.00015</MATNR><MAKTX>钢板\\Q245R\\δ8</MAKTX><BDMNG>61.800</BDMNG><ENMNG>62.000</ENMNG><ERFME>KG</ERFME><POTX1>76.48</POTX1><SORTF>0.</SORTF><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>21.660.162.00009</MATNR><MAKTX>油漆\\C06-1</MAKTX><BDMNG>520.000</BDMNG><ENMNG>56.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>21.660.162.00009</MATNR><MAKTX>油漆\\C06-1</MAKTX><BDMNG>5.000</BDMNG><ENMNG>5.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>21.660.162.00009</MATNR><MAKTX>油漆\\C06-1</MAKTX><BDMNG>1.570</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>106</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>21.003.999.00112</MATNR><MAKTX>海绵球\\N/A\\40×40×40</MAKTX><BDMNG>200.000</BDMNG><ENMNG>200.000</ENMNG><ERFME>EA</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>32.999.999.00036</MATNR><MAKTX>碳酸环己胺\\N/A</MAKTX><BDMNG>0.225</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>21.002.999.00005</MATNR><MAKTX>工业酒精\\N/A</MAKTX><BDMNG>0.900</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.322.165.01700</MATNR><MAKTX>扁钢\\15CrMo\\6×12.4;盘卷</MAKTX><BDMNG>1019.100</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1>1096.7</POTX1><SORTF>外购</SORTF><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.322.165.01895</MATNR><MAKTX>扁钢\\15CrMo\\6×21.1</MAKTX><BDMNG>308.100</BDMNG><ENMNG>310.000</ENMNG><ERFME>KG</ERFME><POTX1>324.8</POTX1><SORTF>外购</SORTF><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.322.165.01135</MATNR><MAKTX>扁钢\\15CrMo\\6×9.5</MAKTX><BDMNG>3173.800</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1>3438.8</POTX1><SORTF>外购</SORTF><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.401.706.00002</MATNR><MAKTX>焊丝\\YGT1CM\\φ2.4</MAKTX><BDMNG>4.800</BDMNG><ENMNG>4.800</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.401.706.00001</MATNR><MAKTX>焊丝\\YGT1CM\\φ1.0</MAKTX><BDMNG>13.300</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.402.953.00001</MATNR><MAKTX>焊条\\R307R\\φ3.2</MAKTX><BDMNG>86.900</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.401.702.00001</MATNR><MAKTX>焊丝\\ER55-B2\\φ1.2</MAKTX><BDMNG>1050.000</BDMNG><ENMNG>0.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.410.702.00001</MATNR><MAKTX>大盘焊丝\\ER55-B2\\φ1.2</MAKTX><BDMNG>3150.000</BDMNG><ENMNG>3150.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SAUFNRLIST><AUFNR>119081.1121</AUFNR><BAUGR>42.41S1121MX</BAUGR><MATNR>10.401.213.00100</MATNR><MAKTX>焊丝\\ER50-6\\φ1.2</MAKTX><BDMNG>50.000</BDMNG><ENMNG>50.000</ENMNG><ERFME>KG</ERFME><POTX1/><SORTF/><ARBPL>103</ARBPL></SAUFNRLIST><SINITSTOCK><MANDT/><FITEMNO>10.101.659.00015</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>47797.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\Q245R\\δ8</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.659.00015</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>60990.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\Q245R\\δ8</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.321.114.00760</FITEMNO><FSTOCKNO>1307</FSTOCKNO><FQTY>116.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>圆钢\\20\\φ40</FITEMDESC><LGOBE>德阳圆钢库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.321.114.00760</FITEMNO><FSTOCKNO>1031</FSTOCKNO><FQTY>6964.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>圆钢\\20\\φ40</FITEMDESC><LGOBE>自贡圆钢库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.322.165.01700</FITEMNO><FSTOCKNO>1308</FSTOCKNO><FQTY>135719.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>扁钢\\15CrMo\\6×12.4;盘卷</FITEMDESC><LGOBE>德阳型钢库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>32.999.999.00036</FITEMNO><FSTOCKNO>1103</FSTOCKNO><FQTY>450.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>碳酸环己胺\\N/A</FITEMDESC><LGOBE>自贡化工库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>32.999.999.00036</FITEMNO><FSTOCKNO>1322</FSTOCKNO><FQTY>125.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>碳酸环己胺\\N/A</FITEMDESC><LGOBE>德阳化工库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>21.660.162.00009</FITEMNO><FSTOCKNO>1103</FSTOCKNO><FQTY>451.200</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>油漆\\C06-1</FITEMDESC><LGOBE>自贡化工库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.706.00001</FITEMNO><FSTOCKNO>1323</FSTOCKNO><FQTY>540.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\YGT1CM\\φ1.0</FITEMDESC><LGOBE>德阳焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.706.00001</FITEMNO><FSTOCKNO>1104</FSTOCKNO><FQTY>40.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\YGT1CM\\φ1.0</FITEMDESC><LGOBE>自贡焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.402.953.00001</FITEMNO><FSTOCKNO>1104</FSTOCKNO><FQTY>2900.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊条\\R307R\\φ3.2</FITEMDESC><LGOBE>自贡焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.402.953.00001</FITEMNO><FSTOCKNO>1323</FSTOCKNO><FQTY>3976.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊条\\R307R\\φ3.2</FITEMDESC><LGOBE>德阳焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.702.00001</FITEMNO><FSTOCKNO>1104</FSTOCKNO><FQTY>9203.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\ER55-B2\\φ1.2</FITEMDESC><LGOBE>自贡焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.702.00001</FITEMNO><FSTOCKNO>1323</FSTOCKNO><FQTY>8640.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\ER55-B2\\φ1.2</FITEMDESC><LGOBE>德阳焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.213.00100</FITEMNO><FSTOCKNO>1104</FSTOCKNO><FQTY>11340.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\ER50-6\\φ1.2</FITEMDESC><LGOBE>自贡焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.213.00100</FITEMNO><FSTOCKNO>1323</FSTOCKNO><FQTY>6580.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\ER50-6\\φ1.2</FITEMDESC><LGOBE>德阳焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>21.660.162.00009</FITEMNO><FSTOCKNO>1103</FSTOCKNO><FQTY>451.200</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>油漆\\C06-1</FITEMDESC><LGOBE>自贡化工库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>21.660.162.00009</FITEMNO><FSTOCKNO>1103</FSTOCKNO><FQTY>451.200</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>油漆\\C06-1</FITEMDESC><LGOBE>自贡化工库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.706.00002</FITEMNO><FSTOCKNO>1104</FSTOCKNO><FQTY>95.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\YGT1CM\\φ2.4</FITEMDESC><LGOBE>自贡焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.401.706.00002</FITEMNO><FSTOCKNO>1323</FSTOCKNO><FQTY>397.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>焊丝\\YGT1CM\\φ2.4</FITEMDESC><LGOBE>德阳焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.410.702.00001</FITEMNO><FSTOCKNO>1323</FSTOCKNO><FQTY>34000.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>大盘焊丝\\ER55-B2\\φ1.2</FITEMDESC><LGOBE>德阳焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.410.702.00001</FITEMNO><FSTOCKNO>1104</FSTOCKNO><FQTY>1750.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>大盘焊丝\\ER55-B2\\φ1.2</FITEMDESC><LGOBE>自贡焊材库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>21.003.999.00112</FITEMNO><FSTOCKNO>1103</FSTOCKNO><FQTY>3750.000</FQTY><FUNITNAME>EA</FUNITNAME><FITEMDESC>海绵球\\N/A\\40×40×40</FITEMDESC><LGOBE>自贡化工库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00012</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>64107.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ6</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00012</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>55703.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ6</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00017</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>87762.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ10</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00017</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>21523.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ10</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.659.00025</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>63451.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\Q245R\\δ20</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.659.00025</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>43034.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\Q245R\\δ20</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00018</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>35320.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ12</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00018</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>2445.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ12</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00025</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>51383.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ20</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00025</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>55395.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ20</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.169.00025</FITEMNO><FSTOCKNO>1468</FSTOCKNO><FQTY>970.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\15CrMoR\\δ20</FITEMDESC><LGOBE>成都福源兴茂库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.659.00012</FITEMNO><FSTOCKNO>1305</FSTOCKNO><FQTY>76384.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\Q245R\\δ6</FITEMDESC><LGOBE>德阳钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.101.659.00012</FITEMNO><FSTOCKNO>1011</FSTOCKNO><FQTY>21018.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢板\\Q245R\\δ6</FITEMDESC><LGOBE>自贡钢板1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.321.114.00721</FITEMNO><FSTOCKNO>1031</FSTOCKNO><FQTY>1400.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>圆钢\\20\\φ20</FITEMDESC><LGOBE>自贡圆钢库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.321.114.00721</FITEMNO><FSTOCKNO>1307</FSTOCKNO><FQTY>3.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>圆钢\\20\\φ20</FITEMDESC><LGOBE>德阳圆钢库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1415</FSTOCKNO><FQTY>1665.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>张家港华东锅炉库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1001</FSTOCKNO><FQTY>34132.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>自贡小管1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1303</FSTOCKNO><FQTY>861238.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>德阳小管1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1470</FSTOCKNO><FQTY>234.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>安徽祥安热能设备有限公司</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1404</FSTOCKNO><FQTY>2228.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>丹阳江苏绿叶库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1453</FSTOCKNO><FQTY>122.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>张家港华益特种库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1439</FSTOCKNO><FQTY>4820.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>无锡东马锅炉库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1475</FSTOCKNO><FQTY>1610.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>江苏申港锅炉有限公司(库)</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1415</FSTOCKNO><FQTY>1665.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>张家港华东锅炉库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1001</FSTOCKNO><FQTY>34132.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>自贡小管1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1303</FSTOCKNO><FQTY>861238.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>德阳小管1库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1470</FSTOCKNO><FQTY>234.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>安徽祥安热能设备有限公司</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1404</FSTOCKNO><FQTY>2228.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>丹阳江苏绿叶库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1453</FSTOCKNO><FQTY>122.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>张家港华益特种库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1439</FSTOCKNO><FQTY>4820.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>无锡东马锅炉库</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.201.168.00045</FITEMNO><FSTOCKNO>1475</FSTOCKNO><FQTY>1610.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>钢管\\15CrMoG\\φ38.1×7</FITEMDESC><LGOBE>江苏申港锅炉有限公司(库)</LGOBE></SINITSTOCK><SINITSTOCK><MANDT/><FITEMNO>10.322.165.01135</FITEMNO><FSTOCKNO>1308</FSTOCKNO><FQTY>55.000</FQTY><FUNITNAME>KG</FUNITNAME><FITEMDESC>扁钢\\15CrMo\\6×9.5</FITEMDESC><LGOBE>德阳型钢库</LGOBE></SINITSTOCK></Response></Data></Service></return></esb:esbServiceResponse></soapenv:Body></soapenv:Envelope>";
            Document document = DocumentHelper.parseText(strxml);
            //获取文档根节点
            Element root = document.getRootElement();
            //输出根标签的名字//System.out.println(root.getName());
            Element contactElem = root.element("Body").element("esbServiceResponse").element("return").element("Service");
            Element contactElem1 = contactElem.element("Route").element("ServiceResponse");
            String status = contactElem1.element("Status").getText();
            if (status.equals("COMPLETE")) {
                //请求成功;
                Element contactElem2 = contactElem.element("Data").element("Response");
                String sreturn = contactElem2.element("SRETURN").getText();
                if (sreturn != null && !sreturn.equals("") && sreturn.equals("OK")) {
                    //获取真正的业务数据;
                    List<Element> contactList = contactElem.element("Data").element("Response").elements("SAUFNRLIST");
                    if (contactList != null && contactList.size() > 0) {
                        for (Element element : contactList) {
                            //封装物料信息
                            MaterialInfo materialInfo = new MaterialInfo();
                            materialInfo.setARBPL(element.element("ARBPL").getText());
                            materialInfo.setAUFNR(element.element("AUFNR").getText());
                            materialInfo.setBAUGR(element.element("BAUGR").getText());
                            materialInfo.setBDMNG(element.element("BDMNG").getText());
                            materialInfo.setENMNG(element.element("ENMNG").getText());
                            materialInfo.setERFME(element.element("ERFME").getText());
                            materialInfo.setMAKTX(element.element("MAKTX").getText());
                            materialInfo.setMATNR(element.element("MATNR").getText());
                            materialInfo.setPOTX1(element.element("POTX1").getText());
                            materialInfo.setSORTF(element.element("SORTF").getText());
                            materialInfoList.add(materialInfo);
                        }
                    }
                    List<Element> contactList1 = contactElem.element("Data").element("Response").elements("SINITSTOCK");
                    if (contactList1 != null && contactList1.size() > 0) {
                        for (Element element : contactList1) {
                            //封装物料库存信息
                            MaterialInventory materialInventory = new MaterialInventory();
                            materialInventory.setFITEMDESC(element.element("FITEMDESC").getText());
                            materialInventory.setFITEMNO(element.element("FITEMNO").getText());
                            materialInventory.setFQTY(element.element("FQTY").getText());
                            materialInventory.setFSTOCKNO(element.element("FSTOCKNO").getText());
                            materialInventory.setFUNITNAME(element.element("FUNITNAME").getText());
                            materialInventory.setLGOBE(element.element("LGOBE").getText());
                            materialInventory.setMANDT(element.element("MANDT").getText());
                            materialInventoryList.add(materialInventory);
                        }
                    }
                } else {
                    System.out.println("接口返回数据异常!");
                }
            } else {
                System.out.println("接口服务请求失败!");
            }
            if (materialInfoList.size() > 0) {
                materialInfoList.forEach(str -> System.out.println(str));
            }
            if (materialInventoryList.size() > 0) {
                materialInventoryList.forEach(str -> System.out.println(str));
            }
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     *
     * 获取部件资料齐套情况；
     * @throws DocumentException
     *
     */
    @Test
    public void Test2(){
        //请求参数
        String Xmlparam = "{\"in0\":\"99J02\"}";
        //流水号，业务系统根据位数组合19位生成不重复流水号，如下所示为2018年8月9日8点00分10秒钟第00001个请求；
        String SerialNO = "2022081715001000000001";
        //请求服务号，ESB管理员提供，不同的服务号，表示访问不同的接口
        String ServiceID = "15002000000016";
        //请求时间，获取系统时间，如下格式2018年8月9日10点33分
        String ServiceTime = "2020028171529001";
        //请求方系统号,调用方系统号，该号由ESB管理员提供,09002表示请求方系统号为QIS
        String SourceSysID = "15006";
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
                "          <Request>" + Xmlparam +
                "           </Request>" +
                "        </Data>" +
                "     </Service>" +
                "    </arg0>" +
                " </impl:esbServiceOperation>" +
                "</soapenv:Body>" +
                "</soapenv:Envelope>";
        HttpClient httpClient = HttpClients.createDefault();
        System.out.println("请求requestbody:=============="+requestbody);
        //url为ESB的访问地址
        String url = "http://172.21.21.21:7080/esbStandard";
        HttpPost httppost = new HttpPost(url);
        HttpEntity he = new StringEntity(requestbody, "UTF-8");
        httppost.setHeader("Content-Type", "text/xml;charset=UTF-8");
        httppost.setEntity(he);
        try {
            HttpResponse response = httpClient.execute(httppost);
            String responseStr = "";
            responseStr = EntityUtils.toString(response.getEntity());
            System.out.println("==================================" + responseStr);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    //{&quot;TYPE&quot;:&quot;S&quot;,&quot;MESSAGE&quot;:&quot;调用成功！&quot;,&quot;partdrawnum &quot;:&quot;99J02&quot;,&quot;nodname&quot;:&quot;技术准备已完成&quot;,&quot;nodecompletiontime &quot;:&quot;2022-08-16&quot;}

    @Test
    public void test0001(){
        try {

            int ceil = (int)Math.ceil(MathUtil.divide(8882, 1000));

            System.out.println(ceil);

//            String sreturn = "{\"list\":[{\"ID\":14889,\"FID\":15074,\"LB\":null,\"FQC\":\"[104A02]装配工段\",\"FJC\":\"[104A02]辅机容器车间装配工段\",\"FPYSX\":null,\"FYWQC\":null,\"FYWJC\":null,\"FBM\":\"104A02\",\"XH\":null,\"BZID\":null,\"FZR\":null},{\"ID\":14891,\"FID\":14974,\"LB\":null,\"FQC\":\"[105A02]二工段\",\"FJC\":\"[105A02]联箱车间二工段\",\"FPYSX\":null,\"FYWQC\":null,\"FYWJC\":null,\"FBM\":\"105A02\",\"XH\":null,\"BZID\":null,\"FZR\":null}]}";
//            sreturn = sreturn.replaceAll("&quot;", "\"");
//            sreturn = sreturn.replaceAll(" ","");
//            sreturn = sreturn.replaceAll("ID","id");
//            sreturn = sreturn.replaceAll("Fid","fid");
//            sreturn = sreturn.replaceAll("LB","lb");
//            sreturn = sreturn.replaceAll("FQC","fqc");
//            sreturn = sreturn.replaceAll("FJC","fjc");
//            sreturn = sreturn.replaceAll("FPYSX","fpysx");
//            sreturn = sreturn.replaceAll("FYWQC","fywqc");
//            sreturn = sreturn.replaceAll("FYWJC","fywjc");
//            sreturn = sreturn.replaceAll("FBM","fbm");
//            sreturn = sreturn.replaceAll("XH","xh");
//            sreturn = sreturn.replaceAll("BZid","bzid");
//            sreturn = sreturn.replaceAll("FZR","fzr");
//            System.out.println(sreturn);
//            MomOrganizationPlus momorganizationplus = JsonUtils.readJson2Object(sreturn, MomOrganizationPlus.class);
//            if(momorganizationplus!=null){
//                List<MomOrganization> list = momorganizationplus.getLIST();
//            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}

