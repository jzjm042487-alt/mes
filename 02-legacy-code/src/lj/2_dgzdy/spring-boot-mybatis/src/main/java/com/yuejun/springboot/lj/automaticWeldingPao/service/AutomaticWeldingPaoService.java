package com.yuejun.springboot.lj.automaticWeldingPao.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.AutomaticWeldPaoDetail;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.ReportingRecords;
import com.yuejun.springboot.lj.automaticWeldingPao.vo.*;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.AutomaticWeldSpellingDetail;
import com.yuejun.springboot.lj.vo.InspectionReportVo;
import com.yuejun.springboot.lj.vo.ReportWorksVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "自动焊-跑屏web")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao")
public interface AutomaticWeldingPaoService {

    @ApiOperation("首页")
    @PostMapping("/getHomePageData")
    @ResponseBody
    JSONObject getHomePageData(@RequestBody AutomaticWeldPaoVo vo);//首页

    @ApiOperation("明细")
    @PostMapping("/getDetailData")
    @ResponseBody
    JSONObject getDetailData(@RequestBody AutomaticWeldPaoVo vo);//明细

    @ApiOperation("拼法")
    @PostMapping("/getSpellingData")
    @ResponseBody
    JSONObject getSpellingData(@RequestBody AutomaticWeldPaoVo vo);//拼法
    @ApiOperation("接长形式")
    @PostMapping("/getExtensionType")
    @ResponseBody
    JSONObject getExtensionType(@RequestBody ExtensionFormVo vo);//接长形式
    @ApiOperation("保存")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody SmallScreenTypeVo vo);//保存

    @ApiOperation("报工记录")
    @PostMapping("/getBGData")
    @ResponseBody
    JSONObject getBGData(@RequestBody AutomaticWeldPaoDetail detail);//报工记录

    @ApiOperation("撤销")
    @PostMapping("/Quash")
    @ResponseBody
    JSONObject Quash(@RequestBody ReportingRecords records);//撤销

    @ApiOperation("查看上料")
    @PostMapping("/checkFeeding")
    @ResponseBody
    JSONObject checkFeeding(@RequestBody QueryVo queryVo);//查看上料

    @ApiOperation("上料保存")
    @PostMapping("/saveFeeding")
    @ResponseBody
    JSONObject saveFeeding(@RequestBody WorkInProgressVo vo);//保存上料

    @ApiOperation("查询上料")
    @GetMapping("/selectFeeding/{bid}")
    @ResponseBody
    JSONObject selectFeeding(@PathVariable(value = "bid") String bid);//查询上料

    @ApiOperation("清空上料")
    @PostMapping("/emptyFeeding")
    @ResponseBody
    JSONObject emptyFeeding(@RequestBody QueryVo vo);//清空上料

    @PostMapping("/autoReportMPM")//MPM报工
    @ResponseBody
    JSONObject autoReportMPM(@RequestBody ReportWorksMPMVo vo);

    @ApiOperation("自动焊上料信息查询")
    @GetMapping("/selectDataByCode")
    @ResponseBody
    JSONObject selectDataByCode(@RequestParam(value = "code") String code);

    @ApiOperation("MPM管屏任务统计")
    @PostMapping("/getMPMReport")
    @ResponseBody
    JSONObject getMPMReport(@RequestBody InspectionReportVo vo);

    @ApiOperation("自动焊统计")
    @PostMapping("/automaticWeldingStatistics")
    @ResponseBody
    JSONObject automaticWeldingStatistics();

}
