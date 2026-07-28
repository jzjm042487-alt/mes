package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomglljplgl;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomLJMomToPLXT;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Nesting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.ResultVo;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rest.RESTEndpoint;
import jdk.nashorn.internal.scripts.JS;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl.MaterialMangementServiceImpl;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class QueryDischargeResult {//定时任务
    public void queryDischargeResult() {

        long timestamp = new Date().getTime() / 1000L;
        JDBCUtils jdbcUtils = new JDBCUtils();
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            String url = "http://10.81.132.7:8080/get_purecut_result";
            String str = HttpRequest
                    .get(url)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .execute()
                    .body();//查询排料结果
            Integer status = HttpRequest
                    .get(url)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .execute().getStatus();
            //  System.out.println("=========================请求参数:" + String.valueOf(timestamp));
            DgMomLJMomToPLXT dgMomLJMomToPLXT = new DgMomLJMomToPLXT();
            dgMomLJMomToPLXT.setID(UUID.randomUUID().toString());
            dgMomLJMomToPLXT.setMOMDATASTATE(0 + "");
            dgMomLJMomToPLXT.setMOMJKPARAM(String.valueOf(timestamp));
            dgMomLJMomToPLXT.setMOMBY1(url);
            dgMomLJMomToPLXT.setMOMJKDIRECTION("MOM——>PLXT");
            dgMomLJMomToPLXT.setMOMJKNAME("get_purecut_result");
            if (status == 200) {
                dgMomLJMomToPLXT.setMOMBY2("请求成功");
                dgMomLJMomToPLXT.setMOMJKSTAUE(status.toString());
            } else {
                dgMomLJMomToPLXT.setMOMJKSTAUE("500");
                dgMomLJMomToPLXT.setMOMBY2("请求失败");
                dgMomLJMomToPLXT.setMOMBY3("第三方系统异常");
            }
            if(str.equals("The program is running, wait a minute!")){
                dgMomLJMomToPLXT.setMOMJKRETURN("排料中!");
            }else
                dgMomLJMomToPLXT.setMOMJKRETURN(str);

            // System.out.println("=========================返回结果:" + str);
            if (status == 200 && !str.equals("The program is running, wait a minute!")) {
                JSONObject jsonObject = JSON.parseObject(str);
                ResultVo resultVo = JSONObject.toJavaObject(jsonObject, ResultVo.class);//将JSONObject转成java对象
                String planId = resultVo.getResult().get(0).getPlan_Id();
//                String selectResultSql = "select count(*) from DGMOMPTDGMOMFGMSCADATOMOMH where MOMJKSTAUE='200' and MOMJKRETURN like '%" + planId + "%' and MOMCREATEEDIT_LASTCHANGEDON>=(select MOMCREATEEDIT_LASTCHANGEDON from DGMOMPTMOMGLLJWLGLPLJLB where id='"+planId+"' )";
//                BigDecimal result = jdbcUtils.getValue(conn, selectResultSql);
                BigDecimal count = jdbcUtils.getValue(conn, "SELECT COUNT(*) FROM DGMOMPTCOMPONENTBATCHORDER where id in(SELECT  DISTINCT MOMPRODUCTIONORDERID FROM DGMOMPTMOMGLLJWLGLPLMXB where MOMPLJLBID='"+planId+"' and MomDataState!='1' ) AND LAYOUTSTATUS!='1' ");//通过planId查看是否已经将排料结果保存
                if (count.compareTo(new BigDecimal(0)) == 1) {
//                        String url1 = "http://localhost:5200/api/dgmompt/dgmomgl/v1.0/Material/getDischargeResult";
//                        String str1 = HttpRequest
//                                .post(url1)
//                                .header("X-Timestamp", String.valueOf(timestamp))
//                                .execute()
//                                .body();

                    MaterialMangementServiceImpl materialMangementService = new MaterialMangementServiceImpl();
                    materialMangementService.getDischargeResult(resultVo);//调用getDischargeResult方法保存排料结果
                    Date d = new Date(); //系统时间
                    System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
                    long time = d.getTime();
                    System.out.println(time); //1671011534602,这其实是以毫秒为单位的
                    Timestamp timestamp1 = new Timestamp(time);
                    dgMomLJMomToPLXT.setMOMCREATEEDIT_CREATEDON(timestamp1);


                    //数字孪生============================
                    Nesting nesting=jdbcUtils.getInstance(conn,Nesting.class,"select MOMCREATEEDIT_CREATEDON starttime from DGMOMPTMOMGLLJWLGLPLJLB where id=?",planId);
                    Long plsj=(time-nesting.getStarttime().getTime())/60000;
                    Integer res=materialMangementService.getResult(materialMangementService.digitalTwinsNesting(planId,"长管",plsj.intValue()<1?300:plsj.intValue()));
                    if(res==1){
                        jdbcUtils.update(conn,"update DGMOMPTDGMOMGLCLFSCGL set longPipeDischarge=0 where id in( select DISTINCT MOMCOMPONENTORDERID from DGMOMPTMOMGLLJWLGLPLMXB where mompljlbid=?)",plsj);
                    }
                   //====================================
                    Integer result1=jdbcUtils.update(conn,updateSql,
                            dgMomLJMomToPLXT.getID(),
                            dgMomLJMomToPLXT.getMOMBY1(),
                            dgMomLJMomToPLXT.getMOMBY2(),
                            dgMomLJMomToPLXT.getMOMBY3(),
                            timestamp1.toString(),
                            "0",
                            dgMomLJMomToPLXT.getMOMJKNAME(),
                            dgMomLJMomToPLXT.getMOMJKPARAM(),
                            dgMomLJMomToPLXT.getMOMJKRETURN(),
                            dgMomLJMomToPLXT.getMOMJKSTAUE(),
                            dgMomLJMomToPLXT.getMOMJKDIRECTION());
                }
            }else {
                if(dgMomLJMomToPLXT.getMOMJKSTAUE().equals("200")){
                    dgMomLJMomToPLXT.setMOMBY3("排料中！");
                }
                Date d = new Date(); //系统时间
                System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
                long time = d.getTime();
                System.out.println(time); //1671011534602,这其实是以毫秒为单位的
                Timestamp timestamp1 = new Timestamp(time);
                dgMomLJMomToPLXT.setMOMCREATEEDIT_CREATEDON(timestamp1);
                Integer result1=jdbcUtils.update(conn,updateSql,
                        dgMomLJMomToPLXT.getID(),
                        dgMomLJMomToPLXT.getMOMBY1(),
                        dgMomLJMomToPLXT.getMOMBY2(),
                        dgMomLJMomToPLXT.getMOMBY3(),
                        timestamp1.toString(),
                        "0",
                        dgMomLJMomToPLXT.getMOMJKNAME(),
                        dgMomLJMomToPLXT.getMOMJKPARAM(),
                        dgMomLJMomToPLXT.getMOMJKRETURN(),
                        dgMomLJMomToPLXT.getMOMJKSTAUE(),
                        dgMomLJMomToPLXT.getMOMJKDIRECTION());
            }
        }catch (Exception e) {
            //异常时数据回滚
            jdbcUtils.dataRollback(conn);
            e.printStackTrace();
            throw new RuntimeException(e.getLocalizedMessage());
        } finally {
            jdbcUtils.closeResource(conn, null, null);
        }
    }
    public static final  String updateSql="INSERT INTO DGMOMPTDGMOMFGMSCADATOMOMH (" +
            "ID, " +
            "MOMBY1," +
            "MOMBY2," +
            " MOMBY3, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " momdatastate," +
            " MOMJKNAME, " +
            "MOMJKPARAM, " +
            "MOMJKRETURN, " +
            "MOMJKSTAUE," +
            "MOMJKDIRECTION " +
            ") VALUES (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?)";
}