package com.yuejun.springboot.lj.automaticWeldingSpelling.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.AutomaticWeldSpelling;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.AutomaticWeldSpellingDetail;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.ReportingRecords;
import com.yuejun.springboot.lj.automaticWeldingSpelling.vo.AutomaticWeldSpellingVo;
import com.yuejun.springboot.lj.automaticWeldingSpelling.vo.SmallScreenTypeVo;
import com.yuejun.springboot.lj.machineWelding102.vo.MachineWeldingVo;
import com.yuejun.springboot.lj.machineWelding102.vo.QueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "自动焊-拼屏web")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling")
public interface AutomaticWeldingSpellingService {

    @ApiOperation("首页")
    @PostMapping("/getHomePageData")
    @ResponseBody
    JSONObject getHomePageData(@RequestBody AutomaticWeldSpellingVo vo);//首页

    @ApiOperation("明细")
    @GetMapping("/getDetailData/{id}/{status}")
    @ResponseBody
    JSONObject getDetailData(@PathVariable(value = "id") String id,@PathVariable(value = "status") String status);//明细

    @ApiOperation("拼法")
    @PostMapping("/getSpellingData")
    @ResponseBody
    JSONObject getSpellingData(@RequestBody AutomaticWeldSpellingDetail detail);//拼法

    @ApiOperation("保存")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody SmallScreenTypeVo vo);//保存

    @ApiOperation("报工记录")
    @GetMapping("/getBGData/{id}")
    @ResponseBody
    JSONObject getBGData(@PathVariable(value = "id") String id);//报工记录

    @ApiOperation("撤销")
    @PostMapping("/Quash")
    @ResponseBody
    JSONObject Quash(@RequestBody ReportingRecords records);//撤销

    @ApiOperation("完工")
    @GetMapping("/Completion/{jid}")
    @ResponseBody
    JSONObject Completion(@PathVariable(value = "jid") String jid);//完工
}
