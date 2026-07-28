package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.*;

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
     * 封装数据
     *
     * @param dispatcherOrderId
     * @param reportingWorkers
     * @return
     */
    public List<Object> encapsulatingData(String dispatcherOrderId, List<String> reportingWorkers) {
        List<Object> res = new ArrayList<>();
        HashMap<String, String> map = new HashMap<>();
        map.put("dispatchorderid", dispatcherOrderId);
        String str = formatReportingWorker(reportingWorkers);
        map.put("reportingworker", str);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        map.put("reportworktime", date);
        res.add(map);
        return res;
    }

    /**
     * 格式化人员
     *
     * @param reportingWorkers
     * @return
     */
    public String formatReportingWorker(List<String> reportingWorkers) {
        if (reportingWorkers.size() == 0) {
            return "";
        }
        String res = "";
        for (String s : reportingWorkers) {
            UserManager userManager = SpringBeanUtils.getBean(UserManager.class);
            User user = userManager.getUser(s);
            if (user == null) {
                continue;
            } else {
                res += user.getName() + ",";
            }
        }
        return res.substring(0, res.length() - 1);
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
        String url = "http://127.0.0.1:5200/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/recordsDispatchOrderReportWorkPersonnelandTime";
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
        String url = "http://127.0.0.1:5200/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/generateWeldQcTask";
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
}
