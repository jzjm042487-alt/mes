package com.yuejun.springboot.lj.manualElbow.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.machineWelding102.vo.QueryVo;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbow;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbowSpelling;
import com.yuejun.springboot.lj.manualElbow.vo.ManualElbowVo;
import com.yuejun.springboot.lj.manualElbow.vo.SaveSpellingVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "手工弯管")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ManualElbow")
public interface ManualElbowService {
    @ApiOperation("通过工号部件图号查询")
    @PostMapping("/getCompData")
    @ResponseBody
    JSONObject getCompData(@RequestBody ManualElbowVo vo);//app通过工号、部件图号查询零件图号
    @ApiOperation("查询工号部件图号")
    @PostMapping("/queryJobNumberAndPartNo/{status}")
    @ResponseBody
    JSONObject queryJobNumberAndPartNo(@RequestBody ManualElbowVo vo,@PathVariable String status);//app查询工号部件图号
    @ApiOperation("手弯报工")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody ManualElbow elbow);//app保存

    @ApiOperation("计划时间")
    @GetMapping("/getManualElbowStartTimesData")
    @ResponseBody
    JSONObject getManualElbowStartTimesData();//手弯web计划开始时间

    @ApiOperation("首页")
    @PostMapping("/getManualElbowHomePageData")
    @ResponseBody
    JSONObject getManualElbowHomePageData(@RequestBody QueryVo vo);//web首页

    @ApiOperation("明细")
    @PostMapping("/getManualElbowDetailData")
    @ResponseBody
    JSONObject getManualElbowDetailData(@RequestBody QueryVo vo);//明细

    @ApiOperation("拼法")
    @PostMapping("/getManualElbowSpellingData")
    @ResponseBody
    JSONObject getManualElbowSpellingData(@RequestBody QueryVo vo);//拼法

    @ApiOperation("手弯保存")
    @PostMapping("/saveManualElbowData")
    @ResponseBody
    JSONObject saveManualElbowData(@RequestBody SaveSpellingVo vo);//手弯保存
}
