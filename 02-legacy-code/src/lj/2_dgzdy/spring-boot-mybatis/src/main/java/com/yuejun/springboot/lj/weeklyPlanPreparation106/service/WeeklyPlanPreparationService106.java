package com.yuejun.springboot.lj.weeklyPlanPreparation106.service;

import cn.hutool.http.body.MultipartBody;
import com.alibaba.fastjson.JSONObject;

import com.yuejun.springboot.lj.materialpreparationplan106.vo.PartOrderVo;
import com.yuejun.springboot.lj.weeklyPlanPreparation106.entity.WeeklyPlan;
import com.yuejun.springboot.lj.weeklyPlanPreparation106.entity.dto.WeeklyPlanDto;
import com.yuejun.springboot.lj.weeklyPlanPreparation106.vo.WeeklyPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.POST;
import javax.ws.rs.Path;
import java.util.List;

@Api(tags = "周计划编制106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106")
public interface WeeklyPlanPreparationService106 {
    @ApiOperation("获取计划编制数据")
    @PostMapping("/getWeeklyPlanData")
    @ResponseBody
    JSONObject getWeeklyPlanData(@RequestBody WeeklyPlanDto dto);

    @ApiOperation("获取计划编制首页数据")
    @PostMapping("/getWeeklyPlanIndexData")
    @ResponseBody
    JSONObject getWeeklyPlanIndexData(@RequestBody WeeklyPlanDto dto);

    @ApiOperation("获取计划编制明细数据")
    @PostMapping("/getWeeklyPlanDetailData")
    @ResponseBody
    JSONObject getWeeklyPlanDetailData(@RequestBody WeeklyPlanDto dto);

    @ApiOperation("保存计划编制数据")
    @PostMapping("/saveWeeklyPlanData")
    @ResponseBody
    JSONObject saveWeeklyPlanData(@RequestBody WeeklyPlanVo weeklyPlanVo);

    @ApiOperation("删除周计划")
    @PostMapping("/deleteWeeklyPlan/{ids}")
    @ResponseBody
    JSONObject deleteWeeklyPlan(@PathVariable String ids);

    @ApiOperation("修改周计划")
    @PostMapping("/updateWeeklyPlan")
    @ResponseBody
    JSONObject updateWeeklyPlan(@RequestBody WeeklyPlanVo weeklyPlanVo);

//    // 计划导入
//    @ApiOperation("计划导入")
//    @PostMapping("/importWeeklyPlan")
//    @ResponseBody
//    JSONObject importWeeklyPlan(MultipartBody file);
}
