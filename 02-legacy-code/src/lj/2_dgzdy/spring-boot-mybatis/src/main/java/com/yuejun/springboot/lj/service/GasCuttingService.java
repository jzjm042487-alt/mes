package com.yuejun.springboot.lj.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.entity.GasCutting;
import com.yuejun.springboot.lj.entity.HoleAssembly;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "气割报工")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/gasCutting")
public interface GasCuttingService {
    @ApiOperation("首页接口")
    @PostMapping("/selectGasCuttingListData")//首页主表数据
    @ResponseBody
    JSONObject selectGasCuttingListData(@RequestBody GasCutting gasCutting);
    @ApiOperation("明细接口")
    @PostMapping("/selectGasCuttingDetailListData")//明细数据
    @ResponseBody
    JSONObject selectGasCuttingDetailListData(@RequestBody GasCutting gasCutting);
    @ApiOperation("报工接口")
    @PostMapping("/reportingGasCuttingData")//报工
    @ResponseBody
    JSONObject reportingGasCuttingData(@RequestBody GasCutting gasCutting);

    @PostMapping("/completedGasCuttingData")//完工
    @ResponseBody
    JSONObject completedGasCuttingData(@RequestBody GasCutting gasCutting);

    @GetMapping("/getBGJLData/{disId}")
    @ResponseBody
    JSONObject getBGJLData(@PathVariable("disId") String disId);
}
