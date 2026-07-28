package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.service.impl.ChamferPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity.GrooveFeeding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity.dto.GrooveFeedingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.service.GrooveFeedingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.sql.GrooveFeedingServiceSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.stockFeedingsql.StockFeedingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/16$
 * @see
 */
@Service
@Slf4j
public class GrooveFeedingServiceImpl implements GrooveFeedingService {
    @Override
    public JSONObject QueryGrooveFeedingHome(GrooveFeedingDto grooveFeedingDto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if(ObjectUtil.isEmpty(grooveFeedingDto.getMomAuto()))
                throw new IllegalArgumentException("momAuto不能为空");
            List<GrooveFeeding> grooveFeedingList=new ArrayList<>();
            if("0".equals(grooveFeedingDto.getMomAuto())) {
                grooveFeedingList = JDBCUtils.getForList(conn, GrooveFeeding.class, GrooveFeedingServiceSql.QueryGrooveFeedingHome(grooveFeedingDto,GrooveFeedingServiceSql.SELECT_GROOVE_FEEDING_HOME_SQL));
            }else
                grooveFeedingList = JDBCUtils.getForList(conn, GrooveFeeding.class, GrooveFeedingServiceSql.QueryGrooveFeedingHome(grooveFeedingDto,GrooveFeedingServiceSql.queryAutoDataSql));
            if(!CollectionUtil.isEmpty(grooveFeedingList))
                grooveFeedingList.forEach(grooveFeeding -> {
                    if(StringUtils.isEmpty(grooveFeeding.getMomLeftChamfer()))
                        grooveFeeding.setBroove_1("0");
                    else grooveFeeding.setBroove_1("1");
                    if(StringUtils.isEmpty(grooveFeeding.getMomRightChamfer()))
                        grooveFeeding.setBroove_2("0");
                    else grooveFeeding.setBroove_2("1");
                });
            JS.put("data", CollectionUtil.isEmpty(grooveFeedingList) ? new ArrayList<>() : grooveFeedingList);
            JS.put("total", CollectionUtil.isEmpty(grooveFeedingList) ? 0 : grooveFeedingList.get(0).getTotal());
            JS.put("info", "查询坡口上料首页数据成功");
            return JS;
        });
    }

    @Override
    public JSONObject QueryGrooveFeedingDetail(GrooveFeedingDto grooveFeedingDto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<GrooveFeeding> grooveFeedingList = JDBCUtils.getForList(conn, GrooveFeeding.class, GrooveFeedingServiceSql.QueryGrooveFeedingDetail(grooveFeedingDto));
            JS.put("data", CollectionUtil.isEmpty(grooveFeedingList) ? new ArrayList<>() : grooveFeedingList);
            JS.put("info", "查询坡口上料详情数据成功");
            return JS;
        });
    }

    @Override
    public JSONObject IssueControl(GrooveFeeding grooveFeeding) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            //修改倒角计划已完成上料数
            List<GrooveFeeding> grooveFeedingList = JDBCUtils.getForList(conn, GrooveFeeding.class, GrooveFeedingServiceSql.queryDJXXDataSql,
                    grooveFeeding.getId(),
                    grooveFeeding.getMomLength(),
                    grooveFeeding.getMomQuality(),
                    grooveFeeding.getMomSpecification());
            if (CollectionUtil.isEmpty(grooveFeedingList) || grooveFeedingList.size() == 0)
                throw new RuntimeException("倒角数据不存在");
            BigDecimal resQty = grooveFeeding.getMomIssuedQuantity();
            for (GrooveFeeding feeding : grooveFeedingList) {
                Integer res = 1;
                if (BigDecimal.ZERO.compareTo(resQty) == 0) break;
                if (feeding.getMomNumber().subtract(feeding.getMomCompletedQuantity()).compareTo(resQty) == -1) {
                    res = JDBCUtils.update(conn, GrooveFeedingServiceSql.updateDJSLDataSql, feeding.getMomNumber().subtract(feeding.getMomCompletedQuantity()), feeding.getId());
                    resQty = resQty.subtract(feeding.getMomNumber().subtract(feeding.getMomCompletedQuantity()));
                } else {
                    res = JDBCUtils.update(conn, GrooveFeedingServiceSql.updateDJSLDataSql, resQty, feeding.getId());
                    resQty = BigDecimal.ZERO;
                }
                if (res == 0)
                    throw new RuntimeException("修改倒角上料数据失败");
            }
            String id = UUID.randomUUID().toString();
            //保存数据至备料上料表
            Integer result = JDBCUtils.update(conn, StockFeedingSql.insertSLJLSql,
                    id,
                    "",
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    grooveFeeding.getMomJobNumber(),
                    grooveFeeding.getMomLength(),
                    "0",
                    grooveFeeding.getMomQuality(),
                    grooveFeeding.getMomPartDrawNo(),
                    "",
                    grooveFeeding.getMomIssuedQuantity(),
                    grooveFeeding.getMomSpecification(),
                    new UserData().getNowTime().toString(),
                    "103",
                    new UserData().getUserIDData(), "1",grooveFeeding.getBroove_1(),grooveFeeding.getBroove_2());
            if (result == 0)
                throw new RuntimeException("保存数据至备料上料表失败");
            if(StringUtils.isNotEmpty(grooveFeeding.getMomAuto())&&"1".equals(grooveFeeding.getMomAuto())) {
                Integer res1 = JDBCUtils.update(conn, GrooveFeedingServiceSql.updatePKSLStatusSql.replace("#{ids}", StringUtils.conversionDataForIn(grooveFeeding.getBid())), new UserData().getNowTime().toString());
                if (res1 == 0)
                    throw new RuntimeException("修改坡口上料数据状态失败,请刷新页面");
            }
            //下发集控
            HashMap<String, Object> map = arrangeData(grooveFeeding);
            JSONObject data=ChamferPlanServiceImpl.getData(HttpUtil.ESB_ZS, HttpUtil.SubmitAPI, HttpUtil.clientId, map);
            Integer res=JDBCUtils.update(conn,StockFeedingSql.updateSLJLSql, JSON.toJSONString(map), data.toJSONString(),id);
            if(res==0)
                throw new RuntimeException("保存请求参数以及返回结果至备料上料表失败");

            JS.put("info", "下发集控数据成功");
            return JS;
        });
    }

    @Override
    public JSONObject QueryLengthList(GrooveFeedingDto grooveFeedingDto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<GrooveFeeding> grooveFeedingList = JDBCUtils.getForList(conn, GrooveFeeding.class, GrooveFeedingServiceSql.QueryGrooveFeedingHome(grooveFeedingDto,GrooveFeedingServiceSql.queryAutoDataSql));
            List<BigDecimal> lengthList = new ArrayList<>();
            if(CollectionUtil.isNotEmpty(grooveFeedingList))
                lengthList = grooveFeedingList.stream()
                        .map(GrooveFeeding::getMomLength)
                        .filter(Objects::nonNull)
                        .distinct()
                        .sorted(Comparator.naturalOrder())
                        .collect(Collectors.toList());
            JS.put("data", lengthList);
            JS.put("info", "查询长度数据成功");
            return JS;
        });
    }

    private HashMap<String, Object> arrangeData(GrooveFeeding grooveFeeding) throws RuntimeException {
        if (ObjectUtil.isEmpty(grooveFeeding))
            throw new RuntimeException("数据不能为空");
        HashMap<String, Object> returnMap = new HashMap<>();
        returnMap.put("MineName", "东锅孪生103");
        returnMap.put("api_id", "PostBevelingMaterialOrder");
        HashMap<String, Object> data = new HashMap<>();
        String outside_diameter = "";
        String wall_thickness = "";
        if (ObjectUtil.isNotEmpty(grooveFeeding.getMomSpecification())) {
            String[] split = grooveFeeding.getMomSpecification().split("×");
            if (split.length >= 2) {
                outside_diameter = split[0].replace("φ", "");
                wall_thickness = split[1];
            } else if (split.length == 1) {
                outside_diameter = split[0].replace("φ", "");
            }
        }
        String momLine="";
        if(StringUtils.isNotEmpty(grooveFeeding.getMomLineName())){
            if(grooveFeeding.getMomLineName().contains("一"))
                momLine="1";
            if(grooveFeeding.getMomLineName().contains("二"))
                momLine="2";
            if(grooveFeeding.getMomLineName().contains("三"))
                momLine="3";
            if(grooveFeeding.getMomLineName().contains("四"))
                momLine="4";
        }
        data.put("Jobnumber", grooveFeeding.getMomJobNumber());
        data.put("part_drawing_no", grooveFeeding.getMomPartDrawNo());
        data.put("MomBlankinglength", grooveFeeding.getMomLength());
        data.put("material_quality", grooveFeeding.getMomQuality());
        data.put("outside_diameter", outside_diameter);
        data.put("wall_thickness", wall_thickness);
        data.put("Num", grooveFeeding.getMomIssuedQuantity());
        data.put("line_id",momLine );
        data.put("MomLineName", momLine);
        data.put("broove_1", grooveFeeding.getBroove_1());
        data.put("broove_2", grooveFeeding.getBroove_2());
        data.put("destination", grooveFeeding.getDestination());
        returnMap.put("data", data);
        return returnMap;
    }
}
