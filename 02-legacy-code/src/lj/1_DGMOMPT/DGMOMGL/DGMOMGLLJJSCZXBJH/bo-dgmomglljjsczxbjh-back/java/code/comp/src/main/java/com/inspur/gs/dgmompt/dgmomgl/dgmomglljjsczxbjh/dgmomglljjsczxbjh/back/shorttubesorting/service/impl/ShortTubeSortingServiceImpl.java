package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.service.impl.ChamferPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.entity.ShortTubeSorting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.service.ShortTubeSortingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.sql.ShortTubeSortingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shorttubesorting.vo.ShortTubeSortingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.HttpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/17$
 * @see
 */
@Service
@Slf4j
public class ShortTubeSortingServiceImpl implements ShortTubeSortingService {
    @Override
    public JSONObject getExtensionType(String momLineId) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长形式开始, 输入参数id:{}", momLineId);
            if (StringUtils.isEmpty(momLineId))
                throw new RuntimeException("产线id不能为空!");
            List<ShortTubeSorting> list = JDBCUtils.getForList(conn, ShortTubeSorting.class, ShortTubeSortingSql.getExtensionTypeSql, momLineId);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询接长形式结束");
            JS.put("info", "查询接长形式数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject getData(String momJCId) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询短管分拣数据开始, 输入参数id:{}", momJCId);
            if (StringUtils.isEmpty(momJCId))
                throw new RuntimeException("接长计划id不能为空!");
            ShortTubeSortingVo shortTubeSortingVo = new ShortTubeSortingVo();

            BigDecimal countTotal = JDBCUtils.getValue(conn, ShortTubeSortingSql.getCountTotalSql, momJCId);
            BigDecimal current = JDBCUtils.getValue(conn, ShortTubeSortingSql.getCurrentSql, momJCId);
            BigDecimal limit = JDBCUtils.getValue(conn, ShortTubeSortingSql.getLimitSql, momJCId, current);
            List<ShortTubeSorting> list = JDBCUtils.getForList(conn, ShortTubeSorting.class, ShortTubeSortingSql.getDataSql, momJCId, current);
            shortTubeSortingVo.setList(list);
            shortTubeSortingVo.setTotal(countTotal);
            shortTubeSortingVo.setCurrent(current);
            shortTubeSortingVo.setLimit(limit);
            JS.put("data", shortTubeSortingVo);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询短管分拣数据结束");
            JS.put("info", "查询短管分拣数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject updateData(String momJCId, Integer momPalletNo, String momLineName, Integer num) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>更新短管分拣数据开始, 输入参数id:{},输入托号:{}", momJCId, momPalletNo);
            if (StringUtils.isEmpty(momJCId))
                throw new RuntimeException("接长计划id不能为空!");
            String uuid = UUID.randomUUID().toString();
            HashMap<String, Object> map = arrangeData(uuid,momLineName,num);
            JSONObject data = HttpUtil.callEsbByPost(HttpUtil.SubmitAPI, map);
            String code = data.getString("code");
            if (!"100".equals(code)) {
                String errorMsg = data.getString("mesg") != null ? data.getString("mesg") : data.getString("msg");
                throw new RuntimeException("调用ESB接口失败: " + errorMsg);
            }
            if (momPalletNo == null)
                throw new RuntimeException("托号不能为空!");
            Integer res = JDBCUtils.update(conn, ShortTubeSortingSql.updateSql, momJCId, momPalletNo);
            if (res == 0) {
                throw new RuntimeException("更新短管分拣数据失败!");
            }
            log.info(">>>>>>>>>>>>>>>>>>>>>>更新短管分拣数据结束");
            JS.put("info", "更新短管分拣数据成功!");
            return JS;
        });
    }


    private HashMap<String, Object> arrangeData(String uuid, String momLineName, Integer num) throws RuntimeException {
        if (ObjectUtil.isEmpty(momLineName))
            throw new RuntimeException("产线不能为空");
        HashMap<String, Object> returnMap = new HashMap<>();
        returnMap.put("MineName", "东锅孪生103");
        returnMap.put("api_id", "PickUpFinish");
        HashMap<String, Object> data = new HashMap<>();
        String momLine = "";
        String momNewLine = "";
        String momLocation = "";
        if (StringUtils.isNotEmpty(momLineName)) {
            if (momLineName.contains("一")) {
                momLine = "4";
                momNewLine = "8";
            }
            if (momLineName.contains("二")) {
                momLine = "3";
                momNewLine = "7";
            }
            if (momLineName.contains("三")) {
                momLine = "2";
                momNewLine = "6";
            }
            if (momLineName.contains("四")) {
                momLine = "1";
                momNewLine = "5";
            }
        }
        momLocation = momLine + "1";
        data.put("Num", num);
        data.put("TaskID", uuid);
        data.put("PickID", uuid);
        data.put("RackID", momNewLine);
        data.put("LocationID", momLocation);
        returnMap.put("data", data);
        return returnMap;
    }
}
