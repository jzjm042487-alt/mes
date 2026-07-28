package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.util;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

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
}
