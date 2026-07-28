package com.yuejun.springboot.lj.ShotBlasting103.service;

import com.yuejun.springboot.lj.ShotBlasting103.entity.ShotBlasting;

import com.yuejun.springboot.lj.ShotBlasting103.entity.ShotBlastingDetail;
import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "抛丸执行")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ShotBlasting")
public interface ShotBlastingService {
    @ApiOperation("抛丸执行App首页")
    @PostMapping("/getShotBlastingAppMainData")
    @ResponseBody
    JSONObject getShotBlastingAppMainData(@RequestBody ShotBlasting shotBlasting);//抛丸执行App首页
    @PostMapping("/getShotBlastingAppDetailData")
    @ResponseBody
    JSONObject getShotBlastingAppDetailData(@RequestBody ShotBlasting shotBlasting);//抛丸执行App明细
    @PostMapping("/reportingForWork")
    @ResponseBody
    JSONObject reportingForWork(@RequestBody ShotBlastingDetail shotBlastingDetail);//抛丸执行App报工
}
