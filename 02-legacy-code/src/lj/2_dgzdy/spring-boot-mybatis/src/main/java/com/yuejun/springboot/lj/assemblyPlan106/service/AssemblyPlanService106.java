package com.yuejun.springboot.lj.assemblyPlan106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.assemblyPlan106.entity.AssemblyPlan;
import com.yuejun.springboot.lj.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.yuejun.springboot.lj.assemblyPlan106.vo.AssemblyPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Api(tags = "装配计划编制106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106")
public interface AssemblyPlanService106 {
    @ApiOperation("获取装配计划编制部件数据")
    @PostMapping("/getAssemblyPlanPartData")
    @ResponseBody
    JSONObject getAssemblyPlanPartData(@RequestBody AssemblyPlanDto dto);

    @ApiOperation("获取装配计划编制数据")
    @PostMapping("/getAssemblyPlanData")
    @ResponseBody
    JSONObject getAssemblyPlanData(@RequestBody AssemblyPlanDto dto);

    @ApiOperation("获取装配计划编制明细数据")
    @PostMapping("/getAssemblyDetailData")
    @ResponseBody
    JSONObject getAssemblyDetailData(@RequestBody AssemblyPlanDto dto);

    @ApiOperation("获取装配计划编制首页数据")
    @PostMapping("/getAssemblyPlanIndexData")
    @ResponseBody
    JSONObject getAssemblyPlanIndexData(@RequestBody AssemblyPlanDto dto);

    @ApiOperation("获取装配计划编制明细数据")
    @PostMapping("/getAssemblyPlanDetailData")
    @ResponseBody
    JSONObject getAssemblyPlanDetailData(@RequestBody AssemblyPlanDto dto);

    @ApiOperation("保存装配计划编制数据")
    @PostMapping("/saveAssemblyPlanData")
    @ResponseBody
    JSONObject saveAssemblyPlanData(@RequestBody AssemblyPlanVo weeklyPlanVo);

    @ApiOperation("撤回装配计划编制明细数据")
    @PostMapping("/revokeAssemblyPlanDetailData")
    @ResponseBody
    JSONObject revokeAssemblyPlanDetailData(@RequestBody List<AssemblyPlan> data);
}
