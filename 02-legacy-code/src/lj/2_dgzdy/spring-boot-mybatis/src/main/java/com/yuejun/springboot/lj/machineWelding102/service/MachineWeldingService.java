package com.yuejun.springboot.lj.machineWelding102.service;

import com.yuejun.springboot.lj.machineWelding102.entity.CodeMessage;
import com.yuejun.springboot.lj.machineWelding102.vo.MachineWeldingVo;
import com.yuejun.springboot.lj.machineWelding102.vo.QueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "机焊派工")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/MachineWelding")
public interface MachineWeldingService {
    @ApiOperation("计划时间")
    @GetMapping("/getMachineWeldingStartTimesData")
    @ResponseBody
    JSONObject getMachineWeldingStartTimesData();//机焊计划开始时间
    @ApiOperation("首页")
    @PostMapping("/getMachineWeldingHomePageData")
    @ResponseBody
    JSONObject getMachineWeldingHomePageData(@RequestBody QueryVo vo);//首页
    @ApiOperation("明细")
    @PostMapping("/getMachineWeldingHomeDetailData")
    @ResponseBody
    JSONObject getMachineWeldingHomeDetailData(@RequestBody QueryVo vo);//明细
    @ApiOperation("拼法")
    @PostMapping("/getMachineWeldingSpellingData")
    @ResponseBody
    JSONObject getMachineWeldingSpellingData(@RequestBody QueryVo vo);//拼法
    @ApiOperation("设备查询")
    @PostMapping("/getMachineWeldingDeviceData/{type}")
    @ResponseBody
    JSONObject getMachineWeldingDeviceData(@PathVariable(value = "type") String type);//设备查询
    @ApiOperation("工作中心下拉")
    @PostMapping("/getMachineWeldingWorkCenterData")
    @ResponseBody
    JSONObject getMachineWeldingWorkCenterData();//工作中心下拉
    @ApiOperation("保存")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody MachineWeldingVo vo);//保存接口
    @ApiOperation("转码扫码")
    @GetMapping("/getMessageByCode/{code}")
    @ResponseBody
    JSONObject getMessageByCode(@PathVariable(value = "code") String code);//转码扫码
    @ApiOperation("转码保存")
    @PostMapping("/saveByCode")
    @ResponseBody
    JSONObject saveByCode(@RequestBody CodeMessage codeMessage);//转码保存
    @ApiOperation("返修贴码保存")
    @PostMapping("/saveByRepairCode")
    @ResponseBody
    JSONObject saveByRepairCode(@RequestBody CodeMessage codeMessage);//返修贴码保存

    @ApiOperation("扫码识物")
    @GetMapping("/queryIdentifyByCode/{code}")
    @ResponseBody
    JSONObject queryIdentifyByCode(@PathVariable(value = "code") String code);//扫码识物

    @ApiOperation("扫码识物103")
    @GetMapping("/queryIdentifyByCode103/{code}")
    @ResponseBody
    JSONObject queryIdentifyByCode103(@PathVariable(value = "code") String code);//扫码识物103
}
