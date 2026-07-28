package com.yuejun.springboot.lj.shorttubesorting.service;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "短管分拣")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/shortTubeSorting")
public interface ShortTubeSortingService {
    @ApiOperation("查询接长形式")
    @GetMapping("/getExtensionType")
    @ResponseBody
    JSONObject getExtensionType(@RequestParam(value = "momLineId") String momLineId);
    @ApiOperation("查询数据")
    @GetMapping("/getData")
    @ResponseBody
    JSONObject getData(@RequestParam(value = "momJCId") String momJCId);
    @ApiOperation("更新短管分拣数据")
    @GetMapping("/updateData")
    @ResponseBody
    JSONObject updateData(@RequestParam(value = "momJCId") String momJCId,
                          @RequestParam(value = "momPalletNo") Integer momPalletNo,
                          @RequestParam(value = "momLineName") String momLineName,
                          @RequestParam(value = "num") Integer  num);
}
