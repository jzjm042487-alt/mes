package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.DgMomFgmJs;

import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

/**
 * @Author sym
 * @name PublicStatisticsMethods
 * @title PublicStatisticsMethods.java
 * @Date 2024:01:22 16:45:30
 **/
public class PublicStatisticsMethods {

    private static final PublicStatisticsMethods singleton = new PublicStatisticsMethods();

    private PublicStatisticsMethods() {
    }

    public static PublicStatisticsMethods getInstance() {
        return singleton;
    }


    /**
     * 报工信息同步给光明（报表用）
     *
     * @param
     * @throws UnsupportedEncodingException
     */
    public static String pushReportWorkDataToGM(List<Object> list) throws UnsupportedEncodingException {
        String info = JSONObject.toJSONString(list);
        System.out.println(info);
        String url = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/recordsDispatchOrderReportWorkPersonnelandTime";
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("Accept-Language", "zh-CHS")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Connection", "keep-alive")
                .header("Accept-Encoding", "gzip,deflate,br")
                .header("Accept", "*/*")
                .body(info)
                .execute()
                .body();
        System.out.println("报工信息结果===" + str);
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        return code;
    }

    /**
     * 生成质检任务-通过焊缝明细ID
     *
     * @param
     * @throws UnsupportedEncodingException
     */
    public static String generateWeldQcTask(List<Map<String,Object>> requestMapList) throws UnsupportedEncodingException {
        String info = JSONObject.toJSONString(requestMapList);
        System.out.println(info);
        String url = "http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/generateWeldQcTask";
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer 547160f6-b1c3-b2ba-c404-8cf118de5288")
                .header("Accept-Language", "zh-CHS")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Connection", "keep-alive")
                .header("Accept-Encoding", "gzip,deflate,br")
                .header("Accept", "*/*")
                .body(info)
                .execute()
                .body();
        System.out.println("生成质检任务-通过焊缝明细ID===" + str);
        return str;
    }

    public static void pushReportWorkDataToGM2(List<DgMomFgmJs> dgMomFgmJsList, Connection conn) throws Exception {
        //执行核心业务;
        for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList) {
            StringBuilder sql = new StringBuilder("SELECT dis.ID,dis.REPORTINGWORKER  FROM " +
                    "  DGMOMPTDISPATCHORDER dis  WHERE " +
                    "  dis.HASDELETED = 0 AND dis.ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
            List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
            DgMomFgmJs dgMomFgmJs1 = forList.get(0);
            String reportingworker = dgMomFgmJs1.getREPORTINGWORKER();
            if(reportingworker != null && !reportingworker.equals("")){
                String dqbgr = dgMomFgmJs.getREPORTINGWORKER() + "," + dgMomFgmJs.getREPORTWORKTIME();
                if(reportingworker.contains(dqbgr)) {
                    //这个人今天报工了，不在统计了
                    continue;
                }
                //存在报工人信息；
                reportingworker = reportingworker + ";"+dgMomFgmJs.getREPORTINGWORKER()+","+dgMomFgmJs.getREPORTWORKTIME();
            }else{
                //不存在报工人信息；
                reportingworker = dgMomFgmJs.getREPORTINGWORKER()+","+dgMomFgmJs.getREPORTWORKTIME();
            }
            //更新数据;
            StringBuilder updateSql = new StringBuilder("update DGMOMPTDISPATCHORDER set REPORTINGWORKER = '"+reportingworker+"' ");
            updateSql.append(" where ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
            int update = JDBCUtils.update(conn, updateSql.toString());
            if(update == 0){
                throw new RuntimeException("派工单更新无效;ID:"+dgMomFgmJs.getDISPATCHORDERID());
            }
        }
    }

}
