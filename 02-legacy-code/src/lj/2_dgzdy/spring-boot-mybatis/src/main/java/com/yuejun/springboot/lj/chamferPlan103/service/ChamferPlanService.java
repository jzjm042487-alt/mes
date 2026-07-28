package com.yuejun.springboot.lj.chamferPlan103.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.chamferPlan103.entity.ChamferInfo;
import com.yuejun.springboot.lj.chamferPlan103.entity.dto.ChamferPlanDto;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.yuejun.springboot.lj.entity.SortMeterHeader;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Api(tags = "倒角计划103")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/chamferPlanService")
public interface ChamferPlanService {
    @ApiOperation("倒角计划首页")
    @PostMapping("/queryDJList")
    @ResponseBody
    JSONObject queryDJList(@RequestBody ChamferPlanDto dto);

    @ApiOperation("倒角计划详情")
    @PostMapping("/queryDJDetail")
    @ResponseBody
    JSONObject queryDJDetail(@RequestBody ChamferPlanDto dto);

    @ApiOperation("倒角信息列表")
    @PostMapping("/queryDJInfoList")
    @ResponseBody
    JSONObject queryDJInfoList(@RequestBody ChamferPlanDto dto);

    @ApiOperation("下发集控")
    @PostMapping("/issued")
    @ResponseBody
    JSONObject issued(@RequestBody ChamferPlanDto dto);
    @ApiOperation("倒角报工")
    @PostMapping("/reportDJ")
    @ResponseBody
    JSONObject reportDJ(@RequestBody JSONObject dto);
    @ApiOperation("排序表头")
    @PostMapping("/getSortMeterHeader")//排序表头
    @ResponseBody
    JSONObject getSortMeterHeader(@RequestBody SortMeterHeader sortMeterHeader);
    @ApiOperation("排序数据")
    @PostMapping("/getSortData")//排序数据
    @ResponseBody
    JSONObject getSortData(@RequestBody SortMeterHeader sortMeterHeader);
    @ApiOperation("排序保存")
    @PostMapping("/saveSortData")//排序保存
    @ResponseBody
    JSONObject saveSortData(@RequestBody List<HashMap<String, Object>> list);
}
