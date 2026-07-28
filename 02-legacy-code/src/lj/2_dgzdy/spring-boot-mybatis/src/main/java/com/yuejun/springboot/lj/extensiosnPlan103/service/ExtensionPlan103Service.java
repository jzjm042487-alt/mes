package com.yuejun.springboot.lj.extensiosnPlan103.service;

import com.yuejun.springboot.lj.extensiosnPlan103.vo.ExtensionPlanVo;
import com.yuejun.springboot.lj.extensiosnPlan103.vo.QueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "机焊派工")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan103")
public interface ExtensionPlan103Service {
    @ApiOperation("计划时间")
    @GetMapping("/getExtensionPlan103StartTimesData")
    @ResponseBody
    JSONObject getMachineWeldingStartTimesData();//机焊计划开始时间
    @ApiOperation("首页")
    @PostMapping("/getExtensionPlan103HomePageData")
    @ResponseBody
    JSONObject getMachineWeldingHomePageData(@RequestBody QueryVo vo);//首页
    @ApiOperation("明细")
    @PostMapping("/getExtensionPlan103HomeDetailData")
    @ResponseBody
    JSONObject getMachineWeldingHomeDetailData(@RequestBody QueryVo vo);//明细
    @ApiOperation("拼法")
    @PostMapping("/getExtensionPlan103SpellingData")
    @ResponseBody
    JSONObject getMachineWeldingSpellingData(@RequestBody QueryVo vo);//拼法
    @ApiOperation("设备查询")
    @PostMapping("/getExtensionPlan103DeviceData/{type}")
    @ResponseBody
    JSONObject getMachineWeldingDeviceData(@PathVariable(value = "type") String type);//设备查询
    @ApiOperation("工作中心下拉")
    @PostMapping("/getExtensionPlan103WorkCenterData")
    @ResponseBody
    JSONObject getMachineWeldingWorkCenterData();//工作中心下拉
    @ApiOperation("保存")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody ExtensionPlanVo vo);//保存接口

}
