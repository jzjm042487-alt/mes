package com.yuejun.domain.service.impl;


import com.alibaba.fastjson2.JSONObject;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.service.DischargeResultService;

import com.yuejun.util.JDBCUtils;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.*;

/**
 * @author fgm
 * @create 2023-01-11 9:44
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DischargeResultServiceImpl implements DischargeResultService {


    @Override
    public void saveDischargeResult() {
        JDBCUtils jdbcutils = new JDBCUtils();
        URL url = null;
        BufferedReader in = null;
        StringBuilder result = new StringBuilder();
//        try {
//            url = new URL("http://10.81.132.7:8080/get_purecut_result");
//            URLConnection connection = url.openConnection();
//            // 设置通用的请求属性
//            connection.setRequestProperty("Content-type", "application/json; charset=UTF-8");
//            // 建立实际的连接
//            connection.connect();
//            // 定义 BufferedReader输入流来读取URL的响应
//            in = new BufferedReader(new InputStreamReader(
//                    connection.getInputStream()));
//            String line;
//            while ((line = in.readLine()) != null) {
//                result.append(line);
//            }
//        } catch (Exception e) {
//
//            e.printStackTrace();
//        } finally {
//            //使用finally块来关闭输入流
//            try {
//                if (in != null) {
//                    in.close();
//                }
//            } catch (Exception e2) {
//                e2.printStackTrace();
//            }
//        }
        result.append("{\n" +
                "\"Result\": [\n" +
                "{\n" +
                "\"case_name\": \"SubPurecut_0\",\n" +
                "\"Plan_Id\": \"da0c1cb2-3d5a-4f50-935d-daf4e4d7c4ad\",\n" +
                "\"material\": \"15CrMoG\",\n" +
                "\"specifications\": \"57x4\",\n" +
                "\"result_util_rate\": \"0.98425134774795664\",\n" +
                "\"Cutting_patterns\": [\n" +
                "{\n" +
                "\"length\": \"8600\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1413\",\n" +
                "\"part_number\": \"6\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"1\",\n" +
                "\"blade_margin\": \"60\",\n" +
                "\"trimloss\": \"62\",\n" +
                "\"number\": \"4\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"8600\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"369\",\n" +
                "\"part_number\": \"6\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1569\",\n" +
                "\"part_number\": \"4\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"100\",\n" +
                "\"trimloss\": \"10\",\n" +
                "\"number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"8700\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"4\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"2085\",\n" +
                "\"part_number\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"50\",\n" +
                "\"trimloss\": \"69\",\n" +
                "\"number\": \"2\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"8700\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1413\",\n" +
                "\"part_number\": \"6\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"1\",\n" +
                "\"blade_margin\": \"60\",\n" +
                "\"trimloss\": \"162\",\n" +
                "\"number\": \"3\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"9800\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1413\",\n" +
                "\"part_number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"5\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"60\",\n" +
                "\"trimloss\": \"207\",\n" +
                "\"number\": \"5\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"9800\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"476\",\n" +
                "\"part_number\": \"8\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1358\",\n" +
                "\"part_number\": \"4\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"120\",\n" +
                "\"trimloss\": \"440\",\n" +
                "\"number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11500\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"7\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"1\",\n" +
                "\"blade_margin\": \"70\",\n" +
                "\"trimloss\": \"62\",\n" +
                "\"number\": \"27\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11700\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"6\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1775\",\n" +
                "\"part_number\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"70\",\n" +
                "\"trimloss\": \"111\",\n" +
                "\"number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11700\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"7\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"1\",\n" +
                "\"blade_margin\": \"70\",\n" +
                "\"trimloss\": \"262\",\n" +
                "\"number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11700\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1413\",\n" +
                "\"part_number\": \"7\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"80\",\n" +
                "\"trimloss\": \"105\",\n" +
                "\"number\": \"49\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11800\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1775\",\n" +
                "\"part_number\": \"3\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"2085\",\n" +
                "\"part_number\": \"3\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"60\",\n" +
                "\"trimloss\": \"160\",\n" +
                "\"number\": \"2\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11800\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"6\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1775\",\n" +
                "\"part_number\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"70\",\n" +
                "\"trimloss\": \"211\",\n" +
                "\"number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"11800\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"369\",\n" +
                "\"part_number\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1413\",\n" +
                "\"part_number\": \"8\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"90\",\n" +
                "\"trimloss\": \"37\",\n" +
                "\"number\": \"2\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"12000\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"6\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"2065\",\n" +
                "\"part_number\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"70\",\n" +
                "\"trimloss\": \"121\",\n" +
                "\"number\": \"16\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"12000\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1413\",\n" +
                "\"part_number\": \"6\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"2\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"80\",\n" +
                "\"trimloss\": \"194\",\n" +
                "\"number\": \"19\"\n" +
                "},\n" +
                "{\n" +
                "\"length\": \"12100\",\n" +
                "\"cutting_model\": [\n" +
                "{\n" +
                "\"part_length\": \"1624\",\n" +
                "\"part_number\": \"6\"\n" +
                "},\n" +
                "{\n" +
                "\"part_length\": \"2269\",\n" +
                "\"part_number\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"cut_method_number\": \"2\",\n" +
                "\"blade_margin\": \"70\",\n" +
                "\"trimloss\": \"17\",\n" +
                "\"number\": \"16\"\n" +
                "}\n" +
                "],\n" +
                "\"Original_data\": {\n" +
                "\"material\": \"15CrMoG\",\n" +
                "\"specifications\": \"57x4\",\n" +
                "\"Target_Util_Rate\": \"0.95\",\n" +
                "\"Items\": [\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-1\",\n" +
                "\"ID\": \"f39fb6d1-b292-4e03-aeff-141ab41fe215\",\n" +
                "\"item_length\": \"1413\",\n" +
                "\"item_demand\": \"520\",\n" +
                "\"momcuttingsize\": \"1420\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-13\",\n" +
                "\"ID\": \"db02cb4e-9b0a-4705-a4c7-0b2bda823fab\",\n" +
                "\"item_length\": \"476\",\n" +
                "\"item_demand\": \"8\",\n" +
                "\"momcuttingsize\": \"483\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-14\",\n" +
                "\"ID\": \"9945cb08-8abf-44bd-b519-c200d0eaa068\",\n" +
                "\"item_length\": \"369\",\n" +
                "\"item_demand\": \"8\",\n" +
                "\"momcuttingsize\": \"376\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-2\",\n" +
                "\"ID\": \"4b994b56-25dd-47a7-8150-e803c71af937\",\n" +
                "\"item_length\": \"1624\",\n" +
                "\"item_demand\": \"520\",\n" +
                "\"momcuttingsize\": \"1631\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-4\",\n" +
                "\"ID\": \"97eebb9b-3ffd-4332-91c9-44eca25e1c91\",\n" +
                "\"item_length\": \"2065\",\n" +
                "\"item_demand\": \"16\",\n" +
                "\"momcuttingsize\": \"2072\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-5\",\n" +
                "\"ID\": \"7b72427b-cc43-4811-8919-b8af9b98ed18\",\n" +
                "\"item_length\": \"2269\",\n" +
                "\"item_demand\": \"16\",\n" +
                "\"momcuttingsize\": \"2276\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-1\",\n" +
                "\"ID\": \"6022347d-2a20-4c00-a3ea-def619632b56\",\n" +
                "\"item_length\": \"1358\",\n" +
                "\"item_demand\": \"4\",\n" +
                "\"momcuttingsize\": \"1420\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-10\",\n" +
                "\"ID\": \"b18f34eb-1f5a-4892-a7e2-fe1bad35b826\",\n" +
                "\"item_length\": \"1775\",\n" +
                "\"item_demand\": \"4\",\n" +
                "\"momcuttingsize\": \"1800\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-11\",\n" +
                "\"ID\": \"14a00b73-a26a-4ede-ab0b-73f2b05cde7d\",\n" +
                "\"item_length\": \"2085\",\n" +
                "\"item_demand\": \"4\",\n" +
                "\"momcuttingsize\": \"2110\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-2\",\n" +
                "\"ID\": \"944e08dd-63b0-4af2-bca0-65420e513019\",\n" +
                "\"item_length\": \"1569\",\n" +
                "\"item_demand\": \"4\",\n" +
                "\"momcuttingsize\": \"1631\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-7\",\n" +
                "\"ID\": \"5b02ccfd-3397-4d30-8d81-613dcfbbe382\",\n" +
                "\"item_length\": \"1775\",\n" +
                "\"item_demand\": \"4\",\n" +
                "\"momcuttingsize\": \"1800\"\n" +
                "},\n" +
                "{\n" +
                "\"figure_number\": \"37S2431-1-8\",\n" +
                "\"ID\": \"e730afc0-5939-4f3e-8639-3b0e271a6586\",\n" +
                "\"item_length\": \"2085\",\n" +
                "\"item_demand\": \"4\",\n" +
                "\"momcuttingsize\": \"2110\"\n" +
                "}\n" +
                "],\n" +
                "\"Stock\": [\n" +
                "{\n" +
                "\"stock_length\": \"11700\",\n" +
                "\"stock_demand\": \"51\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"11800\",\n" +
                "\"stock_demand\": \"5\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"8700\",\n" +
                "\"stock_demand\": \"5\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"12000\",\n" +
                "\"stock_demand\": \"35\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"11500\",\n" +
                "\"stock_demand\": \"27\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"8600\",\n" +
                "\"stock_demand\": \"5\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"9800\",\n" +
                "\"stock_demand\": \"6\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "},\n" +
                "{\n" +
                "\"stock_length\": \"12100\",\n" +
                "\"stock_demand\": \"16\",\n" +
                "\"Is_Must\": \"1\"\n" +
                "}\n" +
                "],\n" +
                "\"Plan_Id\": \"da0c1cb2-3d5a-4f50-935d-daf4e4d7c4ad\",\n" +
                "\"Cutting_type_number\": \"2\",\n" +
                "\"Grouping_number\": \"40\",\n" +
                "\"Blademargin\": \"10\"\n" +
                "},\n" +
                "\"GeneralInfo\": \"Result101\\/20231102T1418\\/purecut_result\\/SubPurecut_0.json\"\n" +
                "}\n" +
                "]\n" +
                "}");
        ResultVo resultVo = JSONObject.parseObject(result.toString(), ResultVo.class);
        if (result != null || !result.toString().equals("The program is running, wait a minute!")) {
            Connection conn = null;
            try {
                conn = jdbcutils.getConnection();
                conn.setAutoCommit(false);
                for (int i = 0; i < resultVo.getResult().size(); i++) {

                    DischargeResult dischargeResult = new DischargeResult();
                    dischargeResult.setMompljlbid(resultVo.getResult().get(i).getPlan_Id());
                    dischargeResult.setMomresultrate(resultVo.getResult().get(i).getResult_util_rate());
                    dischargeResult.setMomspecifications(resultVo.getResult().get(i).getSpecifications());
                    dischargeResult.setMommaterialquality(resultVo.getResult().get(i).getMaterial());
                    for (int j = 0; j < resultVo.getResult().get(i).getCutting_patterns().size(); j++) {
                        String uuid = UUID.randomUUID().toString();
                        dischargeResult.setId(uuid);
                        if(resultVo.getResult().get(i).getRemain_stocks()!=null&&resultVo.getResult().get(i).getRemain_stocks().get(0)!=null){
                            dischargeResult.setMomstocklength(resultVo.getResult().get(i).getRemain_stocks().get(0).getStock_length());
                            dischargeResult.setMomstockdemand(resultVo.getResult().get(i).getRemain_stocks().get(0).getStock_demand());
                        }
                        dischargeResult.setMomnumber(resultVo.getResult().get(i).getCutting_patterns().get(j).getNumber());
                        dischargeResult.setMomlength(resultVo.getResult().get(i).getCutting_patterns().get(j).getLength());
                        dischargeResult.setMomblademargin(resultVo.getResult().get(i).getCutting_patterns().get(j).getBlade_margin());
                        String models = "";
                        for (int m = 0; m < (resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model()).size(); m++) {

                            if (m < (resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model()).size() - 1) {
                                for (int n = 0; n < Integer.parseInt(resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model().get(m).getPart_number()); n++) {
                                    models = models + resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model().get(m).getPart_length() + ",";
                                }
                            } else {
                                for (int n = 0; n < Integer.parseInt(resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model().get(m).getPart_number()); n++) {
                                    if (n < (Integer.parseInt(resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model().get(m).getPart_number())) - 1)
                                        models = models + resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model().get(m).getPart_length() + ",";
                                    else
                                        models = models + resultVo.getResult().get(i).getCutting_patterns().get(j).getCutting_model().get(m).getPart_length();
                                }
                            }
                        }
                        dischargeResult.setMompipesection(models);
                        String sql = "INSERT INTO DGMOMPTMOMGLLJWLGLPLJGQFB(ID,MOMLENGTH,MOMNUMBER,MOMPIPESECTION,MOMPLJLBID,MOMMATERIALQUALITY,MOMSPECIFICATIONS,MOMSTOCKDEMAND,MOMSTOCKLENGTH,MOMRESULTRATE,MOMBLADEMARGIN) VALUES ("
                                + "'" + dischargeResult.getId() + "',"
                                + "'" + dischargeResult.getMomlength() + "',"
                                + "'" + dischargeResult.getMomnumber() + "',"
                                + "'" + dischargeResult.getMompipesection() + "',"
                                + "'" + dischargeResult.getMompljlbid() + "',"
                                + "'" + dischargeResult.getMommaterialquality() + "',"
                                + "'" + dischargeResult.getMomspecifications() + "',"
                                + "'" + dischargeResult.getMomstockdemand() + "',"
                                + "'" + dischargeResult.getMomstocklength() + "',"
                                + "'" + dischargeResult.getMomresultrate() + "',"
                                + "'" + dischargeResult.getMomblademargin() + "'" +
                                ")";
                        jdbcutils.update(conn, sql);
                    }
                    String sql2 = "SELECT MOMPRODUCTIONORDERID FROM DGMOMPTMOMGLLJWLGLPLJLB where id='" + resultVo.getResult().get(i).getPlan_Id() + "'";
                    String momproductionorderid = jdbcutils.getValue(conn, sql2);
                    String[] momproductionorderids = momproductionorderid.split(",");
//                        for (int q=0;q<momproductionorderids.length;q++){
//                            Date d = new Date(); //系统时间
//                            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
//                            long time = d.getTime();
//                            System.out.println(time); //1671011534602,这其实是以毫秒为单位的
//                            Timestamp timestamp = new Timestamp(time);
//                            String sql3="update DGMOMPTDGMOMGLCLFSCGL set LAYOUTPLANDATE=TO_TIMESTAMP('"+timestamp+"','YYYY-MM-DD HH24:MI:SS.FF') where id='"+momproductionorderids[q]+"'";
//                            jdbcutils.update(conn,sql3);
//                        }
                    String sql4 = "SELECT  DISTINCT(MOMPRODUCTIONORDERID) FROM DGMOMPTMOMGLLJWLGLPLMXB where MOMPLJLBID='" + resultVo.getResult().get(i).getPlan_Id() + "'";
                    List<MomProductionOrderIds> MomProductionOrderIds = jdbcutils.getForList(conn, MomProductionOrderIds.class, sql4);
                    for (int t = 0; t < MomProductionOrderIds.size(); t++) {
                        String sql5 = "UPDATE DGMOMPTCOMPONENTBATCHORDER de " +
                                "SET de.LAYOUTSTATUS = '1' " +
                                "WHERE" +
                                " de.id IN ( SELECT dr.id FROM DGMOMPTCOMPONENTBATCHORDER dr, DGMOMPTMOMGLLJWLGLPLMXB db WHERE db.MOMPLJLBID = '" + resultVo.getResult().get(i).getPlan_Id() +
                                "' AND dr.id = '" + MomProductionOrderIds.get(i).getMomproductionorderid() + "' )";
                        jdbcutils.update(conn, sql5);
                    }
                    String sql6 = "SELECT DISTINCT(LAYOUTSTATUS) FROM DGMOMPTCOMPONENTBATCHORDER where PARTORDERPLANID=" +
                            "(SELECT  DISTINCT (MomComponentOrderId) FROM DGMOMPTMOMGLLJWLGLPLMXB where MOMPLJLBID='" + resultVo.getResult().get(i).getPlan_Id() + "')";
                    List<LayoutStatus> status = jdbcutils.getForList(conn, LayoutStatus.class, sql6);
                    if (status.size() > 1 || status.size() == 1 && status.get(0).equals(0) || status.size() == 1 && status.get(0).equals(null)) {
                        String sql7 = "UPDATE  DGMOMPTDGMOMGLCLFSCGL set LAYOUTSTATUS='1' WHERE id in(SELECT dl.id FROM DGMOMPTDGMOMGLCLFSCGL dl,DGMOMPTMOMGLLJWLGLPLMXB db WHERE dl.id=db.MomComponentOrderId and db.MOMPLJLBID='" + resultVo.getResult().get(i).getPlan_Id() + "')";
                        jdbcutils.update(conn, sql7);
                    } else if (status.size() == 1 && status.get(0).equals(1)) {
                        String sql8 = "UPDATE  DGMOMPTDGMOMGLCLFSCGL set LAYOUTSTATUS='2' WHERE id in(SELECT dl.id FROM DGMOMPTDGMOMGLCLFSCGL dl,DGMOMPTMOMGLLJWLGLPLMXB db WHERE dl.id=db.MomComponentOrderId and db.MOMPLJLBID='" + resultVo.getResult().get(i).getPlan_Id() + "')";
                        jdbcutils.update(conn, sql8);
                    }
                }
                conn.commit();
            } catch (Exception e) {
                //异常时数据回滚
                jdbcutils.dataRollback(conn);
                e.printStackTrace();
                throw new RuntimeException("操作失败！未知原因");
            } finally {

                jdbcutils.closeResource(conn, null, null);
            }
        }

    }


}
