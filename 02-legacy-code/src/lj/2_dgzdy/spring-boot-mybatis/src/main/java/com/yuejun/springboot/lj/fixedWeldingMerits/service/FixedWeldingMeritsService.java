package com.yuejun.springboot.lj.fixedWeldingMerits.service;

import com.alibaba.fastjson.JSONObject;

import com.yuejun.springboot.lj.fixedWeldingMerits.vo.Query;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "固定焊绩效")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/fixedWeldingMerits")
public interface FixedWeldingMeritsService {
    @ApiOperation("绩效查询")
    @PostMapping("/selectMeritsData")
    @ResponseBody
    JSONObject selectMeritsData(@RequestBody Query vo);//明细

    @ApiOperation("工序或工步")
    @PostMapping("/queryProcesses/{status}")
    @ResponseBody
    JSONObject queryProcesses(@PathVariable("status") String status);//工序或工步
}
