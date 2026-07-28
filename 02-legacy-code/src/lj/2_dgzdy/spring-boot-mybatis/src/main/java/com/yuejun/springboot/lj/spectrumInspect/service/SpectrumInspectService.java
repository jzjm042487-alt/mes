package com.yuejun.springboot.lj.spectrumInspect.service;

import com.alibaba.fastjson.JSONObject;

import com.yuejun.springboot.lj.spectrumInspect.vo.SpectrumInspectVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Api(tags = "质检临检")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/spectrumInspect")
public interface SpectrumInspectService {
    @ApiOperation("查询数据")
    @PostMapping("/queryData")
    @ResponseBody
    JSONObject queryData(@RequestParam(value = "momJobNumber") String momJobNumber, @RequestParam(value = "momPartDrawNo") String momPartDrawNo);//备料上料App首页
    @ApiOperation("保存数据")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody SpectrumInspectVo vo);
}
