package com.yuejun.springboot.lj.service;


import com.yuejun.springboot.lj.entity.Pin;
import com.yuejun.springboot.lj.entity.PinDetail;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Api("销钉焊APP报工")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/PinWelding")
public interface PinWeldingService {
    @ApiOperation("销钉焊首页")
    @PostMapping("/getPinWeldingPageFirstData")
    @ResponseBody
    JSONObject getPinWeldingPageFirstData(@RequestBody Pin pin);
    @ApiOperation("销钉焊明细")
    @PostMapping("/getPinWeldingPageData")
    @ResponseBody
    JSONObject getPinWeldingPageData(@RequestBody Pin pin);
    @ApiOperation("销钉焊详情")
    @GetMapping("/getPinWeldingDetailData/{bid}")
    @ResponseBody
    JSONObject getPinWeldingDetailData(@PathVariable( "bid") String bid);
    @ApiOperation("销钉焊报工")
    @PostMapping("/reportingForWork")
    @ResponseBody
    JSONObject reportingForWork(@RequestBody PinDetail detail);
}
